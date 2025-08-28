package androidx.work;

import kotlin.Metadata;

// 部分失败：枚举糖化
// 枚举按原样呈现，而不是糖化为Java 5枚举。
@Metadata(d1 = {"\u0000\u0016\n\u0000\n\u0002\u0010\u0010\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000B\n\u0002\b\t\b\u0086\u0001\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0003\u0010\u0004R\u0011\u0010\u0006\u001A\u00020\u00058F¢\u0006\u0006\u001A\u0004\b\u0006\u0010\u0007j\u0002\b\bj\u0002\b\tj\u0002\b\nj\u0002\b\u000Bj\u0002\b\fj\u0002\b\r¨\u0006\u000E"}, d2 = {"androidx/work/WorkInfo$State", "", "Landroidx/work/WorkInfo$State;", "<init>", "(Ljava/lang/String;I)V", "", "isFinished", "()Z", "ENQUEUED", "RUNNING", "SUCCEEDED", "FAILED", "BLOCKED", "CANCELLED", "work-runtime_release"}, k = 1, mv = {1, 8, 0}, xi = 0x30)
public final class WorkInfo.State extends Enum {
    private static final WorkInfo.State[] $VALUES;
    public static final enum WorkInfo.State BLOCKED;
    public static final enum WorkInfo.State CANCELLED;
    public static final enum WorkInfo.State ENQUEUED;
    public static final enum WorkInfo.State FAILED;
    public static final enum WorkInfo.State RUNNING;
    public static final enum WorkInfo.State SUCCEEDED;

    private static final WorkInfo.State[] $values() [...] // Inlined contents

    static {
        WorkInfo.State.ENQUEUED = new WorkInfo.State("ENQUEUED", 0);
        WorkInfo.State.RUNNING = new WorkInfo.State("RUNNING", 1);
        WorkInfo.State.SUCCEEDED = new WorkInfo.State("SUCCEEDED", 2);
        WorkInfo.State.FAILED = new WorkInfo.State("FAILED", 3);
        WorkInfo.State.BLOCKED = new WorkInfo.State("BLOCKED", 4);
        WorkInfo.State.CANCELLED = new WorkInfo.State("CANCELLED", 5);
        WorkInfo.State.$VALUES = new WorkInfo.State[]{WorkInfo.State.ENQUEUED, WorkInfo.State.RUNNING, WorkInfo.State.SUCCEEDED, WorkInfo.State.FAILED, WorkInfo.State.BLOCKED, WorkInfo.State.CANCELLED};
    }

    private WorkInfo.State(String s, int v) {
        super(s, v);
    }

    public final boolean isFinished() {
        return this == WorkInfo.State.SUCCEEDED || this == WorkInfo.State.FAILED || this == WorkInfo.State.CANCELLED;
    }

    public static WorkInfo.State valueOf(String s) {
        return (WorkInfo.State)Enum.valueOf(WorkInfo.State.class, s);
    }

    public static WorkInfo.State[] values() {
        return (WorkInfo.State[])WorkInfo.State.$VALUES.clone();
    }
}

