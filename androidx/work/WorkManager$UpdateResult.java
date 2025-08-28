package androidx.work;

// 部分失败：枚举糖化
// 枚举按原样呈现，而不是糖化为Java 5枚举。
public final class WorkManager.UpdateResult extends Enum {
    private static final WorkManager.UpdateResult[] $VALUES;
    public static final enum WorkManager.UpdateResult APPLIED_FOR_NEXT_RUN;
    public static final enum WorkManager.UpdateResult APPLIED_IMMEDIATELY;
    public static final enum WorkManager.UpdateResult NOT_APPLIED;

    private static WorkManager.UpdateResult[] $values() [...] // Inlined contents

    static {
        WorkManager.UpdateResult.NOT_APPLIED = new WorkManager.UpdateResult("NOT_APPLIED", 0);
        WorkManager.UpdateResult.APPLIED_IMMEDIATELY = new WorkManager.UpdateResult("APPLIED_IMMEDIATELY", 1);
        WorkManager.UpdateResult.APPLIED_FOR_NEXT_RUN = new WorkManager.UpdateResult("APPLIED_FOR_NEXT_RUN", 2);
        WorkManager.UpdateResult.$VALUES = new WorkManager.UpdateResult[]{WorkManager.UpdateResult.NOT_APPLIED, WorkManager.UpdateResult.APPLIED_IMMEDIATELY, WorkManager.UpdateResult.APPLIED_FOR_NEXT_RUN};
    }

    private WorkManager.UpdateResult(String s, int v) {
        super(s, v);
    }

    public static WorkManager.UpdateResult valueOf(String s) {
        return (WorkManager.UpdateResult)Enum.valueOf(WorkManager.UpdateResult.class, s);
    }

    public static WorkManager.UpdateResult[] values() {
        return (WorkManager.UpdateResult[])WorkManager.UpdateResult.$VALUES.clone();
    }
}

