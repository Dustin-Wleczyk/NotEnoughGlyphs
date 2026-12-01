package alexthw.not_enough_glyphs.datagen;

import alexthw.not_enough_glyphs.init.Registry;
import net.minecraft.core.HolderLookup;
import net.minecraft.data.DataGenerator;
import net.minecraft.core.registries.Registries;
import net.minecraft.data.tags.TagsProvider;
import net.minecraft.world.entity.EntityType;
import org.jetbrains.annotations.NotNull;

import java.util.concurrent.CompletableFuture;

import static alexthw.not_enough_glyphs.init.NotEnoughGlyphs.MODID;


public class NEGEntityTagProvider extends TagsProvider<EntityType<?>> {
    public NEGEntityTagProvider(DataGenerator pGenerator, CompletableFuture<HolderLookup.Provider> provider) {
        super(pGenerator.getPackOutput(), Registries.ENTITY_TYPE, provider, MODID);
    }

    @Override
    protected void addTags(HolderLookup.@NotNull Provider provider) {
        this.tag(Registry.RIDE_BLACKLIST);
    }
}
