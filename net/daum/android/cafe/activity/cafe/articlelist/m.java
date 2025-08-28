package net.daum.android.cafe.activity.cafe.articlelist;

import net.daum.android.cafe.widget.cafelayout.navigationbar.NavigationButtonType;

public abstract class m {
    public static final int[] $EnumSwitchMapping$0;
    public static final int[] $EnumSwitchMapping$1;
    public static final int[] $EnumSwitchMapping$2;
    public static final int[] $EnumSwitchMapping$3;

    static {
        int[] arr_v = new int[NavigationButtonType.values().length];
        try {
            arr_v[NavigationButtonType.BACK.ordinal()] = 1;
        }
        catch(NoSuchFieldError unused_ex) {
        }
        try {
            arr_v[NavigationButtonType.MENU.ordinal()] = 2;
        }
        catch(NoSuchFieldError unused_ex) {
        }
        try {
            arr_v[NavigationButtonType.NOTICE.ordinal()] = 3;
        }
        catch(NoSuchFieldError unused_ex) {
        }
        m.$EnumSwitchMapping$0 = arr_v;
        int[] arr_v1 = new int[InitLoadingStatus.values().length];
        try {
            arr_v1[InitLoadingStatus.FirstPage.ordinal()] = 1;
        }
        catch(NoSuchFieldError unused_ex) {
        }
        try {
            arr_v1[InitLoadingStatus.Done.ordinal()] = 2;
        }
        catch(NoSuchFieldError unused_ex) {
        }
        m.$EnumSwitchMapping$1 = arr_v1;
        int[] arr_v2 = new int[MoreLoadingStatus.values().length];
        try {
            arr_v2[MoreLoadingStatus.Retry.ordinal()] = 1;
        }
        catch(NoSuchFieldError unused_ex) {
        }
        try {
            arr_v2[MoreLoadingStatus.HasMoreItem.ordinal()] = 2;
        }
        catch(NoSuchFieldError unused_ex) {
        }
        try {
            arr_v2[MoreLoadingStatus.Hide.ordinal()] = 3;
        }
        catch(NoSuchFieldError unused_ex) {
        }
        m.$EnumSwitchMapping$2 = arr_v2;
        int[] arr_v3 = new int[ShowDialogEvent.values().length];
        try {
            arr_v3[ShowDialogEvent.NeedJoin.ordinal()] = 1;
        }
        catch(NoSuchFieldError unused_ex) {
        }
        try {
            arr_v3[ShowDialogEvent.KeywordNotiWithoutDialog.ordinal()] = 2;
        }
        catch(NoSuchFieldError unused_ex) {
        }
        try {
            arr_v3[ShowDialogEvent.SelectHotplyOrKeyWord.ordinal()] = 3;
        }
        catch(NoSuchFieldError unused_ex) {
        }
        m.$EnumSwitchMapping$3 = arr_v3;
    }
}

