package u2;

import com.airbnb.lottie.network.FileExtension;

public abstract class g {
    public static final int[] a;

    static {
        int[] arr_v = new int[FileExtension.values().length];
        g.a = arr_v;
        try {
            arr_v[FileExtension.ZIP.ordinal()] = 1;
        }
        catch(NoSuchFieldError unused_ex) {
        }
        try {
            g.a[FileExtension.GZIP.ordinal()] = 2;
        }
        catch(NoSuchFieldError unused_ex) {
        }
    }
}

