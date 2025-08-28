package ta;

import net.daum.android.cafe.activity.myfeed.subscribe.entity.FeedItemType;

public abstract class b {
    public static final int[] $EnumSwitchMapping$0;

    static {
        int[] arr_v = new int[FeedItemType.values().length];
        try {
            arr_v[FeedItemType.HOTPLE.ordinal()] = 1;
        }
        catch(NoSuchFieldError unused_ex) {
        }
        try {
            arr_v[FeedItemType.BOARD.ordinal()] = 2;
        }
        catch(NoSuchFieldError unused_ex) {
        }
        try {
            arr_v[FeedItemType.FRIEND.ordinal()] = 3;
        }
        catch(NoSuchFieldError unused_ex) {
        }
        b.$EnumSwitchMapping$0 = arr_v;
    }
}

