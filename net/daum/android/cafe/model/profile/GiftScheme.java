package net.daum.android.cafe.model.profile;

import kotlin.Metadata;
import kotlin.jvm.internal.A;

@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000E\n\u0002\b\u0007\n\u0002\u0010\u000B\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B\u000F\u0012\u0006\u0010\u0002\u001A\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\t\u0010\b\u001A\u00020\u0003HÆ\u0003J\u0013\u0010\t\u001A\u00020\u00002\b\b\u0002\u0010\u0002\u001A\u00020\u0003HÆ\u0001J\u0013\u0010\n\u001A\u00020\u000B2\b\u0010\f\u001A\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\r\u001A\u00020\u000EHÖ\u0001J\t\u0010\u000F\u001A\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001A\u00020\u0003¢\u0006\b\n\u0000\u001A\u0004\b\u0006\u0010\u0007¨\u0006\u0010"}, d2 = {"Lnet/daum/android/cafe/model/profile/GiftScheme;", "", "schemeParameter", "", "<init>", "(Ljava/lang/String;)V", "getSchemeParameter", "()Ljava/lang/String;", "component1", "copy", "equals", "", "other", "hashCode", "", "toString", "app_prodRelease"}, k = 1, mv = {2, 2, 0}, xi = 0x30)
public final class GiftScheme {
    public static final int $stable;
    private final String schemeParameter;

    public GiftScheme(String s) {
        A.checkNotNullParameter(s, "schemeParameter");
        super();
        this.schemeParameter = s;
    }

    public final String component1() {
        return this.schemeParameter;
    }

    public final GiftScheme copy(String s) {
        A.checkNotNullParameter(s, "schemeParameter");
        return new GiftScheme(s);
    }

    public static GiftScheme copy$default(GiftScheme giftScheme0, String s, int v, Object object0) {
        if((v & 1) != 0) {
            s = giftScheme0.schemeParameter;
        }
        return giftScheme0.copy(s);
    }

    @Override
    public boolean equals(Object object0) {
        if(this == object0) {
            return true;
        }
        return object0 instanceof GiftScheme ? A.areEqual(this.schemeParameter, ((GiftScheme)object0).schemeParameter) : false;
    }

    public final String getSchemeParameter() {
        return this.schemeParameter;
    }

    @Override
    public int hashCode() {
        return this.schemeParameter.hashCode();
    }

    @Override
    public String toString() {
        return "GiftScheme(schemeParameter=" + this.schemeParameter + ")";
    }
}

