package androidx.lifecycle;

import kotlin.Metadata;

// 部分失败：枚举糖化
// 枚举按原样呈现，而不是糖化为Java 5枚举。
@Metadata(d1 = {"\u0000\u0016\n\u0000\n\u0002\u0010\u0010\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\r\b\u0086\u0001\u0018\u0000 \t2\b\u0012\u0004\u0012\u00020\u00020\u0001:\u0001\nB\t\b\u0002¢\u0006\u0004\b\u0003\u0010\u0004R\u0011\u0010\b\u001A\u00020\u00058F¢\u0006\u0006\u001A\u0004\b\u0006\u0010\u0007j\u0002\b\u000Bj\u0002\b\fj\u0002\b\rj\u0002\b\u000Ej\u0002\b\u000Fj\u0002\b\u0010j\u0002\b\u0011¨\u0006\u0012"}, d2 = {"androidx/lifecycle/Lifecycle$Event", "", "Landroidx/lifecycle/Lifecycle$Event;", "<init>", "(Ljava/lang/String;I)V", "Landroidx/lifecycle/Lifecycle$State;", "getTargetState", "()Landroidx/lifecycle/Lifecycle$State;", "targetState", "Companion", "androidx/lifecycle/w", "ON_CREATE", "ON_START", "ON_RESUME", "ON_PAUSE", "ON_STOP", "ON_DESTROY", "ON_ANY", "lifecycle-common"}, k = 1, mv = {1, 8, 0}, xi = 0x30)
public final class Lifecycle.Event extends Enum {
    private static final Lifecycle.Event[] $VALUES;
    public static final w Companion;
    public static final enum Lifecycle.Event ON_ANY;
    public static final enum Lifecycle.Event ON_CREATE;
    public static final enum Lifecycle.Event ON_DESTROY;
    public static final enum Lifecycle.Event ON_PAUSE;
    public static final enum Lifecycle.Event ON_RESUME;
    public static final enum Lifecycle.Event ON_START;
    public static final enum Lifecycle.Event ON_STOP;

    private static final Lifecycle.Event[] $values() [...] // Inlined contents

    static {
        Lifecycle.Event.ON_CREATE = new Lifecycle.Event("ON_CREATE", 0);
        Lifecycle.Event.ON_START = new Lifecycle.Event("ON_START", 1);
        Lifecycle.Event.ON_RESUME = new Lifecycle.Event("ON_RESUME", 2);
        Lifecycle.Event.ON_PAUSE = new Lifecycle.Event("ON_PAUSE", 3);
        Lifecycle.Event.ON_STOP = new Lifecycle.Event("ON_STOP", 4);
        Lifecycle.Event.ON_DESTROY = new Lifecycle.Event("ON_DESTROY", 5);
        Lifecycle.Event.ON_ANY = new Lifecycle.Event("ON_ANY", 6);
        Lifecycle.Event.$VALUES = new Lifecycle.Event[]{Lifecycle.Event.ON_CREATE, Lifecycle.Event.ON_START, Lifecycle.Event.ON_RESUME, Lifecycle.Event.ON_PAUSE, Lifecycle.Event.ON_STOP, Lifecycle.Event.ON_DESTROY, Lifecycle.Event.ON_ANY};
        Lifecycle.Event.Companion = new w(null);
    }

    private Lifecycle.Event(String s, int v) {
        super(s, v);
    }

    public static final Lifecycle.Event downFrom(Lifecycle.State lifecycle$State0) {
        return Lifecycle.Event.Companion.downFrom(lifecycle$State0);
    }

    public static final Lifecycle.Event downTo(Lifecycle.State lifecycle$State0) {
        return Lifecycle.Event.Companion.downTo(lifecycle$State0);
    }

    public final Lifecycle.State getTargetState() {
        switch(x.$EnumSwitchMapping$0[this.ordinal()]) {
            case 1: 
            case 2: {
                return Lifecycle.State.CREATED;
            }
            case 3: 
            case 4: {
                return Lifecycle.State.STARTED;
            }
            case 5: {
                return Lifecycle.State.RESUMED;
            }
            case 6: {
                return Lifecycle.State.DESTROYED;
            }
            default: {
                throw new IllegalArgumentException(this + " has no target state");
            }
        }
    }

    public static final Lifecycle.Event upFrom(Lifecycle.State lifecycle$State0) {
        return Lifecycle.Event.Companion.upFrom(lifecycle$State0);
    }

    public static final Lifecycle.Event upTo(Lifecycle.State lifecycle$State0) {
        return Lifecycle.Event.Companion.upTo(lifecycle$State0);
    }

    public static Lifecycle.Event valueOf(String s) {
        return (Lifecycle.Event)Enum.valueOf(Lifecycle.Event.class, s);
    }

    public static Lifecycle.Event[] values() {
        return (Lifecycle.Event[])Lifecycle.Event.$VALUES.clone();
    }
}

