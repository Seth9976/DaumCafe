package kotlin;

public abstract class m {
    public static final int[] $EnumSwitchMapping$0;

    static {
        int[] arr_v = new int[LazyThreadSafetyMode.values().length];
        try {
            arr_v[LazyThreadSafetyMode.SYNCHRONIZED.ordinal()] = 1;
        }
        catch(NoSuchFieldError unused_ex) {
        }
        try {
            arr_v[LazyThreadSafetyMode.PUBLICATION.ordinal()] = 2;
        }
        catch(NoSuchFieldError unused_ex) {
        }
        try {
            arr_v[LazyThreadSafetyMode.NONE.ordinal()] = 3;
        }
        catch(NoSuchFieldError unused_ex) {
        }
        m.$EnumSwitchMapping$0 = arr_v;
    }
}

