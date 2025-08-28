package androidx.compose.ui.node;

public abstract class b0 {
    public static final int[] $EnumSwitchMapping$0;
    public static final int[] $EnumSwitchMapping$1;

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
            arr_v[LayoutNode.LayoutState.LayingOut.ordinal()] = 3;
        }
        catch(NoSuchFieldError unused_ex) {
        }
        try {
            arr_v[LayoutNode.LayoutState.LookaheadLayingOut.ordinal()] = 4;
        }
        catch(NoSuchFieldError unused_ex) {
        }
        b0.$EnumSwitchMapping$0 = arr_v;
        int[] arr_v1 = new int[LayoutNode.UsageByParent.values().length];
        try {
            arr_v1[LayoutNode.UsageByParent.InMeasureBlock.ordinal()] = 1;
        }
        catch(NoSuchFieldError unused_ex) {
        }
        try {
            arr_v1[LayoutNode.UsageByParent.InLayoutBlock.ordinal()] = 2;
        }
        catch(NoSuchFieldError unused_ex) {
        }
        b0.$EnumSwitchMapping$1 = arr_v1;
    }
}

