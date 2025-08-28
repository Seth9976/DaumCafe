package net.daum.android.cafe.v5.presentation.screen.otable.post;

import net.daum.android.cafe.v5.presentation.model.WriterSuspendStatus;

public abstract class o {
    public static final int[] $EnumSwitchMapping$0;

    static {
        int[] arr_v = new int[WriterSuspendStatus.values().length];
        try {
            arr_v[WriterSuspendStatus.SUSPENDED.ordinal()] = 1;
        }
        catch(NoSuchFieldError unused_ex) {
        }
        try {
            arr_v[WriterSuspendStatus.NORMAL.ordinal()] = 2;
        }
        catch(NoSuchFieldError unused_ex) {
        }
        o.$EnumSwitchMapping$0 = arr_v;
    }
}

