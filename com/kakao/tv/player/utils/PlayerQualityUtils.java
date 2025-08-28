package com.kakao.tv.player.utils;

import kotlin.Metadata;
import kotlin.jvm.internal.A;
import kotlin.text.T;

@Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000E\n\u0002\b\u0003\bÆ\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u000E\u0010\u0003\u001A\u00020\u00042\u0006\u0010\u0005\u001A\u00020\u0004J\u000E\u0010\u0006\u001A\u00020\u00042\u0006\u0010\u0005\u001A\u00020\u0004¨\u0006\u0007"}, d2 = {"Lcom/kakao/tv/player/utils/PlayerQualityUtils;", "", "()V", "getBadgeFromLabel", "", "label", "getQualityFromLabel", "kakaotv-player-release"}, k = 1, mv = {1, 4, 1})
public final class PlayerQualityUtils {
    public static final PlayerQualityUtils INSTANCE;

    static {
        PlayerQualityUtils.INSTANCE = new PlayerQualityUtils();
    }

    private PlayerQualityUtils() {
        super();
    }

    public final String getBadgeFromLabel(String s) {
        A.checkNotNullParameter(s, "label");
        int v = T.indexOf$default(s, "P", 0, false, 6, null);
        if(v > -1) {
            String s1 = s.substring(v + 1, s.length());
            A.checkNotNullExpressionValue(s1, "(this as java.lang.Strin…ing(startIndex, endIndex)");
            if(s1 == null) {
                throw new NullPointerException("null cannot be cast to non-null type kotlin.CharSequence");
            }
            return T.trim(s1).toString();
        }
        return "";
    }

    public final String getQualityFromLabel(String s) {
        A.checkNotNullParameter(s, "label");
        int v = T.indexOf$default(s, "P", 0, false, 6, null);
        if(v > -1) {
            s = s.substring(0, v);
            A.checkNotNullExpressionValue(s, "(this as java.lang.Strin…ing(startIndex, endIndex)");
        }
        return s;
    }
}

