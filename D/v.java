package d;

import com.kakao.kandinsky.home.contract.HomeMenu;

public abstract class v {
    public static final int[] a;

    static {
        int[] arr_v = new int[HomeMenu.values().length];
        try {
            arr_v[HomeMenu.Reset.ordinal()] = 1;
        }
        catch(NoSuchFieldError unused_ex) {
        }
        v.a = arr_v;
    }
}

