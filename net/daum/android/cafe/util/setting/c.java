package net.daum.android.cafe.util.setting;

public abstract class c {
    public static final int[] $EnumSwitchMapping$0;

    static {
        int[] arr_v = new int[InsertPolicy.values().length];
        try {
            arr_v[InsertPolicy.FAILURE_ON_LIMIT.ordinal()] = 1;
        }
        catch(NoSuchFieldError unused_ex) {
        }
        try {
            arr_v[InsertPolicy.DROP_OLDEST.ordinal()] = 2;
        }
        catch(NoSuchFieldError unused_ex) {
        }
        try {
            arr_v[InsertPolicy.DROP_LATEST.ordinal()] = 3;
        }
        catch(NoSuchFieldError unused_ex) {
        }
        c.$EnumSwitchMapping$0 = arr_v;
    }
}

