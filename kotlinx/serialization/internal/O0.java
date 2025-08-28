package kotlinx.serialization.internal;

import J8.j;
import J8.l;
import kotlin.jvm.internal.A;
import kotlinx.serialization.b;
import kotlinx.serialization.descriptors.r;

public final class o0 implements b {
    public final b a;
    public final C0 b;

    public o0(b b0) {
        A.checkNotNullParameter(b0, "serializer");
        super();
        this.a = b0;
        this.b = new C0(b0.getDescriptor());
    }

    @Override  // kotlinx.serialization.b
    public Object deserialize(j j0) {
        A.checkNotNullParameter(j0, "decoder");
        return j0.decodeNotNullMark() ? j0.decodeSerializableValue(this.a) : j0.decodeNull();
    }

    @Override
    public boolean equals(Object object0) {
        if(this == object0) {
            return true;
        }
        if(object0 != null) {
            Class class0 = object0.getClass();
            return o0.class == class0 && A.areEqual(this.a, ((o0)object0).a);
        }
        return false;
    }

    @Override  // kotlinx.serialization.b
    public r getDescriptor() {
        return this.b;
    }

    @Override
    public int hashCode() {
        return this.a.hashCode();
    }

    @Override  // kotlinx.serialization.b
    public void serialize(l l0, Object object0) {
        A.checkNotNullParameter(l0, "encoder");
        if(object0 != null) {
            l0.encodeNotNullMark();
            l0.encodeSerializableValue(this.a, object0);
            return;
        }
        l0.encodeNull();
    }
}

