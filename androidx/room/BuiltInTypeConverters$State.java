package androidx.room;

import kotlin.Metadata;
import kotlin.enums.EnumEntriesList;
import kotlin.enums.a;
import kotlin.jvm.internal.A;

// 部分失败：枚举糖化
// 枚举按原样呈现，而不是糖化为Java 5枚举。
@Metadata(d1 = {"\u0000\u000E\n\u0000\n\u0002\u0010\u0010\n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0003\u0010\u0004j\u0002\b\u0005j\u0002\b\u0006j\u0002\b\u0007¨\u0006\b"}, d2 = {"androidx/room/BuiltInTypeConverters$State", "", "Landroidx/room/BuiltInTypeConverters$State;", "<init>", "(Ljava/lang/String;I)V", "ENABLED", "DISABLED", "INHERITED", "room-common"}, k = 1, mv = {2, 0, 0}, xi = 0x30)
public final class BuiltInTypeConverters.State extends Enum {
    private static final a $ENTRIES;
    private static final BuiltInTypeConverters.State[] $VALUES;
    public static final enum BuiltInTypeConverters.State DISABLED;
    public static final enum BuiltInTypeConverters.State ENABLED;
    public static final enum BuiltInTypeConverters.State INHERITED;

    private static final BuiltInTypeConverters.State[] $values() [...] // Inlined contents

    static {
        BuiltInTypeConverters.State.ENABLED = new BuiltInTypeConverters.State("ENABLED", 0);
        BuiltInTypeConverters.State.DISABLED = new BuiltInTypeConverters.State("DISABLED", 1);
        BuiltInTypeConverters.State.INHERITED = new BuiltInTypeConverters.State("INHERITED", 2);
        BuiltInTypeConverters.State[] arr_builtInTypeConverters$State = {BuiltInTypeConverters.State.ENABLED, BuiltInTypeConverters.State.DISABLED, BuiltInTypeConverters.State.INHERITED};
        BuiltInTypeConverters.State.$VALUES = arr_builtInTypeConverters$State;
        A.checkNotNullParameter(arr_builtInTypeConverters$State, "entries");
        BuiltInTypeConverters.State.$ENTRIES = new EnumEntriesList(arr_builtInTypeConverters$State);
    }

    private BuiltInTypeConverters.State(String s, int v) {
        super(s, v);
    }

    public static a getEntries() {
        return BuiltInTypeConverters.State.$ENTRIES;
    }

    public static BuiltInTypeConverters.State valueOf(String s) {
        return (BuiltInTypeConverters.State)Enum.valueOf(BuiltInTypeConverters.State.class, s);
    }

    public static BuiltInTypeConverters.State[] values() {
        return (BuiltInTypeConverters.State[])BuiltInTypeConverters.State.$VALUES.clone();
    }
}

