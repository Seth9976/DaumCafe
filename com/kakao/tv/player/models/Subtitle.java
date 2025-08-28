package com.kakao.tv.player.models;

import kotlin.Metadata;
import kotlin.jvm.internal.A;

@Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u001A\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000E\n\u0002\b\u0002\n\u0002\u0010\u000B\n\u0002\b\u0006\u0018\u00002\u00020\u0001B\u001F\b\u0000\u0012\u0006\u0010\u0002\u001A\u00020\u0003\u0012\u0006\u0010\u0004\u001A\u00020\u0003\u0012\u0006\u0010\u0005\u001A\u00020\u0006¢\u0006\u0002\u0010\u0007R\u0011\u0010\u0005\u001A\u00020\u0006¢\u0006\b\n\u0000\u001A\u0004\b\u0005\u0010\bR\u0011\u0010\u0004\u001A\u00020\u0003¢\u0006\b\n\u0000\u001A\u0004\b\t\u0010\nR\u0011\u0010\u0002\u001A\u00020\u0003¢\u0006\b\n\u0000\u001A\u0004\b\u000B\u0010\n¨\u0006\f"}, d2 = {"Lcom/kakao/tv/player/models/Subtitle;", "", "originName", "", "languageCode", "isSelected", "", "(Ljava/lang/String;Ljava/lang/String;Z)V", "()Z", "getLanguageCode", "()Ljava/lang/String;", "getOriginName", "kakaotv-player-release"}, k = 1, mv = {1, 4, 1})
public final class Subtitle {
    private final boolean isSelected;
    private final String languageCode;
    private final String originName;

    public Subtitle(String s, String s1, boolean z) {
        A.checkNotNullParameter(s, "originName");
        A.checkNotNullParameter(s1, "languageCode");
        super();
        this.originName = s;
        this.languageCode = s1;
        this.isSelected = z;
    }

    public final String getLanguageCode() {
        return this.languageCode;
    }

    public final String getOriginName() {
        return this.originName;
    }

    public final boolean isSelected() {
        return this.isSelected;
    }
}

