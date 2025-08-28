package kotlin.io.path;

import kotlin.Metadata;
import kotlin.enums.EnumEntriesList;
import kotlin.enums.a;
import kotlin.jvm.internal.A;

// 部分失败：枚举糖化
// 枚举按原样呈现，而不是糖化为Java 5枚举。
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0005\b\u0087\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005¨\u0006\u0006"}, d2 = {"Lkotlin/io/path/OnErrorResult;", "", "<init>", "(Ljava/lang/String;I)V", "SKIP_SUBTREE", "TERMINATE", "kotlin-stdlib-jdk7"}, k = 1, mv = {2, 2, 0}, xi = 0x30)
public final class OnErrorResult extends Enum {
    private static final a $ENTRIES;
    private static final OnErrorResult[] $VALUES;
    public static final enum OnErrorResult SKIP_SUBTREE;
    public static final enum OnErrorResult TERMINATE;

    private static final OnErrorResult[] $values() [...] // Inlined contents

    static {
        OnErrorResult.SKIP_SUBTREE = new OnErrorResult("SKIP_SUBTREE", 0);
        OnErrorResult.TERMINATE = new OnErrorResult("TERMINATE", 1);
        OnErrorResult[] arr_onErrorResult = {OnErrorResult.SKIP_SUBTREE, OnErrorResult.TERMINATE};
        OnErrorResult.$VALUES = arr_onErrorResult;
        A.checkNotNullParameter(arr_onErrorResult, "entries");
        OnErrorResult.$ENTRIES = new EnumEntriesList(arr_onErrorResult);
    }

    private OnErrorResult(String s, int v) {
        super(s, v);
    }

    public static a getEntries() {
        return OnErrorResult.$ENTRIES;
    }

    public static OnErrorResult valueOf(String s) {
        return (OnErrorResult)Enum.valueOf(OnErrorResult.class, s);
    }

    public static OnErrorResult[] values() {
        return (OnErrorResult[])OnErrorResult.$VALUES.clone();
    }
}

