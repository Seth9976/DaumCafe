package androidx.compose.ui.text;

import androidx.compose.ui.text.style.ResolvedTextDirection;

public abstract class a {
    public static final int[] $EnumSwitchMapping$0;

    static {
        int[] arr_v = new int[ResolvedTextDirection.values().length];
        try {
            arr_v[ResolvedTextDirection.Ltr.ordinal()] = 1;
        }
        catch(NoSuchFieldError unused_ex) {
        }
        try {
            arr_v[ResolvedTextDirection.Rtl.ordinal()] = 2;
        }
        catch(NoSuchFieldError unused_ex) {
        }
        a.$EnumSwitchMapping$0 = arr_v;
    }
}

