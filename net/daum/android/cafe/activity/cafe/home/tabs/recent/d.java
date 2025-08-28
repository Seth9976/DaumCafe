package net.daum.android.cafe.activity.cafe.home.tabs.recent;

import net.daum.android.cafe.activity.cafe.articlelist.InitLoadingStatus;
import net.daum.android.cafe.activity.cafe.articlelist.MoreLoadingStatus;

public abstract class d {
    public static final int[] $EnumSwitchMapping$0;
    public static final int[] $EnumSwitchMapping$1;

    static {
        int[] arr_v = new int[InitLoadingStatus.values().length];
        try {
            arr_v[InitLoadingStatus.FirstPage.ordinal()] = 1;
        }
        catch(NoSuchFieldError unused_ex) {
        }
        try {
            arr_v[InitLoadingStatus.NoticeDone.ordinal()] = 2;
        }
        catch(NoSuchFieldError unused_ex) {
        }
        try {
            arr_v[InitLoadingStatus.Done.ordinal()] = 3;
        }
        catch(NoSuchFieldError unused_ex) {
        }
        d.$EnumSwitchMapping$0 = arr_v;
        int[] arr_v1 = new int[MoreLoadingStatus.values().length];
        try {
            arr_v1[MoreLoadingStatus.Retry.ordinal()] = 1;
        }
        catch(NoSuchFieldError unused_ex) {
        }
        try {
            arr_v1[MoreLoadingStatus.HasMoreItem.ordinal()] = 2;
        }
        catch(NoSuchFieldError unused_ex) {
        }
        try {
            arr_v1[MoreLoadingStatus.Hide.ordinal()] = 3;
        }
        catch(NoSuchFieldError unused_ex) {
        }
        d.$EnumSwitchMapping$1 = arr_v1;
    }
}

