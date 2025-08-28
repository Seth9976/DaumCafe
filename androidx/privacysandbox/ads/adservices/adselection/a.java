package androidx.privacysandbox.ads.adservices.adselection;

import android.net.Uri;
import androidx.compose.animation.j0;
import java.util.List;
import java.util.Map;
import kotlin.jvm.internal.A;
import u1.b;
import u1.c;

public final class a {
    public final c a;
    public final Uri b;
    public final List c;
    public final b d;
    public final b e;
    public final Map f;
    public final Uri g;

    public a(c c0, Uri uri0, List list0, b b0, b b1, Map map0, Uri uri1) {
        A.checkNotNullParameter(c0, "seller");
        A.checkNotNullParameter(uri0, "decisionLogicUri");
        A.checkNotNullParameter(list0, "customAudienceBuyers");
        A.checkNotNullParameter(b0, "adSelectionSignals");
        A.checkNotNullParameter(b1, "sellerSignals");
        A.checkNotNullParameter(map0, "perBuyerSignals");
        A.checkNotNullParameter(uri1, "trustedScoringSignalsUri");
        super();
        this.a = c0;
        this.b = uri0;
        this.c = list0;
        this.d = b0;
        this.e = b1;
        this.f = map0;
        this.g = uri1;
    }

    // 去混淆评级： 低(26)
    @Override
    public boolean equals(Object object0) {
        if(this == object0) {
            return true;
        }
        return object0 instanceof a ? A.areEqual(this.a, ((a)object0).a) && A.areEqual(this.b, ((a)object0).b) && A.areEqual(this.c, ((a)object0).c) && A.areEqual(this.d, ((a)object0).d) && A.areEqual(this.e, ((a)object0).e) && A.areEqual(this.f, ((a)object0).f) && A.areEqual(this.g, ((a)object0).g) : false;
    }

    public final b getAdSelectionSignals() {
        return this.d;
    }

    public final List getCustomAudienceBuyers() {
        return this.c;
    }

    public final Uri getDecisionLogicUri() {
        return this.b;
    }

    public final Map getPerBuyerSignals() {
        return this.f;
    }

    public final c getSeller() {
        return this.a;
    }

    public final b getSellerSignals() {
        return this.e;
    }

    public final Uri getTrustedScoringSignalsUri() {
        return this.g;
    }

    @Override
    public int hashCode() {
        return this.g.hashCode() + (this.f.hashCode() + (this.e.hashCode() + (this.d.hashCode() + j0.i(this.c, (this.b.hashCode() + this.a.hashCode() * 0x1F) * 0x1F, 0x1F)) * 0x1F) * 0x1F) * 0x1F;
    }

    @Override
    public String toString() {
        return "AdSelectionConfig: seller=" + this.a + ", decisionLogicUri=\'" + this.b + "\', customAudienceBuyers=" + this.c + ", adSelectionSignals=" + this.d + ", sellerSignals=" + this.e + ", perBuyerSignals=" + this.f + ", trustedScoringSignalsUri=" + this.g;
    }
}

