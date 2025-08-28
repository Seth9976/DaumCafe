package androidx.navigation.fragment;

import androidx.lifecycle.Lifecycle.Event;

public abstract class d {
    public static final int[] $EnumSwitchMapping$0;

    static {
        int[] arr_v = new int[Lifecycle.Event.values().length];
        try {
            arr_v[Lifecycle.Event.ON_CREATE.ordinal()] = 1;
        }
        catch(NoSuchFieldError unused_ex) {
        }
        try {
            arr_v[Lifecycle.Event.ON_RESUME.ordinal()] = 2;
        }
        catch(NoSuchFieldError unused_ex) {
        }
        try {
            arr_v[Lifecycle.Event.ON_STOP.ordinal()] = 3;
        }
        catch(NoSuchFieldError unused_ex) {
        }
        try {
            arr_v[Lifecycle.Event.ON_DESTROY.ordinal()] = 4;
        }
        catch(NoSuchFieldError unused_ex) {
        }
        d.$EnumSwitchMapping$0 = arr_v;
    }
}

