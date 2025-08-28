package app.cash.molecule;

import kotlin.Metadata;
import kotlin.enums.EnumEntriesList;
import kotlin.enums.a;
import kotlin.jvm.internal.A;

// 部分失败：枚举糖化
// 枚举按原样呈现，而不是糖化为Java 5枚举。
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0004\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002j\u0002\b\u0003j\u0002\b\u0004¨\u0006\u0005"}, d2 = {"Lapp/cash/molecule/RecompositionMode;", "", "(Ljava/lang/String;I)V", "ContextClock", "Immediate", "molecule-runtime_release"}, k = 1, mv = {1, 9, 0}, xi = 0x30)
public final class RecompositionMode extends Enum {
    private static final a $ENTRIES;
    private static final RecompositionMode[] $VALUES;
    public static final enum RecompositionMode ContextClock;
    public static final enum RecompositionMode Immediate;

    private static final RecompositionMode[] $values() [...] // Inlined contents

    static {
        RecompositionMode.ContextClock = new RecompositionMode("ContextClock", 0);
        RecompositionMode.Immediate = new RecompositionMode("Immediate", 1);
        RecompositionMode[] arr_recompositionMode = {RecompositionMode.ContextClock, RecompositionMode.Immediate};
        RecompositionMode.$VALUES = arr_recompositionMode;
        A.checkNotNullParameter(arr_recompositionMode, "entries");
        RecompositionMode.$ENTRIES = new EnumEntriesList(arr_recompositionMode);
    }

    private RecompositionMode(String s, int v) {
        super(s, v);
    }

    public static a getEntries() {
        return RecompositionMode.$ENTRIES;
    }

    public static RecompositionMode valueOf(String s) {
        return (RecompositionMode)Enum.valueOf(RecompositionMode.class, s);
    }

    public static RecompositionMode[] values() {
        return (RecompositionMode[])RecompositionMode.$VALUES.clone();
    }
}

