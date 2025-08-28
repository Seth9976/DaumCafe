package com.kakao.tv.ad.model;

import kotlin.Metadata;
import kotlin.jvm.internal.A;
import kotlin.jvm.internal.s;

@Metadata(bv = {1, 0, 3}, d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000E\n\u0002\b\t\u0018\u0000 \u00142\u00020\u0001:\u0002\u0013\u0014B\r\u0012\u0006\u0010\u0002\u001A\u00020\u0003¢\u0006\u0002\u0010\u0004R\u001C\u0010\u0005\u001A\u0004\u0018\u00010\u0006X\u0086\u000E¢\u0006\u000E\n\u0000\u001A\u0004\b\u0007\u0010\b\"\u0004\b\t\u0010\nR\u001C\u0010\u000B\u001A\u0004\u0018\u00010\fX\u0086\u000E¢\u0006\u000E\n\u0000\u001A\u0004\b\r\u0010\u000E\"\u0004\b\u000F\u0010\u0010R\u0013\u0010\u0011\u001A\u0004\u0018\u00010\u0006¢\u0006\b\n\u0000\u001A\u0004\b\u0012\u0010\b¨\u0006\u0015"}, d2 = {"Lcom/kakao/tv/ad/model/CreativeExtension;", "", "builder", "Lcom/kakao/tv/ad/model/CreativeExtension$Builder;", "(Lcom/kakao/tv/ad/model/CreativeExtension$Builder;)V", "adBanner", "Lcom/kakao/tv/ad/model/ADBanner;", "getAdBanner", "()Lcom/kakao/tv/ad/model/ADBanner;", "setAdBanner", "(Lcom/kakao/tv/ad/model/ADBanner;)V", "advertiserDesc", "", "getAdvertiserDesc", "()Ljava/lang/String;", "setAdvertiserDesc", "(Ljava/lang/String;)V", "smrAdBanner", "getSmrAdBanner", "Builder", "Companion", "kakaotv-ad-release"}, k = 1, mv = {1, 4, 1})
public final class CreativeExtension {
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000E\n\u0002\b\t\n\u0002\u0018\u0002\n\u0000\u0018\u00002\u00020\u0001B\u0005¢\u0006\u0002\u0010\u0002J\u0010\u0010\u0003\u001A\u00020\u00002\b\u0010\u0012\u001A\u0004\u0018\u00010\u0004J\u0010\u0010\t\u001A\u00020\u00002\b\u0010\u0012\u001A\u0004\u0018\u00010\nJ\u0006\u0010\u0013\u001A\u00020\u0014J\u0010\u0010\u000F\u001A\u00020\u00002\b\u0010\u0012\u001A\u0004\u0018\u00010\u0004R\u001C\u0010\u0003\u001A\u0004\u0018\u00010\u0004X\u0086\u000E¢\u0006\u000E\n\u0000\u001A\u0004\b\u0005\u0010\u0006\"\u0004\b\u0007\u0010\bR\u001C\u0010\t\u001A\u0004\u0018\u00010\nX\u0086\u000E¢\u0006\u000E\n\u0000\u001A\u0004\b\u000B\u0010\f\"\u0004\b\r\u0010\u000ER\u001C\u0010\u000F\u001A\u0004\u0018\u00010\u0004X\u0086\u000E¢\u0006\u000E\n\u0000\u001A\u0004\b\u0010\u0010\u0006\"\u0004\b\u0011\u0010\b¨\u0006\u0015"}, d2 = {"Lcom/kakao/tv/ad/model/CreativeExtension$Builder;", "", "()V", "adBanner", "Lcom/kakao/tv/ad/model/ADBanner;", "getAdBanner", "()Lcom/kakao/tv/ad/model/ADBanner;", "setAdBanner", "(Lcom/kakao/tv/ad/model/ADBanner;)V", "advertiserDesc", "", "getAdvertiserDesc", "()Ljava/lang/String;", "setAdvertiserDesc", "(Ljava/lang/String;)V", "smrAdBanner", "getSmrAdBanner", "setSmrAdBanner", "value", "build", "Lcom/kakao/tv/ad/model/CreativeExtension;", "kakaotv-ad-release"}, k = 1, mv = {1, 4, 1})
    public static final class Builder {
        private ADBanner adBanner;
        private String advertiserDesc;
        private ADBanner smrAdBanner;

        public Builder() {
            super();
        }

        public final Builder adBanner(ADBanner aDBanner0) {
            this.adBanner = aDBanner0;
            return this;
        }

        public final Builder advertiserDesc(String s) {
            this.advertiserDesc = s;
            return this;
        }

        public final CreativeExtension build() {
            return new CreativeExtension(this);
        }

        public final ADBanner getAdBanner() {
            return this.adBanner;
        }

        public final String getAdvertiserDesc() {
            return this.advertiserDesc;
        }

        public final ADBanner getSmrAdBanner() {
            return this.smrAdBanner;
        }

        public final void setAdBanner(ADBanner aDBanner0) {
            this.adBanner = aDBanner0;
        }

        public final void setAdvertiserDesc(String s) {
            this.advertiserDesc = s;
        }

        public final void setSmrAdBanner(ADBanner aDBanner0) {
            this.smrAdBanner = aDBanner0;
        }

        public final Builder smrAdBanner(ADBanner aDBanner0) {
            this.smrAdBanner = aDBanner0;
            return this;
        }
    }

    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\b\u0010\u0003\u001A\u00020\u0004H\u0007¨\u0006\u0005"}, d2 = {"Lcom/kakao/tv/ad/model/CreativeExtension$Companion;", "", "()V", "builder", "Lcom/kakao/tv/ad/model/CreativeExtension$Builder;", "kakaotv-ad-release"}, k = 1, mv = {1, 4, 1})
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
    private ADBanner adBanner;
    private String advertiserDesc;
    private final ADBanner smrAdBanner;

    static {
        CreativeExtension.Companion = new Companion(null);
    }

    public CreativeExtension(Builder creativeExtension$Builder0) {
        A.checkNotNullParameter(creativeExtension$Builder0, "builder");
        super();
        this.adBanner = creativeExtension$Builder0.getAdBanner();
        this.smrAdBanner = creativeExtension$Builder0.getSmrAdBanner();
        this.advertiserDesc = creativeExtension$Builder0.getAdvertiserDesc();
    }

    public static final Builder builder() {
        return CreativeExtension.Companion.builder();
    }

    public final ADBanner getAdBanner() {
        return this.adBanner;
    }

    public final String getAdvertiserDesc() {
        return this.advertiserDesc;
    }

    public final ADBanner getSmrAdBanner() {
        return this.smrAdBanner;
    }

    public final void setAdBanner(ADBanner aDBanner0) {
        this.adBanner = aDBanner0;
    }

    public final void setAdvertiserDesc(String s) {
        this.advertiserDesc = s;
    }
}

