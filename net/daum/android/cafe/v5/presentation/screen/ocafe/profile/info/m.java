package net.daum.android.cafe.v5.presentation.screen.ocafe.profile.info;

import net.daum.android.cafe.v5.presentation.model.ProfileType;

public abstract class m {
    public static final int[] $EnumSwitchMapping$0;

    static {
        int[] arr_v = new int[ProfileType.values().length];
        try {
            arr_v[ProfileType.PUBLIC.ordinal()] = 1;
        }
        catch(NoSuchFieldError unused_ex) {
        }
        try {
            arr_v[ProfileType.CERTIFIED.ordinal()] = 2;
        }
        catch(NoSuchFieldError unused_ex) {
        }
        m.$EnumSwitchMapping$0 = arr_v;
    }
}

