package androidx.work;

import kotlin.Metadata;

// 部分失败：枚举糖化
// 枚举按原样呈现，而不是糖化为Java 5枚举。
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0006\b\u0086\u0001\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002j\u0002\b\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006¨\u0006\u0007"}, d2 = {"Landroidx/work/ExistingWorkPolicy;", "", "(Ljava/lang/String;I)V", "REPLACE", "KEEP", "APPEND", "APPEND_OR_REPLACE", "work-runtime_release"}, k = 1, mv = {1, 8, 0}, xi = 0x30)
public final class ExistingWorkPolicy extends Enum {
    private static final ExistingWorkPolicy[] $VALUES;
    public static final enum ExistingWorkPolicy APPEND;
    public static final enum ExistingWorkPolicy APPEND_OR_REPLACE;
    public static final enum ExistingWorkPolicy KEEP;
    public static final enum ExistingWorkPolicy REPLACE;

    private static final ExistingWorkPolicy[] $values() [...] // Inlined contents

    static {
        ExistingWorkPolicy.REPLACE = new ExistingWorkPolicy("REPLACE", 0);
        ExistingWorkPolicy.KEEP = new ExistingWorkPolicy("KEEP", 1);
        ExistingWorkPolicy.APPEND = new ExistingWorkPolicy("APPEND", 2);
        ExistingWorkPolicy.APPEND_OR_REPLACE = new ExistingWorkPolicy("APPEND_OR_REPLACE", 3);
        ExistingWorkPolicy.$VALUES = new ExistingWorkPolicy[]{ExistingWorkPolicy.REPLACE, ExistingWorkPolicy.KEEP, ExistingWorkPolicy.APPEND, ExistingWorkPolicy.APPEND_OR_REPLACE};
    }

    private ExistingWorkPolicy(String s, int v) {
        super(s, v);
    }

    public static ExistingWorkPolicy valueOf(String s) {
        return (ExistingWorkPolicy)Enum.valueOf(ExistingWorkPolicy.class, s);
    }

    public static ExistingWorkPolicy[] values() {
        return (ExistingWorkPolicy[])ExistingWorkPolicy.$VALUES.clone();
    }
}

