package com.kakao.tv.common.model.katz;

import androidx.annotation.Keep;
import androidx.compose.animation.j0;
import kotlin.Metadata;
import kotlin.jvm.internal.A;
import kotlin.jvm.internal.s;

@Keep
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000E\n\u0002\b\t\n\u0002\u0010\u000B\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B\u001D\u0012\n\b\u0002\u0010\u0002\u001A\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0004\u001A\u0004\u0018\u00010\u0003¢\u0006\u0002\u0010\u0005J\u000B\u0010\t\u001A\u0004\u0018\u00010\u0003HÆ\u0003J\u000B\u0010\n\u001A\u0004\u0018\u00010\u0003HÆ\u0003J!\u0010\u000B\u001A\u00020\u00002\n\b\u0002\u0010\u0002\u001A\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001A\u0004\u0018\u00010\u0003HÆ\u0001J\u0013\u0010\f\u001A\u00020\r2\b\u0010\u000E\u001A\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u000F\u001A\u00020\u0010HÖ\u0001J\t\u0010\u0011\u001A\u00020\u0003HÖ\u0001R\u0013\u0010\u0004\u001A\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001A\u0004\b\u0006\u0010\u0007R\u0013\u0010\u0002\u001A\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001A\u0004\b\b\u0010\u0007¨\u0006\u0012"}, d2 = {"Lcom/kakao/tv/common/model/katz/PurchaseData;", "", "purchaseLink", "", "guideMessage", "(Ljava/lang/String;Ljava/lang/String;)V", "getGuideMessage", "()Ljava/lang/String;", "getPurchaseLink", "component1", "component2", "copy", "equals", "", "other", "hashCode", "", "toString", "kakaotv-common-release"}, k = 1, mv = {1, 4, 1})
public final class PurchaseData {
    private final String guideMessage;
    private final String purchaseLink;

    public PurchaseData() {
        this(null, null, 3, null);
    }

    public PurchaseData(String s, String s1) {
        super();
        this.purchaseLink = s;
        this.guideMessage = s1;
    }

    public PurchaseData(String s, String s1, int v, s s2) {
        if((v & 1) != 0) {
            s = null;
        }
        if((v & 2) != 0) {
            s1 = null;
        }
        this(s, s1);
    }

    public final String component1() {
        return this.purchaseLink;
    }

    public final String component2() {
        return this.guideMessage;
    }

    public final PurchaseData copy(String s, String s1) {
        return new PurchaseData(s, s1);
    }

    public static PurchaseData copy$default(PurchaseData purchaseData0, String s, String s1, int v, Object object0) {
        if((v & 1) != 0) {
            s = purchaseData0.purchaseLink;
        }
        if((v & 2) != 0) {
            s1 = purchaseData0.guideMessage;
        }
        return purchaseData0.copy(s, s1);
    }

    // 去混淆评级： 低(30)
    @Override
    public boolean equals(Object object0) {
        return this == object0 || object0 instanceof PurchaseData && A.areEqual(this.purchaseLink, ((PurchaseData)object0).purchaseLink) && A.areEqual(this.guideMessage, ((PurchaseData)object0).guideMessage);
    }

    public final String getGuideMessage() {
        return this.guideMessage;
    }

    public final String getPurchaseLink() {
        return this.purchaseLink;
    }

    @Override
    public int hashCode() {
        int v = 0;
        int v1 = this.purchaseLink == null ? 0 : this.purchaseLink.hashCode();
        String s = this.guideMessage;
        if(s != null) {
            v = s.hashCode();
        }
        return v1 * 0x1F + v;
    }

    @Override
    public String toString() {
        StringBuilder stringBuilder0 = new StringBuilder("PurchaseData(purchaseLink=");
        stringBuilder0.append(this.purchaseLink);
        stringBuilder0.append(", guideMessage=");
        return j0.r(stringBuilder0, this.guideMessage, ")");
    }
}

