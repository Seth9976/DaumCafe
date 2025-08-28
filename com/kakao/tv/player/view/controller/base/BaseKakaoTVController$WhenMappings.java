package com.kakao.tv.player.view.controller.base;

import com.kakao.tv.common.model.KakaoTVEnums.ScreenMode;
import kotlin.Metadata;

@Metadata(bv = {1, 0, 3}, k = 3, mv = {1, 4, 1})
public final class BaseKakaoTVController.WhenMappings {
    public static final int[] $EnumSwitchMapping$0;

    static {
        int[] arr_v = new int[ScreenMode.values().length];
        BaseKakaoTVController.WhenMappings.$EnumSwitchMapping$0 = arr_v;
        arr_v[ScreenMode.MINI.ordinal()] = 1;
        arr_v[ScreenMode.NORMAL.ordinal()] = 2;
        arr_v[ScreenMode.FULL.ordinal()] = 3;
    }
}

