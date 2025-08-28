package androidx.compose.ui.node;

public abstract class m0 {
    public static final int[] $EnumSwitchMapping$0;

    static {
        int[] arr_v = new int[LayoutNode.LayoutState.values().length];
        try {
            arr_v[LayoutNode.LayoutState.LookaheadMeasuring.ordinal()] = 1;
        }
        catch(NoSuchFieldError unused_ex) {
        }
        try {
            arr_v[LayoutNode.LayoutState.Measuring.ordinal()] = 2;
        }
        catch(NoSuchFieldError unused_ex) {
        }
        try {
            arr_v[LayoutNode.LayoutState.LookaheadLayingOut.ordinal()] = 3;
        }
        catch(NoSuchFieldError unused_ex) {
        }
        try {
            arr_v[LayoutNode.LayoutState.LayingOut.ordinal()] = 4;
        }
        catch(NoSuchFieldError unused_ex) {
        }
        try {
            arr_v[LayoutNode.LayoutState.Idle.ordinal()] = 5;
        }
        catch(NoSuchFieldError unused_ex) {
        }
        m0.$EnumSwitchMapping$0 = arr_v;
    }
}

