package com.kakao.tv.player.common.delegate;

import com.kakao.tv.player.utils.NetworkUtils.NetworkStatus;
import kotlin.Metadata;

@Metadata(bv = {1, 0, 3}, k = 3, mv = {1, 4, 1})
public final class QoeTrackingDelegate.WhenMappings {
    public static final int[] $EnumSwitchMapping$0;

    static {
        int[] arr_v = new int[NetworkStatus.values().length];
        QoeTrackingDelegate.WhenMappings.$EnumSwitchMapping$0 = arr_v;
        arr_v[NetworkStatus.WIFI.ordinal()] = 1;
        arr_v[NetworkStatus.MOBILE.ordinal()] = 2;
    }
}

