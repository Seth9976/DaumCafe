package kotlin.reflect;

import kotlin.Metadata;
import kotlin.enums.EnumEntriesList;
import kotlin.enums.a;
import kotlin.jvm.internal.A;

// 部分失败：枚举糖化
// 枚举按原样呈现，而不是糖化为Java 5枚举。
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0007\b\u0087\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006j\u0002\b\u0007¨\u0006\b"}, d2 = {"Lkotlin/reflect/KVisibility;", "", "<init>", "(Ljava/lang/String;I)V", "PUBLIC", "PROTECTED", "INTERNAL", "PRIVATE", "kotlin-stdlib"}, k = 1, mv = {2, 2, 0}, xi = 0x30)
public final class KVisibility extends Enum {
    private static final a $ENTRIES;
    private static final KVisibility[] $VALUES;
    public static final enum KVisibility INTERNAL;
    public static final enum KVisibility PRIVATE;
    public static final enum KVisibility PROTECTED;
    public static final enum KVisibility PUBLIC;

    private static final KVisibility[] $values() [...] // Inlined contents

    static {
        KVisibility.PUBLIC = new KVisibility("PUBLIC", 0);
        KVisibility.PROTECTED = new KVisibility("PROTECTED", 1);
        KVisibility.INTERNAL = new KVisibility("INTERNAL", 2);
        KVisibility.PRIVATE = new KVisibility("PRIVATE", 3);
        KVisibility[] arr_kVisibility = {KVisibility.PUBLIC, KVisibility.PROTECTED, KVisibility.INTERNAL, KVisibility.PRIVATE};
        KVisibility.$VALUES = arr_kVisibility;
        A.checkNotNullParameter(arr_kVisibility, "entries");
        KVisibility.$ENTRIES = new EnumEntriesList(arr_kVisibility);
    }

    private KVisibility(String s, int v) {
        super(s, v);
    }

    public static a getEntries() {
        return KVisibility.$ENTRIES;
    }

    public static KVisibility valueOf(String s) {
        return (KVisibility)Enum.valueOf(KVisibility.class, s);
    }

    public static KVisibility[] values() {
        return (KVisibility[])KVisibility.$VALUES.clone();
    }
}

