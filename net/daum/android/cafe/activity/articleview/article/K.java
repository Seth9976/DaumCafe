package net.daum.android.cafe.activity.articleview.article;

import net.daum.android.cafe.widget.cafelayout.navigationbar.NavigationButtonType;

public abstract class k {
    public static final int[] $EnumSwitchMapping$0;

    static {
        int[] arr_v = new int[NavigationButtonType.values().length];
        try {
            arr_v[NavigationButtonType.BACK.ordinal()] = 1;
        }
        catch(NoSuchFieldError unused_ex) {
        }
        try {
            arr_v[NavigationButtonType.BOOKMARK.ordinal()] = 2;
        }
        catch(NoSuchFieldError unused_ex) {
        }
        try {
            arr_v[NavigationButtonType.CLOSE.ordinal()] = 3;
        }
        catch(NoSuchFieldError unused_ex) {
        }
        k.$EnumSwitchMapping$0 = arr_v;
    }
}

