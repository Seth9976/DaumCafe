package net.daum.android.cafe.external.retrofit;

public abstract class h {
    public static final int[] $EnumSwitchMapping$0;

    static {
        int[] arr_v = new int[LoginStatus.values().length];
        try {
            arr_v[LoginStatus.NEED_LOGIN.ordinal()] = 1;
        }
        catch(NoSuchFieldError unused_ex) {
        }
        try {
            arr_v[LoginStatus.NOT_NEED_LOGIN.ordinal()] = 2;
        }
        catch(NoSuchFieldError unused_ex) {
        }
        h.$EnumSwitchMapping$0 = arr_v;
    }
}

