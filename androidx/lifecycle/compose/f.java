package androidx.lifecycle.compose;

import androidx.lifecycle.Lifecycle.Event;

public abstract class f {
    public static final int[] $EnumSwitchMapping$0;

    static {
        int[] arr_v = new int[Lifecycle.Event.values().length];
        try {
            arr_v[Lifecycle.Event.ON_RESUME.ordinal()] = 1;
        }
        catch(NoSuchFieldError unused_ex) {
        }
        try {
            arr_v[Lifecycle.Event.ON_PAUSE.ordinal()] = 2;
        }
        catch(NoSuchFieldError unused_ex) {
        }
        f.$EnumSwitchMapping$0 = arr_v;
    }
}

