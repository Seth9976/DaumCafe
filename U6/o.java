package U6;

import com.kakao.emoticon.ui.KeyboardEmoticonManager.ShowType;

public abstract class o {
    public static final int[] a;

    static {
        int[] arr_v = new int[KeyboardEmoticonManager.ShowType.values().length];
        o.a = arr_v;
        try {
            arr_v[KeyboardEmoticonManager.ShowType.POPUP.ordinal()] = 1;
        }
        catch(NoSuchFieldError unused_ex) {
        }
        try {
            o.a[KeyboardEmoticonManager.ShowType.ADD_VIEW.ordinal()] = 2;
        }
        catch(NoSuchFieldError unused_ex) {
        }
        try {
            o.a[KeyboardEmoticonManager.ShowType.DEFAULT.ordinal()] = 3;
        }
        catch(NoSuchFieldError unused_ex) {
        }
    }
}

