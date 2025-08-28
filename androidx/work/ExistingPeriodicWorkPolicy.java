package androidx.work;

import kotlin.Metadata;
import kotlin.f;

// 部分失败：枚举糖化
// 枚举按原样呈现，而不是糖化为Java 5枚举。
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0006\b\u0086\u0001\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002j\u0002\b\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006¨\u0006\u0007"}, d2 = {"Landroidx/work/ExistingPeriodicWorkPolicy;", "", "(Ljava/lang/String;I)V", "REPLACE", "KEEP", "UPDATE", "CANCEL_AND_REENQUEUE", "work-runtime_release"}, k = 1, mv = {1, 8, 0}, xi = 0x30)
public final class ExistingPeriodicWorkPolicy extends Enum {
    private static final ExistingPeriodicWorkPolicy[] $VALUES;
    public static final enum ExistingPeriodicWorkPolicy CANCEL_AND_REENQUEUE;
    public static final enum ExistingPeriodicWorkPolicy KEEP;
    @f
    public static final enum ExistingPeriodicWorkPolicy REPLACE;
    public static final enum ExistingPeriodicWorkPolicy UPDATE;

    private static final ExistingPeriodicWorkPolicy[] $values() [...] // Inlined contents

    static {
        ExistingPeriodicWorkPolicy.REPLACE = new ExistingPeriodicWorkPolicy("REPLACE", 0);
        ExistingPeriodicWorkPolicy.KEEP = new ExistingPeriodicWorkPolicy("KEEP", 1);
        ExistingPeriodicWorkPolicy.UPDATE = new ExistingPeriodicWorkPolicy("UPDATE", 2);
        ExistingPeriodicWorkPolicy.CANCEL_AND_REENQUEUE = new ExistingPeriodicWorkPolicy("CANCEL_AND_REENQUEUE", 3);
        ExistingPeriodicWorkPolicy.$VALUES = new ExistingPeriodicWorkPolicy[]{ExistingPeriodicWorkPolicy.REPLACE, ExistingPeriodicWorkPolicy.KEEP, ExistingPeriodicWorkPolicy.UPDATE, ExistingPeriodicWorkPolicy.CANCEL_AND_REENQUEUE};
    }

    private ExistingPeriodicWorkPolicy(String s, int v) {
        super(s, v);
    }

    public static ExistingPeriodicWorkPolicy valueOf(String s) {
        return (ExistingPeriodicWorkPolicy)Enum.valueOf(ExistingPeriodicWorkPolicy.class, s);
    }

    public static ExistingPeriodicWorkPolicy[] values() {
        return (ExistingPeriodicWorkPolicy[])ExistingPeriodicWorkPolicy.$VALUES.clone();
    }
}

