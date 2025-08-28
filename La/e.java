package la;

import net.daum.android.cafe.activity.myfeed.bookmark.Mode;

public abstract class e {
    public static final int[] $EnumSwitchMapping$0;

    static {
        int[] arr_v = new int[Mode.values().length];
        try {
            arr_v[Mode.List.ordinal()] = 1;
        }
        catch(NoSuchFieldError unused_ex) {
        }
        try {
            arr_v[Mode.Edit.ordinal()] = 2;
        }
        catch(NoSuchFieldError unused_ex) {
        }
        e.$EnumSwitchMapping$0 = arr_v;
    }
}

