package com.bumptech.glide.load;

// 部分失败：枚举糖化
// 枚举按原样呈现，而不是糖化为Java 5枚举。
public final class EncodeStrategy extends Enum {
    private static final EncodeStrategy[] $VALUES;
    public static final enum EncodeStrategy NONE;
    public static final enum EncodeStrategy SOURCE;
    public static final enum EncodeStrategy TRANSFORMED;

    static {
        EncodeStrategy.SOURCE = new EncodeStrategy("SOURCE", 0);
        EncodeStrategy.TRANSFORMED = new EncodeStrategy("TRANSFORMED", 1);
        EncodeStrategy.NONE = new EncodeStrategy("NONE", 2);
        EncodeStrategy.$VALUES = new EncodeStrategy[]{EncodeStrategy.SOURCE, EncodeStrategy.TRANSFORMED, EncodeStrategy.NONE};
    }

    private EncodeStrategy(String s, int v) {
        super(s, v);
    }

    public static EncodeStrategy valueOf(String s) {
        return (EncodeStrategy)Enum.valueOf(EncodeStrategy.class, s);
    }

    public static EncodeStrategy[] values() {
        return (EncodeStrategy[])EncodeStrategy.$VALUES.clone();
    }
}

