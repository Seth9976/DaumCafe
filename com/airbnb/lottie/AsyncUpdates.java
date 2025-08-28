package com.airbnb.lottie;

// 部分失败：枚举糖化
// 枚举按原样呈现，而不是糖化为Java 5枚举。
public final class AsyncUpdates extends Enum {
    private static final AsyncUpdates[] $VALUES;
    public static final enum AsyncUpdates AUTOMATIC;
    public static final enum AsyncUpdates DISABLED;
    public static final enum AsyncUpdates ENABLED;

    private static AsyncUpdates[] $values() [...] // Inlined contents

    static {
        AsyncUpdates.AUTOMATIC = new AsyncUpdates("AUTOMATIC", 0);
        AsyncUpdates.ENABLED = new AsyncUpdates("ENABLED", 1);
        AsyncUpdates.DISABLED = new AsyncUpdates("DISABLED", 2);
        AsyncUpdates.$VALUES = new AsyncUpdates[]{AsyncUpdates.AUTOMATIC, AsyncUpdates.ENABLED, AsyncUpdates.DISABLED};
    }

    private AsyncUpdates(String s, int v) {
        super(s, v);
    }

    public static AsyncUpdates valueOf(String s) {
        return (AsyncUpdates)Enum.valueOf(AsyncUpdates.class, s);
    }

    public static AsyncUpdates[] values() {
        return (AsyncUpdates[])AsyncUpdates.$VALUES.clone();
    }
}

