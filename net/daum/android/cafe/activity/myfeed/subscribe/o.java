package net.daum.android.cafe.activity.myfeed.subscribe;

import net.daum.android.cafe.activity.myfeed.state.LoadingStatus;
import net.daum.android.cafe.activity.myfeed.subscribe.entity.ToastType;

public abstract class o {
    public static final int[] $EnumSwitchMapping$0;
    public static final int[] $EnumSwitchMapping$1;

    static {
        int[] arr_v = new int[LoadingStatus.values().length];
        try {
            arr_v[LoadingStatus.Idle.ordinal()] = 1;
        }
        catch(NoSuchFieldError unused_ex) {
        }
        try {
            arr_v[LoadingStatus.LoadInitError.ordinal()] = 2;
        }
        catch(NoSuchFieldError unused_ex) {
        }
        try {
            arr_v[LoadingStatus.LoadInit.ordinal()] = 3;
        }
        catch(NoSuchFieldError unused_ex) {
        }
        try {
            arr_v[LoadingStatus.LoadMore.ordinal()] = 4;
        }
        catch(NoSuchFieldError unused_ex) {
        }
        try {
            arr_v[LoadingStatus.LoadMoreError.ordinal()] = 5;
        }
        catch(NoSuchFieldError unused_ex) {
        }
        o.$EnumSwitchMapping$0 = arr_v;
        int[] arr_v1 = new int[ToastType.values().length];
        try {
            arr_v1[ToastType.DELETE_ERROR.ordinal()] = 1;
        }
        catch(NoSuchFieldError unused_ex) {
        }
        try {
            arr_v1[ToastType.UNSUBSCRIBE_SUCCESS.ordinal()] = 2;
        }
        catch(NoSuchFieldError unused_ex) {
        }
        try {
            arr_v1[ToastType.UNSUBSCRIBE_ERROR.ordinal()] = 3;
        }
        catch(NoSuchFieldError unused_ex) {
        }
        try {
            arr_v1[ToastType.UNSUBSCRIBE_BLOCKED_FRIEND_ERROR.ordinal()] = 4;
        }
        catch(NoSuchFieldError unused_ex) {
        }
        o.$EnumSwitchMapping$1 = arr_v1;
    }
}

