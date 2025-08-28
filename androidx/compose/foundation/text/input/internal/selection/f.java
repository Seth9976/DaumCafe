package androidx.compose.foundation.text.input.internal.selection;

import androidx.compose.foundation.text.Handle;

public abstract class f {
    public static final int[] $EnumSwitchMapping$0;

    static {
        int[] arr_v = new int[Handle.values().length];
        try {
            arr_v[Handle.Cursor.ordinal()] = 1;
        }
        catch(NoSuchFieldError unused_ex) {
        }
        try {
            arr_v[Handle.SelectionStart.ordinal()] = 2;
        }
        catch(NoSuchFieldError unused_ex) {
        }
        try {
            arr_v[Handle.SelectionEnd.ordinal()] = 3;
        }
        catch(NoSuchFieldError unused_ex) {
        }
        f.$EnumSwitchMapping$0 = arr_v;
    }
}

