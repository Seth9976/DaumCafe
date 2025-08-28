package androidx.compose.animation;

public abstract class t {
    public static final int[] $EnumSwitchMapping$0;

    static {
        int[] arr_v = new int[EnterExitState.values().length];
        try {
            arr_v[EnterExitState.Visible.ordinal()] = 1;
        }
        catch(NoSuchFieldError unused_ex) {
        }
        try {
            arr_v[EnterExitState.PreEnter.ordinal()] = 2;
        }
        catch(NoSuchFieldError unused_ex) {
        }
        try {
            arr_v[EnterExitState.PostExit.ordinal()] = 3;
        }
        catch(NoSuchFieldError unused_ex) {
        }
        t.$EnumSwitchMapping$0 = arr_v;
    }
}

