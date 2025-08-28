package qa;

import net.daum.android.cafe.activity.myfeed.subscribe.entity.SubscribeItemType;

public abstract class o {
    public static final int[] $EnumSwitchMapping$0;

    static {
        int[] arr_v = new int[SubscribeItemType.values().length];
        try {
            arr_v[SubscribeItemType.FEED_BOARD.ordinal()] = 1;
        }
        catch(NoSuchFieldError unused_ex) {
        }
        try {
            arr_v[SubscribeItemType.FEED_USER.ordinal()] = 2;
        }
        catch(NoSuchFieldError unused_ex) {
        }
        try {
            arr_v[SubscribeItemType.FEED_KEYWORD.ordinal()] = 3;
        }
        catch(NoSuchFieldError unused_ex) {
        }
        try {
            arr_v[SubscribeItemType.FEED_HOTARTICLE.ordinal()] = 4;
        }
        catch(NoSuchFieldError unused_ex) {
        }
        o.$EnumSwitchMapping$0 = arr_v;
    }
}

