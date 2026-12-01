package alexthw.not_enough_glyphs.client;

import alexthw.not_enough_glyphs.common.spellbinder.SpellBinder;
import alexthw.not_enough_glyphs.init.NotEnoughGlyphs;
import com.geckolib.renderer.GeoItemRenderer;
import com.geckolib.renderer.base.GeoRenderState;
import com.hollingsworth.arsnouveau.ArsNouveau;
import com.hollingsworth.arsnouveau.client.renderer.item.TransformAnimatedModel;
import net.minecraft.core.component.DataComponents;
import net.minecraft.resources.Identifier;
import net.minecraft.world.item.DyeColor;
import net.minecraft.world.item.ItemDisplayContext;
import org.jetbrains.annotations.Nullable;

public class SpellBinderModel extends TransformAnimatedModel<SpellBinder> {
    public static final Identifier OPEN = Identifier.fromNamespaceAndPath(NotEnoughGlyphs.MODID, "geo/spell_binder.geo.json");
    public static final Identifier CLOSED = Identifier.fromNamespaceAndPath(NotEnoughGlyphs.MODID, "geo/spell_binder_closed.geo.json");

    public Identifier modelLoc;

    public SpellBinderModel(Identifier modelLocation) {
        this.modelLoc = modelLocation;
    }


    @Override
    public Identifier getModelResource(SpellBinder object, @Nullable ItemDisplayContext transformType) {
        if (transformType == ItemDisplayContext.GUI || transformType == ItemDisplayContext.FIXED) {
            return CLOSED;
        }
        return modelLoc;
    }

    @Override
    public void addAdditionalStateData(SpellBinder binder, Object renderData, GeoRenderState state) {
        super.addAdditionalStateData(binder, renderData, state);
        if (renderData instanceof GeoItemRenderer.RenderData item) {
            DyeColor color = item.itemStack().getOrDefault(DataComponents.BASE_COLOR, DyeColor.PURPLE);
            setTexture(state, textureFor(color));
        }
    }

    @Override
    public Identifier getTextureResource(SpellBinder object) {
        return textureFor(DyeColor.PURPLE);
    }

    private static Identifier textureFor(DyeColor color) {
        return NotEnoughGlyphs.prefix("textures/item/spell_binder_" + color.getSerializedName() + ".png");
    }

    @Override
    public Identifier getAnimationResource(SpellBinder animatable) {
        return ArsNouveau.prefix("empty");
    }
}
