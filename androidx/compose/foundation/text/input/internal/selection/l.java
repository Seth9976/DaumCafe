package androidx.compose.foundation.text.input.internal.selection;

import androidx.compose.foundation.text.input.internal.IndexTransformationType;

public abstract class l {
    public static final int[] $EnumSwitchMapping$0;

    static {
        int[] arr_v = new int[IndexTransformationType.values().length];
        try {
            arr_v[IndexTransformationType.Untransformed.ordinal()] = 1;
        }
        catch(NoSuchFieldError unused_ex) {
        }
        try {
            arr_v[IndexTransformationType.Deletion.ordinal()] = 2;
        }
        catch(NoSuchFieldError unused_ex) {
        }
        try {
            arr_v[IndexTransformationType.Insertion.ordinal()] = 3;
        }
        catch(NoSuchFieldError unused_ex) {
        }
        try {
            arr_v[IndexTransformationType.Replacement.ordinal()] = 4;
        }
        catch(NoSuchFieldError unused_ex) {
        }
        l.$EnumSwitchMapping$0 = arr_v;
    }
}

