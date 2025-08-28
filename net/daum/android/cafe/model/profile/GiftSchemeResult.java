package net.daum.android.cafe.model.profile;

import kotlin.Metadata;
import kotlin.jvm.internal.A;
import net.daum.android.cafe.model.RequestResult;

@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u000B\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000E\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001B\u000F\u0012\u0006\u0010\u0002\u001A\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\t\u0010\b\u001A\u00020\u0003HÆ\u0003J\u0013\u0010\t\u001A\u00020\u00002\b\b\u0002\u0010\u0002\u001A\u00020\u0003HÆ\u0001J\u0013\u0010\n\u001A\u00020\u000B2\b\u0010\f\u001A\u0004\u0018\u00010\rHÖ\u0003J\t\u0010\u000E\u001A\u00020\u000FHÖ\u0001J\t\u0010\u0010\u001A\u00020\u0011HÖ\u0001R\u0011\u0010\u0002\u001A\u00020\u0003¢\u0006\b\n\u0000\u001A\u0004\b\u0006\u0010\u0007¨\u0006\u0012"}, d2 = {"Lnet/daum/android/cafe/model/profile/GiftSchemeResult;", "Lnet/daum/android/cafe/model/RequestResult;", "giftScheme", "Lnet/daum/android/cafe/model/profile/GiftScheme;", "<init>", "(Lnet/daum/android/cafe/model/profile/GiftScheme;)V", "getGiftScheme", "()Lnet/daum/android/cafe/model/profile/GiftScheme;", "component1", "copy", "equals", "", "other", "", "hashCode", "", "toString", "", "app_prodRelease"}, k = 1, mv = {2, 2, 0}, xi = 0x30)
public final class GiftSchemeResult extends RequestResult {
    public static final int $stable = 8;
    private final GiftScheme giftScheme;

    public GiftSchemeResult(GiftScheme giftScheme0) {
        A.checkNotNullParameter(giftScheme0, "giftScheme");
        super();
        this.giftScheme = giftScheme0;
    }

    public final GiftScheme component1() {
        return this.giftScheme;
    }

    public final GiftSchemeResult copy(GiftScheme giftScheme0) {
        A.checkNotNullParameter(giftScheme0, "giftScheme");
        return new GiftSchemeResult(giftScheme0);
    }

    public static GiftSchemeResult copy$default(GiftSchemeResult giftSchemeResult0, GiftScheme giftScheme0, int v, Object object0) {
        if((v & 1) != 0) {
            giftScheme0 = giftSchemeResult0.giftScheme;
        }
        return giftSchemeResult0.copy(giftScheme0);
    }

    @Override
    public boolean equals(Object object0) {
        if(this == object0) {
            return true;
        }
        return object0 instanceof GiftSchemeResult ? A.areEqual(this.giftScheme, ((GiftSchemeResult)object0).giftScheme) : false;
    }

    public final GiftScheme getGiftScheme() {
        return this.giftScheme;
    }

    @Override
    public int hashCode() {
        return this.giftScheme.hashCode();
    }

    @Override  // net.daum.android.cafe.model.RequestResult
    public String toString() {
        return "GiftSchemeResult(giftScheme=" + this.giftScheme + ")";
    }
}

