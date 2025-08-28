package com.kakao.tv.ad.model;

import kotlin.Metadata;
import kotlin.jvm.internal.A;
import kotlin.jvm.internal.s;

@Metadata(bv = {1, 0, 3}, d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000E\n\u0002\b\u0003\n\u0002\u0010\u000B\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\u0018\u0000 \u00162\u00020\u0001:\u0002\u0015\u0016B\u000F\b\u0000\u0012\u0006\u0010\u0002\u001A\u00020\u0003¢\u0006\u0002\u0010\u0004R\u0013\u0010\u0005\u001A\u0004\u0018\u00010\u0006¢\u0006\b\n\u0000\u001A\u0004\b\u0007\u0010\bR\u0011\u0010\t\u001A\u00020\n¢\u0006\b\n\u0000\u001A\u0004\b\u000B\u0010\fR\u0011\u0010\r\u001A\u00020\u000E¢\u0006\b\n\u0000\u001A\u0004\b\r\u0010\u000FR\u0011\u0010\u0010\u001A\u00020\u000E¢\u0006\b\n\u0000\u001A\u0004\b\u0010\u0010\u000FR\u0013\u0010\u0011\u001A\u0004\u0018\u00010\u0012¢\u0006\b\n\u0000\u001A\u0004\b\u0013\u0010\u0014¨\u0006\u0017"}, d2 = {"Lcom/kakao/tv/ad/model/AdSource;", "", "builder", "Lcom/kakao/tv/ad/model/AdSource$Builder;", "(Lcom/kakao/tv/ad/model/AdSource$Builder;)V", "adTagUri", "Lcom/kakao/tv/ad/model/AdTagUri;", "getAdTagUri", "()Lcom/kakao/tv/ad/model/AdTagUri;", "id", "", "getId", "()Ljava/lang/String;", "isAllowMultipleAds", "", "()Z", "isFollowRedirects", "vastAdData", "Lcom/kakao/tv/ad/model/VastAdData;", "getVastAdData", "()Lcom/kakao/tv/ad/model/VastAdData;", "Builder", "Companion", "kakaotv-ad-release"}, k = 1, mv = {1, 4, 1})
public final class AdSource {
    @Metadata(bv = {1, 0, 3}, d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000B\n\u0002\b\b\n\u0002\u0010\u000E\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0000\u0018\u00002\u00020\u0001B\u0005¢\u0006\u0002\u0010\u0002J\u000E\u0010\u0003\u001A\u00020\u00002\u0006\u0010\u001E\u001A\u00020\u0004J\u000E\u0010\t\u001A\u00020\u00002\u0006\u0010\u001E\u001A\u00020\nJ\u0006\u0010\u001F\u001A\u00020 J\u000E\u0010\u000F\u001A\u00020\u00002\u0006\u0010\u001E\u001A\u00020\nJ\u000E\u0010\u0012\u001A\u00020\u00002\u0006\u0010\u001E\u001A\u00020\u0013J\u000E\u0010\u0018\u001A\u00020\u00002\u0006\u0010\u001E\u001A\u00020\u0019R\u001C\u0010\u0003\u001A\u0004\u0018\u00010\u0004X\u0086\u000E¢\u0006\u000E\n\u0000\u001A\u0004\b\u0005\u0010\u0006\"\u0004\b\u0007\u0010\bR\u001A\u0010\t\u001A\u00020\nX\u0086\u000E¢\u0006\u000E\n\u0000\u001A\u0004\b\u000B\u0010\f\"\u0004\b\r\u0010\u000ER\u001A\u0010\u000F\u001A\u00020\nX\u0086\u000E¢\u0006\u000E\n\u0000\u001A\u0004\b\u0010\u0010\f\"\u0004\b\u0011\u0010\u000ER\u001A\u0010\u0012\u001A\u00020\u0013X\u0086\u000E¢\u0006\u000E\n\u0000\u001A\u0004\b\u0014\u0010\u0015\"\u0004\b\u0016\u0010\u0017R\u001C\u0010\u0018\u001A\u0004\u0018\u00010\u0019X\u0086\u000E¢\u0006\u000E\n\u0000\u001A\u0004\b\u001A\u0010\u001B\"\u0004\b\u001C\u0010\u001D¨\u0006!"}, d2 = {"Lcom/kakao/tv/ad/model/AdSource$Builder;", "", "()V", "adTagUri", "Lcom/kakao/tv/ad/model/AdTagUri;", "getAdTagUri", "()Lcom/kakao/tv/ad/model/AdTagUri;", "setAdTagUri", "(Lcom/kakao/tv/ad/model/AdTagUri;)V", "allowMultipleAds", "", "getAllowMultipleAds", "()Z", "setAllowMultipleAds", "(Z)V", "followRedirects", "getFollowRedirects", "setFollowRedirects", "id", "", "getId", "()Ljava/lang/String;", "setId", "(Ljava/lang/String;)V", "vastAdData", "Lcom/kakao/tv/ad/model/VastAdData;", "getVastAdData", "()Lcom/kakao/tv/ad/model/VastAdData;", "setVastAdData", "(Lcom/kakao/tv/ad/model/VastAdData;)V", "value", "build", "Lcom/kakao/tv/ad/model/AdSource;", "kakaotv-ad-release"}, k = 1, mv = {1, 4, 1})
    public static final class Builder {
        private AdTagUri adTagUri;
        private boolean allowMultipleAds;
        private boolean followRedirects;
        private String id;
        private VastAdData vastAdData;

        public Builder() {
            super();
            this.id = "";
        }

        public final Builder adTagUri(AdTagUri adTagUri0) {
            A.checkNotNullParameter(adTagUri0, "value");
            this.adTagUri = adTagUri0;
            return this;
        }

        public final Builder allowMultipleAds(boolean z) {
            this.allowMultipleAds = z;
            return this;
        }

        public final AdSource build() {
            return new AdSource(this);
        }

        public final Builder followRedirects(boolean z) {
            this.followRedirects = z;
            return this;
        }

        public final AdTagUri getAdTagUri() {
            return this.adTagUri;
        }

        public final boolean getAllowMultipleAds() {
            return this.allowMultipleAds;
        }

        public final boolean getFollowRedirects() {
            return this.followRedirects;
        }

        public final String getId() {
            return this.id;
        }

        public final VastAdData getVastAdData() {
            return this.vastAdData;
        }

        public final Builder id(String s) {
            A.checkNotNullParameter(s, "value");
            this.id = s;
            return this;
        }

        public final void setAdTagUri(AdTagUri adTagUri0) {
            this.adTagUri = adTagUri0;
        }

        public final void setAllowMultipleAds(boolean z) {
            this.allowMultipleAds = z;
        }

        public final void setFollowRedirects(boolean z) {
            this.followRedirects = z;
        }

        public final void setId(String s) {
            A.checkNotNullParameter(s, "<set-?>");
            this.id = s;
        }

        public final void setVastAdData(VastAdData vastAdData0) {
            this.vastAdData = vastAdData0;
        }

        public final Builder vastAdData(VastAdData vastAdData0) {
            A.checkNotNullParameter(vastAdData0, "value");
            this.vastAdData = vastAdData0;
            return this;
        }
    }

    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\b\u0010\u0003\u001A\u00020\u0004H\u0007¨\u0006\u0005"}, d2 = {"Lcom/kakao/tv/ad/model/AdSource$Companion;", "", "()V", "builder", "Lcom/kakao/tv/ad/model/AdSource$Builder;", "kakaotv-ad-release"}, k = 1, mv = {1, 4, 1})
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
    private final AdTagUri adTagUri;
    private final String id;
    private final boolean isAllowMultipleAds;
    private final boolean isFollowRedirects;
    private final VastAdData vastAdData;

    static {
        AdSource.Companion = new Companion(null);
    }

    public AdSource(Builder adSource$Builder0) {
        A.checkNotNullParameter(adSource$Builder0, "builder");
        super();
        this.id = adSource$Builder0.getId();
        this.isAllowMultipleAds = adSource$Builder0.getAllowMultipleAds();
        this.isFollowRedirects = adSource$Builder0.getFollowRedirects();
        this.adTagUri = adSource$Builder0.getAdTagUri();
        this.vastAdData = adSource$Builder0.getVastAdData();
    }

    public static final Builder builder() {
        return AdSource.Companion.builder();
    }

    public final AdTagUri getAdTagUri() {
        return this.adTagUri;
    }

    public final String getId() {
        return this.id;
    }

    public final VastAdData getVastAdData() {
        return this.vastAdData;
    }

    public final boolean isAllowMultipleAds() {
        return this.isAllowMultipleAds;
    }

    public final boolean isFollowRedirects() {
        return this.isFollowRedirects;
    }
}

