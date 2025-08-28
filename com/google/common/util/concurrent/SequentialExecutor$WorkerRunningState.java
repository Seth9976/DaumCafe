package com.google.common.util.concurrent;

// 部分失败：枚举糖化
// 枚举按原样呈现，而不是糖化为Java 5枚举。
final class SequentialExecutor.WorkerRunningState extends Enum {
    private static final SequentialExecutor.WorkerRunningState[] $VALUES;
    public static final enum SequentialExecutor.WorkerRunningState IDLE;
    public static final enum SequentialExecutor.WorkerRunningState QUEUED;
    public static final enum SequentialExecutor.WorkerRunningState QUEUING;
    public static final enum SequentialExecutor.WorkerRunningState RUNNING;

    private static SequentialExecutor.WorkerRunningState[] $values() [...] // Inlined contents

    static {
        SequentialExecutor.WorkerRunningState.IDLE = new SequentialExecutor.WorkerRunningState("IDLE", 0);
        SequentialExecutor.WorkerRunningState.QUEUING = new SequentialExecutor.WorkerRunningState("QUEUING", 1);
        SequentialExecutor.WorkerRunningState.QUEUED = new SequentialExecutor.WorkerRunningState("QUEUED", 2);
        SequentialExecutor.WorkerRunningState.RUNNING = new SequentialExecutor.WorkerRunningState("RUNNING", 3);
        SequentialExecutor.WorkerRunningState.$VALUES = new SequentialExecutor.WorkerRunningState[]{SequentialExecutor.WorkerRunningState.IDLE, SequentialExecutor.WorkerRunningState.QUEUING, SequentialExecutor.WorkerRunningState.QUEUED, SequentialExecutor.WorkerRunningState.RUNNING};
    }

    private SequentialExecutor.WorkerRunningState(String s, int v) {
        super(s, v);
    }

    public static SequentialExecutor.WorkerRunningState valueOf(String s) {
        return (SequentialExecutor.WorkerRunningState)Enum.valueOf(SequentialExecutor.WorkerRunningState.class, s);
    }

    public static SequentialExecutor.WorkerRunningState[] values() {
        return (SequentialExecutor.WorkerRunningState[])SequentialExecutor.WorkerRunningState.$VALUES.clone();
    }
}

