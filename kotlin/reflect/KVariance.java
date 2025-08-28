package kotlin.reflect;

import kotlin.Metadata;
import kotlin.enums.EnumEntriesList;
import kotlin.enums.a;
import kotlin.jvm.internal.A;

// 部分失败：枚举糖化
// 枚举按原样呈现，而不是糖化为Java 5枚举。
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0006\b\u0087\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006¨\u0006\u0007"}, d2 = {"Lkotlin/reflect/KVariance;", "", "<init>", "(Ljava/lang/String;I)V", "INVARIANT", "IN", "OUT", "kotlin-stdlib"}, k = 1, mv = {2, 2, 0}, xi = 0x30)
public final class KVariance extends Enum {
    private static final a $ENTRIES;
    private static final KVariance[] $VALUES;
    public static final enum KVariance IN;
    public static final enum KVariance INVARIANT;
    public static final enum KVariance OUT;

    private static final KVariance[] $values() [...] // Inlined contents

    static {
        KVariance.INVARIANT = new KVariance("INVARIANT", 0);
        KVariance.IN = new KVariance("IN", 1);
        KVariance.OUT = new KVariance("OUT", 2);
        KVariance[] arr_kVariance = {KVariance.INVARIANT, KVariance.IN, KVariance.OUT};
        KVariance.$VALUES = arr_kVariance;
        A.checkNotNullParameter(arr_kVariance, "entries");
        KVariance.$ENTRIES = new EnumEntriesList(arr_kVariance);
    }

    private KVariance(String s, int v) {
        super(s, v);
    }

    public static a getEntries() {
        return KVariance.$ENTRIES;
    }

    public static KVariance valueOf(String s) {
        return (KVariance)Enum.valueOf(KVariance.class, s);
    }

    public static KVariance[] values() {
        return (KVariance[])KVariance.$VALUES.clone();
    }
}

