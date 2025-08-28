package kotlin.reflect;

import kotlin.Metadata;
import kotlin.enums.EnumEntriesList;
import kotlin.enums.a;
import kotlin.jvm.internal.A;

// 部分失败：枚举糖化
// 枚举按原样呈现，而不是糖化为Java 5枚举。
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0006\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006¨\u0006\u0007"}, d2 = {"Lkotlin/reflect/KParameter$Kind;", "", "<init>", "(Ljava/lang/String;I)V", "INSTANCE", "EXTENSION_RECEIVER", "VALUE", "kotlin-stdlib"}, k = 1, mv = {2, 2, 0}, xi = 0x30)
public final class KParameter.Kind extends Enum {
    private static final a $ENTRIES;
    private static final KParameter.Kind[] $VALUES;
    public static final enum KParameter.Kind EXTENSION_RECEIVER;
    public static final enum KParameter.Kind INSTANCE;
    public static final enum KParameter.Kind VALUE;

    private static final KParameter.Kind[] $values() [...] // Inlined contents

    static {
        KParameter.Kind.INSTANCE = new KParameter.Kind("INSTANCE", 0);
        KParameter.Kind.EXTENSION_RECEIVER = new KParameter.Kind("EXTENSION_RECEIVER", 1);
        KParameter.Kind.VALUE = new KParameter.Kind("VALUE", 2);
        KParameter.Kind[] arr_kParameter$Kind = {KParameter.Kind.INSTANCE, KParameter.Kind.EXTENSION_RECEIVER, KParameter.Kind.VALUE};
        KParameter.Kind.$VALUES = arr_kParameter$Kind;
        A.checkNotNullParameter(arr_kParameter$Kind, "entries");
        KParameter.Kind.$ENTRIES = new EnumEntriesList(arr_kParameter$Kind);
    }

    private KParameter.Kind(String s, int v) {
        super(s, v);
    }

    public static a getEntries() {
        return KParameter.Kind.$ENTRIES;
    }

    public static KParameter.Kind valueOf(String s) {
        return (KParameter.Kind)Enum.valueOf(KParameter.Kind.class, s);
    }

    public static KParameter.Kind[] values() {
        return (KParameter.Kind[])KParameter.Kind.$VALUES.clone();
    }
}

