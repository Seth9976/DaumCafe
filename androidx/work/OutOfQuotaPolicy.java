package androidx.work;

import kotlin.Metadata;

// 部分失败：枚举糖化
// 枚举按原样呈现，而不是糖化为Java 5枚举。
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0004\b\u0086\u0001\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002j\u0002\b\u0003j\u0002\b\u0004¨\u0006\u0005"}, d2 = {"Landroidx/work/OutOfQuotaPolicy;", "", "(Ljava/lang/String;I)V", "RUN_AS_NON_EXPEDITED_WORK_REQUEST", "DROP_WORK_REQUEST", "work-runtime_release"}, k = 1, mv = {1, 8, 0}, xi = 0x30)
public final class OutOfQuotaPolicy extends Enum {
    private static final OutOfQuotaPolicy[] $VALUES;
    public static final enum OutOfQuotaPolicy DROP_WORK_REQUEST;
    public static final enum OutOfQuotaPolicy RUN_AS_NON_EXPEDITED_WORK_REQUEST;

    private static final OutOfQuotaPolicy[] $values() [...] // Inlined contents

    static {
        OutOfQuotaPolicy.RUN_AS_NON_EXPEDITED_WORK_REQUEST = new OutOfQuotaPolicy("RUN_AS_NON_EXPEDITED_WORK_REQUEST", 0);
        OutOfQuotaPolicy.DROP_WORK_REQUEST = new OutOfQuotaPolicy("DROP_WORK_REQUEST", 1);
        OutOfQuotaPolicy.$VALUES = new OutOfQuotaPolicy[]{OutOfQuotaPolicy.RUN_AS_NON_EXPEDITED_WORK_REQUEST, OutOfQuotaPolicy.DROP_WORK_REQUEST};
    }

    private OutOfQuotaPolicy(String s, int v) {
        super(s, v);
    }

    public static OutOfQuotaPolicy valueOf(String s) {
        return (OutOfQuotaPolicy)Enum.valueOf(OutOfQuotaPolicy.class, s);
    }

    public static OutOfQuotaPolicy[] values() {
        return (OutOfQuotaPolicy[])OutOfQuotaPolicy.$VALUES.clone();
    }
}

