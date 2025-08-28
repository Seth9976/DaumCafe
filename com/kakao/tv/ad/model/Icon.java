package com.kakao.tv.ad.model;

import java.util.ArrayList;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.A;
import kotlin.jvm.internal.s;

@Metadata(bv = {1, 0, 3}, d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000E\n\u0002\b\u0005\n\u0002\u0010!\n\u0002\b\r\u0018\u0000 \u00182\u00020\u0001:\u0002\u0017\u0018B\r\u0012\u0006\u0010\u0002\u001A\u00020\u0003¢\u0006\u0002\u0010\u0004R\u001C\u0010\u0005\u001A\u0004\u0018\u00010\u0006X\u0086\u000E¢\u0006\u000E\n\u0000\u001A\u0004\b\u0007\u0010\b\"\u0004\b\t\u0010\nR \u0010\u000B\u001A\b\u0012\u0004\u0012\u00020\u00060\fX\u0086\u000E¢\u0006\u000E\n\u0000\u001A\u0004\b\r\u0010\u000E\"\u0004\b\u000F\u0010\u0010R\u001C\u0010\u0011\u001A\u0004\u0018\u00010\u0006X\u0086\u000E¢\u0006\u000E\n\u0000\u001A\u0004\b\u0012\u0010\b\"\u0004\b\u0013\u0010\nR\u001C\u0010\u0014\u001A\u0004\u0018\u00010\u0006X\u0086\u000E¢\u0006\u000E\n\u0000\u001A\u0004\b\u0015\u0010\b\"\u0004\b\u0016\u0010\n¨\u0006\u0019"}, d2 = {"Lcom/kakao/tv/ad/model/Icon;", "", "builder", "Lcom/kakao/tv/ad/model/Icon$Builder;", "(Lcom/kakao/tv/ad/model/Icon$Builder;)V", "clickThroughUrl", "", "getClickThroughUrl", "()Ljava/lang/String;", "setClickThroughUrl", "(Ljava/lang/String;)V", "clickTrackingUrls", "", "getClickTrackingUrls", "()Ljava/util/List;", "setClickTrackingUrls", "(Ljava/util/List;)V", "iconText", "getIconText", "setIconText", "iconType", "getIconType", "setIconType", "Builder", "Companion", "kakaotv-ad-release"}, k = 1, mv = {1, 4, 1})
public final class Icon {
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000E\n\u0002\b\u0005\n\u0002\u0010!\n\u0002\b\u000B\n\u0002\u0018\u0002\n\u0002\b\u0002\u0018\u00002\u00020\u0001B\u0005¢\u0006\u0002\u0010\u0002J\u0006\u0010\u0015\u001A\u00020\u0016J\u0010\u0010\u0003\u001A\u00020\u00002\b\u0010\u0017\u001A\u0004\u0018\u00010\u0004J\u0014\u0010\t\u001A\u00020\u00002\f\u0010\u0017\u001A\b\u0012\u0004\u0012\u00020\u00040\nJ\u0010\u0010\u000F\u001A\u00020\u00002\b\u0010\u0017\u001A\u0004\u0018\u00010\u0004J\u0010\u0010\u0012\u001A\u00020\u00002\b\u0010\u0017\u001A\u0004\u0018\u00010\u0004R\u001C\u0010\u0003\u001A\u0004\u0018\u00010\u0004X\u0086\u000E¢\u0006\u000E\n\u0000\u001A\u0004\b\u0005\u0010\u0006\"\u0004\b\u0007\u0010\bR \u0010\t\u001A\b\u0012\u0004\u0012\u00020\u00040\nX\u0086\u000E¢\u0006\u000E\n\u0000\u001A\u0004\b\u000B\u0010\f\"\u0004\b\r\u0010\u000ER\u001C\u0010\u000F\u001A\u0004\u0018\u00010\u0004X\u0086\u000E¢\u0006\u000E\n\u0000\u001A\u0004\b\u0010\u0010\u0006\"\u0004\b\u0011\u0010\bR\u001C\u0010\u0012\u001A\u0004\u0018\u00010\u0004X\u0086\u000E¢\u0006\u000E\n\u0000\u001A\u0004\b\u0013\u0010\u0006\"\u0004\b\u0014\u0010\b¨\u0006\u0018"}, d2 = {"Lcom/kakao/tv/ad/model/Icon$Builder;", "", "()V", "clickThroughUrl", "", "getClickThroughUrl", "()Ljava/lang/String;", "setClickThroughUrl", "(Ljava/lang/String;)V", "clickTrackingUrls", "", "getClickTrackingUrls", "()Ljava/util/List;", "setClickTrackingUrls", "(Ljava/util/List;)V", "iconText", "getIconText", "setIconText", "iconType", "getIconType", "setIconType", "build", "Lcom/kakao/tv/ad/model/Icon;", "value", "kakaotv-ad-release"}, k = 1, mv = {1, 4, 1})
    public static final class Builder {
        private String clickThroughUrl;
        private List clickTrackingUrls;
        private String iconText;
        private String iconType;

        public Builder() {
            super();
            this.clickTrackingUrls = new ArrayList();
        }

        public final Icon build() {
            return new Icon(this);
        }

        public final Builder clickThroughUrl(String s) {
            this.clickThroughUrl = s;
            return this;
        }

        public final Builder clickTrackingUrls(List list0) {
            A.checkNotNullParameter(list0, "value");
            this.clickTrackingUrls = list0;
            return this;
        }

        public final String getClickThroughUrl() {
            return this.clickThroughUrl;
        }

        public final List getClickTrackingUrls() {
            return this.clickTrackingUrls;
        }

        public final String getIconText() {
            return this.iconText;
        }

        public final String getIconType() {
            return this.iconType;
        }

        public final Builder iconText(String s) {
            this.iconText = s;
            return this;
        }

        public final Builder iconType(String s) {
            this.iconType = s;
            return this;
        }

        public final void setClickThroughUrl(String s) {
            this.clickThroughUrl = s;
        }

        public final void setClickTrackingUrls(List list0) {
            A.checkNotNullParameter(list0, "<set-?>");
            this.clickTrackingUrls = list0;
        }

        public final void setIconText(String s) {
            this.iconText = s;
        }

        public final void setIconType(String s) {
            this.iconType = s;
        }
    }

    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\b\u0010\u0003\u001A\u00020\u0004H\u0007¨\u0006\u0005"}, d2 = {"Lcom/kakao/tv/ad/model/Icon$Companion;", "", "()V", "builder", "Lcom/kakao/tv/ad/model/Icon$Builder;", "kakaotv-ad-release"}, k = 1, mv = {1, 4, 1})
    public static final class Companion {
        private Companion() {
            super();
        }

        public Companion(s s0) {
            this();
        }

        public final Builder builder() {
            return new Builder();
        }
    }

    public static final Companion Companion;
    private String clickThroughUrl;
    private List clickTrackingUrls;
    private String iconText;
    private String iconType;

    static {
        Icon.Companion = new Companion(null);
    }

    public Icon(Builder icon$Builder0) {
        A.checkNotNullParameter(icon$Builder0, "builder");
        super();
        this.iconType = icon$Builder0.getIconType();
        this.iconText = icon$Builder0.getIconText();
        this.clickThroughUrl = icon$Builder0.getClickThroughUrl();
        this.clickTrackingUrls = icon$Builder0.getClickTrackingUrls();
    }

    public static final Builder builder() {
        return Icon.Companion.builder();
    }

    public final String getClickThroughUrl() {
        return this.clickThroughUrl;
    }

    public final List getClickTrackingUrls() {
        return this.clickTrackingUrls;
    }

    public final String getIconText() {
        return this.iconText;
    }

    public final String getIconType() {
        return this.iconType;
    }

    public final void setClickThroughUrl(String s) {
        this.clickThroughUrl = s;
    }

    public final void setClickTrackingUrls(List list0) {
        A.checkNotNullParameter(list0, "<set-?>");
        this.clickTrackingUrls = list0;
    }

    public final void setIconText(String s) {
        this.iconText = s;
    }

    public final void setIconType(String s) {
        this.iconType = s;
    }
}

