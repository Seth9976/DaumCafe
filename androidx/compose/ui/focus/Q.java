package androidx.compose.ui.focus;

public abstract class q {
    public static final int[] $EnumSwitchMapping$0;

    static {
        int[] arr_v = new int[CustomDestinationResult.values().length];
        try {
            arr_v[CustomDestinationResult.Redirected.ordinal()] = 1;
        }
        catch(NoSuchFieldError unused_ex) {
        }
        try {
            arr_v[CustomDestinationResult.Cancelled.ordinal()] = 2;
        }
        catch(NoSuchFieldError unused_ex) {
        }
        try {
            arr_v[CustomDestinationResult.RedirectCancelled.ordinal()] = 3;
        }
        catch(NoSuchFieldError unused_ex) {
        }
        try {
            arr_v[CustomDestinationResult.None.ordinal()] = 4;
        }
        catch(NoSuchFieldError unused_ex) {
        }
        q.$EnumSwitchMapping$0 = arr_v;
    }
}

