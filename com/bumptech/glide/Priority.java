package com.bumptech.glide;

// 部分失败：枚举糖化
// 枚举按原样呈现，而不是糖化为Java 5枚举。
public final class Priority extends Enum {
    private static final Priority[] $VALUES;
    public static final enum Priority HIGH;
    public static final enum Priority IMMEDIATE;
    public static final enum Priority LOW;
    public static final enum Priority NORMAL;

    static {
        Priority.IMMEDIATE = new Priority("IMMEDIATE", 0);
        Priority.HIGH = new Priority("HIGH", 1);
        Priority.NORMAL = new Priority("NORMAL", 2);
        Priority.LOW = new Priority("LOW", 3);
        Priority.$VALUES = new Priority[]{Priority.IMMEDIATE, Priority.HIGH, Priority.NORMAL, Priority.LOW};
    }

    private Priority(String s, int v) {
        super(s, v);
    }

    public static Priority valueOf(String s) {
        return (Priority)Enum.valueOf(Priority.class, s);
    }

    public static Priority[] values() {
        return (Priority[])Priority.$VALUES.clone();
    }
}

