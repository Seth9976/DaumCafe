package cd;

import kotlin.jvm.internal.A;
import net.daum.android.cafe.v5.presentation.model.OcafeBanner;

public final class a implements l {
    public static final int $stable;
    public final OcafeBanner a;

    public a(OcafeBanner ocafeBanner0) {
        A.checkNotNullParameter(ocafeBanner0, "banner");
        super();
        this.a = ocafeBanner0;
    }

    public final OcafeBanner component1() {
        return this.a;
    }

    public final a copy(OcafeBanner ocafeBanner0) {
        A.checkNotNullParameter(ocafeBanner0, "banner");
        return new a(ocafeBanner0);
    }

    public static a copy$default(a a0, OcafeBanner ocafeBanner0, int v, Object object0) {
        if((v & 1) != 0) {
            ocafeBanner0 = a0.a;
        }
        return a0.copy(ocafeBanner0);
    }

    @Override
    public boolean equals(Object object0) {
        if(this == object0) {
            return true;
        }
        return object0 instanceof a ? A.areEqual(this.a, ((a)object0).a) : false;
    }

    public final OcafeBanner getBanner() {
        return this.a;
    }

    @Override  // cd.l
    public String getContentType() {
        return l.super.getContentType();
    }

    @Override
    public int hashCode() {
        return this.a.hashCode();
    }

    @Override
    public String toString() {
        return "Banner(banner=" + this.a + ")";
    }
}

