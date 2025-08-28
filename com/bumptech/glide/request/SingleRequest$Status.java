package com.bumptech.glide.request;

// 部分失败：枚举糖化
// 枚举按原样呈现，而不是糖化为Java 5枚举。
final class SingleRequest.Status extends Enum {
    private static final SingleRequest.Status[] $VALUES;
    public static final enum SingleRequest.Status CLEARED;
    public static final enum SingleRequest.Status COMPLETE;
    public static final enum SingleRequest.Status FAILED;
    public static final enum SingleRequest.Status PENDING;
    public static final enum SingleRequest.Status RUNNING;
    public static final enum SingleRequest.Status WAITING_FOR_SIZE;

    static {
        SingleRequest.Status.PENDING = new SingleRequest.Status("PENDING", 0);
        SingleRequest.Status.RUNNING = new SingleRequest.Status("RUNNING", 1);
        SingleRequest.Status.WAITING_FOR_SIZE = new SingleRequest.Status("WAITING_FOR_SIZE", 2);
        SingleRequest.Status.COMPLETE = new SingleRequest.Status("COMPLETE", 3);
        SingleRequest.Status.FAILED = new SingleRequest.Status("FAILED", 4);
        SingleRequest.Status.CLEARED = new SingleRequest.Status("CLEARED", 5);
        SingleRequest.Status.$VALUES = new SingleRequest.Status[]{SingleRequest.Status.PENDING, SingleRequest.Status.RUNNING, SingleRequest.Status.WAITING_FOR_SIZE, SingleRequest.Status.COMPLETE, SingleRequest.Status.FAILED, SingleRequest.Status.CLEARED};
    }

    private SingleRequest.Status(String s, int v) {
        super(s, v);
    }

    public static SingleRequest.Status valueOf(String s) {
        return (SingleRequest.Status)Enum.valueOf(SingleRequest.Status.class, s);
    }

    public static SingleRequest.Status[] values() {
        return (SingleRequest.Status[])SingleRequest.Status.$VALUES.clone();
    }
}

