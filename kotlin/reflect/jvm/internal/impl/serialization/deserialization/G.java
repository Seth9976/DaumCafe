package kotlin.reflect.jvm.internal.impl.serialization.deserialization;

import kotlin.jvm.internal.A;
import kotlin.reflect.jvm.internal.impl.descriptors.o0;
import kotlin.reflect.jvm.internal.impl.metadata.ProtoBuf.Class;
import m8.b;

public final class g {
    public final m8.g a;
    public final ProtoBuf.Class b;
    public final b c;
    public final o0 d;

    public g(m8.g g0, ProtoBuf.Class protoBuf$Class0, b b0, o0 o00) {
        A.checkNotNullParameter(g0, "nameResolver");
        A.checkNotNullParameter(protoBuf$Class0, "classProto");
        A.checkNotNullParameter(b0, "metadataVersion");
        A.checkNotNullParameter(o00, "sourceElement");
        super();
        this.a = g0;
        this.b = protoBuf$Class0;
        this.c = b0;
        this.d = o00;
    }

    public final m8.g component1() {
        return this.a;
    }

    public final ProtoBuf.Class component2() {
        return this.b;
    }

    public final b component3() {
        return this.c;
    }

    public final o0 component4() {
        return this.d;
    }

    @Override
    public boolean equals(Object object0) {
        if(this == object0) {
            return true;
        }
        if(!(object0 instanceof g)) {
            return false;
        }
        if(!A.areEqual(this.a, ((g)object0).a)) {
            return false;
        }
        if(!A.areEqual(this.b, ((g)object0).b)) {
            return false;
        }
        return A.areEqual(this.c, ((g)object0).c) ? A.areEqual(this.d, ((g)object0).d) : false;
    }

    @Override
    public int hashCode() {
        return this.d.hashCode() + (this.c.hashCode() + (this.b.hashCode() + this.a.hashCode() * 0x1F) * 0x1F) * 0x1F;
    }

    @Override
    public String toString() {
        return "ClassData(nameResolver=" + this.a + ", classProto=" + this.b + ", metadataVersion=" + this.c + ", sourceElement=" + this.d + ')';
    }
}

