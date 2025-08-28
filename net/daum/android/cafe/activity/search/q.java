package net.daum.android.cafe.activity.search;

public abstract class q {
    public static final int[] $EnumSwitchMapping$0;

    static {
        int[] arr_v = new int[SearchTarget.values().length];
        try {
            arr_v[SearchTarget.All.ordinal()] = 1;
        }
        catch(NoSuchFieldError unused_ex) {
        }
        try {
            arr_v[SearchTarget.Cafe.ordinal()] = 2;
        }
        catch(NoSuchFieldError unused_ex) {
        }
        try {
            arr_v[SearchTarget.Table.ordinal()] = 3;
        }
        catch(NoSuchFieldError unused_ex) {
        }
        q.$EnumSwitchMapping$0 = arr_v;
    }
}

