package n2;

import com.airbnb.lottie.model.content.PolystarShape.Type;

public abstract class p {
    public static final int[] a;

    static {
        int[] arr_v = new int[PolystarShape.Type.values().length];
        p.a = arr_v;
        try {
            arr_v[PolystarShape.Type.STAR.ordinal()] = 1;
        }
        catch(NoSuchFieldError unused_ex) {
        }
        try {
            p.a[PolystarShape.Type.POLYGON.ordinal()] = 2;
        }
        catch(NoSuchFieldError unused_ex) {
        }
    }
}

