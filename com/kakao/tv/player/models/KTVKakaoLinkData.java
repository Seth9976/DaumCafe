package com.kakao.tv.player.models;

import java.util.Map;
import kotlin.Metadata;
import kotlin.jvm.internal.A;

@Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u001A\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000E\n\u0002\b\u0002\n\u0002\u0010$\n\u0002\b\u0007\u0018\u00002\u00020\u0001B)\u0012\u0006\u0010\u0002\u001A\u00020\u0003\u0012\u0006\u0010\u0004\u001A\u00020\u0003\u0012\u0012\u0010\u0005\u001A\u000E\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00030\u0006¢\u0006\u0002\u0010\u0007R\u0011\u0010\u0002\u001A\u00020\u0003¢\u0006\b\n\u0000\u001A\u0004\b\b\u0010\tR\u001D\u0010\u0005\u001A\u000E\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00030\u0006¢\u0006\b\n\u0000\u001A\u0004\b\n\u0010\u000BR\u0011\u0010\u0004\u001A\u00020\u0003¢\u0006\b\n\u0000\u001A\u0004\b\f\u0010\t¨\u0006\r"}, d2 = {"Lcom/kakao/tv/player/models/KTVKakaoLinkData;", "", "appKey", "", "templateId", "templateArgs", "", "(Ljava/lang/String;Ljava/lang/String;Ljava/util/Map;)V", "getAppKey", "()Ljava/lang/String;", "getTemplateArgs", "()Ljava/util/Map;", "getTemplateId", "kakaotv-player-release"}, k = 1, mv = {1, 4, 1})
public final class KTVKakaoLinkData {
    private final String appKey;
    private final Map templateArgs;
    private final String templateId;

    public KTVKakaoLinkData(String s, String s1, Map map0) {
        A.checkNotNullParameter(s, "appKey");
        A.checkNotNullParameter(s1, "templateId");
        A.checkNotNullParameter(map0, "templateArgs");
        super();
        this.appKey = s;
        this.templateId = s1;
        this.templateArgs = map0;
    }

    public final String getAppKey() {
        return this.appKey;
    }

    public final Map getTemplateArgs() {
        return this.templateArgs;
    }

    public final String getTemplateId() {
        return this.templateId;
    }
}

