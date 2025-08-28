package com.kakao.tv.ad.model;

import java.util.ArrayList;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.A;
import kotlin.jvm.internal.s;

@Metadata(bv = {1, 0, 3}, d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010!\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000E\n\u0002\b\b\u0018\u0000 \u00142\u00020\u0001:\u0002\u0013\u0014B\r\u0012\u0006\u0010\u0002\u001A\u00020\u0003¢\u0006\u0002\u0010\u0004R \u0010\u0005\u001A\b\u0012\u0004\u0012\u00020\u00070\u0006X\u0086\u000E¢\u0006\u000E\n\u0000\u001A\u0004\b\b\u0010\t\"\u0004\b\n\u0010\u000BR \u0010\f\u001A\b\u0012\u0004\u0012\u00020\r0\u0006X\u0086\u000E¢\u0006\u000E\n\u0000\u001A\u0004\b\u000E\u0010\t\"\u0004\b\u000F\u0010\u000BR \u0010\u0010\u001A\b\u0012\u0004\u0012\u00020\r0\u0006X\u0086\u000E¢\u0006\u000E\n\u0000\u001A\u0004\b\u0011\u0010\t\"\u0004\b\u0012\u0010\u000B¨\u0006\u0015"}, d2 = {"Lcom/kakao/tv/ad/model/VastAdModel;", "", "builder", "Lcom/kakao/tv/ad/model/VastAdModel$Builder;", "(Lcom/kakao/tv/ad/model/VastAdModel$Builder;)V", "creatives", "", "Lcom/kakao/tv/ad/model/Creative;", "getCreatives", "()Ljava/util/List;", "setCreatives", "(Ljava/util/List;)V", "errorUrl", "", "getErrorUrl", "setErrorUrl", "impressionTrackingUrls", "getImpressionTrackingUrls", "setImpressionTrackingUrls", "Builder", "Companion", "kakaotv-ad-release"}, k = 1, mv = {1, 4, 1})
public final class VastAdModel {
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010!\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000E\n\u0002\b\t\n\u0002\u0018\u0002\n\u0000\u0018\u00002\u00020\u0001B\u0005¢\u0006\u0002\u0010\u0002J\u000E\u0010\u0011\u001A\u00020\u00002\u0006\u0010\u0012\u001A\u00020\u000BJ\u000E\u0010\u0013\u001A\u00020\u00002\u0006\u0010\u0012\u001A\u00020\u000BJ\u0006\u0010\u0014\u001A\u00020\u0015J\u000E\u0010\u0003\u001A\u00020\u00002\u0006\u0010\u0012\u001A\u00020\u0005R \u0010\u0003\u001A\b\u0012\u0004\u0012\u00020\u00050\u0004X\u0086\u000E¢\u0006\u000E\n\u0000\u001A\u0004\b\u0006\u0010\u0007\"\u0004\b\b\u0010\tR \u0010\n\u001A\b\u0012\u0004\u0012\u00020\u000B0\u0004X\u0086\u000E¢\u0006\u000E\n\u0000\u001A\u0004\b\f\u0010\u0007\"\u0004\b\r\u0010\tR \u0010\u000E\u001A\b\u0012\u0004\u0012\u00020\u000B0\u0004X\u0086\u000E¢\u0006\u000E\n\u0000\u001A\u0004\b\u000F\u0010\u0007\"\u0004\b\u0010\u0010\t¨\u0006\u0016"}, d2 = {"Lcom/kakao/tv/ad/model/VastAdModel$Builder;", "", "()V", "creatives", "", "Lcom/kakao/tv/ad/model/Creative;", "getCreatives", "()Ljava/util/List;", "setCreatives", "(Ljava/util/List;)V", "errorUrl", "", "getErrorUrl", "setErrorUrl", "impressionTrackingUrls", "getImpressionTrackingUrls", "setImpressionTrackingUrls", "addErrorUrl", "value", "addImpressionTrackingUrl", "build", "Lcom/kakao/tv/ad/model/VastAdModel;", "kakaotv-ad-release"}, k = 1, mv = {1, 4, 1})
    public static final class Builder {
        private List creatives;
        private List errorUrl;
        private List impressionTrackingUrls;

        public Builder() {
            super();
            this.creatives = new ArrayList();
            this.errorUrl = new ArrayList();
            this.impressionTrackingUrls = new ArrayList();
        }

        public final Builder addErrorUrl(String s) {
            A.checkNotNullParameter(s, "value");
            this.errorUrl.add(s);
            return this;
        }

        public final Builder addImpressionTrackingUrl(String s) {
            A.checkNotNullParameter(s, "value");
            this.impressionTrackingUrls.add(s);
            return this;
        }

        public final VastAdModel build() {
            return new VastAdModel(this);
        }

        public final Builder creatives(Creative creative0) {
            A.checkNotNullParameter(creative0, "value");
            this.creatives.add(creative0);
            return this;
        }

        public final List getCreatives() {
            return this.creatives;
        }

        public final List getErrorUrl() {
            return this.errorUrl;
        }

        public final List getImpressionTrackingUrls() {
            return this.impressionTrackingUrls;
        }

        public final void setCreatives(List list0) {
            A.checkNotNullParameter(list0, "<set-?>");
            this.creatives = list0;
        }

        public final void setErrorUrl(List list0) {
            A.checkNotNullParameter(list0, "<set-?>");
            this.errorUrl = list0;
        }

        public final void setImpressionTrackingUrls(List list0) {
            A.checkNotNullParameter(list0, "<set-?>");
            this.impressionTrackingUrls = list0;
        }
    }

    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\b\u0010\u0003\u001A\u00020\u0004H\u0007¨\u0006\u0005"}, d2 = {"Lcom/kakao/tv/ad/model/VastAdModel$Companion;", "", "()V", "builder", "Lcom/kakao/tv/ad/model/VastAdModel$Builder;", "kakaotv-ad-release"}, k = 1, mv = {1, 4, 1})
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
    private List creatives;
    private List errorUrl;
    private List impressionTrackingUrls;

    static {
        VastAdModel.Companion = new Companion(null);
    }

    public VastAdModel(Builder vastAdModel$Builder0) {
        A.checkNotNullParameter(vastAdModel$Builder0, "builder");
        super();
        this.creatives = vastAdModel$Builder0.getCreatives();
        this.errorUrl = vastAdModel$Builder0.getErrorUrl();
        this.impressionTrackingUrls = vastAdModel$Builder0.getImpressionTrackingUrls();
    }

    public static final Builder builder() {
        return VastAdModel.Companion.builder();
    }

    public final List getCreatives() {
        return this.creatives;
    }

    public final List getErrorUrl() {
        return this.errorUrl;
    }

    public final List getImpressionTrackingUrls() {
        return this.impressionTrackingUrls;
    }

    public final void setCreatives(List list0) {
        A.checkNotNullParameter(list0, "<set-?>");
        this.creatives = list0;
    }

    public final void setErrorUrl(List list0) {
        A.checkNotNullParameter(list0, "<set-?>");
        this.errorUrl = list0;
    }

    public final void setImpressionTrackingUrls(List list0) {
        A.checkNotNullParameter(list0, "<set-?>");
        this.impressionTrackingUrls = list0;
    }
}

