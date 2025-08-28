package androidx.compose.foundation.text.input;

import androidx.compose.foundation.text.input.internal.undo.TextFieldEditUndoBehavior;

public abstract class t {
    public static final int[] $EnumSwitchMapping$0;

    static {
        int[] arr_v = new int[TextFieldEditUndoBehavior.values().length];
        try {
            arr_v[TextFieldEditUndoBehavior.ClearHistory.ordinal()] = 1;
        }
        catch(NoSuchFieldError unused_ex) {
        }
        try {
            arr_v[TextFieldEditUndoBehavior.MergeIfPossible.ordinal()] = 2;
        }
        catch(NoSuchFieldError unused_ex) {
        }
        try {
            arr_v[TextFieldEditUndoBehavior.NeverMerge.ordinal()] = 3;
        }
        catch(NoSuchFieldError unused_ex) {
        }
        t.$EnumSwitchMapping$0 = arr_v;
    }
}

