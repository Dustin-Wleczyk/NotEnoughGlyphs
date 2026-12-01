package alexthw.not_enough_glyphs.datagen;

import alexthw.not_enough_glyphs.init.NotEnoughGlyphs;
import net.minecraft.core.HolderLookup;
import net.minecraft.core.HolderSet;
import net.minecraft.core.registries.Registries;
import net.minecraft.data.DataGenerator;
import net.minecraft.data.PackOutput;
import net.minecraft.tags.TagKey;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.crafting.Ingredient;
import net.neoforged.bus.api.SubscribeEvent;
import net.neoforged.fml.common.EventBusSubscriber;
import net.neoforged.neoforge.data.event.GatherDataEvent;

import java.util.concurrent.CompletableFuture;


@EventBusSubscriber(modid = NotEnoughGlyphs.MODID)
public class DatagenMain {

    public static CompletableFuture<HolderLookup.Provider> registries;
    public static PackOutput output;

    @SubscribeEvent
    public static void onGatherData(GatherDataEvent.Client event) {
        output = event.getGenerator().getPackOutput();
        registries = event.getWorldLookupProvider();
        DataGenerator generator = event.getGenerator();

        event.addProvider(new NEGItemModels(output));
        event.addProvider(new NEGGlyphRecipeProvider(generator));
        event.addProvider(new NEGApparatusProvider(generator));
        event.addProvider(new NEGEntityTagProvider(generator, registries));
        event.addProvider(new NEGLangProvider(output, NotEnoughGlyphs.MODID, "en_us"));
    }

    static Ingredient ingredient(TagKey<Item> tag) {
        var lookup = registries.join().lookupOrThrow(Registries.ITEM);
        return Ingredient.of(lookup.get(tag).orElseGet(() -> HolderSet.emptyNamed(lookup, tag)));
    }
}
