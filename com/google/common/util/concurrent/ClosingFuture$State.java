package com.google.common.util.concurrent;

// 部分失败：枚举糖化
// 枚举按原样呈现，而不是糖化为Java 5枚举。
final class ClosingFuture.State extends Enum {
    private static final ClosingFuture.State[] $VALUES;
    public static final enum ClosingFuture.State CLOSED;
    public static final enum ClosingFuture.State CLOSING;
    public static final enum ClosingFuture.State OPEN;
    public static final enum ClosingFuture.State SUBSUMED;
    public static final enum ClosingFuture.State WILL_CLOSE;
    public static final enum ClosingFuture.State WILL_CREATE_VALUE_AND_CLOSER;

    private static ClosingFuture.State[] $values() [...] // Inlined contents

    static {
        ClosingFuture.State.OPEN = new ClosingFuture.State("OPEN", 0);
        ClosingFuture.State.SUBSUMED = new ClosingFuture.State("SUBSUMED", 1);
        ClosingFuture.State.WILL_CLOSE = new ClosingFuture.State("WILL_CLOSE", 2);
        ClosingFuture.State.CLOSING = new ClosingFuture.State("CLOSING", 3);
        ClosingFuture.State.CLOSED = new ClosingFuture.State("CLOSED", 4);
        ClosingFuture.State.WILL_CREATE_VALUE_AND_CLOSER = new ClosingFuture.State("WILL_CREATE_VALUE_AND_CLOSER", 5);
        ClosingFuture.State.$VALUES = new ClosingFuture.State[]{ClosingFuture.State.OPEN, ClosingFuture.State.SUBSUMED, ClosingFuture.State.WILL_CLOSE, ClosingFuture.State.CLOSING, ClosingFuture.State.CLOSED, ClosingFuture.State.WILL_CREATE_VALUE_AND_CLOSER};
    }

    private ClosingFuture.State(String s, int v) {
        super(s, v);
    }

    public static ClosingFuture.State valueOf(String s) {
        return (ClosingFuture.State)Enum.valueOf(ClosingFuture.State.class, s);
    }

    public static ClosingFuture.State[] values() {
        return (ClosingFuture.State[])ClosingFuture.State.$VALUES.clone();
    }
}

