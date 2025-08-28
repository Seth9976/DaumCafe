package net.daum.android.cafe.v5.presentation.screen.otable.home;

import net.daum.android.cafe.widget.cafelayout.navigationbar.NavigationButtonType;

public abstract class j {
    public static final int[] $EnumSwitchMapping$0;

    static {
        int[] arr_v = new int[NavigationButtonType.values().length];
        try {
            arr_v[NavigationButtonType.BACK.ordinal()] = 1;
        }
        catch(NoSuchFieldError unused_ex) {
        }
        try {
            arr_v[NavigationButtonType.PROFILE.ordinal()] = 2;
        }
        catch(NoSuchFieldError unused_ex) {
        }
        try {
            arr_v[NavigationButtonType.MENU.ordinal()] = 3;
        }
        catch(NoSuchFieldError unused_ex) {
        }
        try {
            arr_v[NavigationButtonType.FAVORITE.ordinal()] = 4;
        }
        catch(NoSuchFieldError unused_ex) {
        }
        try {
            arr_v[NavigationButtonType.NOTICE.ordinal()] = 5;
        }
        catch(NoSuchFieldError unused_ex) {
        }
        j.$EnumSwitchMapping$0 = arr_v;
    }
}

