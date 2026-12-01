package alexthw.not_enough_glyphs.init;

import alexthw.not_enough_glyphs.ClientStuff;
import com.alexthw.sauce.Sauce;
import net.minecraft.network.chat.Component;
import net.minecraft.resources.Identifier;
import net.minecraft.server.packs.PackType;
import net.minecraft.server.packs.repository.Pack;
import net.minecraft.server.packs.repository.PackSource;
import net.neoforged.bus.api.IEventBus;
import net.neoforged.fml.ModContainer;
import net.neoforged.fml.ModList;
import net.neoforged.fml.common.Mod;
import net.neoforged.fml.event.lifecycle.FMLClientSetupEvent;
import net.neoforged.fml.event.lifecycle.FMLCommonSetupEvent;
import net.neoforged.fml.loading.FMLEnvironment;
import net.neoforged.neoforge.event.AddPackFindersEvent;

// The value here should match an entry in the META-INF/neoforge.mods.toml file
@Mod(NotEnoughGlyphs.MODID)
public class NotEnoughGlyphs {

    public static final String MODID = "not_enough_glyphs";
    public static final String MODNAME = "Not Enough Glyphs";

    public NotEnoughGlyphs(IEventBus modEventBus, ModContainer modContainer) {
        Sauce.ENABLE_SPELL_CRIT = true;
        Registry.init(modEventBus);
        ArsNouveauRegistry.registerGlyphs();
        modEventBus.addListener(Networking::register);
        modEventBus.addListener(this::registerGlyphFallbackPack);
        modEventBus.addListener(this::setup);
        modEventBus.addListener(this::doClientStuff);

        //NeoForge.EVENT_BUS.register(this);
        if (FMLEnvironment.getDist().isClient()) {
            modEventBus.register(ClientStuff.class);
        }

    }

    public static Identifier prefix(String path) {
        return Identifier.fromNamespaceAndPath(MODID, path);
    }

    private void registerGlyphFallbackPack(AddPackFindersEvent event) {
        if (!ModList.get().isLoaded("ars_elemental")) {
            event.addPackFinders(prefix("elemental_glyph_fallback"), PackType.SERVER_DATA,
                    Component.literal("Not Enough Glyphs Elemental fallback"), PackSource.BUILT_IN, true, Pack.Position.BOTTOM);
            event.addPackFinders(prefix("elemental_glyph_fallback_assets"), PackType.CLIENT_RESOURCES,
                    Component.literal("Not Enough Glyphs Elemental fallback models"), PackSource.BUILT_IN, true, Pack.Position.BOTTOM);
        }
    }

    private void setup(final FMLCommonSetupEvent event) {
        event.enqueueWork(ArsNouveauRegistry::postInit);
    }

    private void doClientStuff(final FMLClientSetupEvent event) {

    }

}
