package kotlin.io.path;

import kotlin.Metadata;
import kotlin.enums.EnumEntriesList;
import kotlin.enums.a;
import kotlin.jvm.internal.A;

// 部分失败：枚举糖化
// 枚举按原样呈现，而不是糖化为Java 5枚举。
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0006\b\u0087\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006¨\u0006\u0007"}, d2 = {"Lkotlin/io/path/CopyActionResult;", "", "<init>", "(Ljava/lang/String;I)V", "CONTINUE", "SKIP_SUBTREE", "TERMINATE", "kotlin-stdlib-jdk7"}, k = 1, mv = {2, 2, 0}, xi = 0x30)
public final class CopyActionResult extends Enum {
    private static final a $ENTRIES;
    private static final CopyActionResult[] $VALUES;
    public static final enum CopyActionResult CONTINUE;
    public static final enum CopyActionResult SKIP_SUBTREE;
    public static final enum CopyActionResult TERMINATE;

    private static final CopyActionResult[] $values() [...] // Inlined contents

    static {
        CopyActionResult.CONTINUE = new CopyActionResult("CONTINUE", 0);
        CopyActionResult.SKIP_SUBTREE = new CopyActionResult("SKIP_SUBTREE", 1);
        CopyActionResult.TERMINATE = new CopyActionResult("TERMINATE", 2);
        CopyActionResult[] arr_copyActionResult = {CopyActionResult.CONTINUE, CopyActionResult.SKIP_SUBTREE, CopyActionResult.TERMINATE};
        CopyActionResult.$VALUES = arr_copyActionResult;
        A.checkNotNullParameter(arr_copyActionResult, "entries");
        CopyActionResult.$ENTRIES = new EnumEntriesList(arr_copyActionResult);
    }

    private CopyActionResult(String s, int v) {
        super(s, v);
    }

    public static a getEntries() {
        return CopyActionResult.$ENTRIES;
    }

    public static CopyActionResult valueOf(String s) {
        return (CopyActionResult)Enum.valueOf(CopyActionResult.class, s);
    }

    public static CopyActionResult[] values() {
        return (CopyActionResult[])CopyActionResult.$VALUES.clone();
    }
}

