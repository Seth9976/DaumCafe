package app.cash.molecule;

public abstract class f {
    public static final int[] $EnumSwitchMapping$0;

    static {
        int[] arr_v = new int[RecompositionMode.values().length];
        try {
            arr_v[RecompositionMode.ContextClock.ordinal()] = 1;
        }
        catch(NoSuchFieldError unused_ex) {
        }
        try {
            arr_v[RecompositionMode.Immediate.ordinal()] = 2;
        }
        catch(NoSuchFieldError unused_ex) {
        }
        f.$EnumSwitchMapping$0 = arr_v;
    }
}

