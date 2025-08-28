package androidx.compose.ui.platform;

import androidx.lifecycle.Lifecycle.Event;

public abstract class a2 {
    public static final int[] $EnumSwitchMapping$0;

    static {
        int[] arr_v = new int[Lifecycle.Event.values().length];
        try {
            arr_v[Lifecycle.Event.ON_CREATE.ordinal()] = 1;
        }
        catch(NoSuchFieldError unused_ex) {
        }
        try {
            arr_v[Lifecycle.Event.ON_START.ordinal()] = 2;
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
        try {
            arr_v[Lifecycle.Event.ON_PAUSE.ordinal()] = 5;
        }
        catch(NoSuchFieldError unused_ex) {
        }
        try {
            arr_v[Lifecycle.Event.ON_RESUME.ordinal()] = 6;
        }
        catch(NoSuchFieldError unused_ex) {
        }
        try {
            arr_v[Lifecycle.Event.ON_ANY.ordinal()] = 7;
        }
        catch(NoSuchFieldError unused_ex) {
        }
        a2.$EnumSwitchMapping$0 = arr_v;
    }
}

