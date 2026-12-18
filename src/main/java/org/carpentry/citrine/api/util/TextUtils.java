package org.carpentry.citrine.api.util;

import net.minecraft.text.MutableText;
import net.minecraft.text.Text;
import net.minecraft.util.Formatting;
import net.minecraft.util.math.MathHelper;

import java.awt.Color;
import java.util.List;

/**
 * Utilities for quickly styling and formatting {@link Text}.
 * <p>
 * Every method returns a <b>new</b> {@link MutableText} and leaves the original
 * untouched, so it is safe to reuse the same {@code Text} instance across calls.
 *
 * <h2>Examples</h2>
 * <pre>{@code
 * Text name = Text.literal("Gilded Executioner");
 *
 * TextUtils.withColor(name, 0xFFD700);
 * TextUtils.withFormats(name, Formatting.BOLD, Formatting.ITALIC);
 * TextUtils.withGrad(name, 0xFFD700, 0xFF4500);
 * }</pre>
 *
 * <h2>Gradients</h2>
 * {@code withGrad} flattens the text to a plain string and colors it one character
 * at a time. Sibling components and their styles are discarded, and translatable
 * text is resolved in the current language. The base style of the input
 * (bold, italic, etc.) is kept on every character.
 * <p>
 * Because each character carries its own color, applying a color afterwards
 * (e.g. {@link Formatting#RED}) will not override the gradient. Non-color formats
 * like {@link Formatting#BOLD} can be applied after a gradient without problems.
 */
public final class TextUtils {
    private TextUtils(){}

    /**
     * Applies an int color to a {@link Text} instance
     * @param t the {@link Text} instance
     * @param color the color to apply
     * @return a new {@link MutableText}; the original is not modified
     */
    public static MutableText withColor(Text t, int color){
        return t.copy().setStyle(t.getStyle().withColor(color));
    }

    /**
     * Applies a {@link Formatting} to a {@link Text} instance
     * @param t the {@link Text} instance
     * @param f the {@link Formatting} applied
     * @return a new {@link MutableText}; the original is not modified
     */
    public static MutableText withFormat(Text t, Formatting f){
        return t.copy().formatted(f);
    }

    /**
     * Applies a list of {@link Formatting}s to a {@link Text} instance
     * @param t the {@link Text} instance
     * @param formats the {@link Formatting}s applied
     */
    public static MutableText withFormats(Text t, List<Formatting> formats){
        return t.copy().formatted(formats.toArray(new Formatting[0]));
    }

    /**
     * Applies a list of {@link Formatting}s to a {@link Text} instance
     * @param t the {@link Text} instance
     * @param formats the {@link Formatting} applied
     * @return a new {@link MutableText}; the original is not modified
     */
    public static MutableText withFormats(Text t, Formatting... formats){
        return t.copy().formatted(formats);
    }

    /**
     * Applies a color gradient to a {@link Text} instance
     * @param t the {@link Text} instance
     * @param sCol The starting color
     * @param eCol The ending color
     * @return a new {@link MutableText}; the original is not modified
     */
    public static MutableText withGrad(Text t, int sCol, int eCol) {
        int[] cps = t.getString().codePoints().toArray();
        MutableText out = Text.empty();
        for (int i = 0; i < cps.length; i++) {
            float f = cps.length == 1 ? 0f : i / (float) (cps.length - 1);
            int r = Math.round(MathHelper.lerp(f, (sCol >> 16) & 0xFF, (eCol >> 16) & 0xFF));
            int g = Math.round(MathHelper.lerp(f, (sCol >> 8) & 0xFF, (eCol >> 8) & 0xFF));
            int b = Math.round(MathHelper.lerp(f, sCol & 0xFF, eCol & 0xFF));
            int rgb = (r << 16) | (g << 8) | b;
            out.append(Text.literal(Character.toString(cps[i]))
                    .setStyle(t.getStyle().withColor(rgb)));
        }
        return out;
    }

    /**
     * Applies a color gradient to a {@link Text} instance
     * @param t the {@link Text} instance
     * @param sCol The starting color
     * @param eCol The ending color
     * @return a new {@link MutableText}; the original is not modified
     */
    public static MutableText withGrad(Text t, Color sCol, Color eCol) {
        return withGrad(t, sCol.getRGB() & 0xFFFFFF, eCol.getRGB() & 0xFFFFFF);
    }
}