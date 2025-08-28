package net.daum.android.cafe.util.setting;

import net.daum.android.cafe.v5.domain.model.PostImageSizeConfigModel;

public abstract class p {
    public static final int[] $EnumSwitchMapping$0;

    static {
        int[] arr_v = new int[PostImageSizeConfigModel.values().length];
        try {
            arr_v[PostImageSizeConfigModel.STANDARD.ordinal()] = 1;
        }
        catch(NoSuchFieldError unused_ex) {
        }
        try {
            arr_v[PostImageSizeConfigModel.ORIGIN.ordinal()] = 2;
        }
        catch(NoSuchFieldError unused_ex) {
        }
        p.$EnumSwitchMapping$0 = arr_v;
    }
}

