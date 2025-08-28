package com.kakao.tv.ad.common;

import kotlin.Metadata;

@Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000E\n\u0002\b\u0005\bÆ\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002R\u000E\u0010\u0003\u001A\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000E\u0010\u0005\u001A\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000E\u0010\u0006\u001A\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000E\u0010\u0007\u001A\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000E\u0010\b\u001A\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000¨\u0006\t"}, d2 = {"Lcom/kakao/tv/ad/common/Constants;", "", "()V", "KTV_AD_SOURCE_TYPE", "", "KTV_AD_VAST_CONTENT_PLAY_HEAD", "KTV_AD_VAST_MIN_PLAYTIME", "KTV_AD_VAST_PLAYTIME", "KTV_AD_VAST_SEEK_FROM", "kakaotv-ad-release"}, k = 1, mv = {1, 4, 1})
public final class Constants {
    public static final Constants INSTANCE = null;
    public static final String KTV_AD_SOURCE_TYPE = "source";
    public static final String KTV_AD_VAST_CONTENT_PLAY_HEAD = "[CONTENTPLAYHEAD]";
    public static final String KTV_AD_VAST_MIN_PLAYTIME = "minPlaytime";
    public static final String KTV_AD_VAST_PLAYTIME = "[PLAYTIME]";
    public static final String KTV_AD_VAST_SEEK_FROM = "[SEEKFROM]";

    static {
        Constants.INSTANCE = new Constants();
    }

    private Constants() {
        super();
    }
}

