package androidx.glance.session;

import androidx.compose.runtime.Recomposer.State;

public abstract class l {
    public static final int[] $EnumSwitchMapping$0;

    static {
        int[] arr_v = new int[Recomposer.State.values().length];
        try {
            arr_v[Recomposer.State.Idle.ordinal()] = 1;
        }
        catch(NoSuchFieldError unused_ex) {
        }
        try {
            arr_v[Recomposer.State.ShutDown.ordinal()] = 2;
        }
        catch(NoSuchFieldError unused_ex) {
        }
        l.$EnumSwitchMapping$0 = arr_v;
    }
}

