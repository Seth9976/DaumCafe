package androidx.privacysandbox.ads.adservices.topics;

import kotlin.jvm.internal.A;
import kotlin.jvm.internal.s;

public final class a {
    public final String a;
    public final boolean b;

    public a() {
        this(null, false, 3, null);
    }

    public a(String s, boolean z) {
        A.checkNotNullParameter(s, "adsSdkName");
        super();
        this.a = s;
        this.b = z;
    }

    public a(String s, boolean z, int v, s s1) {
        if((v & 1) != 0) {
            s = "";
        }
        if((v & 2) != 0) {
            z = false;
        }
        this(s, z);
    }

    @Override
    public boolean equals(Object object0) {
        if(this == object0) {
            return true;
        }
        return object0 instanceof a ? A.areEqual(this.a, ((a)object0).a) && this.b == ((a)object0).b : false;
    }

    public final String getAdsSdkName() {
        return this.a;
    }

    @Override
    public int hashCode() {
        return Boolean.hashCode(this.b) + this.a.hashCode() * 0x1F;
    }

    public final boolean shouldRecordObservation() {
        return this.b;
    }

    @Override
    public String toString() {
        return "GetTopicsRequest: adsSdkName=" + this.a + ", shouldRecordObservation=" + this.b;
    }
}

