package com.bumptech.glide.load.resource.bitmap;

// 部分失败：枚举糖化
// 枚举按原样呈现，而不是糖化为Java 5枚举。
public final class DownsampleStrategy.SampleSizeRounding extends Enum {
    private static final DownsampleStrategy.SampleSizeRounding[] $VALUES;
    public static final enum DownsampleStrategy.SampleSizeRounding MEMORY;
    public static final enum DownsampleStrategy.SampleSizeRounding QUALITY;

    static {
        DownsampleStrategy.SampleSizeRounding.MEMORY = new DownsampleStrategy.SampleSizeRounding("MEMORY", 0);
        DownsampleStrategy.SampleSizeRounding.QUALITY = new DownsampleStrategy.SampleSizeRounding("QUALITY", 1);
        DownsampleStrategy.SampleSizeRounding.$VALUES = new DownsampleStrategy.SampleSizeRounding[]{DownsampleStrategy.SampleSizeRounding.MEMORY, DownsampleStrategy.SampleSizeRounding.QUALITY};
    }

    private DownsampleStrategy.SampleSizeRounding(String s, int v) {
        super(s, v);
    }

    public static DownsampleStrategy.SampleSizeRounding valueOf(String s) {
        return (DownsampleStrategy.SampleSizeRounding)Enum.valueOf(DownsampleStrategy.SampleSizeRounding.class, s);
    }

    public static DownsampleStrategy.SampleSizeRounding[] values() {
        return (DownsampleStrategy.SampleSizeRounding[])DownsampleStrategy.SampleSizeRounding.$VALUES.clone();
    }
}

