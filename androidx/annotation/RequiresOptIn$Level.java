package androidx.annotation;

import kotlin.Metadata;

// 部分失败：枚举糖化
// 枚举按原样呈现，而不是糖化为Java 5枚举。
@Metadata(d1 = {"\u0000\u000E\n\u0000\n\u0002\u0010\u0010\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0086\u0001\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0003\u0010\u0004j\u0002\b\u0005j\u0002\b\u0006¨\u0006\u0007"}, d2 = {"androidx/annotation/RequiresOptIn$Level", "", "Landroidx/annotation/RequiresOptIn$Level;", "<init>", "(Ljava/lang/String;I)V", "WARNING", "ERROR", "annotation-experimental_release"}, k = 1, mv = {1, 7, 0}, xi = 0x30)
public final class RequiresOptIn.Level extends Enum {
    private static final RequiresOptIn.Level[] $VALUES;
    public static final enum RequiresOptIn.Level ERROR;
    public static final enum RequiresOptIn.Level WARNING;

    private static final RequiresOptIn.Level[] $values() [...] // Inlined contents

    static {
        RequiresOptIn.Level.WARNING = new RequiresOptIn.Level("WARNING", 0);
        RequiresOptIn.Level.ERROR = new RequiresOptIn.Level("ERROR", 1);
        RequiresOptIn.Level.$VALUES = new RequiresOptIn.Level[]{RequiresOptIn.Level.WARNING, RequiresOptIn.Level.ERROR};
    }

    private RequiresOptIn.Level(String s, int v) {
        super(s, v);
    }

    public static RequiresOptIn.Level valueOf(String s) {
        return (RequiresOptIn.Level)Enum.valueOf(RequiresOptIn.Level.class, s);
    }

    public static RequiresOptIn.Level[] values() {
        return (RequiresOptIn.Level[])RequiresOptIn.Level.$VALUES.clone();
    }
}

