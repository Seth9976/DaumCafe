package com.kakao.tv.player.player.source;

import com.kakao.tv.common.model.ContentType;
import kotlin.Metadata;

@Metadata(bv = {1, 0, 3}, k = 3, mv = {1, 4, 1})
public final class DefaultMediaSourceFactory.WhenMappings {
    public static final int[] $EnumSwitchMapping$0;

    static {
        int[] arr_v = new int[ContentType.values().length];
        DefaultMediaSourceFactory.WhenMappings.$EnumSwitchMapping$0 = arr_v;
        arr_v[ContentType.MP4.ordinal()] = 1;
        arr_v[ContentType.HLS.ordinal()] = 2;
        arr_v[ContentType.DASH.ordinal()] = 3;
    }
}

