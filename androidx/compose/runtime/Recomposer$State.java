package androidx.compose.runtime;

import kotlin.Metadata;

// 部分失败：枚举糖化
// 枚举按原样呈现，而不是糖化为Java 5枚举。
@Metadata(d1 = {"\u0000\u000E\n\u0000\n\u0002\u0010\u0010\n\u0002\u0018\u0002\n\u0002\b\t\b\u0086\u0001\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0003\u0010\u0004j\u0002\b\u0005j\u0002\b\u0006j\u0002\b\u0007j\u0002\b\bj\u0002\b\tj\u0002\b\n¨\u0006\u000B"}, d2 = {"androidx/compose/runtime/Recomposer$State", "", "Landroidx/compose/runtime/Recomposer$State;", "<init>", "(Ljava/lang/String;I)V", "ShutDown", "ShuttingDown", "Inactive", "InactivePendingWork", "Idle", "PendingWork", "runtime_release"}, k = 1, mv = {1, 8, 0}, xi = 0x30)
public final class Recomposer.State extends Enum {
    private static final Recomposer.State[] $VALUES;
    public static final enum Recomposer.State Idle;
    public static final enum Recomposer.State Inactive;
    public static final enum Recomposer.State InactivePendingWork;
    public static final enum Recomposer.State PendingWork;
    public static final enum Recomposer.State ShutDown;
    public static final enum Recomposer.State ShuttingDown;

    private static final Recomposer.State[] $values() [...] // Inlined contents

    static {
        Recomposer.State.ShutDown = new Recomposer.State("ShutDown", 0);
        Recomposer.State.ShuttingDown = new Recomposer.State("ShuttingDown", 1);
        Recomposer.State.Inactive = new Recomposer.State("Inactive", 2);
        Recomposer.State.InactivePendingWork = new Recomposer.State("InactivePendingWork", 3);
        Recomposer.State.Idle = new Recomposer.State("Idle", 4);
        Recomposer.State.PendingWork = new Recomposer.State("PendingWork", 5);
        Recomposer.State.$VALUES = new Recomposer.State[]{Recomposer.State.ShutDown, Recomposer.State.ShuttingDown, Recomposer.State.Inactive, Recomposer.State.InactivePendingWork, Recomposer.State.Idle, Recomposer.State.PendingWork};
    }

    private Recomposer.State(String s, int v) {
        super(s, v);
    }

    public static Recomposer.State valueOf(String s) {
        return (Recomposer.State)Enum.valueOf(Recomposer.State.class, s);
    }

    public static Recomposer.State[] values() {
        return (Recomposer.State[])Recomposer.State.$VALUES.clone();
    }
}

