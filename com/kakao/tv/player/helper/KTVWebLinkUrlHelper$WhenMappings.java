package com.kakao.tv.player.helper;

import com.kakao.tv.player.models.enums.VideoType;
import kotlin.Metadata;

@Metadata(bv = {1, 0, 3}, k = 3, mv = {1, 4, 1})
public final class KTVWebLinkUrlHelper.WhenMappings {
    public static final int[] $EnumSwitchMapping$0;

    static {
        int[] arr_v = new int[VideoType.values().length];
        KTVWebLinkUrlHelper.WhenMappings.$EnumSwitchMapping$0 = arr_v;
        arr_v[VideoType.LIVE.ordinal()] = 1;
        arr_v[VideoType.VOD.ordinal()] = 2;
    }
}

