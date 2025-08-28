package androidx.room;

import kotlin.Metadata;
import kotlin.enums.EnumEntriesList;
import kotlin.enums.a;
import kotlin.jvm.internal.A;

// 部分失败：枚举糖化
// 枚举按原样呈现，而不是糖化为Java 5枚举。
@Metadata(d1 = {"\u0000\u000E\n\u0000\n\u0002\u0010\u0010\n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0080\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0003\u0010\u0004j\u0002\b\u0005j\u0002\b\u0006j\u0002\b\u0007¨\u0006\b"}, d2 = {"androidx/room/ObservedTableStates$ObserveOp", "", "Landroidx/room/ObservedTableStates$ObserveOp;", "<init>", "(Ljava/lang/String;I)V", "NO_OP", "ADD", "REMOVE", "room-runtime_release"}, k = 1, mv = {2, 0, 0}, xi = 0x30)
public final class ObservedTableStates.ObserveOp extends Enum {
    private static final a $ENTRIES;
    private static final ObservedTableStates.ObserveOp[] $VALUES;
    public static final enum ObservedTableStates.ObserveOp ADD;
    public static final enum ObservedTableStates.ObserveOp NO_OP;
    public static final enum ObservedTableStates.ObserveOp REMOVE;

    private static final ObservedTableStates.ObserveOp[] $values() [...] // Inlined contents

    static {
        ObservedTableStates.ObserveOp.NO_OP = new ObservedTableStates.ObserveOp("NO_OP", 0);
        ObservedTableStates.ObserveOp.ADD = new ObservedTableStates.ObserveOp("ADD", 1);
        ObservedTableStates.ObserveOp.REMOVE = new ObservedTableStates.ObserveOp("REMOVE", 2);
        ObservedTableStates.ObserveOp[] arr_observedTableStates$ObserveOp = {ObservedTableStates.ObserveOp.NO_OP, ObservedTableStates.ObserveOp.ADD, ObservedTableStates.ObserveOp.REMOVE};
        ObservedTableStates.ObserveOp.$VALUES = arr_observedTableStates$ObserveOp;
        A.checkNotNullParameter(arr_observedTableStates$ObserveOp, "entries");
        ObservedTableStates.ObserveOp.$ENTRIES = new EnumEntriesList(arr_observedTableStates$ObserveOp);
    }

    private ObservedTableStates.ObserveOp(String s, int v) {
        super(s, v);
    }

    public static a getEntries() {
        return ObservedTableStates.ObserveOp.$ENTRIES;
    }

    public static ObservedTableStates.ObserveOp valueOf(String s) {
        return (ObservedTableStates.ObserveOp)Enum.valueOf(ObservedTableStates.ObserveOp.class, s);
    }

    public static ObservedTableStates.ObserveOp[] values() {
        return (ObservedTableStates.ObserveOp[])ObservedTableStates.ObserveOp.$VALUES.clone();
    }
}

