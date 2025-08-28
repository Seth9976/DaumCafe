package androidx.lifecycle;

import kotlin.Metadata;
import kotlin.jvm.internal.A;

// 部分失败：枚举糖化
// 枚举按原样呈现，而不是糖化为Java 5枚举。
@Metadata(d1 = {"\u0000\u0016\n\u0000\n\u0002\u0010\u0010\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000B\n\u0002\b\b\b\u0086\u0001\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0003\u0010\u0004J\u0015\u0010\u0007\u001A\u00020\u00062\u0006\u0010\u0005\u001A\u00020\u0002¢\u0006\u0004\b\u0007\u0010\bj\u0002\b\tj\u0002\b\nj\u0002\b\u000Bj\u0002\b\fj\u0002\b\r¨\u0006\u000E"}, d2 = {"androidx/lifecycle/Lifecycle$State", "", "Landroidx/lifecycle/Lifecycle$State;", "<init>", "(Ljava/lang/String;I)V", "state", "", "isAtLeast", "(Landroidx/lifecycle/Lifecycle$State;)Z", "DESTROYED", "INITIALIZED", "CREATED", "STARTED", "RESUMED", "lifecycle-common"}, k = 1, mv = {1, 8, 0}, xi = 0x30)
public final class Lifecycle.State extends Enum {
    private static final Lifecycle.State[] $VALUES;
    public static final enum Lifecycle.State CREATED;
    public static final enum Lifecycle.State DESTROYED;
    public static final enum Lifecycle.State INITIALIZED;
    public static final enum Lifecycle.State RESUMED;
    public static final enum Lifecycle.State STARTED;

    private static final Lifecycle.State[] $values() [...] // Inlined contents

    static {
        Lifecycle.State.DESTROYED = new Lifecycle.State("DESTROYED", 0);
        Lifecycle.State.INITIALIZED = new Lifecycle.State("INITIALIZED", 1);
        Lifecycle.State.CREATED = new Lifecycle.State("CREATED", 2);
        Lifecycle.State.STARTED = new Lifecycle.State("STARTED", 3);
        Lifecycle.State.RESUMED = new Lifecycle.State("RESUMED", 4);
        Lifecycle.State.$VALUES = new Lifecycle.State[]{Lifecycle.State.DESTROYED, Lifecycle.State.INITIALIZED, Lifecycle.State.CREATED, Lifecycle.State.STARTED, Lifecycle.State.RESUMED};
    }

    private Lifecycle.State(String s, int v) {
        super(s, v);
    }

    public final boolean isAtLeast(Lifecycle.State lifecycle$State0) {
        A.checkNotNullParameter(lifecycle$State0, "state");
        return this.compareTo(lifecycle$State0) >= 0;
    }

    public static Lifecycle.State valueOf(String s) {
        return (Lifecycle.State)Enum.valueOf(Lifecycle.State.class, s);
    }

    public static Lifecycle.State[] values() {
        return (Lifecycle.State[])Lifecycle.State.$VALUES.clone();
    }
}

