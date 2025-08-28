package androidx.room;

public abstract class x0 {
    public static final int[] $EnumSwitchMapping$0;

    static {
        int[] arr_v = new int[ObservedTableStates.ObserveOp.values().length];
        try {
            arr_v[ObservedTableStates.ObserveOp.NO_OP.ordinal()] = 1;
        }
        catch(NoSuchFieldError unused_ex) {
        }
        try {
            arr_v[ObservedTableStates.ObserveOp.ADD.ordinal()] = 2;
        }
        catch(NoSuchFieldError unused_ex) {
        }
        try {
            arr_v[ObservedTableStates.ObserveOp.REMOVE.ordinal()] = 3;
        }
        catch(NoSuchFieldError unused_ex) {
        }
        x0.$EnumSwitchMapping$0 = arr_v;
    }
}

