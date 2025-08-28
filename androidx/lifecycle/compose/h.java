package androidx.lifecycle.compose;

import androidx.lifecycle.Lifecycle.Event;

public abstract class h {
    public static final int[] $EnumSwitchMapping$0;

    static {
        int[] arr_v = new int[Lifecycle.Event.values().length];
        try {
            arr_v[Lifecycle.Event.ON_START.ordinal()] = 1;
        }
        catch(NoSuchFieldError unused_ex) {
        }
        try {
            arr_v[Lifecycle.Event.ON_STOP.ordinal()] = 2;
        }
        catch(NoSuchFieldError unused_ex) {
        }
        h.$EnumSwitchMapping$0 = arr_v;
    }
}

