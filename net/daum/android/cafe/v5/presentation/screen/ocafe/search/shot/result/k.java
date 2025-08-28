package net.daum.android.cafe.v5.presentation.screen.ocafe.search.shot.result;

import net.daum.android.cafe.v5.domain.model.OcafeSearchShotResultOrder;

public abstract class k {
    public static final int[] $EnumSwitchMapping$0;

    static {
        int[] arr_v = new int[OcafeSearchShotResultOrder.values().length];
        try {
            arr_v[OcafeSearchShotResultOrder.RECENCY.ordinal()] = 1;
        }
        catch(NoSuchFieldError unused_ex) {
        }
        try {
            arr_v[OcafeSearchShotResultOrder.COMMENT.ordinal()] = 2;
        }
        catch(NoSuchFieldError unused_ex) {
        }
        try {
            arr_v[OcafeSearchShotResultOrder.RECOMMEND.ordinal()] = 3;
        }
        catch(NoSuchFieldError unused_ex) {
        }
        k.$EnumSwitchMapping$0 = arr_v;
    }
}

