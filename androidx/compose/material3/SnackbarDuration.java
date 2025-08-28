package androidx.compose.material3;

import kotlin.Metadata;

// 部分失败：枚举糖化
// 枚举按原样呈现，而不是糖化为Java 5枚举。
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0005\b\u0086\u0001\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002j\u0002\b\u0003j\u0002\b\u0004j\u0002\b\u0005¨\u0006\u0006"}, d2 = {"Landroidx/compose/material3/SnackbarDuration;", "", "(Ljava/lang/String;I)V", "Short", "Long", "Indefinite", "material3_release"}, k = 1, mv = {1, 8, 0}, xi = 0x30)
public final class SnackbarDuration extends Enum {
    private static final SnackbarDuration[] $VALUES;
    public static final enum SnackbarDuration Indefinite;
    public static final enum SnackbarDuration Long;
    public static final enum SnackbarDuration Short;

    private static final SnackbarDuration[] $values() [...] // Inlined contents

    static {
        SnackbarDuration.Short = new SnackbarDuration("Short", 0);
        SnackbarDuration.Long = new SnackbarDuration("Long", 1);
        SnackbarDuration.Indefinite = new SnackbarDuration("Indefinite", 2);
        SnackbarDuration.$VALUES = new SnackbarDuration[]{SnackbarDuration.Short, SnackbarDuration.Long, SnackbarDuration.Indefinite};
    }

    private SnackbarDuration(String s, int v) {
        super(s, v);
    }

    public static SnackbarDuration valueOf(String s) {
        return (SnackbarDuration)Enum.valueOf(SnackbarDuration.class, s);
    }

    public static SnackbarDuration[] values() {
        return (SnackbarDuration[])SnackbarDuration.$VALUES.clone();
    }
}

