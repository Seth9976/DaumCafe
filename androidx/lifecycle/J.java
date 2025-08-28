package androidx.lifecycle;

public abstract class j {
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
            arr_v[Lifecycle.Event.ON_RESUME.ordinal()] = 3;
        }
        catch(NoSuchFieldError unused_ex) {
        }
        try {
            arr_v[Lifecycle.Event.ON_PAUSE.ordinal()] = 4;
        }
        catch(NoSuchFieldError unused_ex) {
        }
        try {
            arr_v[Lifecycle.Event.ON_STOP.ordinal()] = 5;
        }
        catch(NoSuchFieldError unused_ex) {
        }
        try {
            arr_v[Lifecycle.Event.ON_DESTROY.ordinal()] = 6;
        }
        catch(NoSuchFieldError unused_ex) {
        }
        try {
            arr_v[Lifecycle.Event.ON_ANY.ordinal()] = 7;
        }
        catch(NoSuchFieldError unused_ex) {
        }
        j.$EnumSwitchMapping$0 = arr_v;
    }
}

