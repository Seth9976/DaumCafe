package gb;

import net.daum.android.cafe.activity.select.fragment.adapter.viewholder.HolderType;

public abstract class n {
    public static final int[] a;

    static {
        int[] arr_v = new int[HolderType.values().length];
        n.a = arr_v;
        try {
            arr_v[HolderType.Header.ordinal()] = 1;
        }
        catch(NoSuchFieldError unused_ex) {
        }
        try {
            n.a[HolderType.CafeItem.ordinal()] = 2;
        }
        catch(NoSuchFieldError unused_ex) {
        }
    }
}

