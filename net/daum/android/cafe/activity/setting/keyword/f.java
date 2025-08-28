package net.daum.android.cafe.activity.setting.keyword;

import net.daum.android.cafe.activity.setting.keyword.entity.ToastType;
import net.daum.android.cafe.activity.setting.keyword.state.LoadingState;

public abstract class f {
    public static final int[] $EnumSwitchMapping$0;
    public static final int[] $EnumSwitchMapping$1;

    static {
        int[] arr_v = new int[LoadingState.values().length];
        try {
            arr_v[LoadingState.IDLE.ordinal()] = 1;
        }
        catch(NoSuchFieldError unused_ex) {
        }
        try {
            arr_v[LoadingState.LOAD.ordinal()] = 2;
        }
        catch(NoSuchFieldError unused_ex) {
        }
        f.$EnumSwitchMapping$0 = arr_v;
        int[] arr_v1 = new int[ToastType.values().length];
        try {
            arr_v1[ToastType.KEYWORD_NOTIFICATION_ON_SUCCEED.ordinal()] = 1;
        }
        catch(NoSuchFieldError unused_ex) {
        }
        try {
            arr_v1[ToastType.KEYWORD_NOTIFICATION_OFF_SUCCEED.ordinal()] = 2;
        }
        catch(NoSuchFieldError unused_ex) {
        }
        f.$EnumSwitchMapping$1 = arr_v1;
    }
}

