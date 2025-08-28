package com.kakao.tv.ad.model;

import kotlin.Metadata;
import kotlin.jvm.internal.A;
import kotlin.jvm.internal.s;

@Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u001A\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\u0018\u0000 \f2\u00020\u0001:\u0002\u000B\fB\u000F\b\u0000\u0012\u0006\u0010\u0002\u001A\u00020\u0003¢\u0006\u0002\u0010\u0004R\u001C\u0010\u0005\u001A\u0004\u0018\u00010\u0006X\u0086\u000E¢\u0006\u000E\n\u0000\u001A\u0004\b\u0007\u0010\b\"\u0004\b\t\u0010\n¨\u0006\r"}, d2 = {"Lcom/kakao/tv/ad/model/VastAdData;", "", "builder", "Lcom/kakao/tv/ad/model/VastAdData$Builder;", "(Lcom/kakao/tv/ad/model/VastAdData$Builder;)V", "vastModel", "Lcom/kakao/tv/ad/model/VastModel;", "getVastModel", "()Lcom/kakao/tv/ad/model/VastModel;", "setVastModel", "(Lcom/kakao/tv/ad/model/VastModel;)V", "Builder", "Companion", "kakaotv-ad-release"}, k = 1, mv = {1, 4, 1})
public final class VastAdData {
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u001C\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0002\u0018\u00002\u00020\u0001B\u0005¢\u0006\u0002\u0010\u0002J\u0006\u0010\t\u001A\u00020\nJ\u000E\u0010\u0003\u001A\u00020\u00002\u0006\u0010\u000B\u001A\u00020\u0004R\u001C\u0010\u0003\u001A\u0004\u0018\u00010\u0004X\u0086\u000E¢\u0006\u000E\n\u0000\u001A\u0004\b\u0005\u0010\u0006\"\u0004\b\u0007\u0010\b¨\u0006\f"}, d2 = {"Lcom/kakao/tv/ad/model/VastAdData$Builder;", "", "()V", "vastModel", "Lcom/kakao/tv/ad/model/VastModel;", "getVastModel", "()Lcom/kakao/tv/ad/model/VastModel;", "setVastModel", "(Lcom/kakao/tv/ad/model/VastModel;)V", "build", "Lcom/kakao/tv/ad/model/VastAdData;", "value", "kakaotv-ad-release"}, k = 1, mv = {1, 4, 1})
    public static final class Builder {
        private VastModel vastModel;

        public Builder() {
            super();
        }

        public final VastAdData build() {
            return new VastAdData(this);
        }

        public final VastModel getVastModel() {
            return this.vastModel;
        }

        public final void setVastModel(VastModel vastModel0) {
            this.vastModel = vastModel0;
        }

        public final Builder vastModel(VastModel vastModel0) {
            A.checkNotNullParameter(vastModel0, "value");
            this.vastModel = vastModel0;
            return this;
        }
    }

    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\b\u0010\u0003\u001A\u00020\u0004H\u0007¨\u0006\u0005"}, d2 = {"Lcom/kakao/tv/ad/model/VastAdData$Companion;", "", "()V", "builder", "Lcom/kakao/tv/ad/model/VastAdData$Builder;", "kakaotv-ad-release"}, k = 1, mv = {1, 4, 1})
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
    private VastModel vastModel;

    static {
        VastAdData.Companion = new Companion(null);
    }

    public VastAdData(Builder vastAdData$Builder0) {
        A.checkNotNullParameter(vastAdData$Builder0, "builder");
        super();
        this.vastModel = vastAdData$Builder0.getVastModel();
    }

    public static final Builder builder() {
        return VastAdData.Companion.builder();
    }

    public final VastModel getVastModel() {
        return this.vastModel;
    }

    public final void setVastModel(VastModel vastModel0) {
        this.vastModel = vastModel0;
    }
}

