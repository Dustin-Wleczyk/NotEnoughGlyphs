package alexthw.not_enough_glyphs.datagen;

import alexthw.not_enough_glyphs.common.spell.BookPerk;
import alexthw.not_enough_glyphs.init.NotEnoughGlyphs;
import com.hollingsworth.arsnouveau.ArsNouveau;
import com.hollingsworth.arsnouveau.api.registry.PerkRegistry;
import net.minecraft.client.data.models.BlockModelGenerators;
import net.minecraft.client.data.models.ItemModelGenerators;
import net.minecraft.client.data.models.ModelProvider;
import net.minecraft.client.data.models.model.ItemModelUtils;
import net.minecraft.client.data.models.model.ModelLocationUtils;
import net.minecraft.client.data.models.model.ModelTemplates;
import net.minecraft.client.data.models.model.TextureMapping;
import net.minecraft.client.data.models.model.TextureSlot;
import net.minecraft.client.renderer.item.properties.select.DisplayContext;
import net.minecraft.client.resources.model.sprite.Material;
import net.minecraft.core.Holder;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.data.PackOutput;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemDisplayContext;
import net.minecraft.world.level.block.Block;

import java.util.stream.Stream;

public class NEGItemModels extends ModelProvider {
    public NEGItemModels(PackOutput output) {
        super(output, NotEnoughGlyphs.MODID);
    }

    @Override
    protected void registerModels(BlockModelGenerators blocks, ItemModelGenerators models) {
        for (var thread : PerkRegistry.getPerkItemMap().values()) {
            if (thread.perk instanceof BookPerk) {
                var base = ModelLocationUtils.getModelLocation(thread);
                var name = BuiltInRegistries.ITEM.getKey(thread).getPath();
                var texture = new Material(ArsNouveau.prefix("item/" + name));
                var cover = new Material(ArsNouveau.prefix("item/blank_book_thread"));
                var layered = ModelTemplates.TWO_LAYERED_ITEM.create(base,
                        new TextureMapping().put(TextureSlot.LAYER0, cover).put(TextureSlot.LAYER1, texture), models.modelOutput);
                var icon = ModelTemplates.FLAT_ITEM.create(base.withSuffix("_icon"),
                        new TextureMapping().put(TextureSlot.LAYER0, texture), models.modelOutput);
                models.itemModelOutput.accept(thread, ItemModelUtils.select(new DisplayContext(),
                        ItemModelUtils.plainModel(layered),
                        ItemModelUtils.when(ItemDisplayContext.GROUND, ItemModelUtils.plainModel(icon))));
            }
        }
    }

    @Override
    protected Stream<? extends Holder<Item>> getKnownItems() {
        return Stream.empty();
    }

    @Override
    protected Stream<? extends Holder<Block>> getKnownBlocks() {
        return Stream.empty();
    }
}
