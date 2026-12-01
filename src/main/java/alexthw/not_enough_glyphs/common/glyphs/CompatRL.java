package alexthw.not_enough_glyphs.common.glyphs;

import net.minecraft.resources.Identifier;

public class CompatRL {
    public static Identifier tmg(String path) {
        return Identifier.fromNamespaceAndPath("toomanyglyphs", "glyph_" + path);
    }

    public static Identifier omega(String path) {
        return Identifier.fromNamespaceAndPath("arsomega", "glyph_" + path);
    }
    public static Identifier elemental(String path) {
        return Identifier.fromNamespaceAndPath("ars_elemental", "glyph_" + path);
    }

    public static Identifier neg(String path) {
        return Identifier.fromNamespaceAndPath("not_enough_glyphs", "glyph_" + path);
    }

    public static Identifier scalaes(String path) {
        return Identifier.fromNamespaceAndPath("ars_scalaes", "glyph_" + path);
    }

    public static Identifier trinkets(String path) {
        return Identifier.fromNamespaceAndPath("ars_trinkets", "glyph_" + path);
    }

    public static Identifier controle(String path) {
        return Identifier.fromNamespaceAndPath("ars_controle", "glyph_" + path);
    }

}
