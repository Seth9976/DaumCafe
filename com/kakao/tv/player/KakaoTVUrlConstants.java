package com.kakao.tv.player;

import kotlin.Metadata;

@Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000E\n\u0002\b\b\bÀ\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002R\u000E\u0010\u0003\u001A\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000E\u0010\u0005\u001A\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000E\u0010\u0006\u001A\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000E\u0010\u0007\u001A\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000E\u0010\b\u001A\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000E\u0010\t\u001A\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000E\u0010\n\u001A\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000E\u0010\u000B\u001A\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000¨\u0006\f"}, d2 = {"Lcom/kakao/tv/player/KakaoTVUrlConstants;", "", "()V", "KAKAOTV_PROFILE_IMAGE_URL", "", "KAKAOTV_THUMBNAIL_NO_IMAGE_URL", "KAKAO_POLICY_RIGHT_URL", "MARKET_URL", "MARKET_URL_2", "PATH_REPORT_CLIPLINK_URL", "PATH_REPORT_LIVELINK_URL", "URL_THUMBNAILFARM", "kakaotv-player-release"}, k = 1, mv = {1, 4, 1})
public final class KakaoTVUrlConstants {
    public static final KakaoTVUrlConstants INSTANCE = null;
    public static final String KAKAOTV_PROFILE_IMAGE_URL = "http://t1.daumcdn.net/kakaotv/2016/common/profile/%s";
    public static final String KAKAOTV_THUMBNAIL_NO_IMAGE_URL = "https://thumb.kakaocdn.net/dn/live_static/default/thumbnail.png";
    public static final String KAKAO_POLICY_RIGHT_URL = "http://www.kakao.com/policy/right";
    public static final String MARKET_URL = "market://details?id=%s";
    public static final String MARKET_URL_2 = "https://play.google.com/store/apps/details?id=%s";
    public static final String PATH_REPORT_CLIPLINK_URL = "/mweb/report?type=clipLink&id=%s";
    public static final String PATH_REPORT_LIVELINK_URL = "/mweb/report?type=liveLink&id=%s";
    public static final String URL_THUMBNAILFARM = "https://img1.daumcdn.net/thumb/%s/";

    static {
        KakaoTVUrlConstants.INSTANCE = new KakaoTVUrlConstants();
    }

    private KakaoTVUrlConstants() {
        super();
    }
}

