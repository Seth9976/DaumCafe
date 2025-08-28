package androidx.work;

import kotlin.Metadata;

// 部分失败：枚举糖化
// 枚举按原样呈现，而不是糖化为Java 5枚举。
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0004\b\u0086\u0001\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002j\u0002\b\u0003j\u0002\b\u0004¨\u0006\u0005"}, d2 = {"Landroidx/work/BackoffPolicy;", "", "(Ljava/lang/String;I)V", "EXPONENTIAL", "LINEAR", "work-runtime_release"}, k = 1, mv = {1, 8, 0}, xi = 0x30)
public final class BackoffPolicy extends Enum {
    private static final BackoffPolicy[] $VALUES;
    public static final enum BackoffPolicy EXPONENTIAL;
    public static final enum BackoffPolicy LINEAR;

    private static final BackoffPolicy[] $values() [...] // Inlined contents

    static {
        BackoffPolicy.EXPONENTIAL = new BackoffPolicy("EXPONENTIAL", 0);
        BackoffPolicy.LINEAR = new BackoffPolicy("LINEAR", 1);
        BackoffPolicy.$VALUES = new BackoffPolicy[]{BackoffPolicy.EXPONENTIAL, BackoffPolicy.LINEAR};
    }

    private BackoffPolicy(String s, int v) {
        super(s, v);
    }

    public static BackoffPolicy valueOf(String s) {
        return (BackoffPolicy)Enum.valueOf(BackoffPolicy.class, s);
    }

    public static BackoffPolicy[] values() {
        return (BackoffPolicy[])BackoffPolicy.$VALUES.clone();
    }
}

