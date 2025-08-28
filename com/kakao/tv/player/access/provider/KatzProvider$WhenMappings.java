package com.kakao.tv.player.access.provider;

import com.kakao.tv.player.models.enums.VideoType;
import kotlin.Metadata;

@Metadata(bv = {1, 0, 3}, k = 3, mv = {1, 4, 1})
public final class KatzProvider.WhenMappings {
    public static final int[] $EnumSwitchMapping$0;
    public static final int[] $EnumSwitchMapping$1;
    public static final int[] $EnumSwitchMapping$2;
    public static final int[] $EnumSwitchMapping$3;

    static {
        int[] arr_v = new int[VideoType.values().length];
        KatzProvider.WhenMappings.$EnumSwitchMapping$0 = arr_v;
        arr_v[VideoType.VOD.ordinal()] = 1;
        arr_v[VideoType.LIVE.ordinal()] = 2;
        int[] arr_v1 = new int[VideoType.values().length];
        KatzProvider.WhenMappings.$EnumSwitchMapping$1 = arr_v1;
        arr_v1[VideoType.VOD.ordinal()] = 1;
        arr_v1[VideoType.LIVE.ordinal()] = 2;
        int[] arr_v2 = new int[VideoType.values().length];
        KatzProvider.WhenMappings.$EnumSwitchMapping$2 = arr_v2;
        arr_v2[VideoType.VOD.ordinal()] = 1;
        arr_v2[VideoType.LIVE.ordinal()] = 2;
        int[] arr_v3 = new int[VideoType.values().length];
        KatzProvider.WhenMappings.$EnumSwitchMapping$3 = arr_v3;
        arr_v3[VideoType.VOD.ordinal()] = 1;
        arr_v3[VideoType.LIVE.ordinal()] = 2;
        arr_v3[VideoType.INVALID.ordinal()] = 3;
    }
}

