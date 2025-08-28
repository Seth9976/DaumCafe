package com.bumptech.glide.load;

// 部分失败：枚举糖化
// 枚举按原样呈现，而不是糖化为Java 5枚举。
public final class PreferredColorSpace extends Enum {
    private static final PreferredColorSpace[] $VALUES;
    public static final enum PreferredColorSpace DISPLAY_P3;
    public static final enum PreferredColorSpace SRGB;

    static {
        PreferredColorSpace.SRGB = new PreferredColorSpace("SRGB", 0);
        PreferredColorSpace.DISPLAY_P3 = new PreferredColorSpace("DISPLAY_P3", 1);
        PreferredColorSpace.$VALUES = new PreferredColorSpace[]{PreferredColorSpace.SRGB, PreferredColorSpace.DISPLAY_P3};
    }

    private PreferredColorSpace(String s, int v) {
        super(s, v);
    }

    public static PreferredColorSpace valueOf(String s) {
        return (PreferredColorSpace)Enum.valueOf(PreferredColorSpace.class, s);
    }

    public static PreferredColorSpace[] values() {
        return (PreferredColorSpace[])PreferredColorSpace.$VALUES.clone();
    }
}

