package kotlinx.serialization.internal;

import J8.j;
import J8.l;
import kotlin.jvm.internal.A;
import kotlinx.serialization.b;
import kotlinx.serialization.descriptors.r;

public final class N implements H {
    public final b a;

    public N(b b0) {
        super();
        this.a = b0;
    }

    @Override  // kotlinx.serialization.internal.H
    public b[] childSerializers() {
        return new b[]{this.a};
    }

    @Override  // kotlinx.serialization.internal.H
    public Object deserialize(j j0) {
        A.checkNotNullParameter(j0, "decoder");
        throw new IllegalStateException("unsupported");
    }

    @Override  // kotlinx.serialization.internal.H
    public r getDescriptor() {
        throw new IllegalStateException("unsupported");
    }

    @Override  // kotlinx.serialization.internal.H
    public void serialize(l l0, Object object0) {
        A.checkNotNullParameter(l0, "encoder");
        throw new IllegalStateException("unsupported");
    }

    @Override  // kotlinx.serialization.internal.H
    public b[] typeParametersSerializers() {
        return G.typeParametersSerializers(this);
    }
}

