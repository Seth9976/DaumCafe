package coil.size;

import kotlin.Metadata;
import kotlin.enums.EnumEntriesList;
import kotlin.enums.a;
import kotlin.jvm.internal.A;

// 部分失败：枚举糖化
// 枚举按原样呈现，而不是糖化为Java 5枚举。
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0005\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002j\u0002\b\u0003j\u0002\b\u0004j\u0002\b\u0005¨\u0006\u0006"}, d2 = {"Lcoil/size/Precision;", "", "(Ljava/lang/String;I)V", "EXACT", "INEXACT", "AUTOMATIC", "coil-base_release"}, k = 1, mv = {1, 9, 0}, xi = 0x30)
public final class Precision extends Enum {
    private static final a $ENTRIES;
    private static final Precision[] $VALUES;
    public static final enum Precision AUTOMATIC;
    public static final enum Precision EXACT;
    public static final enum Precision INEXACT;

    private static final Precision[] $values() [...] // Inlined contents

    static {
        Precision.EXACT = new Precision("EXACT", 0);
        Precision.INEXACT = new Precision("INEXACT", 1);
        Precision.AUTOMATIC = new Precision("AUTOMATIC", 2);
        Precision[] arr_precision = {Precision.EXACT, Precision.INEXACT, Precision.AUTOMATIC};
        Precision.$VALUES = arr_precision;
        A.checkNotNullParameter(arr_precision, "entries");
        Precision.$ENTRIES = new EnumEntriesList(arr_precision);
    }

    private Precision(String s, int v) {
        super(s, v);
    }

    public static a getEntries() {
        return Precision.$ENTRIES;
    }

    public static Precision valueOf(String s) {
        return (Precision)Enum.valueOf(Precision.class, s);
    }

    public static Precision[] values() {
        return (Precision[])Precision.$VALUES.clone();
    }
}

