package g9;

import net.daum.android.cafe.activity.cafe.apply.ApplyListAdapter.Type;

public abstract class k {
    public static final int[] a;

    static {
        int[] arr_v = new int[ApplyListAdapter.Type.values().length];
        k.a = arr_v;
        try {
            arr_v[ApplyListAdapter.Type.ApplyHeader.ordinal()] = 1;
        }
        catch(NoSuchFieldError unused_ex) {
        }
        try {
            k.a[ApplyListAdapter.Type.ApplyItem.ordinal()] = 2;
        }
        catch(NoSuchFieldError unused_ex) {
        }
        try {
            k.a[ApplyListAdapter.Type.MoreLoading.ordinal()] = 3;
        }
        catch(NoSuchFieldError unused_ex) {
        }
    }
}

