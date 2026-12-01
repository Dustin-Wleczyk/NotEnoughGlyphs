package alexthw.not_enough_glyphs.client;

import alexthw.not_enough_glyphs.common.spellbinder.SpellBinder;
import com.geckolib.cache.model.GeoBone;
import com.geckolib.constant.dataticket.DataTicket;
import com.geckolib.renderer.GeoItemRenderer;
import com.geckolib.renderer.base.GeoRenderState;
import com.geckolib.renderer.base.PerBoneRender;
import com.geckolib.renderer.base.RenderPassInfo;
import com.geckolib.renderer.layer.GeoRenderLayer;
import com.hollingsworth.arsnouveau.api.util.PerkUtil;
import net.minecraft.client.Minecraft;
import net.minecraft.client.renderer.SubmitNodeCollector;
import net.minecraft.client.renderer.item.ItemStackRenderState;
import net.minecraft.world.item.ItemDisplayContext;
import org.joml.Quaternionf;

import java.util.List;
import java.util.function.BiConsumer;

public class BinderThreadsLayer extends GeoRenderLayer<SpellBinder, GeoItemRenderer.RenderData, GeoRenderState> {
    private record ThreadDisplays(List<ItemStackRenderState> items) {}
    private static final DataTicket<ThreadDisplays> THREADS = DataTicket.create("not_enough_glyphs:binder_threads", ThreadDisplays.class);

    public BinderThreadsLayer(SpellBinderRenderer renderer) {
        super(renderer);
    }

    @Override
    public void addRenderData(SpellBinder binder, GeoItemRenderer.RenderData data, GeoRenderState state, float partialTick) {
        var models = Minecraft.getInstance().getItemModelResolver();
        var perks = PerkUtil.getPerksAsItems(data.itemStack()).stream().map(perk -> {
            var renderState = new ItemStackRenderState();
            models.updateForTopItem(renderState, perk.getDefaultInstance(), ItemDisplayContext.GROUND, data.level(), null, 0);
            return renderState;
        }).toList();
        state.addGeckolibData(THREADS, new ThreadDisplays(perks));
    }

    @Override
    public void submitRenderTask(RenderPassInfo<GeoRenderState> pass, SubmitNodeCollector nodes) {
        var threads = pass.getGeckolibData(THREADS);
        if (threads == null || pass.model().getBone("left_cover_3").isEmpty()) {
            return;
        }
        var poseStack = pass.poseStack();
        poseStack.pushPose();
        poseStack.scale(0.3F, 0.3F, 0.3F);
        poseStack.translate(0.65F, 2.1, 0.58F);
        poseStack.rotateAround(new Quaternionf().add(0F, 0.975F, 0F, 0F), 0, 0, 0);
        for (int i = 0; i < threads.items().size(); i++) {
            poseStack.pushPose();
            poseStack.translate(0, i == 1 ? -0.8 : 0, 0);
            poseStack.rotateAround(new Quaternionf().add(0F, 0F, -0.025F, 0F), 0, 0, 0);
            threads.items().get(i).submit(poseStack, nodes, pass.packedLight(), pass.packedOverlay(), 0);
            poseStack.popPose();
        }
        poseStack.popPose();
    }

    @Override
    public void addPerBoneRender(RenderPassInfo<GeoRenderState> pass, BiConsumer<GeoBone, PerBoneRender<GeoRenderState>> register) {
        var threads = pass.getGeckolibData(THREADS);
        if (threads == null) {
            return;
        }
        pass.model().getBone("left_cover3").ifPresent(bone -> register.accept(bone, (render, ignored, nodes) -> {
            var poseStack = render.poseStack();
            for (int i = 0; i < threads.items().size(); i++) {
                poseStack.pushPose();
                poseStack.translate(-0.265, i == 1 ? -0.3 : 0.1, -0.31);
                poseStack.scale(0.3F, 0.3F, 0.3F);
                poseStack.rotateAround(new Quaternionf().add(0F, 0.225F, 0F, 0F), 0, 0, 0);
                threads.items().get(i).submit(poseStack, nodes, render.packedLight(), render.packedOverlay(), 0);
                poseStack.popPose();
            }
        }));
    }
}
