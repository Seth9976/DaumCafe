package com.kakao.tv.player.view;

import com.kakao.tv.common.model.KakaoTVEnums.ScreenMode;
import com.kakao.tv.player.listener.LogListener.ActionCode;
import com.kakao.tv.player.models.enums.VideoType;
import com.kakao.tv.player.view.models.AlertType;
import com.kakao.tv.player.view.viewmodels.KTVVideoRatingViewModel.ViewState;
import kotlin.Metadata;

@Metadata(bv = {1, 0, 3}, k = 3, mv = {1, 4, 1})
public final class KakaoTVPlayerView.WhenMappings {
    public static final int[] $EnumSwitchMapping$0;
    public static final int[] $EnumSwitchMapping$1;
    public static final int[] $EnumSwitchMapping$2;
    public static final int[] $EnumSwitchMapping$3;
    public static final int[] $EnumSwitchMapping$4;
    public static final int[] $EnumSwitchMapping$5;
    public static final int[] $EnumSwitchMapping$6;
    public static final int[] $EnumSwitchMapping$7;

    static {
        int[] arr_v = new int[ScreenMode.values().length];
        KakaoTVPlayerView.WhenMappings.$EnumSwitchMapping$0 = arr_v;
        arr_v[ScreenMode.MINI.ordinal()] = 1;
        int[] arr_v1 = new int[ViewState.values().length];
        KakaoTVPlayerView.WhenMappings.$EnumSwitchMapping$1 = arr_v1;
        arr_v1[ViewState.SHOW.ordinal()] = 1;
        arr_v1[ViewState.DISAPPEAR.ordinal()] = 2;
        arr_v1[ViewState.HIDE.ordinal()] = 3;
        int[] arr_v2 = new int[VideoType.values().length];
        KakaoTVPlayerView.WhenMappings.$EnumSwitchMapping$2 = arr_v2;
        arr_v2[VideoType.LIVE.ordinal()] = 1;
        arr_v2[VideoType.VOD.ordinal()] = 2;
        arr_v2[VideoType.INVALID.ordinal()] = 3;
        int[] arr_v3 = new int[AlertType.values().length];
        KakaoTVPlayerView.WhenMappings.$EnumSwitchMapping$3 = arr_v3;
        arr_v3[AlertType.PASSWORD_LIVE.ordinal()] = 1;
        arr_v3[AlertType.TVING_TV.ordinal()] = 2;
        int[] arr_v4 = new int[ScreenMode.values().length];
        KakaoTVPlayerView.WhenMappings.$EnumSwitchMapping$4 = arr_v4;
        arr_v4[ScreenMode.FULL.ordinal()] = 1;
        arr_v4[ScreenMode.NORMAL.ordinal()] = 2;
        arr_v4[ScreenMode.MINI.ordinal()] = 3;
        int[] arr_v5 = new int[ScreenMode.values().length];
        KakaoTVPlayerView.WhenMappings.$EnumSwitchMapping$5 = arr_v5;
        arr_v5[ScreenMode.MINI.ordinal()] = 1;
        arr_v5[ScreenMode.NORMAL.ordinal()] = 2;
        arr_v5[ScreenMode.FULL.ordinal()] = 3;
        int[] arr_v6 = new int[ActionCode.values().length];
        KakaoTVPlayerView.WhenMappings.$EnumSwitchMapping$6 = arr_v6;
        arr_v6[ActionCode.PLAY_START.ordinal()] = 1;
        arr_v6[ActionCode.CLICK_RELATED_CLIP.ordinal()] = 2;
        arr_v6[ActionCode.CLICK_REPLAY.ordinal()] = 3;
        arr_v6[ActionCode.CLICK_TITLE.ordinal()] = 4;
        arr_v6[ActionCode.PLAY_TIME.ordinal()] = 5;
        int[] arr_v7 = new int[ScreenMode.values().length];
        KakaoTVPlayerView.WhenMappings.$EnumSwitchMapping$7 = arr_v7;
        arr_v7[ScreenMode.MINI.ordinal()] = 1;
        arr_v7[ScreenMode.NORMAL.ordinal()] = 2;
        arr_v7[ScreenMode.FULL.ordinal()] = 3;
    }
}

