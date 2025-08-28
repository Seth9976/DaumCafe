package net.daum.android.cafe.v5.presentation.screen.ocafe.profile.imageviewer;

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
            arr_v[NavigationButtonType.DOWNLOAD.ordinal()] = 2;
        }
        catch(NoSuchFieldError unused_ex) {
        }
        j.$EnumSwitchMapping$0 = arr_v;
    }
}

