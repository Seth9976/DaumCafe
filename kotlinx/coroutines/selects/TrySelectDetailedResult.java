package kotlinx.coroutines.selects;

import kotlin.Metadata;
import kotlin.enums.EnumEntriesList;
import kotlin.enums.a;
import kotlin.jvm.internal.A;

// 部分失败：枚举糖化
// 枚举按原样呈现，而不是糖化为Java 5枚举。
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0006\b\u0080\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002j\u0002\b\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006¨\u0006\u0007"}, d2 = {"Lkotlinx/coroutines/selects/TrySelectDetailedResult;", "", "(Ljava/lang/String;I)V", "SUCCESSFUL", "REREGISTER", "CANCELLED", "ALREADY_SELECTED", "kotlinx-coroutines-core"}, k = 1, mv = {1, 9, 0}, xi = 0x30)
public final class TrySelectDetailedResult extends Enum {
    private static final a $ENTRIES;
    private static final TrySelectDetailedResult[] $VALUES;
    public static final enum TrySelectDetailedResult ALREADY_SELECTED;
    public static final enum TrySelectDetailedResult CANCELLED;
    public static final enum TrySelectDetailedResult REREGISTER;
    public static final enum TrySelectDetailedResult SUCCESSFUL;

    private static final TrySelectDetailedResult[] $values() [...] // Inlined contents

    static {
        TrySelectDetailedResult.SUCCESSFUL = new TrySelectDetailedResult("SUCCESSFUL", 0);
        TrySelectDetailedResult.REREGISTER = new TrySelectDetailedResult("REREGISTER", 1);
        TrySelectDetailedResult.CANCELLED = new TrySelectDetailedResult("CANCELLED", 2);
        TrySelectDetailedResult.ALREADY_SELECTED = new TrySelectDetailedResult("ALREADY_SELECTED", 3);
        TrySelectDetailedResult[] arr_trySelectDetailedResult = {TrySelectDetailedResult.SUCCESSFUL, TrySelectDetailedResult.REREGISTER, TrySelectDetailedResult.CANCELLED, TrySelectDetailedResult.ALREADY_SELECTED};
        TrySelectDetailedResult.$VALUES = arr_trySelectDetailedResult;
        A.checkNotNullParameter(arr_trySelectDetailedResult, "entries");
        TrySelectDetailedResult.$ENTRIES = new EnumEntriesList(arr_trySelectDetailedResult);
    }

    private TrySelectDetailedResult(String s, int v) {
        super(s, v);
    }

    public static a getEntries() {
        return TrySelectDetailedResult.$ENTRIES;
    }

    public static TrySelectDetailedResult valueOf(String s) {
        return (TrySelectDetailedResult)Enum.valueOf(TrySelectDetailedResult.class, s);
    }

    public static TrySelectDetailedResult[] values() {
        return (TrySelectDetailedResult[])TrySelectDetailedResult.$VALUES.clone();
    }
}

