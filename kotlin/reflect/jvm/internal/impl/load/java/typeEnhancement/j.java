package kotlin.reflect.jvm.internal.impl.load.java.typeEnhancement;

import B.e;
import kotlin.jvm.internal.A;
import kotlin.jvm.internal.s;

public final class j {
    public final NullabilityQualifier a;
    public final boolean b;

    public j(NullabilityQualifier nullabilityQualifier0, boolean z) {
        A.checkNotNullParameter(nullabilityQualifier0, "qualifier");
        super();
        this.a = nullabilityQualifier0;
        this.b = z;
    }

    public j(NullabilityQualifier nullabilityQualifier0, boolean z, int v, s s0) {
        if((v & 2) != 0) {
            z = false;
        }
        this(nullabilityQualifier0, z);
    }

    public final j copy(NullabilityQualifier nullabilityQualifier0, boolean z) {
        A.checkNotNullParameter(nullabilityQualifier0, "qualifier");
        return new j(nullabilityQualifier0, z);
    }

    public static j copy$default(j j0, NullabilityQualifier nullabilityQualifier0, boolean z, int v, Object object0) {
        if((v & 1) != 0) {
            nullabilityQualifier0 = j0.a;
        }
        if((v & 2) != 0) {
            z = j0.b;
        }
        return j0.copy(nullabilityQualifier0, z);
    }

    @Override
    public boolean equals(Object object0) {
        if(this == object0) {
            return true;
        }
        if(!(object0 instanceof j)) {
            return false;
        }
        return this.a == ((j)object0).a ? this.b == ((j)object0).b : false;
    }

    public final NullabilityQualifier getQualifier() {
        return this.a;
    }

    @Override
    public int hashCode() {
        int v = this.a.hashCode();
        int v1 = this.b;
        if(v1) {
            v1 = 1;
        }
        return v * 0x1F + v1;
    }

    public final boolean isForWarningOnly() {
        return this.b;
    }

    @Override
    public String toString() {
        StringBuilder stringBuilder0 = new StringBuilder("NullabilityQualifierWithMigrationStatus(qualifier=");
        stringBuilder0.append(this.a);
        stringBuilder0.append(", isForWarningOnly=");
        return e.s(stringBuilder0, this.b, ')');
    }
}

