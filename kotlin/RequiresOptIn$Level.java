package kotlin;

import kotlin.enums.EnumEntriesList;
import kotlin.enums.a;
import kotlin.jvm.internal.A;

// 部分失败：枚举糖化
// 枚举按原样呈现，而不是糖化为Java 5枚举。
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0005\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005¨\u0006\u0006"}, d2 = {"Lkotlin/RequiresOptIn$Level;", "", "<init>", "(Ljava/lang/String;I)V", "WARNING", "ERROR", "kotlin-stdlib"}, k = 1, mv = {2, 2, 0}, xi = 0x30)
public final class RequiresOptIn.Level extends Enum {
    private static final a $ENTRIES;
    private static final RequiresOptIn.Level[] $VALUES;
    public static final enum RequiresOptIn.Level ERROR;
    public static final enum RequiresOptIn.Level WARNING;

    private static final RequiresOptIn.Level[] $values() [...] // Inlined contents

    static {
        RequiresOptIn.Level.WARNING = new RequiresOptIn.Level("WARNING", 0);
        RequiresOptIn.Level.ERROR = new RequiresOptIn.Level("ERROR", 1);
        RequiresOptIn.Level[] arr_requiresOptIn$Level = {RequiresOptIn.Level.WARNING, RequiresOptIn.Level.ERROR};
        RequiresOptIn.Level.$VALUES = arr_requiresOptIn$Level;
        A.checkNotNullParameter(arr_requiresOptIn$Level, "entries");
        RequiresOptIn.Level.$ENTRIES = new EnumEntriesList(arr_requiresOptIn$Level);
    }

    private RequiresOptIn.Level(String s, int v) {
        super(s, v);
    }

    public static a getEntries() {
        return RequiresOptIn.Level.$ENTRIES;
    }

    public static RequiresOptIn.Level valueOf(String s) {
        return (RequiresOptIn.Level)Enum.valueOf(RequiresOptIn.Level.class, s);
    }

    public static RequiresOptIn.Level[] values() {
        return (RequiresOptIn.Level[])RequiresOptIn.Level.$VALUES.clone();
    }
}

