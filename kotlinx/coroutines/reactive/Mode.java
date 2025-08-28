package kotlinx.coroutines.reactive;

import kotlin.Metadata;
import kotlin.enums.EnumEntriesList;
import kotlin.enums.a;
import kotlin.jvm.internal.A;

// 部分失败：枚举糖化
// 枚举按原样呈现，而不是糖化为Java 5枚举。
@Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0000\n\u0002\u0010\u000E\n\u0002\b\n\b\u0082\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u000F\b\u0002\u0012\u0006\u0010\u0002\u001A\u00020\u0003¢\u0006\u0002\u0010\u0004J\b\u0010\u0007\u001A\u00020\u0003H\u0016R\u0011\u0010\u0002\u001A\u00020\u0003¢\u0006\b\n\u0000\u001A\u0004\b\u0005\u0010\u0006j\u0002\b\bj\u0002\b\tj\u0002\b\nj\u0002\b\u000Bj\u0002\b\f¨\u0006\r"}, d2 = {"Lkotlinx/coroutines/reactive/Mode;", "", "s", "", "(Ljava/lang/String;ILjava/lang/String;)V", "getS", "()Ljava/lang/String;", "toString", "FIRST", "FIRST_OR_DEFAULT", "LAST", "SINGLE", "SINGLE_OR_DEFAULT", "kotlinx-coroutines-reactive"}, k = 1, mv = {1, 9, 0}, xi = 0x30)
final class Mode extends Enum {
    private static final a $ENTRIES;
    private static final Mode[] $VALUES;
    public static final enum Mode FIRST;
    public static final enum Mode FIRST_OR_DEFAULT;
    public static final enum Mode LAST;
    public static final enum Mode SINGLE;
    public static final enum Mode SINGLE_OR_DEFAULT;
    private final String s;

    private static final Mode[] $values() [...] // Inlined contents

    static {
        Mode.FIRST = new Mode("FIRST", 0, "awaitFirst");
        Mode.FIRST_OR_DEFAULT = new Mode("FIRST_OR_DEFAULT", 1, "awaitFirstOrDefault");
        Mode.LAST = new Mode("LAST", 2, "awaitLast");
        Mode.SINGLE = new Mode("SINGLE", 3, "awaitSingle");
        Mode.SINGLE_OR_DEFAULT = new Mode("SINGLE_OR_DEFAULT", 4, "awaitSingleOrDefault");
        Mode[] arr_mode = {Mode.FIRST, Mode.FIRST_OR_DEFAULT, Mode.LAST, Mode.SINGLE, Mode.SINGLE_OR_DEFAULT};
        Mode.$VALUES = arr_mode;
        A.checkNotNullParameter(arr_mode, "entries");
        Mode.$ENTRIES = new EnumEntriesList(arr_mode);
    }

    private Mode(String s, int v, String s1) {
        super(s, v);
        this.s = s1;
    }

    public static a getEntries() {
        return Mode.$ENTRIES;
    }

    public final String getS() {
        return this.s;
    }

    @Override
    public String toString() {
        return this.s;
    }

    public static Mode valueOf(String s) {
        return (Mode)Enum.valueOf(Mode.class, s);
    }

    public static Mode[] values() {
        return (Mode[])Mode.$VALUES.clone();
    }
}

