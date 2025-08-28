package net.daum.android.cafe.v5.presentation.screen.otable.details;

import net.daum.android.cafe.widget.cafelayout.navigationbar.NavigationButtonType;

public abstract class i {
    public static final int[] $EnumSwitchMapping$0;
    public static final int[] $EnumSwitchMapping$1;

    static {
        int[] arr_v = new int[NavigationButtonType.values().length];
        try {
            arr_v[NavigationButtonType.BACK.ordinal()] = 1;
        }
        catch(NoSuchFieldError unused_ex) {
        }
        try {
            arr_v[NavigationButtonType.FAVORITE.ordinal()] = 2;
        }
        catch(NoSuchFieldError unused_ex) {
        }
        i.$EnumSwitchMapping$0 = arr_v;
        int[] arr_v1 = new int[BottomInfoType.values().length];
        try {
            arr_v1[BottomInfoType.REPORT_INFO.ordinal()] = 1;
        }
        catch(NoSuchFieldError unused_ex) {
        }
        try {
            arr_v1[BottomInfoType.CLOSE_INFO.ordinal()] = 2;
        }
        catch(NoSuchFieldError unused_ex) {
        }
        i.$EnumSwitchMapping$1 = arr_v1;
    }
}

