package com.kakao.tv.player.utils;

import com.kakao.tv.player.models.enums.VideoType;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import kotlin.Metadata;
import kotlin.jvm.internal.A;
import kotlin.text.T;

@Metadata(bv = {1, 0, 3}, d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000E\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000B\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\bÆ\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u0014\u0010\f\u001A\u0004\u0018\u00010\r2\b\u0010\u000E\u001A\u0004\u0018\u00010\rH\u0007J\u0014\u0010\u000F\u001A\u0004\u0018\u00010\r2\b\u0010\u000E\u001A\u0004\u0018\u00010\rH\u0007J\u0012\u0010\u0010\u001A\u00020\u00112\b\u0010\u000E\u001A\u0004\u0018\u00010\rH\u0007J\u0014\u0010\u0012\u001A\u0004\u0018\u00010\r2\b\u0010\u000E\u001A\u0004\u0018\u00010\rH\u0007J\u0012\u0010\u0013\u001A\u00020\u00142\b\u0010\u000E\u001A\u0004\u0018\u00010\rH\u0007J\u0012\u0010\u0015\u001A\u00020\u00142\b\u0010\u000E\u001A\u0004\u0018\u00010\rH\u0007J\u0012\u0010\u0016\u001A\u00020\u00142\b\u0010\u000E\u001A\u0004\u0018\u00010\rH\u0007J\f\u0010\u0017\u001A\u00020\u0014*\u00020\u0018H\u0002J\f\u0010\u0019\u001A\u00020\u0014*\u00020\rH\u0002J\f\u0010\u001A\u001A\u00020\u0014*\u00020\u0018H\u0002J\f\u0010\u001B\u001A\u00020\u0018*\u00020\rH\u0002R\u000E\u0010\u0003\u001A\u00020\u0004X\u0082T¢\u0006\u0002\n\u0000R\u000E\u0010\u0005\u001A\u00020\u0004X\u0082T¢\u0006\u0002\n\u0000R\u000E\u0010\u0006\u001A\u00020\u0004X\u0082T¢\u0006\u0002\n\u0000R\u000E\u0010\u0007\u001A\u00020\u0004X\u0082T¢\u0006\u0002\n\u0000R\u0016\u0010\b\u001A\n \n*\u0004\u0018\u00010\t0\tX\u0082\u0004¢\u0006\u0002\n\u0000R\u0016\u0010\u000B\u001A\n \n*\u0004\u0018\u00010\t0\tX\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u001C"}, d2 = {"Lcom/kakao/tv/player/utils/KakaoTVLinkifyUtils;", "", "()V", "GROUP_LINK_ID", "", "GROUP_LINK_LONG_TYPE", "GROUP_LINK_SHORT_TYPE", "GROUP_TAG", "PATTERN_KTV_URL", "Ljava/util/regex/Pattern;", "kotlin.jvm.PlatformType", "PATTERN_NUMBER", "getLiveKey", "", "url", "getVideoKey", "getVideoType", "Lcom/kakao/tv/player/models/enums/VideoType;", "getVodKey", "isLiveUrl", "", "isVideoUrl", "isVodUrl", "isLiveMatcher", "Ljava/util/regex/Matcher;", "isNotNumber", "isVodMatcher", "toMatcherWithoutQuery", "kakaotv-player-release"}, k = 1, mv = {1, 4, 1})
public final class KakaoTVLinkifyUtils {
    private static final int GROUP_LINK_ID = 6;
    private static final int GROUP_LINK_LONG_TYPE = 5;
    private static final int GROUP_LINK_SHORT_TYPE = 4;
    private static final int GROUP_TAG = 7;
    public static final KakaoTVLinkifyUtils INSTANCE;
    private static final Pattern PATTERN_KTV_URL;
    private static final Pattern PATTERN_NUMBER;

    static {
        KakaoTVLinkifyUtils.INSTANCE = new KakaoTVLinkifyUtils();
        KakaoTVLinkifyUtils.PATTERN_KTV_URL = Pattern.compile("^(https?://)?(\\w+-)?tv(.\\w+)?.kakao.com/(channel/\\d+/(live|clip)link|[lv])/(\\w+(@now|@my)?)(#.+)?$", 10);
        KakaoTVLinkifyUtils.PATTERN_NUMBER = Pattern.compile("^\\d+$", 10);
    }

    private KakaoTVLinkifyUtils() {
        super();
    }

    public static final String getLiveKey(String s) {
        if(s != null) {
            KakaoTVLinkifyUtils kakaoTVLinkifyUtils0 = KakaoTVLinkifyUtils.INSTANCE;
            Matcher matcher0 = kakaoTVLinkifyUtils0.toMatcherWithoutQuery(s);
            if(matcher0.find() && kakaoTVLinkifyUtils0.isLiveMatcher(matcher0)) {
                String s1 = matcher0.group(6);
                if(s1 == null) {
                    s1 = "";
                }
                String s2 = matcher0.group(7);
                return !kakaoTVLinkifyUtils0.isNotNumber(s1) || s2 != null && s2.length() != 0 ? s1 : s1 + "@now";
            }
        }
        return null;
    }

    public static final String getVideoKey(String s) {
        if(s != null) {
            switch(KakaoTVLinkifyUtils.WhenMappings.$EnumSwitchMapping$0[KakaoTVLinkifyUtils.getVideoType(s).ordinal()]) {
                case 1: {
                    return KakaoTVLinkifyUtils.getVodKey(s);
                }
                case 2: {
                    return KakaoTVLinkifyUtils.getLiveKey(s);
                }
                default: {
                    return null;
                }
            }
        }
        return null;
    }

    public static final VideoType getVideoType(String s) {
        if(KakaoTVLinkifyUtils.isVodUrl(s)) {
            return VideoType.VOD;
        }
        return KakaoTVLinkifyUtils.isLiveUrl(s) ? VideoType.LIVE : VideoType.INVALID;
    }

    public static final String getVodKey(String s) {
        if(s != null) {
            KakaoTVLinkifyUtils kakaoTVLinkifyUtils0 = KakaoTVLinkifyUtils.INSTANCE;
            Matcher matcher0 = kakaoTVLinkifyUtils0.toMatcherWithoutQuery(s);
            if(matcher0.find() && kakaoTVLinkifyUtils0.isVodMatcher(matcher0)) {
                String s1 = matcher0.group(6);
                if(s1 == null) {
                    s1 = "";
                }
                String s2 = matcher0.group(7);
                return !kakaoTVLinkifyUtils0.isNotNumber(s1) || s2 != null && s2.length() != 0 ? s1 : s1 + "@my";
            }
        }
        return null;
    }

    // 去混淆评级： 低(20)
    private final boolean isLiveMatcher(Matcher matcher0) {
        return A.areEqual("l", matcher0.group(4)) || A.areEqual("live", matcher0.group(5));
    }

    public static final boolean isLiveUrl(String s) {
        if(s != null) {
            Matcher matcher0 = KakaoTVLinkifyUtils.INSTANCE.toMatcherWithoutQuery(s);
            return matcher0.find() && KakaoTVLinkifyUtils.INSTANCE.isLiveMatcher(matcher0);
        }
        return false;
    }

    private final boolean isNotNumber(String s) {
        return !KakaoTVLinkifyUtils.PATTERN_NUMBER.matcher(s).find();
    }

    public static final boolean isVideoUrl(String s) {
        return s == null ? false : KakaoTVLinkifyUtils.INSTANCE.toMatcherWithoutQuery(s).matches();
    }

    // 去混淆评级： 低(20)
    private final boolean isVodMatcher(Matcher matcher0) {
        return A.areEqual("v", matcher0.group(4)) || A.areEqual("clip", matcher0.group(5));
    }

    public static final boolean isVodUrl(String s) {
        if(s != null) {
            Matcher matcher0 = KakaoTVLinkifyUtils.INSTANCE.toMatcherWithoutQuery(s);
            return matcher0.find() && KakaoTVLinkifyUtils.INSTANCE.isVodMatcher(matcher0);
        }
        return false;
    }

    private final Matcher toMatcherWithoutQuery(String s) {
        Matcher matcher0;
        int v = T.lastIndexOf$default(s, "?", 0, false, 6, null);
        if(v > -1) {
            Pattern pattern0 = KakaoTVLinkifyUtils.PATTERN_KTV_URL;
            if(s == null) {
                throw new NullPointerException("null cannot be cast to non-null type java.lang.String");
            }
            String s1 = s.substring(0, v);
            A.checkNotNullExpressionValue(s1, "(this as java.lang.Strin…ing(startIndex, endIndex)");
            matcher0 = pattern0.matcher(s1);
            A.checkNotNullExpressionValue(matcher0, "PATTERN_KTV_URL.matcher(…substring(0, queryIndex))");
            return matcher0;
        }
        matcher0 = KakaoTVLinkifyUtils.PATTERN_KTV_URL.matcher(s);
        A.checkNotNullExpressionValue(matcher0, "PATTERN_KTV_URL.matcher(this)");
        return matcher0;
    }
}

