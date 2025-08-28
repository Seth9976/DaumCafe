package com.bumptech.glide;

// 部分失败：枚举糖化
// 枚举按原样呈现，而不是糖化为Java 5枚举。
public final class MemoryCategory extends Enum {
    private static final MemoryCategory[] $VALUES;
    public static final enum MemoryCategory HIGH;
    public static final enum MemoryCategory LOW;
    public static final enum MemoryCategory NORMAL;
    private final float multiplier;

    static {
        MemoryCategory.LOW = new MemoryCategory("LOW", 0, 0.5f);
        MemoryCategory.NORMAL = new MemoryCategory("NORMAL", 1, 1.0f);
        MemoryCategory.HIGH = new MemoryCategory("HIGH", 2, 1.5f);
        MemoryCategory.$VALUES = new MemoryCategory[]{MemoryCategory.LOW, MemoryCategory.NORMAL, MemoryCategory.HIGH};
    }

    private MemoryCategory(String s, int v, float f) {
        super(s, v);
        this.multiplier = f;
    }

    public float getMultiplier() {
        return this.multiplier;
    }

    public static MemoryCategory valueOf(String s) {
        return (MemoryCategory)Enum.valueOf(MemoryCategory.class, s);
    }

    public static MemoryCategory[] values() {
        return (MemoryCategory[])MemoryCategory.$VALUES.clone();
    }
}

