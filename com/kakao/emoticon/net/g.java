package com.kakao.emoticon.net;

import com.kakao.emoticon.auth.IdpType;

public abstract class g {
    public static final int[] $EnumSwitchMapping$0;

    static {
        int[] arr_v = new int[IdpType.values().length];
        g.$EnumSwitchMapping$0 = arr_v;
        arr_v[IdpType.DAUM.ordinal()] = 1;
        arr_v[IdpType.KAKAO_V1.ordinal()] = 2;
    }
}

