package androidx.compose.ui.window;

public abstract class v {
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
        v.$EnumSwitchMapping$0 = arr_v;
    }
}

