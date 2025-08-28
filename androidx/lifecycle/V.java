package androidx.lifecycle;

public abstract class v {
    public static final int[] $EnumSwitchMapping$0;

    static {
        int[] arr_v = new int[Lifecycle.State.values().length];
        try {
            arr_v[Lifecycle.State.CREATED.ordinal()] = 1;
        }
        catch(NoSuchFieldError unused_ex) {
        }
        try {
            arr_v[Lifecycle.State.STARTED.ordinal()] = 2;
        }
        catch(NoSuchFieldError unused_ex) {
        }
        try {
            arr_v[Lifecycle.State.RESUMED.ordinal()] = 3;
        }
        catch(NoSuchFieldError unused_ex) {
        }
        try {
            arr_v[Lifecycle.State.DESTROYED.ordinal()] = 4;
        }
        catch(NoSuchFieldError unused_ex) {
        }
        try {
            arr_v[Lifecycle.State.INITIALIZED.ordinal()] = 5;
        }
        catch(NoSuchFieldError unused_ex) {
        }
        v.$EnumSwitchMapping$0 = arr_v;
    }
}

