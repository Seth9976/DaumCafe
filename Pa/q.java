package pa;

import net.daum.android.cafe.activity.myfeed.subscribe.entity.ThumbnailType;

public abstract class q {
    public static final int[] $EnumSwitchMapping$0;

    static {
        int[] arr_v = new int[ThumbnailType.values().length];
        try {
            arr_v[ThumbnailType.GIF.ordinal()] = 1;
        }
        catch(NoSuchFieldError unused_ex) {
        }
        try {
            arr_v[ThumbnailType.VIDEO.ordinal()] = 2;
        }
        catch(NoSuchFieldError unused_ex) {
        }
        q.$EnumSwitchMapping$0 = arr_v;
    }
}

