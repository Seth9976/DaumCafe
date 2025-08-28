package net.daum.android.cafe.activity.cafe.home.base;

public abstract class g {
    public static final int[] $EnumSwitchMapping$0;

    static {
        int[] arr_v = new int[CafeHomeEventType.values().length];
        try {
            arr_v[CafeHomeEventType.ReachLimitedHeartCount.ordinal()] = 1;
        }
        catch(NoSuchFieldError unused_ex) {
        }
        try {
            arr_v[CafeHomeEventType.Refresh.ordinal()] = 2;
        }
        catch(NoSuchFieldError unused_ex) {
        }
        try {
            arr_v[CafeHomeEventType.RefreshBannerAd.ordinal()] = 3;
        }
        catch(NoSuchFieldError unused_ex) {
        }
        try {
            arr_v[CafeHomeEventType.UnblockFailure.ordinal()] = 4;
        }
        catch(NoSuchFieldError unused_ex) {
        }
        g.$EnumSwitchMapping$0 = arr_v;
    }
}

