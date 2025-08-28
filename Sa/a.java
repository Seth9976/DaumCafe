package sa;

import net.daum.android.cafe.activity.myfeed.subscribe.entity.SubscribeItemType;

public abstract class a {
    public static final int[] $EnumSwitchMapping$0;

    static {
        int[] arr_v = new int[SubscribeItemType.values().length];
        try {
            arr_v[SubscribeItemType.AD.ordinal()] = 1;
        }
        catch(NoSuchFieldError unused_ex) {
        }
        try {
            arr_v[SubscribeItemType.POPULAR_ARTICLE.ordinal()] = 2;
        }
        catch(NoSuchFieldError unused_ex) {
        }
        a.$EnumSwitchMapping$0 = arr_v;
    }
}

