package com.google.common.util.concurrent;

// 部分失败：枚举糖化
// 枚举按原样呈现，而不是糖化为Java 5枚举。
final class ExecutionSequencer.RunningState extends Enum {
    private static final ExecutionSequencer.RunningState[] $VALUES;
    public static final enum ExecutionSequencer.RunningState CANCELLED;
    public static final enum ExecutionSequencer.RunningState NOT_RUN;
    public static final enum ExecutionSequencer.RunningState STARTED;

    private static ExecutionSequencer.RunningState[] $values() [...] // Inlined contents

    static {
        ExecutionSequencer.RunningState.NOT_RUN = new ExecutionSequencer.RunningState("NOT_RUN", 0);
        ExecutionSequencer.RunningState.CANCELLED = new ExecutionSequencer.RunningState("CANCELLED", 1);
        ExecutionSequencer.RunningState.STARTED = new ExecutionSequencer.RunningState("STARTED", 2);
        ExecutionSequencer.RunningState.$VALUES = new ExecutionSequencer.RunningState[]{ExecutionSequencer.RunningState.NOT_RUN, ExecutionSequencer.RunningState.CANCELLED, ExecutionSequencer.RunningState.STARTED};
    }

    private ExecutionSequencer.RunningState(String s, int v) {
        super(s, v);
    }

    public static ExecutionSequencer.RunningState valueOf(String s) {
        return (ExecutionSequencer.RunningState)Enum.valueOf(ExecutionSequencer.RunningState.class, s);
    }

    public static ExecutionSequencer.RunningState[] values() {
        return (ExecutionSequencer.RunningState[])ExecutionSequencer.RunningState.$VALUES.clone();
    }
}

