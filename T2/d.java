package t2;

import com.airbnb.lottie.model.layer.Layer.MatteType;

public abstract class d {
    public static final int[] a;

    static {
        int[] arr_v = new int[Layer.MatteType.values().length];
        d.a = arr_v;
        try {
            arr_v[Layer.MatteType.ADD.ordinal()] = 1;
        }
        catch(NoSuchFieldError unused_ex) {
        }
        try {
            d.a[Layer.MatteType.INVERT.ordinal()] = 2;
        }
        catch(NoSuchFieldError unused_ex) {
        }
    }
}

