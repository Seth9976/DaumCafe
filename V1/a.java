package v1;

import android.net.Uri;
import androidx.compose.animation.j0;
import java.time.Instant;
import java.util.List;
import kotlin.jvm.internal.A;
import kotlin.jvm.internal.s;
import u1.b;
import u1.c;

public final class a {
    public final c a;
    public final String b;
    public final Uri c;
    public final Uri d;
    public final List e;
    public final Instant f;
    public final Instant g;
    public final b h;
    public final h i;

    public a(c c0, String s, Uri uri0, Uri uri1, List list0, Instant instant0, Instant instant1, b b0, h h0) {
        A.checkNotNullParameter(c0, "buyer");
        A.checkNotNullParameter(s, "name");
        A.checkNotNullParameter(uri0, "dailyUpdateUri");
        A.checkNotNullParameter(uri1, "biddingLogicUri");
        A.checkNotNullParameter(list0, "ads");
        super();
        this.a = c0;
        this.b = s;
        this.c = uri0;
        this.d = uri1;
        this.e = list0;
        this.f = instant0;
        this.g = instant1;
        this.h = b0;
        this.i = h0;
    }

    public a(c c0, String s, Uri uri0, Uri uri1, List list0, Instant instant0, Instant instant1, b b0, h h0, int v, s s1) {
        this(c0, s, uri0, uri1, list0, ((v & 0x20) == 0 ? instant0 : null), ((v & 0x40) == 0 ? instant1 : null), ((v & 0x80) == 0 ? b0 : null), ((v & 0x100) == 0 ? h0 : null));
    }

    // 去混淆评级： 低(30)
    @Override
    public boolean equals(Object object0) {
        if(this == object0) {
            return true;
        }
        return object0 instanceof a ? A.areEqual(this.a, ((a)object0).a) && A.areEqual(this.b, ((a)object0).b) && A.areEqual(this.f, ((a)object0).f) && A.areEqual(this.g, ((a)object0).g) && A.areEqual(this.c, ((a)object0).c) && A.areEqual(this.h, ((a)object0).h) && A.areEqual(this.i, ((a)object0).i) && A.areEqual(this.e, ((a)object0).e) : false;
    }

    public final Instant getActivationTime() {
        return this.f;
    }

    public final List getAds() {
        return this.e;
    }

    public final Uri getBiddingLogicUri() {
        return this.d;
    }

    public final c getBuyer() {
        return this.a;
    }

    public final Uri getDailyUpdateUri() {
        return this.c;
    }

    public final Instant getExpirationTime() {
        return this.g;
    }

    public final String getName() {
        return this.b;
    }

    public final h getTrustedBiddingSignals() {
        return this.i;
    }

    public final b getUserBiddingSignals() {
        return this.h;
    }

    @Override
    public int hashCode() {
        int v = j0.e(this.a.hashCode() * 0x1F, 0x1F, this.b);
        int v1 = 0;
        int v2 = this.f == null ? 0 : this.f.hashCode();
        int v3 = this.g == null ? 0 : this.g.hashCode();
        int v4 = this.c.hashCode();
        int v5 = this.h == null ? 0 : this.h.hashCode();
        h h0 = this.i;
        if(h0 != null) {
            v1 = h0.hashCode();
        }
        return this.e.hashCode() + (this.d.hashCode() + (((v4 + ((v + v2) * 0x1F + v3) * 0x1F) * 0x1F + v5) * 0x1F + v1) * 0x1F) * 0x1F;
    }

    @Override
    public String toString() {
        return "CustomAudience: buyer=" + this.d + ", activationTime=" + this.f + ", expirationTime=" + this.g + ", dailyUpdateUri=" + this.c + ", userBiddingSignals=" + this.h + ", trustedBiddingSignals=" + this.i + ", biddingLogicUri=" + this.d + ", ads=" + this.e;
    }
}

