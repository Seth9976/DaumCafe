package com.google.common.util.concurrent;

// 部分失败：枚举糖化
// 枚举按原样呈现，而不是糖化为Java 5枚举。
final class AggregateFuture.ReleaseResourcesReason extends Enum {
    private static final AggregateFuture.ReleaseResourcesReason[] $VALUES;
    public static final enum AggregateFuture.ReleaseResourcesReason ALL_INPUT_FUTURES_PROCESSED;
    public static final enum AggregateFuture.ReleaseResourcesReason OUTPUT_FUTURE_DONE;

    private static AggregateFuture.ReleaseResourcesReason[] $values() [...] // Inlined contents

    static {
        AggregateFuture.ReleaseResourcesReason.OUTPUT_FUTURE_DONE = new AggregateFuture.ReleaseResourcesReason("OUTPUT_FUTURE_DONE", 0);
        AggregateFuture.ReleaseResourcesReason.ALL_INPUT_FUTURES_PROCESSED = new AggregateFuture.ReleaseResourcesReason("ALL_INPUT_FUTURES_PROCESSED", 1);
        AggregateFuture.ReleaseResourcesReason.$VALUES = new AggregateFuture.ReleaseResourcesReason[]{AggregateFuture.ReleaseResourcesReason.OUTPUT_FUTURE_DONE, AggregateFuture.ReleaseResourcesReason.ALL_INPUT_FUTURES_PROCESSED};
    }

    private AggregateFuture.ReleaseResourcesReason(String s, int v) {
        super(s, v);
    }

    public static AggregateFuture.ReleaseResourcesReason valueOf(String s) {
        return (AggregateFuture.ReleaseResourcesReason)Enum.valueOf(AggregateFuture.ReleaseResourcesReason.class, s);
    }

    public static AggregateFuture.ReleaseResourcesReason[] values() {
        return (AggregateFuture.ReleaseResourcesReason[])AggregateFuture.ReleaseResourcesReason.$VALUES.clone();
    }
}

