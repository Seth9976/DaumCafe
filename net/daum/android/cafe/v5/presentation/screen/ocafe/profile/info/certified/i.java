package net.daum.android.cafe.v5.presentation.screen.ocafe.profile.info.certified;

import net.daum.android.cafe.v5.presentation.model.UserGender;

public abstract class i {
    public static final int[] $EnumSwitchMapping$0;

    static {
        int[] arr_v = new int[UserGender.values().length];
        try {
            arr_v[UserGender.Male.ordinal()] = 1;
        }
        catch(NoSuchFieldError unused_ex) {
        }
        try {
            arr_v[UserGender.Female.ordinal()] = 2;
        }
        catch(NoSuchFieldError unused_ex) {
        }
        i.$EnumSwitchMapping$0 = arr_v;
    }
}

