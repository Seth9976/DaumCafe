package com.kakao.tv.common.model.katz;

import kotlin.Metadata;
import kotlin.text.T;

@Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u001A\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000B\n\u0002\b\u0005\b\u0016\u0018\u00002\u00020\u0001B\u000F\u0012\b\u0010\u0002\u001A\u0004\u0018\u00010\u0003¢\u0006\u0002\u0010\u0004R\u0011\u0010\u0005\u001A\u00020\u00068F¢\u0006\u0006\u001A\u0004\b\u0007\u0010\bR\u0013\u0010\u0002\u001A\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001A\u0004\b\t\u0010\n¨\u0006\u000B"}, d2 = {"Lcom/kakao/tv/common/model/katz/Purchasable;", "", "purchase", "Lcom/kakao/tv/common/model/katz/PurchaseData;", "(Lcom/kakao/tv/common/model/katz/PurchaseData;)V", "hasPreview", "", "getHasPreview", "()Z", "getPurchase", "()Lcom/kakao/tv/common/model/katz/PurchaseData;", "kakaotv-common-release"}, k = 1, mv = {1, 4, 1})
public class Purchasable {
    private final PurchaseData purchase;

    public Purchasable(PurchaseData purchaseData0) {
        super();
        this.purchase = purchaseData0;
    }

    public final boolean getHasPreview() {
        String s = this.purchase == null ? null : this.purchase.getPurchaseLink();
        return s == null || T.isBlank(s) ? 0 : 1;
    }

    public final PurchaseData getPurchase() {
        return this.purchase;
    }
}

