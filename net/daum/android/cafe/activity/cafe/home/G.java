package net.daum.android.cafe.activity.cafe.home;

import net.daum.android.cafe.exception.ExceptionCode;

public abstract class g {
    public static final int[] $EnumSwitchMapping$0;

    static {
        int[] arr_v = new int[ExceptionCode.values().length];
        try {
            arr_v[ExceptionCode.MCAFE_MEMBER_EXIT_SAMEDAY_JOINFAIL.ordinal()] = 1;
        }
        catch(NoSuchFieldError unused_ex) {
        }
        try {
            arr_v[ExceptionCode.MCAFE_MEMBER_EXIT_SELF_NOEXITFOUNDER.ordinal()] = 2;
        }
        catch(NoSuchFieldError unused_ex) {
        }
        g.$EnumSwitchMapping$0 = arr_v;
    }
}

