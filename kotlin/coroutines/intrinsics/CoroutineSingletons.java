package kotlin.coroutines.intrinsics;

import kotlin.Metadata;
import kotlin.enums.EnumEntriesList;
import kotlin.enums.a;
import kotlin.jvm.internal.A;

// 部分失败：枚举糖化
// 枚举按原样呈现，而不是糖化为Java 5枚举。
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0006\b\u0081\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006¨\u0006\u0007"}, d2 = {"Lkotlin/coroutines/intrinsics/CoroutineSingletons;", "", "<init>", "(Ljava/lang/String;I)V", "COROUTINE_SUSPENDED", "UNDECIDED", "RESUMED", "kotlin-stdlib"}, k = 1, mv = {2, 2, 0}, xi = 0x30)
public final class CoroutineSingletons extends Enum {
    private static final a $ENTRIES;
    private static final CoroutineSingletons[] $VALUES;
    public static final enum CoroutineSingletons COROUTINE_SUSPENDED;
    public static final enum CoroutineSingletons RESUMED;
    public static final enum CoroutineSingletons UNDECIDED;

    private static final CoroutineSingletons[] $values() [...] // Inlined contents

    static {
        CoroutineSingletons.COROUTINE_SUSPENDED = new CoroutineSingletons("COROUTINE_SUSPENDED", 0);
        CoroutineSingletons.UNDECIDED = new CoroutineSingletons("UNDECIDED", 1);
        CoroutineSingletons.RESUMED = new CoroutineSingletons("RESUMED", 2);
        CoroutineSingletons[] arr_coroutineSingletons = {CoroutineSingletons.COROUTINE_SUSPENDED, CoroutineSingletons.UNDECIDED, CoroutineSingletons.RESUMED};
        CoroutineSingletons.$VALUES = arr_coroutineSingletons;
        A.checkNotNullParameter(arr_coroutineSingletons, "entries");
        CoroutineSingletons.$ENTRIES = new EnumEntriesList(arr_coroutineSingletons);
    }

    private CoroutineSingletons(String s, int v) {
        super(s, v);
    }

    public static a getEntries() {
        return CoroutineSingletons.$ENTRIES;
    }

    public static CoroutineSingletons valueOf(String s) {
        return (CoroutineSingletons)Enum.valueOf(CoroutineSingletons.class, s);
    }

    public static CoroutineSingletons[] values() {
        return (CoroutineSingletons[])CoroutineSingletons.$VALUES.clone();
    }
}

