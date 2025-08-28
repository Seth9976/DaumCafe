package androidx.compose.ui.focus;

import kotlin.Metadata;

// 部分失败：枚举糖化
// 枚举按原样呈现，而不是糖化为Java 5枚举。
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0006\b\u0080\u0001\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002j\u0002\b\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006¨\u0006\u0007"}, d2 = {"Landroidx/compose/ui/focus/CustomDestinationResult;", "", "(Ljava/lang/String;I)V", "None", "Cancelled", "Redirected", "RedirectCancelled", "ui_release"}, k = 1, mv = {1, 8, 0}, xi = 0x30)
public final class CustomDestinationResult extends Enum {
    private static final CustomDestinationResult[] $VALUES;
    public static final enum CustomDestinationResult Cancelled;
    public static final enum CustomDestinationResult None;
    public static final enum CustomDestinationResult RedirectCancelled;
    public static final enum CustomDestinationResult Redirected;

    private static final CustomDestinationResult[] $values() [...] // Inlined contents

    static {
        CustomDestinationResult.None = new CustomDestinationResult("None", 0);
        CustomDestinationResult.Cancelled = new CustomDestinationResult("Cancelled", 1);
        CustomDestinationResult.Redirected = new CustomDestinationResult("Redirected", 2);
        CustomDestinationResult.RedirectCancelled = new CustomDestinationResult("RedirectCancelled", 3);
        CustomDestinationResult.$VALUES = new CustomDestinationResult[]{CustomDestinationResult.None, CustomDestinationResult.Cancelled, CustomDestinationResult.Redirected, CustomDestinationResult.RedirectCancelled};
    }

    private CustomDestinationResult(String s, int v) {
        super(s, v);
    }

    public static CustomDestinationResult valueOf(String s) {
        return (CustomDestinationResult)Enum.valueOf(CustomDestinationResult.class, s);
    }

    public static CustomDestinationResult[] values() {
        return (CustomDestinationResult[])CustomDestinationResult.$VALUES.clone();
    }
}

