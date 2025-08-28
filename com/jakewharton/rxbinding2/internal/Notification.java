package com.jakewharton.rxbinding2.internal;

// 部分失败：枚举糖化
// 枚举按原样呈现，而不是糖化为Java 5枚举。
public final class Notification extends Enum {
    private static final Notification[] $VALUES;
    public static final enum Notification INSTANCE;

    static {
        Notification.INSTANCE = new Notification("INSTANCE", 0);
        Notification.$VALUES = new Notification[]{Notification.INSTANCE};
    }

    private Notification(String s, int v) {
        super(s, v);
    }

    public static Notification valueOf(String s) {
        return (Notification)Enum.valueOf(Notification.class, s);
    }

    public static Notification[] values() {
        return (Notification[])Notification.$VALUES.clone();
    }
}

