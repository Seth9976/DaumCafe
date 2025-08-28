package v2;

import com.airbnb.lottie.model.layer.Layer.MatteType;

public abstract class w {
    public static final int[] a;

    static {
        int[] arr_v = new int[Layer.MatteType.values().length];
        w.a = arr_v;
        try {
            arr_v[Layer.MatteType.LUMA.ordinal()] = 1;
        }
        catch(NoSuchFieldError unused_ex) {
        }
        try {
            w.a[Layer.MatteType.LUMA_INVERTED.ordinal()] = 2;
        }
        catch(NoSuchFieldError unused_ex) {
        }
    }
}

