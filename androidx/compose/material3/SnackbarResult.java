package androidx.compose.material3;

import kotlin.Metadata;

// 部分失败：枚举糖化
// 枚举按原样呈现，而不是糖化为Java 5枚举。
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0004\b\u0086\u0001\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002j\u0002\b\u0003j\u0002\b\u0004¨\u0006\u0005"}, d2 = {"Landroidx/compose/material3/SnackbarResult;", "", "(Ljava/lang/String;I)V", "Dismissed", "ActionPerformed", "material3_release"}, k = 1, mv = {1, 8, 0}, xi = 0x30)
public final class SnackbarResult extends Enum {
    private static final SnackbarResult[] $VALUES;
    public static final enum SnackbarResult ActionPerformed;
    public static final enum SnackbarResult Dismissed;

    private static final SnackbarResult[] $values() [...] // Inlined contents

    static {
        SnackbarResult.Dismissed = new SnackbarResult("Dismissed", 0);
        SnackbarResult.ActionPerformed = new SnackbarResult("ActionPerformed", 1);
        SnackbarResult.$VALUES = new SnackbarResult[]{SnackbarResult.Dismissed, SnackbarResult.ActionPerformed};
    }

    private SnackbarResult(String s, int v) {
        super(s, v);
    }

    public static SnackbarResult valueOf(String s) {
        return (SnackbarResult)Enum.valueOf(SnackbarResult.class, s);
    }

    public static SnackbarResult[] values() {
        return (SnackbarResult[])SnackbarResult.$VALUES.clone();
    }
}

