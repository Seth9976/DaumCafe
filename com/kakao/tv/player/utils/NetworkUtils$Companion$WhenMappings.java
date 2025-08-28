package com.kakao.tv.player.utils;

import kotlin.Metadata;

@Metadata(bv = {1, 0, 3}, k = 3, mv = {1, 4, 1})
public final class NetworkUtils.Companion.WhenMappings {
    public static final int[] $EnumSwitchMapping$0;

    static {
        int[] arr_v = new int[NetworkStatus.values().length];
        NetworkUtils.Companion.WhenMappings.$EnumSwitchMapping$0 = arr_v;
        arr_v[NetworkStatus.WIFI.ordinal()] = 1;
        arr_v[NetworkStatus.MOBILE.ordinal()] = 2;
    }
}

