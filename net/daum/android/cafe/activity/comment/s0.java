package net.daum.android.cafe.activity.comment;

public abstract class s0 {
    public static final int[] $EnumSwitchMapping$0;

    static {
        int[] arr_v = new int[LoadType.values().length];
        try {
            arr_v[LoadType.Refresh.ordinal()] = 1;
        }
        catch(NoSuchFieldError unused_ex) {
        }
        try {
            arr_v[LoadType.Previous.ordinal()] = 2;
        }
        catch(NoSuchFieldError unused_ex) {
        }
        try {
            arr_v[LoadType.Next.ordinal()] = 3;
        }
        catch(NoSuchFieldError unused_ex) {
        }
        s0.$EnumSwitchMapping$0 = arr_v;
    }
}

