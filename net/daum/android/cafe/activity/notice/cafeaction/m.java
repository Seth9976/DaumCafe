package net.daum.android.cafe.activity.notice.cafeaction;

import net.daum.android.cafe.activity.notice.MyNoticeCafeActionSubTab;

public abstract class m {
    public static final int[] $EnumSwitchMapping$0;

    static {
        int[] arr_v = new int[MyNoticeCafeActionSubTab.values().length];
        try {
            arr_v[MyNoticeCafeActionSubTab.Action.ordinal()] = 1;
        }
        catch(NoSuchFieldError unused_ex) {
        }
        try {
            arr_v[MyNoticeCafeActionSubTab.NewComment.ordinal()] = 2;
        }
        catch(NoSuchFieldError unused_ex) {
        }
        m.$EnumSwitchMapping$0 = arr_v;
    }
}

