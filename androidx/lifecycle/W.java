package androidx.lifecycle;

import kotlin.jvm.internal.A;
import kotlin.jvm.internal.s;

public final class w {
    public w(s s0) {
        super();
    }

    public final Lifecycle.Event downFrom(Lifecycle.State lifecycle$State0) {
        A.checkNotNullParameter(lifecycle$State0, "state");
        switch(v.$EnumSwitchMapping$0[lifecycle$State0.ordinal()]) {
            case 1: {
                return Lifecycle.Event.ON_DESTROY;
            }
            case 2: {
                return Lifecycle.Event.ON_STOP;
            }
            case 3: {
                return Lifecycle.Event.ON_PAUSE;
            }
            default: {
                return null;
            }
        }
    }

    public final Lifecycle.Event downTo(Lifecycle.State lifecycle$State0) {
        A.checkNotNullParameter(lifecycle$State0, "state");
        switch(v.$EnumSwitchMapping$0[lifecycle$State0.ordinal()]) {
            case 1: {
                return Lifecycle.Event.ON_STOP;
            }
            case 2: {
                return Lifecycle.Event.ON_PAUSE;
            }
            case 4: {
                return Lifecycle.Event.ON_DESTROY;
            }
            default: {
                return null;
            }
        }
    }

    public final Lifecycle.Event upFrom(Lifecycle.State lifecycle$State0) {
        A.checkNotNullParameter(lifecycle$State0, "state");
        switch(v.$EnumSwitchMapping$0[lifecycle$State0.ordinal()]) {
            case 1: {
                return Lifecycle.Event.ON_START;
            }
            case 2: {
                return Lifecycle.Event.ON_RESUME;
            }
            case 5: {
                return Lifecycle.Event.ON_CREATE;
            }
            default: {
                return null;
            }
        }
    }

    public final Lifecycle.Event upTo(Lifecycle.State lifecycle$State0) {
        A.checkNotNullParameter(lifecycle$State0, "state");
        switch(v.$EnumSwitchMapping$0[lifecycle$State0.ordinal()]) {
            case 1: {
                return Lifecycle.Event.ON_CREATE;
            }
            case 2: {
                return Lifecycle.Event.ON_START;
            }
            case 3: {
                return Lifecycle.Event.ON_RESUME;
            }
            default: {
                return null;
            }
        }
    }
}

