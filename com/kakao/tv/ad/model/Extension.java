package com.kakao.tv.ad.model;

import kotlin.Metadata;
import kotlin.jvm.internal.A;
import kotlin.jvm.internal.s;

@Metadata(bv = {1, 0, 3}, d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000E\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u000E\n\u0002\u0010\u000B\n\u0002\b\u0007\u0018\u0000 %2\u00020\u0001:\u0002$%B\u000F\b\u0000\u0012\u0006\u0010\u0002\u001A\u00020\u0003¢\u0006\u0002\u0010\u0004R\u0013\u0010\u0005\u001A\u0004\u0018\u00010\u0006¢\u0006\b\n\u0000\u001A\u0004\b\u0007\u0010\bR\u001A\u0010\t\u001A\u00020\nX\u0086\u000E¢\u0006\u000E\n\u0000\u001A\u0004\b\u000B\u0010\f\"\u0004\b\r\u0010\u000ER\u001C\u0010\u000F\u001A\u0004\u0018\u00010\u0010X\u0086\u000E¢\u0006\u000E\n\u0000\u001A\u0004\b\u0011\u0010\u0012\"\u0004\b\u0013\u0010\u0014R\u001A\u0010\u0015\u001A\u00020\nX\u0086\u000E¢\u0006\u000E\n\u0000\u001A\u0004\b\u0016\u0010\f\"\u0004\b\u0017\u0010\u000ER\u001A\u0010\u0018\u001A\u00020\nX\u0086\u000E¢\u0006\u000E\n\u0000\u001A\u0004\b\u0019\u0010\f\"\u0004\b\u001A\u0010\u000ER\u001A\u0010\u001B\u001A\u00020\nX\u0086\u000E¢\u0006\u000E\n\u0000\u001A\u0004\b\u001C\u0010\f\"\u0004\b\u001D\u0010\u000ER\u001A\u0010\u001E\u001A\u00020\u001FX\u0086\u000E¢\u0006\u000E\n\u0000\u001A\u0004\b \u0010!\"\u0004\b\"\u0010#¨\u0006&"}, d2 = {"Lcom/kakao/tv/ad/model/Extension;", "", "builder", "Lcom/kakao/tv/ad/model/Extension$Builder;", "(Lcom/kakao/tv/ad/model/Extension$Builder;)V", "adBreak", "Lcom/kakao/tv/ad/model/AdBreak;", "getAdBreak", "()Lcom/kakao/tv/ad/model/AdBreak;", "minPlaytime", "", "getMinPlaytime", "()Ljava/lang/String;", "setMinPlaytime", "(Ljava/lang/String;)V", "sdkAdData", "Lcom/kakao/tv/ad/model/SdkAdData;", "getSdkAdData", "()Lcom/kakao/tv/ad/model/SdkAdData;", "setSdkAdData", "(Lcom/kakao/tv/ad/model/SdkAdData;)V", "timeOffset", "getTimeOffset", "setTimeOffset", "timeout", "getTimeout", "setTimeout", "type", "getType", "setType", "useGdn", "", "getUseGdn", "()Z", "setUseGdn", "(Z)V", "Builder", "Companion", "kakaotv-ad-release"}, k = 1, mv = {1, 4, 1})
public final class Extension {
    @Metadata(bv = {1, 0, 3}, d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000E\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u000E\n\u0002\u0010\u000B\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0000\u0018\u00002\u00020\u0001B\u0005¢\u0006\u0002\u0010\u0002J\u000E\u0010\u0003\u001A\u00020\u00002\u0006\u0010$\u001A\u00020\u0004J\u0006\u0010%\u001A\u00020&J\u000E\u0010\t\u001A\u00020\u00002\u0006\u0010$\u001A\u00020\nJ\u0010\u0010\u000F\u001A\u00020\u00002\b\u0010$\u001A\u0004\u0018\u00010\u0010J\u000E\u0010\u0015\u001A\u00020\u00002\u0006\u0010$\u001A\u00020\nJ\u000E\u0010\u0018\u001A\u00020\u00002\u0006\u0010$\u001A\u00020\nJ\u000E\u0010\u001B\u001A\u00020\u00002\u0006\u0010$\u001A\u00020\nJ\u000E\u0010\u001E\u001A\u00020\u00002\u0006\u0010$\u001A\u00020\u001FR\u001C\u0010\u0003\u001A\u0004\u0018\u00010\u0004X\u0086\u000E¢\u0006\u000E\n\u0000\u001A\u0004\b\u0005\u0010\u0006\"\u0004\b\u0007\u0010\bR\u001A\u0010\t\u001A\u00020\nX\u0086\u000E¢\u0006\u000E\n\u0000\u001A\u0004\b\u000B\u0010\f\"\u0004\b\r\u0010\u000ER\u001C\u0010\u000F\u001A\u0004\u0018\u00010\u0010X\u0086\u000E¢\u0006\u000E\n\u0000\u001A\u0004\b\u0011\u0010\u0012\"\u0004\b\u0013\u0010\u0014R\u001A\u0010\u0015\u001A\u00020\nX\u0086\u000E¢\u0006\u000E\n\u0000\u001A\u0004\b\u0016\u0010\f\"\u0004\b\u0017\u0010\u000ER\u001A\u0010\u0018\u001A\u00020\nX\u0086\u000E¢\u0006\u000E\n\u0000\u001A\u0004\b\u0019\u0010\f\"\u0004\b\u001A\u0010\u000ER\u001A\u0010\u001B\u001A\u00020\nX\u0086\u000E¢\u0006\u000E\n\u0000\u001A\u0004\b\u001C\u0010\f\"\u0004\b\u001D\u0010\u000ER\u001A\u0010\u001E\u001A\u00020\u001FX\u0086\u000E¢\u0006\u000E\n\u0000\u001A\u0004\b \u0010!\"\u0004\b\"\u0010#¨\u0006\'"}, d2 = {"Lcom/kakao/tv/ad/model/Extension$Builder;", "", "()V", "adBreak", "Lcom/kakao/tv/ad/model/AdBreak;", "getAdBreak", "()Lcom/kakao/tv/ad/model/AdBreak;", "setAdBreak", "(Lcom/kakao/tv/ad/model/AdBreak;)V", "minPlaytime", "", "getMinPlaytime", "()Ljava/lang/String;", "setMinPlaytime", "(Ljava/lang/String;)V", "sdkAdData", "Lcom/kakao/tv/ad/model/SdkAdData;", "getSdkAdData", "()Lcom/kakao/tv/ad/model/SdkAdData;", "setSdkAdData", "(Lcom/kakao/tv/ad/model/SdkAdData;)V", "timeOffset", "getTimeOffset", "setTimeOffset", "timeout", "getTimeout", "setTimeout", "type", "getType", "setType", "useGdn", "", "getUseGdn", "()Z", "setUseGdn", "(Z)V", "value", "build", "Lcom/kakao/tv/ad/model/Extension;", "kakaotv-ad-release"}, k = 1, mv = {1, 4, 1})
    public static final class Builder {
        private AdBreak adBreak;
        private String minPlaytime;
        private SdkAdData sdkAdData;
        private String timeOffset;
        private String timeout;
        private String type;
        private boolean useGdn;

        public Builder() {
            super();
            this.timeout = "";
            this.timeOffset = "";
            this.type = "";
            this.minPlaytime = "";
        }

        public final Builder adBreak(AdBreak adBreak0) {
            A.checkNotNullParameter(adBreak0, "value");
            this.adBreak = adBreak0;
            return this;
        }

        public final Extension build() {
            return new Extension(this);
        }

        public final AdBreak getAdBreak() {
            return this.adBreak;
        }

        public final String getMinPlaytime() {
            return this.minPlaytime;
        }

        public final SdkAdData getSdkAdData() {
            return this.sdkAdData;
        }

        public final String getTimeOffset() {
            return this.timeOffset;
        }

        public final String getTimeout() {
            return this.timeout;
        }

        public final String getType() {
            return this.type;
        }

        public final boolean getUseGdn() {
            return this.useGdn;
        }

        public final Builder minPlaytime(String s) {
            A.checkNotNullParameter(s, "value");
            this.minPlaytime = s;
            return this;
        }

        public final Builder sdkAdData(SdkAdData sdkAdData0) {
            this.sdkAdData = sdkAdData0;
            return this;
        }

        public final void setAdBreak(AdBreak adBreak0) {
            this.adBreak = adBreak0;
        }

        public final void setMinPlaytime(String s) {
            A.checkNotNullParameter(s, "<set-?>");
            this.minPlaytime = s;
        }

        public final void setSdkAdData(SdkAdData sdkAdData0) {
            this.sdkAdData = sdkAdData0;
        }

        public final void setTimeOffset(String s) {
            A.checkNotNullParameter(s, "<set-?>");
            this.timeOffset = s;
        }

        public final void setTimeout(String s) {
            A.checkNotNullParameter(s, "<set-?>");
            this.timeout = s;
        }

        public final void setType(String s) {
            A.checkNotNullParameter(s, "<set-?>");
            this.type = s;
        }

        public final void setUseGdn(boolean z) {
            this.useGdn = z;
        }

        public final Builder timeOffset(String s) {
            A.checkNotNullParameter(s, "value");
            this.timeOffset = s;
            return this;
        }

        public final Builder timeout(String s) {
            A.checkNotNullParameter(s, "value");
            this.timeout = s;
            return this;
        }

        public final Builder type(String s) {
            A.checkNotNullParameter(s, "value");
            this.type = s;
            return this;
        }

        public final Builder useGdn(boolean z) {
            this.useGdn = z;
            return this;
        }
    }

    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\b\u0010\u0003\u001A\u00020\u0004H\u0007¨\u0006\u0005"}, d2 = {"Lcom/kakao/tv/ad/model/Extension$Companion;", "", "()V", "builder", "Lcom/kakao/tv/ad/model/Extension$Builder;", "kakaotv-ad-release"}, k = 1, mv = {1, 4, 1})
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
    private final AdBreak adBreak;
    private String minPlaytime;
    private SdkAdData sdkAdData;
    private String timeOffset;
    private String timeout;
    private String type;
    private boolean useGdn;

    static {
        Extension.Companion = new Companion(null);
    }

    public Extension(Builder extension$Builder0) {
        A.checkNotNullParameter(extension$Builder0, "builder");
        super();
        this.type = extension$Builder0.getType();
        this.useGdn = extension$Builder0.getUseGdn();
        this.timeOffset = extension$Builder0.getTimeOffset();
        this.sdkAdData = extension$Builder0.getSdkAdData();
        this.minPlaytime = extension$Builder0.getMinPlaytime();
        this.timeout = extension$Builder0.getTimeout();
        this.adBreak = extension$Builder0.getAdBreak();
    }

    public static final Builder builder() {
        return Extension.Companion.builder();
    }

    public final AdBreak getAdBreak() {
        return this.adBreak;
    }

    public final String getMinPlaytime() {
        return this.minPlaytime;
    }

    public final SdkAdData getSdkAdData() {
        return this.sdkAdData;
    }

    public final String getTimeOffset() {
        return this.timeOffset;
    }

    public final String getTimeout() {
        return this.timeout;
    }

    public final String getType() {
        return this.type;
    }

    public final boolean getUseGdn() {
        return this.useGdn;
    }

    public final void setMinPlaytime(String s) {
        A.checkNotNullParameter(s, "<set-?>");
        this.minPlaytime = s;
    }

    public final void setSdkAdData(SdkAdData sdkAdData0) {
        this.sdkAdData = sdkAdData0;
    }

    public final void setTimeOffset(String s) {
        A.checkNotNullParameter(s, "<set-?>");
        this.timeOffset = s;
    }

    public final void setTimeout(String s) {
        A.checkNotNullParameter(s, "<set-?>");
        this.timeout = s;
    }

    public final void setType(String s) {
        A.checkNotNullParameter(s, "<set-?>");
        this.type = s;
    }

    public final void setUseGdn(boolean z) {
        this.useGdn = z;
    }
}

