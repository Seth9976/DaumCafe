package com.kakao.tv.ad.model;

import kotlin.Metadata;
import kotlin.jvm.internal.A;
import kotlin.jvm.internal.s;

@Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u001A\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000E\n\u0002\b\u0005\u0018\u0000 \n2\u00020\u0001:\u0002\t\nB\u000F\b\u0000\u0012\u0006\u0010\u0002\u001A\u00020\u0003¢\u0006\u0002\u0010\u0004R\u0013\u0010\u0005\u001A\u0004\u0018\u00010\u0006¢\u0006\b\n\u0000\u001A\u0004\b\u0007\u0010\b¨\u0006\u000B"}, d2 = {"Lcom/kakao/tv/ad/model/SdkAdData;", "", "builder", "Lcom/kakao/tv/ad/model/SdkAdData$Builder;", "(Lcom/kakao/tv/ad/model/SdkAdData$Builder;)V", "uri", "", "getUri", "()Ljava/lang/String;", "Builder", "Companion", "kakaotv-ad-release"}, k = 1, mv = {1, 4, 1})
public final class SdkAdData {
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u001C\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000E\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0002\u0018\u00002\u00020\u0001B\u0005¢\u0006\u0002\u0010\u0002J\u0006\u0010\t\u001A\u00020\nJ\u0010\u0010\u0003\u001A\u00020\u00002\b\u0010\u000B\u001A\u0004\u0018\u00010\u0004R\u001C\u0010\u0003\u001A\u0004\u0018\u00010\u0004X\u0086\u000E¢\u0006\u000E\n\u0000\u001A\u0004\b\u0005\u0010\u0006\"\u0004\b\u0007\u0010\b¨\u0006\f"}, d2 = {"Lcom/kakao/tv/ad/model/SdkAdData$Builder;", "", "()V", "uri", "", "getUri", "()Ljava/lang/String;", "setUri", "(Ljava/lang/String;)V", "build", "Lcom/kakao/tv/ad/model/SdkAdData;", "value", "kakaotv-ad-release"}, k = 1, mv = {1, 4, 1})
    public static final class Builder {
        private String uri;

        public Builder() {
            super();
        }

        public final SdkAdData build() {
            return new SdkAdData(this);
        }

        public final String getUri() {
            return this.uri;
        }

        public final void setUri(String s) {
            this.uri = s;
        }

        public final Builder uri(String s) {
            this.uri = s;
            return this;
        }
    }

    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\b\u0010\u0003\u001A\u00020\u0004H\u0007¨\u0006\u0005"}, d2 = {"Lcom/kakao/tv/ad/model/SdkAdData$Companion;", "", "()V", "builder", "Lcom/kakao/tv/ad/model/SdkAdData$Builder;", "kakaotv-ad-release"}, k = 1, mv = {1, 4, 1})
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
    private final String uri;

    static {
        SdkAdData.Companion = new Companion(null);
    }

    public SdkAdData(Builder sdkAdData$Builder0) {
        A.checkNotNullParameter(sdkAdData$Builder0, "builder");
        super();
        this.uri = sdkAdData$Builder0.getUri();
    }

    public static final Builder builder() {
        return SdkAdData.Companion.builder();
    }

    public final String getUri() {
        return this.uri;
    }
}

