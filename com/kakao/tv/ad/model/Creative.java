package com.kakao.tv.ad.model;

import java.util.ArrayList;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.A;
import kotlin.jvm.internal.s;

@Metadata(bv = {1, 0, 3}, d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010!\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000E\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\b\u0018\u0000 $2\u00020\u0001:\u0002#$B\r\u0012\u0006\u0010\u0002\u001A\u00020\u0003¢\u0006\u0002\u0010\u0004R \u0010\u0005\u001A\b\u0012\u0004\u0012\u00020\u00070\u0006X\u0086\u000E¢\u0006\u000E\n\u0000\u001A\u0004\b\b\u0010\t\"\u0004\b\n\u0010\u000BR \u0010\f\u001A\b\u0012\u0004\u0012\u00020\r0\u0006X\u0086\u000E¢\u0006\u000E\n\u0000\u001A\u0004\b\u000E\u0010\t\"\u0004\b\u000F\u0010\u000BR\u001C\u0010\u0010\u001A\u0004\u0018\u00010\u0011X\u0086\u000E¢\u0006\u000E\n\u0000\u001A\u0004\b\u0012\u0010\u0013\"\u0004\b\u0014\u0010\u0015R\u001C\u0010\u0016\u001A\u0004\u0018\u00010\u0017X\u0086\u000E¢\u0006\u000E\n\u0000\u001A\u0004\b\u0018\u0010\u0019\"\u0004\b\u001A\u0010\u001BR \u0010\u001C\u001A\b\u0012\u0004\u0012\u00020\u001D0\u0006X\u0086\u000E¢\u0006\u000E\n\u0000\u001A\u0004\b\u001E\u0010\t\"\u0004\b\u001F\u0010\u000BR\u001C\u0010 \u001A\u0004\u0018\u00010\u0011X\u0086\u000E¢\u0006\u000E\n\u0000\u001A\u0004\b!\u0010\u0013\"\u0004\b\"\u0010\u0015¨\u0006%"}, d2 = {"Lcom/kakao/tv/ad/model/Creative;", "", "builder", "Lcom/kakao/tv/ad/model/Creative$Builder;", "(Lcom/kakao/tv/ad/model/Creative$Builder;)V", "companionAds", "", "Lcom/kakao/tv/ad/model/CompanionAd;", "getCompanionAds", "()Ljava/util/List;", "setCompanionAds", "(Ljava/util/List;)V", "creativeExtensions", "Lcom/kakao/tv/ad/model/CreativeExtension;", "getCreativeExtensions", "setCreativeExtensions", "id", "", "getId", "()Ljava/lang/String;", "setId", "(Ljava/lang/String;)V", "linear", "Lcom/kakao/tv/ad/model/Linear;", "getLinear", "()Lcom/kakao/tv/ad/model/Linear;", "setLinear", "(Lcom/kakao/tv/ad/model/Linear;)V", "nonLinearAds", "Lcom/kakao/tv/ad/model/NonLinear;", "getNonLinearAds", "setNonLinearAds", "sequence", "getSequence", "setSequence", "Builder", "Companion", "kakaotv-ad-release"}, k = 1, mv = {1, 4, 1})
public final class Creative {
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000@\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010!\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000E\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0002\u0018\u00002\u00020\u0001B\u0005¢\u0006\u0002\u0010\u0002J\u0006\u0010!\u001A\u00020\"J\u000E\u0010\u0003\u001A\u00020\u00002\u0006\u0010#\u001A\u00020\u0005J\u000E\u0010\n\u001A\u00020\u00002\u0006\u0010#\u001A\u00020\u000BJ\u0010\u0010\u000E\u001A\u00020\u00002\b\u0010#\u001A\u0004\u0018\u00010\u000FJ\u0010\u0010\u0014\u001A\u00020\u00002\b\u0010#\u001A\u0004\u0018\u00010\u0015J\u000E\u0010\u001A\u001A\u00020\u00002\u0006\u0010#\u001A\u00020\u001BJ\u0010\u0010\u001E\u001A\u00020\u00002\b\u0010#\u001A\u0004\u0018\u00010\u000FR \u0010\u0003\u001A\b\u0012\u0004\u0012\u00020\u00050\u0004X\u0086\u000E¢\u0006\u000E\n\u0000\u001A\u0004\b\u0006\u0010\u0007\"\u0004\b\b\u0010\tR \u0010\n\u001A\b\u0012\u0004\u0012\u00020\u000B0\u0004X\u0086\u000E¢\u0006\u000E\n\u0000\u001A\u0004\b\f\u0010\u0007\"\u0004\b\r\u0010\tR\u001C\u0010\u000E\u001A\u0004\u0018\u00010\u000FX\u0086\u000E¢\u0006\u000E\n\u0000\u001A\u0004\b\u0010\u0010\u0011\"\u0004\b\u0012\u0010\u0013R\u001C\u0010\u0014\u001A\u0004\u0018\u00010\u0015X\u0086\u000E¢\u0006\u000E\n\u0000\u001A\u0004\b\u0016\u0010\u0017\"\u0004\b\u0018\u0010\u0019R \u0010\u001A\u001A\b\u0012\u0004\u0012\u00020\u001B0\u0004X\u0086\u000E¢\u0006\u000E\n\u0000\u001A\u0004\b\u001C\u0010\u0007\"\u0004\b\u001D\u0010\tR\u001C\u0010\u001E\u001A\u0004\u0018\u00010\u000FX\u0086\u000E¢\u0006\u000E\n\u0000\u001A\u0004\b\u001F\u0010\u0011\"\u0004\b \u0010\u0013¨\u0006$"}, d2 = {"Lcom/kakao/tv/ad/model/Creative$Builder;", "", "()V", "companionAds", "", "Lcom/kakao/tv/ad/model/CompanionAd;", "getCompanionAds", "()Ljava/util/List;", "setCompanionAds", "(Ljava/util/List;)V", "creativeExtensions", "Lcom/kakao/tv/ad/model/CreativeExtension;", "getCreativeExtensions", "setCreativeExtensions", "id", "", "getId", "()Ljava/lang/String;", "setId", "(Ljava/lang/String;)V", "linear", "Lcom/kakao/tv/ad/model/Linear;", "getLinear", "()Lcom/kakao/tv/ad/model/Linear;", "setLinear", "(Lcom/kakao/tv/ad/model/Linear;)V", "nonLinearAds", "Lcom/kakao/tv/ad/model/NonLinear;", "getNonLinearAds", "setNonLinearAds", "sequence", "getSequence", "setSequence", "build", "Lcom/kakao/tv/ad/model/Creative;", "value", "kakaotv-ad-release"}, k = 1, mv = {1, 4, 1})
    public static final class Builder {
        private List companionAds;
        private List creativeExtensions;
        private String id;
        private Linear linear;
        private List nonLinearAds;
        private String sequence;

        public Builder() {
            super();
            this.creativeExtensions = new ArrayList();
            this.companionAds = new ArrayList();
            this.nonLinearAds = new ArrayList();
        }

        public final Creative build() {
            return new Creative(this);
        }

        public final Builder companionAds(CompanionAd companionAd0) {
            A.checkNotNullParameter(companionAd0, "value");
            this.companionAds.add(companionAd0);
            return this;
        }

        public final Builder creativeExtensions(CreativeExtension creativeExtension0) {
            A.checkNotNullParameter(creativeExtension0, "value");
            this.creativeExtensions.add(creativeExtension0);
            return this;
        }

        public final List getCompanionAds() {
            return this.companionAds;
        }

        public final List getCreativeExtensions() {
            return this.creativeExtensions;
        }

        public final String getId() {
            return this.id;
        }

        public final Linear getLinear() {
            return this.linear;
        }

        public final List getNonLinearAds() {
            return this.nonLinearAds;
        }

        public final String getSequence() {
            return this.sequence;
        }

        public final Builder id(String s) {
            this.id = s;
            return this;
        }

        public final Builder linear(Linear linear0) {
            this.linear = linear0;
            return this;
        }

        public final Builder nonLinearAds(NonLinear nonLinear0) {
            A.checkNotNullParameter(nonLinear0, "value");
            this.nonLinearAds.add(nonLinear0);
            return this;
        }

        public final Builder sequence(String s) {
            this.sequence = s;
            return this;
        }

        public final void setCompanionAds(List list0) {
            A.checkNotNullParameter(list0, "<set-?>");
            this.companionAds = list0;
        }

        public final void setCreativeExtensions(List list0) {
            A.checkNotNullParameter(list0, "<set-?>");
            this.creativeExtensions = list0;
        }

        public final void setId(String s) {
            this.id = s;
        }

        public final void setLinear(Linear linear0) {
            this.linear = linear0;
        }

        public final void setNonLinearAds(List list0) {
            A.checkNotNullParameter(list0, "<set-?>");
            this.nonLinearAds = list0;
        }

        public final void setSequence(String s) {
            this.sequence = s;
        }
    }

    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\b\u0010\u0003\u001A\u00020\u0004H\u0007¨\u0006\u0005"}, d2 = {"Lcom/kakao/tv/ad/model/Creative$Companion;", "", "()V", "builder", "Lcom/kakao/tv/ad/model/Creative$Builder;", "kakaotv-ad-release"}, k = 1, mv = {1, 4, 1})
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
    private List companionAds;
    private List creativeExtensions;
    private String id;
    private Linear linear;
    private List nonLinearAds;
    private String sequence;

    static {
        Creative.Companion = new Companion(null);
    }

    public Creative(Builder creative$Builder0) {
        A.checkNotNullParameter(creative$Builder0, "builder");
        super();
        this.id = creative$Builder0.getId();
        this.sequence = creative$Builder0.getSequence();
        this.creativeExtensions = creative$Builder0.getCreativeExtensions();
        this.linear = creative$Builder0.getLinear();
        this.companionAds = creative$Builder0.getCompanionAds();
        this.nonLinearAds = creative$Builder0.getNonLinearAds();
    }

    public static final Builder builder() {
        return Creative.Companion.builder();
    }

    public final List getCompanionAds() {
        return this.companionAds;
    }

    public final List getCreativeExtensions() {
        return this.creativeExtensions;
    }

    public final String getId() {
        return this.id;
    }

    public final Linear getLinear() {
        return this.linear;
    }

    public final List getNonLinearAds() {
        return this.nonLinearAds;
    }

    public final String getSequence() {
        return this.sequence;
    }

    public final void setCompanionAds(List list0) {
        A.checkNotNullParameter(list0, "<set-?>");
        this.companionAds = list0;
    }

    public final void setCreativeExtensions(List list0) {
        A.checkNotNullParameter(list0, "<set-?>");
        this.creativeExtensions = list0;
    }

    public final void setId(String s) {
        this.id = s;
    }

    public final void setLinear(Linear linear0) {
        this.linear = linear0;
    }

    public final void setNonLinearAds(List list0) {
        A.checkNotNullParameter(list0, "<set-?>");
        this.nonLinearAds = list0;
    }

    public final void setSequence(String s) {
        this.sequence = s;
    }
}

