package kotlin;

import kotlin.enums.EnumEntriesList;
import kotlin.enums.a;
import kotlin.jvm.internal.A;

// 部分失败：枚举糖化
// 枚举按原样呈现，而不是糖化为Java 5枚举。
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0006\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006¨\u0006\u0007"}, d2 = {"Lkotlin/DeprecationLevel;", "", "<init>", "(Ljava/lang/String;I)V", "WARNING", "ERROR", "HIDDEN", "kotlin-stdlib"}, k = 1, mv = {2, 2, 0}, xi = 0x30)
public final class DeprecationLevel extends Enum {
    private static final a $ENTRIES;
    private static final DeprecationLevel[] $VALUES;
    public static final enum DeprecationLevel ERROR;
    public static final enum DeprecationLevel HIDDEN;
    public static final enum DeprecationLevel WARNING;

    private static final DeprecationLevel[] $values() [...] // Inlined contents

    static {
        DeprecationLevel.WARNING = new DeprecationLevel("WARNING", 0);
        DeprecationLevel.ERROR = new DeprecationLevel("ERROR", 1);
        DeprecationLevel.HIDDEN = new DeprecationLevel("HIDDEN", 2);
        DeprecationLevel[] arr_deprecationLevel = {DeprecationLevel.WARNING, DeprecationLevel.ERROR, DeprecationLevel.HIDDEN};
        DeprecationLevel.$VALUES = arr_deprecationLevel;
        A.checkNotNullParameter(arr_deprecationLevel, "entries");
        DeprecationLevel.$ENTRIES = new EnumEntriesList(arr_deprecationLevel);
    }

    private DeprecationLevel(String s, int v) {
        super(s, v);
    }

    public static a getEntries() {
        return DeprecationLevel.$ENTRIES;
    }

    public static DeprecationLevel valueOf(String s) {
        return (DeprecationLevel)Enum.valueOf(DeprecationLevel.class, s);
    }

    public static DeprecationLevel[] values() {
        return (DeprecationLevel[])DeprecationLevel.$VALUES.clone();
    }
}

