package androidx.compose.ui.focus;

public abstract class g {
    public static final int[] $EnumSwitchMapping$0;

    static {
        int[] arr_v = new int[FocusStateImpl.values().length];
        try {
            arr_v[FocusStateImpl.Active.ordinal()] = 1;
        }
        catch(NoSuchFieldError unused_ex) {
        }
        try {
            arr_v[FocusStateImpl.ActiveParent.ordinal()] = 2;
        }
        catch(NoSuchFieldError unused_ex) {
        }
        try {
            arr_v[FocusStateImpl.Captured.ordinal()] = 3;
        }
        catch(NoSuchFieldError unused_ex) {
        }
        try {
            arr_v[FocusStateImpl.Inactive.ordinal()] = 4;
        }
        catch(NoSuchFieldError unused_ex) {
        }
        g.$EnumSwitchMapping$0 = arr_v;
    }
}

