package net.daum.android.cafe.activity.profile;

import net.daum.android.cafe.activity.profile.state.LoadingStatus;

public abstract class r {
    public static final int[] $EnumSwitchMapping$0;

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
            arr_v[LoadingStatus.LoadMoreError.ordinal()] = 3;
        }
        catch(NoSuchFieldError unused_ex) {
        }
        r.$EnumSwitchMapping$0 = arr_v;
    }
}

