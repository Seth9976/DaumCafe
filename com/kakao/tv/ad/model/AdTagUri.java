package com.kakao.tv.ad.model;

import kotlin.Metadata;
import kotlin.jvm.internal.A;
import kotlin.jvm.internal.s;

@Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u001A\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000E\n\u0002\b\u0005\u0018\u0000 \n2\u00020\u0001:\u0002\t\nB\u000F\b\u0000\u0012\u0006\u0010\u0002\u001A\u00020\u0003¢\u0006\u0002\u0010\u0004R\u0013\u0010\u0005\u001A\u0004\u0018\u00010\u0006¢\u0006\b\n\u0000\u001A\u0004\b\u0007\u0010\b¨\u0006\u000B"}, d2 = {"Lcom/kakao/tv/ad/model/AdTagUri;", "", "builder", "Lcom/kakao/tv/ad/model/AdTagUri$Builder;", "(Lcom/kakao/tv/ad/model/AdTagUri$Builder;)V", "adTagUri", "", "getAdTagUri", "()Ljava/lang/String;", "Builder", "Companion", "kakaotv-ad-release"}, k = 1, mv = {1, 4, 1})
public final class AdTagUri {
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u001A\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000E\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0000\u0018\u00002\u00020\u0001B\u0005¢\u0006\u0002\u0010\u0002J\u0010\u0010\u0003\u001A\u00020\u00002\b\u0010\t\u001A\u0004\u0018\u00010\u0004J\u0006\u0010\n\u001A\u00020\u000BR\u001C\u0010\u0003\u001A\u0004\u0018\u00010\u0004X\u0086\u000E¢\u0006\u000E\n\u0000\u001A\u0004\b\u0005\u0010\u0006\"\u0004\b\u0007\u0010\b¨\u0006\f"}, d2 = {"Lcom/kakao/tv/ad/model/AdTagUri$Builder;", "", "()V", "adTagUri", "", "getAdTagUri", "()Ljava/lang/String;", "setAdTagUri", "(Ljava/lang/String;)V", "value", "build", "Lcom/kakao/tv/ad/model/AdTagUri;", "kakaotv-ad-release"}, k = 1, mv = {1, 4, 1})
    public static final class Builder {
        private String adTagUri;

        public Builder() {
            super();
        }

        public final Builder adTagUri(String s) {
            this.adTagUri = s;
            return this;
        }

        public final AdTagUri build() {
            return new AdTagUri(this);
        }

        public final String getAdTagUri() {
            return this.adTagUri;
        }

        public final void setAdTagUri(String s) {
            this.adTagUri = s;
        }
    }

    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\b\u0010\u0003\u001A\u00020\u0004H\u0007¨\u0006\u0005"}, d2 = {"Lcom/kakao/tv/ad/model/AdTagUri$Companion;", "", "()V", "builder", "Lcom/kakao/tv/ad/model/AdTagUri$Builder;", "kakaotv-ad-release"}, k = 1, mv = {1, 4, 1})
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
    private final String adTagUri;

    static {
        AdTagUri.Companion = new Companion(null);
    }

    public AdTagUri(Builder adTagUri$Builder0) {
        A.checkNotNullParameter(adTagUri$Builder0, "builder");
        super();
        this.adTagUri = adTagUri$Builder0.getAdTagUri();
    }

    public static final Builder builder() {
        return AdTagUri.Companion.builder();
    }

    public final String getAdTagUri() {
        return this.adTagUri;
    }
}

