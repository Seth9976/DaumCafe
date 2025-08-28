package kotlin.reflect.jvm.internal.impl.name;

public abstract class g {
    public static final int[] $EnumSwitchMapping$0;

    static {
        int[] arr_v = new int[State.values().length];
        try {
            arr_v[State.BEGINNING.ordinal()] = 1;
        }
        catch(NoSuchFieldError unused_ex) {
        }
        try {
            arr_v[State.AFTER_DOT.ordinal()] = 2;
        }
        catch(NoSuchFieldError unused_ex) {
        }
        try {
            arr_v[State.MIDDLE.ordinal()] = 3;
        }
        catch(NoSuchFieldError unused_ex) {
        }
        g.$EnumSwitchMapping$0 = arr_v;
    }
}

