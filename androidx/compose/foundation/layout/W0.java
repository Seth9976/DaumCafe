package androidx.compose.foundation.layout;

public abstract class w0 {
    public static final int[] $EnumSwitchMapping$0;

    static {
        int[] arr_v = new int[FlowLayoutOverflow.OverflowType.values().length];
        try {
            arr_v[FlowLayoutOverflow.OverflowType.Visible.ordinal()] = 1;
        }
        catch(NoSuchFieldError unused_ex) {
        }
        try {
            arr_v[FlowLayoutOverflow.OverflowType.Clip.ordinal()] = 2;
        }
        catch(NoSuchFieldError unused_ex) {
        }
        try {
            arr_v[FlowLayoutOverflow.OverflowType.ExpandIndicator.ordinal()] = 3;
        }
        catch(NoSuchFieldError unused_ex) {
        }
        try {
            arr_v[FlowLayoutOverflow.OverflowType.ExpandOrCollapseIndicator.ordinal()] = 4;
        }
        catch(NoSuchFieldError unused_ex) {
        }
        w0.$EnumSwitchMapping$0 = arr_v;
    }
}

