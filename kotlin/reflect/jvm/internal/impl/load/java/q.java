package kotlin.reflect.jvm.internal.impl.load.java;

import B.e;
import java.util.Collection;
import kotlin.jvm.internal.A;
import kotlin.jvm.internal.s;
import kotlin.reflect.jvm.internal.impl.load.java.typeEnhancement.NullabilityQualifier;
import kotlin.reflect.jvm.internal.impl.load.java.typeEnhancement.j;

public final class q {
    public final j a;
    public final Collection b;
    public final boolean c;

    public q(j j0, Collection collection0, boolean z) {
        A.checkNotNullParameter(j0, "nullabilityQualifier");
        A.checkNotNullParameter(collection0, "qualifierApplicabilityTypes");
        super();
        this.a = j0;
        this.b = collection0;
        this.c = z;
    }

    public q(j j0, Collection collection0, boolean z, int v, s s0) {
        if((v & 4) != 0) {
            z = j0.getQualifier() == NullabilityQualifier.NOT_NULL;
        }
        this(j0, collection0, z);
    }

    public final q copy(j j0, Collection collection0, boolean z) {
        A.checkNotNullParameter(j0, "nullabilityQualifier");
        A.checkNotNullParameter(collection0, "qualifierApplicabilityTypes");
        return new q(j0, collection0, z);
    }

    public static q copy$default(q q0, j j0, Collection collection0, boolean z, int v, Object object0) {
        if((v & 1) != 0) {
            j0 = q0.a;
        }
        if((v & 2) != 0) {
            collection0 = q0.b;
        }
        if((v & 4) != 0) {
            z = q0.c;
        }
        return q0.copy(j0, collection0, z);
    }

    @Override
    public boolean equals(Object object0) {
        if(this == object0) {
            return true;
        }
        if(!(object0 instanceof q)) {
            return false;
        }
        if(!A.areEqual(this.a, ((q)object0).a)) {
            return false;
        }
        return A.areEqual(this.b, ((q)object0).b) ? this.c == ((q)object0).c : false;
    }

    public final boolean getDefinitelyNotNull() {
        return this.c;
    }

    public final j getNullabilityQualifier() {
        return this.a;
    }

    public final Collection getQualifierApplicabilityTypes() {
        return this.b;
    }

    @Override
    public int hashCode() {
        int v = this.a.hashCode();
        int v1 = this.b.hashCode();
        int v2 = this.c;
        if(v2) {
            v2 = 1;
        }
        return (v1 + v * 0x1F) * 0x1F + v2;
    }

    @Override
    public String toString() {
        StringBuilder stringBuilder0 = new StringBuilder("JavaDefaultQualifiers(nullabilityQualifier=");
        stringBuilder0.append(this.a);
        stringBuilder0.append(", qualifierApplicabilityTypes=");
        stringBuilder0.append(this.b);
        stringBuilder0.append(", definitelyNotNull=");
        return e.s(stringBuilder0, this.c, ')');
    }
}

