package com.airbnb.lottie.model.content;

import androidx.core.graphics.BlendModeCompat;
import s2.g;

// 部分失败：枚举糖化
// 枚举按原样呈现，而不是糖化为Java 5枚举。
public final class LBlendMode extends Enum {
    private static final LBlendMode[] $VALUES;
    public static final enum LBlendMode ADD;
    public static final enum LBlendMode COLOR;
    public static final enum LBlendMode COLOR_BURN;
    public static final enum LBlendMode COLOR_DODGE;
    public static final enum LBlendMode DARKEN;
    public static final enum LBlendMode DIFFERENCE;
    public static final enum LBlendMode EXCLUSION;
    public static final enum LBlendMode HARD_LIGHT;
    public static final enum LBlendMode HARD_MIX;
    public static final enum LBlendMode HUE;
    public static final enum LBlendMode LIGHTEN;
    public static final enum LBlendMode LUMINOSITY;
    public static final enum LBlendMode MULTIPLY;
    public static final enum LBlendMode NORMAL;
    public static final enum LBlendMode OVERLAY;
    public static final enum LBlendMode SATURATION;
    public static final enum LBlendMode SCREEN;
    public static final enum LBlendMode SOFT_LIGHT;

    private static LBlendMode[] $values() [...] // Inlined contents

    static {
        LBlendMode.NORMAL = new LBlendMode("NORMAL", 0);
        LBlendMode.MULTIPLY = new LBlendMode("MULTIPLY", 1);
        LBlendMode.SCREEN = new LBlendMode("SCREEN", 2);
        LBlendMode.OVERLAY = new LBlendMode("OVERLAY", 3);
        LBlendMode.DARKEN = new LBlendMode("DARKEN", 4);
        LBlendMode.LIGHTEN = new LBlendMode("LIGHTEN", 5);
        LBlendMode.COLOR_DODGE = new LBlendMode("COLOR_DODGE", 6);
        LBlendMode.COLOR_BURN = new LBlendMode("COLOR_BURN", 7);
        LBlendMode.HARD_LIGHT = new LBlendMode("HARD_LIGHT", 8);
        LBlendMode.SOFT_LIGHT = new LBlendMode("SOFT_LIGHT", 9);
        LBlendMode.DIFFERENCE = new LBlendMode("DIFFERENCE", 10);
        LBlendMode.EXCLUSION = new LBlendMode("EXCLUSION", 11);
        LBlendMode.HUE = new LBlendMode("HUE", 12);
        LBlendMode.SATURATION = new LBlendMode("SATURATION", 13);
        LBlendMode.COLOR = new LBlendMode("COLOR", 14);
        LBlendMode.LUMINOSITY = new LBlendMode("LUMINOSITY", 15);
        LBlendMode.ADD = new LBlendMode("ADD", 16);
        LBlendMode.HARD_MIX = new LBlendMode("HARD_MIX", 17);
        LBlendMode.$VALUES = new LBlendMode[]{LBlendMode.NORMAL, LBlendMode.MULTIPLY, LBlendMode.SCREEN, LBlendMode.OVERLAY, LBlendMode.DARKEN, LBlendMode.LIGHTEN, LBlendMode.COLOR_DODGE, LBlendMode.COLOR_BURN, LBlendMode.HARD_LIGHT, LBlendMode.SOFT_LIGHT, LBlendMode.DIFFERENCE, LBlendMode.EXCLUSION, LBlendMode.HUE, LBlendMode.SATURATION, LBlendMode.COLOR, LBlendMode.LUMINOSITY, LBlendMode.ADD, LBlendMode.HARD_MIX};
    }

    private LBlendMode(String s, int v) {
        super(s, v);
    }

    public BlendModeCompat toNativeBlendMode() {
        switch(g.a[this.ordinal()]) {
            case 2: {
                return BlendModeCompat.MODULATE;
            }
            case 3: {
                return BlendModeCompat.SCREEN;
            }
            case 4: {
                return BlendModeCompat.OVERLAY;
            }
            case 5: {
                return BlendModeCompat.DARKEN;
            }
            case 6: {
                return BlendModeCompat.LIGHTEN;
            }
            case 7: {
                return BlendModeCompat.PLUS;
            }
            default: {
                return null;
            }
        }
    }

    public static LBlendMode valueOf(String s) {
        return (LBlendMode)Enum.valueOf(LBlendMode.class, s);
    }

    public static LBlendMode[] values() {
        return (LBlendMode[])LBlendMode.$VALUES.clone();
    }
}

