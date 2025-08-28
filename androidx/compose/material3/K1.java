package androidx.compose.material3;

import androidx.compose.ui.window.SecureFlagPolicy;

public abstract class k1 {
    public static final int[] $EnumSwitchMapping$0;

    static {
        int[] arr_v = new int[SecureFlagPolicy.values().length];
        try {
            arr_v[SecureFlagPolicy.SecureOff.ordinal()] = 1;
        }
        catch(NoSuchFieldError unused_ex) {
        }
        try {
            arr_v[SecureFlagPolicy.SecureOn.ordinal()] = 2;
        }
        catch(NoSuchFieldError unused_ex) {
        }
        try {
            arr_v[SecureFlagPolicy.Inherit.ordinal()] = 3;
        }
        catch(NoSuchFieldError unused_ex) {
        }
        k1.$EnumSwitchMapping$0 = arr_v;
    }
}

