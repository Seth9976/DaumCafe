package rb;

import net.daum.android.cafe.activity.webbrowser.WebBrowserType;

public abstract class i {
    public static final int[] $EnumSwitchMapping$0;

    static {
        int[] arr_v = new int[WebBrowserType.values().length];
        try {
            arr_v[WebBrowserType.NotOpenToday.ordinal()] = 1;
        }
        catch(NoSuchFieldError unused_ex) {
        }
        try {
            arr_v[WebBrowserType.NotOpenForever.ordinal()] = 2;
        }
        catch(NoSuchFieldError unused_ex) {
        }
        i.$EnumSwitchMapping$0 = arr_v;
    }
}

