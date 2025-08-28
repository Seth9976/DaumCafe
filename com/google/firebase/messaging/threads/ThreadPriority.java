package com.google.firebase.messaging.threads;

// 部分失败：枚举糖化
// 枚举按原样呈现，而不是糖化为Java 5枚举。
public final class ThreadPriority extends Enum {
    private static final ThreadPriority[] $VALUES;
    public static final enum ThreadPriority HIGH_SPEED;
    public static final enum ThreadPriority LOW_POWER;

    static {
        ThreadPriority.LOW_POWER = new ThreadPriority("LOW_POWER", 0);
        ThreadPriority.HIGH_SPEED = new ThreadPriority("HIGH_SPEED", 1);
        ThreadPriority.$VALUES = new ThreadPriority[]{ThreadPriority.LOW_POWER, ThreadPriority.HIGH_SPEED};
    }

    private ThreadPriority(String s, int v) {
        super(s, v);
    }

    public static ThreadPriority valueOf(String s) {
        return (ThreadPriority)Enum.valueOf(ThreadPriority.class, s);
    }

    public static ThreadPriority[] values() {
        return (ThreadPriority[])ThreadPriority.$VALUES.clone();
    }
}

