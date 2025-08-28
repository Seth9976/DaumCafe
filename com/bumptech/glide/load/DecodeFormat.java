package com.bumptech.glide.load;

// 部分失败：枚举糖化
// 枚举按原样呈现，而不是糖化为Java 5枚举。
public final class DecodeFormat extends Enum {
    private static final DecodeFormat[] $VALUES;
    public static final DecodeFormat DEFAULT;
    public static final enum DecodeFormat PREFER_ARGB_8888;
    public static final enum DecodeFormat PREFER_RGB_565;

    static {
        DecodeFormat.PREFER_ARGB_8888 = new DecodeFormat("PREFER_ARGB_8888", 0);
        DecodeFormat.PREFER_RGB_565 = new DecodeFormat("PREFER_RGB_565", 1);
        DecodeFormat.$VALUES = new DecodeFormat[]{DecodeFormat.PREFER_ARGB_8888, DecodeFormat.PREFER_RGB_565};
        DecodeFormat.DEFAULT = DecodeFormat.PREFER_ARGB_8888;
    }

    private DecodeFormat(String s, int v) {
        super(s, v);
    }

    public static DecodeFormat valueOf(String s) {
        return (DecodeFormat)Enum.valueOf(DecodeFormat.class, s);
    }

    public static DecodeFormat[] values() {
        return (DecodeFormat[])DecodeFormat.$VALUES.clone();
    }
}

