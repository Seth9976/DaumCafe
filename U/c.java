package U;

import androidx.compose.ui.input.pointer.util.VelocityTracker1D.Strategy;

public abstract class c {
    public static final int[] $EnumSwitchMapping$0;

    static {
        int[] arr_v = new int[VelocityTracker1D.Strategy.values().length];
        try {
            arr_v[VelocityTracker1D.Strategy.Impulse.ordinal()] = 1;
        }
        catch(NoSuchFieldError unused_ex) {
        }
        try {
            arr_v[VelocityTracker1D.Strategy.Lsq2.ordinal()] = 2;
        }
        catch(NoSuchFieldError unused_ex) {
        }
        c.$EnumSwitchMapping$0 = arr_v;
    }
}

