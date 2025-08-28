package com.kakao.tv.player.common.delegate;

import com.kakao.tv.common.model.KakaoTVEnums.ScreenMode;
import com.kakao.tv.common.model.katz.KatzPvtEvent.Type;
import kotlin.Metadata;

@Metadata(bv = {1, 0, 3}, k = 3, mv = {1, 4, 1})
public final class PvtTrackingDelegate.WhenMappings {
    public static final int[] $EnumSwitchMapping$0;
    public static final int[] $EnumSwitchMapping$1;

    static {
        int[] arr_v = new int[Type.values().length];
        PvtTrackingDelegate.WhenMappings.$EnumSwitchMapping$0 = arr_v;
        arr_v[Type.INTERVAL.ordinal()] = 1;
        arr_v[Type.RUNNING_TIME.ordinal()] = 2;
        arr_v[Type.OFFSET.ordinal()] = 3;
        int[] arr_v1 = new int[ScreenMode.values().length];
        PvtTrackingDelegate.WhenMappings.$EnumSwitchMapping$1 = arr_v1;
        arr_v1[ScreenMode.MINI.ordinal()] = 1;
        arr_v1[ScreenMode.NORMAL.ordinal()] = 2;
        arr_v1[ScreenMode.FULL.ordinal()] = 3;
    }
}

