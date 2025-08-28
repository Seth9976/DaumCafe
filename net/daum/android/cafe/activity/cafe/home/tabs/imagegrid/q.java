package net.daum.android.cafe.activity.cafe.home.tabs.imagegrid;

import net.daum.android.cafe.activity.cafe.ArticleUpdateEventType;

public abstract class q {
    public static final int[] $EnumSwitchMapping$0;

    static {
        int[] arr_v = new int[ArticleUpdateEventType.values().length];
        try {
            arr_v[ArticleUpdateEventType.Update.ordinal()] = 1;
        }
        catch(NoSuchFieldError unused_ex) {
        }
        try {
            arr_v[ArticleUpdateEventType.Remove.ordinal()] = 2;
        }
        catch(NoSuchFieldError unused_ex) {
        }
        q.$EnumSwitchMapping$0 = arr_v;
    }
}

