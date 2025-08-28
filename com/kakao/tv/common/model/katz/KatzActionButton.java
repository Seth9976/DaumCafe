package com.kakao.tv.common.model.katz;

import androidx.annotation.Keep;
import kotlin.Metadata;
import kotlin.jvm.internal.s;

@Keep
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000E\n\u0002\b\b\b\u0007\u0018\u00002\u00020\u0001B)\u0012\n\b\u0002\u0010\u0002\u001A\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0004\u001A\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0005\u001A\u0004\u0018\u00010\u0003¢\u0006\u0002\u0010\u0006R\u0013\u0010\u0002\u001A\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001A\u0004\b\u0007\u0010\bR\u0013\u0010\u0005\u001A\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001A\u0004\b\t\u0010\bR\u0013\u0010\u0004\u001A\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001A\u0004\b\n\u0010\b¨\u0006\u000B"}, d2 = {"Lcom/kakao/tv/common/model/katz/KatzActionButton;", "", "buttonText", "", "landingUri", "clickTracking", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "getButtonText", "()Ljava/lang/String;", "getClickTracking", "getLandingUri", "kakaotv-common-release"}, k = 1, mv = {1, 4, 1})
public final class KatzActionButton {
    private final String buttonText;
    private final String clickTracking;
    private final String landingUri;

    public KatzActionButton() {
        this(null, null, null, 7, null);
    }

    public KatzActionButton(String s, String s1, String s2) {
        super();
        this.buttonText = s;
        this.landingUri = s1;
        this.clickTracking = s2;
    }

    public KatzActionButton(String s, String s1, String s2, int v, s s3) {
        if((v & 1) != 0) {
            s = null;
        }
        if((v & 2) != 0) {
            s1 = null;
        }
        if((v & 4) != 0) {
            s2 = null;
        }
        this(s, s1, s2);
    }

    public final String getButtonText() {
        return this.buttonText;
    }

    public final String getClickTracking() {
        return this.clickTracking;
    }

    public final String getLandingUri() {
        return this.landingUri;
    }
}

