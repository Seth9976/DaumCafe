package t2;

import com.airbnb.lottie.model.DocumentData.Justification;

public abstract class l {
    public static final int[] a;

    static {
        int[] arr_v = new int[DocumentData.Justification.values().length];
        l.a = arr_v;
        try {
            arr_v[DocumentData.Justification.LEFT_ALIGN.ordinal()] = 1;
        }
        catch(NoSuchFieldError unused_ex) {
        }
        try {
            l.a[DocumentData.Justification.RIGHT_ALIGN.ordinal()] = 2;
        }
        catch(NoSuchFieldError unused_ex) {
        }
        try {
            l.a[DocumentData.Justification.CENTER.ordinal()] = 3;
        }
        catch(NoSuchFieldError unused_ex) {
        }
    }
}

