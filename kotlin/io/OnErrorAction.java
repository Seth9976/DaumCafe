package kotlin.io;

import kotlin.Metadata;
import kotlin.enums.EnumEntriesList;
import kotlin.enums.a;
import kotlin.jvm.internal.A;

// 部分失败：枚举糖化
// 枚举按原样呈现，而不是糖化为Java 5枚举。
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0005\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005¨\u0006\u0006"}, d2 = {"Lkotlin/io/OnErrorAction;", "", "<init>", "(Ljava/lang/String;I)V", "SKIP", "TERMINATE", "kotlin-stdlib"}, k = 1, mv = {2, 2, 0}, xi = 0x30)
public final class OnErrorAction extends Enum {
    private static final a $ENTRIES;
    private static final OnErrorAction[] $VALUES;
    public static final enum OnErrorAction SKIP;
    public static final enum OnErrorAction TERMINATE;

    private static final OnErrorAction[] $values() [...] // Inlined contents

    static {
        OnErrorAction.SKIP = new OnErrorAction("SKIP", 0);
        OnErrorAction.TERMINATE = new OnErrorAction("TERMINATE", 1);
        OnErrorAction[] arr_onErrorAction = {OnErrorAction.SKIP, OnErrorAction.TERMINATE};
        OnErrorAction.$VALUES = arr_onErrorAction;
        A.checkNotNullParameter(arr_onErrorAction, "entries");
        OnErrorAction.$ENTRIES = new EnumEntriesList(arr_onErrorAction);
    }

    private OnErrorAction(String s, int v) {
        super(s, v);
    }

    public static a getEntries() {
        return OnErrorAction.$ENTRIES;
    }

    public static OnErrorAction valueOf(String s) {
        return (OnErrorAction)Enum.valueOf(OnErrorAction.class, s);
    }

    public static OnErrorAction[] values() {
        return (OnErrorAction[])OnErrorAction.$VALUES.clone();
    }
}

