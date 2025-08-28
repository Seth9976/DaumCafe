package com.kakao.tv.ad.model;

import java.util.ArrayList;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.A;
import kotlin.jvm.internal.s;

@Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u001E\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010!\n\u0002\u0018\u0002\n\u0002\b\u0005\u0018\u0000 \u000B2\u00020\u0001:\u0002\n\u000BB\u000F\b\u0000\u0012\u0006\u0010\u0002\u001A\u00020\u0003¢\u0006\u0002\u0010\u0004R\u0017\u0010\u0005\u001A\b\u0012\u0004\u0012\u00020\u00070\u0006¢\u0006\b\n\u0000\u001A\u0004\b\b\u0010\t¨\u0006\f"}, d2 = {"Lcom/kakao/tv/ad/model/VastModel;", "", "builder", "Lcom/kakao/tv/ad/model/VastModel$Builder;", "(Lcom/kakao/tv/ad/model/VastModel$Builder;)V", "vastAdModels", "", "Lcom/kakao/tv/ad/model/VastAdModel;", "getVastAdModels", "()Ljava/util/List;", "Builder", "Companion", "kakaotv-ad-release"}, k = 1, mv = {1, 4, 1})
public final class VastModel {
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u001E\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010!\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0000\u0018\u00002\u00020\u0001B\u0005¢\u0006\u0002\u0010\u0002J\u000E\u0010\n\u001A\u00020\u00002\u0006\u0010\u000B\u001A\u00020\u0005J\u0006\u0010\f\u001A\u00020\rR \u0010\u0003\u001A\b\u0012\u0004\u0012\u00020\u00050\u0004X\u0086\u000E¢\u0006\u000E\n\u0000\u001A\u0004\b\u0006\u0010\u0007\"\u0004\b\b\u0010\t¨\u0006\u000E"}, d2 = {"Lcom/kakao/tv/ad/model/VastModel$Builder;", "", "()V", "vastAdModels", "", "Lcom/kakao/tv/ad/model/VastAdModel;", "getVastAdModels", "()Ljava/util/List;", "setVastAdModels", "(Ljava/util/List;)V", "addVastAdModel", "value", "build", "Lcom/kakao/tv/ad/model/VastModel;", "kakaotv-ad-release"}, k = 1, mv = {1, 4, 1})
    public static final class Builder {
        private List vastAdModels;

        public Builder() {
            super();
            this.vastAdModels = new ArrayList();
        }

        public final Builder addVastAdModel(VastAdModel vastAdModel0) {
            A.checkNotNullParameter(vastAdModel0, "value");
            this.vastAdModels.add(vastAdModel0);
            return this;
        }

        public final VastModel build() {
            return new VastModel(this);
        }

        public final List getVastAdModels() {
            return this.vastAdModels;
        }

        public final void setVastAdModels(List list0) {
            A.checkNotNullParameter(list0, "<set-?>");
            this.vastAdModels = list0;
        }
    }

    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\b\u0010\u0003\u001A\u00020\u0004H\u0007¨\u0006\u0005"}, d2 = {"Lcom/kakao/tv/ad/model/VastModel$Companion;", "", "()V", "builder", "Lcom/kakao/tv/ad/model/VastModel$Builder;", "kakaotv-ad-release"}, k = 1, mv = {1, 4, 1})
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
    private final List vastAdModels;

    static {
        VastModel.Companion = new Companion(null);
    }

    public VastModel(Builder vastModel$Builder0) {
        A.checkNotNullParameter(vastModel$Builder0, "builder");
        super();
        this.vastAdModels = vastModel$Builder0.getVastAdModels();
    }

    public static final Builder builder() {
        return VastModel.Companion.builder();
    }

    public final List getVastAdModels() {
        return this.vastAdModels;
    }
}

