package androidx.compose.foundation;

import androidx.compose.ui.unit.LayoutDirection;

public abstract class d0 {
    public static final int[] $EnumSwitchMapping$0;

    static {
        int[] arr_v = new int[LayoutDirection.values().length];
        try {
            arr_v[LayoutDirection.Ltr.ordinal()] = 1;
        }
        catch(NoSuchFieldError unused_ex) {
        }
        try {
            arr_v[LayoutDirection.Rtl.ordinal()] = 2;
        }
        catch(NoSuchFieldError unused_ex) {
        }
        d0.$EnumSwitchMapping$0 = arr_v;
    }
}

