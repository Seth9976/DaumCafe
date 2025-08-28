package com.kakao.tv.player.common.constants;

import kotlin.Metadata;

@Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000E\n\u0002\b\u000E\bÆ\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002R\u000E\u0010\u0003\u001A\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000E\u0010\u0005\u001A\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000E\u0010\u0006\u001A\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000E\u0010\u0007\u001A\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000E\u0010\b\u001A\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000E\u0010\t\u001A\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000E\u0010\n\u001A\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000E\u0010\u000B\u001A\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000E\u0010\f\u001A\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000E\u0010\r\u001A\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000E\u0010\u000E\u001A\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000E\u0010\u000F\u001A\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000E\u0010\u0010\u001A\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000E\u0010\u0011\u001A\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000¨\u0006\u0012"}, d2 = {"Lcom/kakao/tv/player/common/constants/TiaraConstants;", "", "()V", "ACTION_NAME_CLICK_DEFAULT", "", "ACTION_NAME_CLICK_FINISHED", "ACTION_NAME_CLICK_ORIGINAL", "CLICK_LAYER1_DEFAULT_RECOMMEND_VIDEO", "CLICK_LAYER1_FINISHED_RECOMMEND_VIDEO", "CLICK_LAYER1_ORIGINAL_RECOMMEND_VIDEO", "PAGE_ACTION_NAME_DEFAULT", "PAGE_ACTION_NAME_FINISHED", "PAGE_ACTION_NAME_ORIGINAL", "PAGE_NAME_DEFAULT", "PAGE_NAME_FINISHED", "PAGE_NAME_ORIGINAL", "SECTION_NAME_PLAYER_SDK", "UNDEFINED_NAME", "kakaotv-player-release"}, k = 1, mv = {1, 4, 1})
public final class TiaraConstants {
    public static final String ACTION_NAME_CLICK_DEFAULT = "디폴트 전용 뷰어 > 추천 리스트 클릭";
    public static final String ACTION_NAME_CLICK_FINISHED = "노멀 뷰어 종료뷰 > 추천 리스트 클릭";
    public static final String ACTION_NAME_CLICK_ORIGINAL = "오리지널 전용 뷰어 > 추천 리스트 클릭";
    public static final String CLICK_LAYER1_DEFAULT_RECOMMEND_VIDEO = "recommend_video";
    public static final String CLICK_LAYER1_FINISHED_RECOMMEND_VIDEO = "recommend_video";
    public static final String CLICK_LAYER1_ORIGINAL_RECOMMEND_VIDEO = "recommend_video";
    public static final TiaraConstants INSTANCE = null;
    public static final String PAGE_ACTION_NAME_DEFAULT = "플레이어 디폴트 전용 뷰어 조회";
    public static final String PAGE_ACTION_NAME_FINISHED = "플레이어 종료뷰 전용 뷰어 조회";
    public static final String PAGE_ACTION_NAME_ORIGINAL = "플레이어 오리지널 전용 뷰어 조회";
    public static final String PAGE_NAME_DEFAULT = "player_default";
    public static final String PAGE_NAME_FINISHED = "player_finished";
    public static final String PAGE_NAME_ORIGINAL = "player_original";
    public static final String SECTION_NAME_PLAYER_SDK = "player_sdk";
    public static final String UNDEFINED_NAME = "undefined";

    static {
        TiaraConstants.INSTANCE = new TiaraConstants();
    }

    private TiaraConstants() {
        super();
    }
}

