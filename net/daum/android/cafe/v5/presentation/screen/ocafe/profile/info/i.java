package net.daum.android.cafe.v5.presentation.screen.ocafe.profile.info;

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
            arr_v[NavigationButtonType.SHOW_ALL.ordinal()] = 2;
        }
        catch(NoSuchFieldError unused_ex) {
        }
        try {
            arr_v[NavigationButtonType.REPORT.ordinal()] = 3;
        }
        catch(NoSuchFieldError unused_ex) {
        }
        try {
            arr_v[NavigationButtonType.MENU.ordinal()] = 4;
        }
        catch(NoSuchFieldError unused_ex) {
        }
        i.$EnumSwitchMapping$0 = arr_v;
        int[] arr_v1 = new int[OcafeProfileTabType.values().length];
        try {
            arr_v1[OcafeProfileTabType.Post.ordinal()] = 1;
        }
        catch(NoSuchFieldError unused_ex) {
        }
        try {
            arr_v1[OcafeProfileTabType.Comment.ordinal()] = 2;
        }
        catch(NoSuchFieldError unused_ex) {
        }
        try {
            arr_v1[OcafeProfileTabType.Block.ordinal()] = 3;
        }
        catch(NoSuchFieldError unused_ex) {
        }
        try {
            arr_v1[OcafeProfileTabType.Created.ordinal()] = 4;
        }
        catch(NoSuchFieldError unused_ex) {
        }
        try {
            arr_v1[OcafeProfileTabType.Joined.ordinal()] = 5;
        }
        catch(NoSuchFieldError unused_ex) {
        }
        i.$EnumSwitchMapping$1 = arr_v1;
    }
}

