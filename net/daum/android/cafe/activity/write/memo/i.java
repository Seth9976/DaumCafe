package net.daum.android.cafe.activity.write.memo;

import net.daum.android.cafe.activity.write.memo.constants.WriteContentType;

public abstract class i {
    public static final int[] $EnumSwitchMapping$0;

    static {
        int[] arr_v = new int[WriteContentType.values().length];
        try {
            arr_v[WriteContentType.TEXT.ordinal()] = 1;
        }
        catch(NoSuchFieldError unused_ex) {
        }
        try {
            arr_v[WriteContentType.IMAGE.ordinal()] = 2;
        }
        catch(NoSuchFieldError unused_ex) {
        }
        i.$EnumSwitchMapping$0 = arr_v;
    }
}

