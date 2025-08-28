package Ab;

import net.daum.android.cafe.activity.write.memo.constants.WriteContentType;

public abstract class n {
    public static final int[] a;

    static {
        int[] arr_v = new int[WriteContentType.values().length];
        n.a = arr_v;
        try {
            arr_v[WriteContentType.FILE.ordinal()] = 1;
        }
        catch(NoSuchFieldError unused_ex) {
        }
        try {
            n.a[WriteContentType.IMAGE.ordinal()] = 2;
        }
        catch(NoSuchFieldError unused_ex) {
        }
    }
}

