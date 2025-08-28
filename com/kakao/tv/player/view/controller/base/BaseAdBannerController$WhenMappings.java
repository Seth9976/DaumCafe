package com.kakao.tv.player.view.controller.base;

import com.kakao.tv.ad.model.ADBanner.Type;
import kotlin.Metadata;

@Metadata(bv = {1, 0, 3}, k = 3, mv = {1, 4, 1})
public final class BaseAdBannerController.WhenMappings {
    public static final int[] $EnumSwitchMapping$0;

    static {
        int[] arr_v = new int[Type.values().length];
        BaseAdBannerController.WhenMappings.$EnumSwitchMapping$0 = arr_v;
        arr_v[Type.MID_TEXT_BANNER.ordinal()] = 1;
        arr_v[Type.REMIND_BANNER.ordinal()] = 2;
    }
}

