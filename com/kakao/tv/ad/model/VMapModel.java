package com.kakao.tv.ad.model;

import java.util.ArrayList;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.A;
import net.daum.android.cafe.widget.errorlayout.d;

@Metadata(bv = {1, 0, 3}, d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010!\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0010\n\u0002\u0010\u000B\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000E\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001:\u0001\u001FB5\u0012\b\u0010\u0002\u001A\u0004\u0018\u00010\u0003\u0012\f\u0010\u0004\u001A\b\u0012\u0004\u0012\u00020\u00030\u0005\u0012\b\u0010\u0006\u001A\u0004\u0018\u00010\u0003\u0012\f\u0010\u0007\u001A\b\u0012\u0004\u0012\u00020\b0\u0005¢\u0006\u0002\u0010\tJ\u000B\u0010\u0013\u001A\u0004\u0018\u00010\u0003HÆ\u0003J\u000F\u0010\u0014\u001A\b\u0012\u0004\u0012\u00020\u00030\u0005HÆ\u0003J\u000B\u0010\u0015\u001A\u0004\u0018\u00010\u0003HÆ\u0003J\u000F\u0010\u0016\u001A\b\u0012\u0004\u0012\u00020\b0\u0005HÆ\u0003JA\u0010\u0017\u001A\u00020\u00002\n\b\u0002\u0010\u0002\u001A\u0004\u0018\u00010\u00032\u000E\b\u0002\u0010\u0004\u001A\b\u0012\u0004\u0012\u00020\u00030\u00052\n\b\u0002\u0010\u0006\u001A\u0004\u0018\u00010\u00032\u000E\b\u0002\u0010\u0007\u001A\b\u0012\u0004\u0012\u00020\b0\u0005HÆ\u0001J\u0013\u0010\u0018\u001A\u00020\u00192\b\u0010\u001A\u001A\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u001B\u001A\u00020\u001CHÖ\u0001J\t\u0010\u001D\u001A\u00020\u001EHÖ\u0001R\u0017\u0010\u0007\u001A\b\u0012\u0004\u0012\u00020\b0\u0005¢\u0006\b\n\u0000\u001A\u0004\b\n\u0010\u000BR\u0017\u0010\u0004\u001A\b\u0012\u0004\u0012\u00020\u00030\u0005¢\u0006\b\n\u0000\u001A\u0004\b\f\u0010\u000BR\u001C\u0010\u0006\u001A\u0004\u0018\u00010\u0003X\u0086\u000E¢\u0006\u000E\n\u0000\u001A\u0004\b\r\u0010\u000E\"\u0004\b\u000F\u0010\u0010R\u001C\u0010\u0002\u001A\u0004\u0018\u00010\u0003X\u0086\u000E¢\u0006\u000E\n\u0000\u001A\u0004\b\u0011\u0010\u000E\"\u0004\b\u0012\u0010\u0010¨\u0006 "}, d2 = {"Lcom/kakao/tv/ad/model/VMapModel;", "", "preRoll", "Lcom/kakao/tv/ad/model/AdBreak;", "midRollList", "", "postRoll", "extensions", "Lcom/kakao/tv/ad/model/Extension;", "(Lcom/kakao/tv/ad/model/AdBreak;Ljava/util/List;Lcom/kakao/tv/ad/model/AdBreak;Ljava/util/List;)V", "getExtensions", "()Ljava/util/List;", "getMidRollList", "getPostRoll", "()Lcom/kakao/tv/ad/model/AdBreak;", "setPostRoll", "(Lcom/kakao/tv/ad/model/AdBreak;)V", "getPreRoll", "setPreRoll", "component1", "component2", "component3", "component4", "copy", "equals", "", "other", "hashCode", "", "toString", "", "Builder", "kakaotv-ad-release"}, k = 1, mv = {1, 4, 1})
public final class VMapModel {
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0000\u0018\u00002\u00020\u0001B\u0005¢\u0006\u0002\u0010\u0002J\u000E\u0010\u000B\u001A\u00020\u00002\u0006\u0010\f\u001A\u00020\bJ\u0006\u0010\r\u001A\u00020\u000EJ\u0014\u0010\u000F\u001A\u00020\u00002\f\u0010\f\u001A\b\u0012\u0004\u0012\u00020\u00050\u0010J\u000E\u0010\t\u001A\u00020\u00002\u0006\u0010\f\u001A\u00020\bJ\u000E\u0010\n\u001A\u00020\u00002\u0006\u0010\f\u001A\u00020\bR\u001E\u0010\u0003\u001A\u0012\u0012\u0004\u0012\u00020\u00050\u0004j\b\u0012\u0004\u0012\u00020\u0005`\u0006X\u0082\u000E¢\u0006\u0002\n\u0000R\u001E\u0010\u0007\u001A\u0012\u0012\u0004\u0012\u00020\b0\u0004j\b\u0012\u0004\u0012\u00020\b`\u0006X\u0082\u0004¢\u0006\u0002\n\u0000R\u0010\u0010\t\u001A\u0004\u0018\u00010\bX\u0082\u000E¢\u0006\u0002\n\u0000R\u0010\u0010\n\u001A\u0004\u0018\u00010\bX\u0082\u000E¢\u0006\u0002\n\u0000¨\u0006\u0011"}, d2 = {"Lcom/kakao/tv/ad/model/VMapModel$Builder;", "", "()V", "extensions", "Ljava/util/ArrayList;", "Lcom/kakao/tv/ad/model/Extension;", "Lkotlin/collections/ArrayList;", "midRollList", "Lcom/kakao/tv/ad/model/AdBreak;", "postRoll", "preRoll", "addMidRoll", "value", "build", "Lcom/kakao/tv/ad/model/VMapModel;", "extension", "", "kakaotv-ad-release"}, k = 1, mv = {1, 4, 1})
    public static final class Builder {
        private ArrayList extensions;
        private final ArrayList midRollList;
        private AdBreak postRoll;
        private AdBreak preRoll;

        public Builder() {
            super();
            this.midRollList = new ArrayList();
            this.extensions = new ArrayList();
        }

        public final Builder addMidRoll(AdBreak adBreak0) {
            A.checkNotNullParameter(adBreak0, "value");
            this.midRollList.add(adBreak0);
            return this;
        }

        public final VMapModel build() {
            return new VMapModel(this.preRoll, this.midRollList, this.postRoll, this.extensions);
        }

        public final Builder extension(List list0) {
            A.checkNotNullParameter(list0, "value");
            this.extensions.addAll(list0);
            return this;
        }

        public final Builder postRoll(AdBreak adBreak0) {
            A.checkNotNullParameter(adBreak0, "value");
            this.postRoll = adBreak0;
            return this;
        }

        public final Builder preRoll(AdBreak adBreak0) {
            A.checkNotNullParameter(adBreak0, "value");
            this.preRoll = adBreak0;
            return this;
        }
    }

    private final List extensions;
    private final List midRollList;
    private AdBreak postRoll;
    private AdBreak preRoll;

    public VMapModel(AdBreak adBreak0, List list0, AdBreak adBreak1, List list1) {
        A.checkNotNullParameter(list0, "midRollList");
        A.checkNotNullParameter(list1, "extensions");
        super();
        this.preRoll = adBreak0;
        this.midRollList = list0;
        this.postRoll = adBreak1;
        this.extensions = list1;
    }

    public final AdBreak component1() {
        return this.preRoll;
    }

    public final List component2() {
        return this.midRollList;
    }

    public final AdBreak component3() {
        return this.postRoll;
    }

    public final List component4() {
        return this.extensions;
    }

    public final VMapModel copy(AdBreak adBreak0, List list0, AdBreak adBreak1, List list1) {
        A.checkNotNullParameter(list0, "midRollList");
        A.checkNotNullParameter(list1, "extensions");
        return new VMapModel(adBreak0, list0, adBreak1, list1);
    }

    public static VMapModel copy$default(VMapModel vMapModel0, AdBreak adBreak0, List list0, AdBreak adBreak1, List list1, int v, Object object0) {
        if((v & 1) != 0) {
            adBreak0 = vMapModel0.preRoll;
        }
        if((v & 2) != 0) {
            list0 = vMapModel0.midRollList;
        }
        if((v & 4) != 0) {
            adBreak1 = vMapModel0.postRoll;
        }
        if((v & 8) != 0) {
            list1 = vMapModel0.extensions;
        }
        return vMapModel0.copy(adBreak0, list0, adBreak1, list1);
    }

    // 去混淆评级： 中等(50)
    @Override
    public boolean equals(Object object0) {
        return this == object0 || object0 instanceof VMapModel && A.areEqual(this.preRoll, ((VMapModel)object0).preRoll) && A.areEqual(this.midRollList, ((VMapModel)object0).midRollList) && A.areEqual(this.postRoll, ((VMapModel)object0).postRoll) && A.areEqual(this.extensions, ((VMapModel)object0).extensions);
    }

    public final List getExtensions() {
        return this.extensions;
    }

    public final List getMidRollList() {
        return this.midRollList;
    }

    public final AdBreak getPostRoll() {
        return this.postRoll;
    }

    public final AdBreak getPreRoll() {
        return this.preRoll;
    }

    @Override
    public int hashCode() {
        int v = 0;
        int v1 = this.preRoll == null ? 0 : this.preRoll.hashCode();
        int v2 = this.midRollList == null ? 0 : this.midRollList.hashCode();
        int v3 = this.postRoll == null ? 0 : this.postRoll.hashCode();
        List list0 = this.extensions;
        if(list0 != null) {
            v = list0.hashCode();
        }
        return ((v1 * 0x1F + v2) * 0x1F + v3) * 0x1F + v;
    }

    public final void setPostRoll(AdBreak adBreak0) {
        this.postRoll = adBreak0;
    }

    public final void setPreRoll(AdBreak adBreak0) {
        this.preRoll = adBreak0;
    }

    @Override
    public String toString() {
        StringBuilder stringBuilder0 = new StringBuilder("VMapModel(preRoll=");
        stringBuilder0.append(this.preRoll);
        stringBuilder0.append(", midRollList=");
        stringBuilder0.append(this.midRollList);
        stringBuilder0.append(", postRoll=");
        stringBuilder0.append(this.postRoll);
        stringBuilder0.append(", extensions=");
        return d.d(stringBuilder0, this.extensions, ")");
    }
}

