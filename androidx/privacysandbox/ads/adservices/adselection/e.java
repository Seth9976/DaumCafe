package androidx.privacysandbox.ads.adservices.adselection;

import android.net.Uri;
import kotlin.jvm.internal.A;

public final class e {
    public final long a;
    public final Uri b;

    public e(long v, Uri uri0) {
        A.checkNotNullParameter(uri0, "renderUri");
        super();
        this.a = v;
        this.b = uri0;
    }

    @Override
    public boolean equals(Object object0) {
        if(this == object0) {
            return true;
        }
        return object0 instanceof e ? this.a == ((e)object0).a && A.areEqual(this.b, ((e)object0).b) : false;
    }

    public final long getAdSelectionId() {
        return this.a;
    }

    public final Uri getRenderUri() {
        return this.b;
    }

    @Override
    public int hashCode() {
        return this.b.hashCode() + Long.hashCode(this.a) * 0x1F;
    }

    @Override
    public String toString() {
        return "AdSelectionOutcome: adSelectionId=" + this.a + ", renderUri=" + this.b;
    }
}

