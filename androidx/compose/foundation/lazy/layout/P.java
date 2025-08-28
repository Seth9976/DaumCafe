package androidx.compose.foundation.lazy.layout;

import androidx.compose.ui.unit.LayoutDirection;

public abstract class p {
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
        p.$EnumSwitchMapping$0 = arr_v;
    }
}

