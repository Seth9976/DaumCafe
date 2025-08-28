package com.google.common.util.concurrent;

// 部分失败：枚举糖化
// 枚举按原样呈现，而不是糖化为Java 5枚举。
public final class Service.State extends Enum {
    private static final Service.State[] $VALUES;
    public static final enum Service.State FAILED;
    public static final enum Service.State NEW;
    public static final enum Service.State RUNNING;
    public static final enum Service.State STARTING;
    public static final enum Service.State STOPPING;
    public static final enum Service.State TERMINATED;

    private static Service.State[] $values() [...] // Inlined contents

    static {
        Service.State.NEW = new Service.State("NEW", 0);
        Service.State.STARTING = new Service.State("STARTING", 1);
        Service.State.RUNNING = new Service.State("RUNNING", 2);
        Service.State.STOPPING = new Service.State("STOPPING", 3);
        Service.State.TERMINATED = new Service.State("TERMINATED", 4);
        Service.State.FAILED = new Service.State("FAILED", 5);
        Service.State.$VALUES = new Service.State[]{Service.State.NEW, Service.State.STARTING, Service.State.RUNNING, Service.State.STOPPING, Service.State.TERMINATED, Service.State.FAILED};
    }

    private Service.State(String s, int v) {
        super(s, v);
    }

    public static Service.State valueOf(String s) {
        return (Service.State)Enum.valueOf(Service.State.class, s);
    }

    public static Service.State[] values() {
        return (Service.State[])Service.State.$VALUES.clone();
    }
}

