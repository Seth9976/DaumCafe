package v1;

import android.net.Uri;
import java.util.List;
import kotlin.jvm.internal.A;

public final class h {
    public final Uri a;
    public final List b;

    public h(Uri uri0, List list0) {
        A.checkNotNullParameter(uri0, "trustedBiddingUri");
        A.checkNotNullParameter(list0, "trustedBiddingKeys");
        super();
        this.a = uri0;
        this.b = list0;
    }

    @Override
    public boolean equals(Object object0) {
        if(this == object0) {
            return true;
        }
        return object0 instanceof h ? A.areEqual(this.a, ((h)object0).a) && A.areEqual(this.b, ((h)object0).b) : false;
    }

    public final List getTrustedBiddingKeys() {
        return this.b;
    }

    public final Uri getTrustedBiddingUri() {
        return this.a;
    }

    @Override
    public int hashCode() {
        return this.b.hashCode() + this.a.hashCode() * 0x1F;
    }

    @Override
    public String toString() {
        return "TrustedBiddingData: trustedBiddingUri=" + this.a + " trustedBiddingKeys=" + this.b;
    }
}

