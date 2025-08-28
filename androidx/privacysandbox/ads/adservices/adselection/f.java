package androidx.privacysandbox.ads.adservices.adselection;

import kotlin.jvm.internal.A;

public final class f {
    public final long a;
    public final a b;

    public f(long v, a a0) {
        A.checkNotNullParameter(a0, "adSelectionConfig");
        super();
        this.a = v;
        this.b = a0;
    }

    @Override
    public boolean equals(Object object0) {
        if(this == object0) {
            return true;
        }
        return object0 instanceof f ? this.a == ((f)object0).a && A.areEqual(this.b, ((f)object0).b) : false;
    }

    public final a getAdSelectionConfig() {
        return this.b;
    }

    public final long getAdSelectionId() {
        return this.a;
    }

    @Override
    public int hashCode() {
        return this.b.hashCode() + Long.hashCode(this.a) * 0x1F;
    }

    @Override
    public String toString() {
        return "ReportImpressionRequest: adSelectionId=" + this.a + ", adSelectionConfig=" + this.b;
    }
}

