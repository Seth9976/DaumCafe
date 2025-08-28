package com.google.android.datatransport;

// 部分失败：枚举糖化
// 枚举按原样呈现，而不是糖化为Java 5枚举。
public final class Priority extends Enum {
    private static final Priority[] $VALUES;
    public static final enum Priority DEFAULT;
    public static final enum Priority HIGHEST;
    public static final enum Priority VERY_LOW;

    static {
        Priority.DEFAULT = new Priority("DEFAULT", 0);
        Priority.VERY_LOW = new Priority("VERY_LOW", 1);
        Priority.HIGHEST = new Priority("HIGHEST", 2);
        Priority.$VALUES = new Priority[]{Priority.DEFAULT, Priority.VERY_LOW, Priority.HIGHEST};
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

