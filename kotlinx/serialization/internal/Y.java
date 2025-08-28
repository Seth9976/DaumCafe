package kotlinx.serialization.internal;

import J8.l;
import kotlin.jvm.internal.A;
import kotlinx.serialization.b;
import kotlinx.serialization.descriptors.j;
import kotlinx.serialization.descriptors.r;

public final class y implements b {
    public static final y INSTANCE;
    public static final z0 a;

    static {
        y.INSTANCE = new y();  // 初始化器: Ljava/lang/Object;-><init>()V
        y.a = new z0("kotlin.Double", j.INSTANCE);
    }

    public Double deserialize(J8.j j0) {
        A.checkNotNullParameter(j0, "decoder");
        return j0.decodeDouble();
    }

    @Override  // kotlinx.serialization.b
    public Object deserialize(J8.j j0) {
        return this.deserialize(j0);
    }

    @Override  // kotlinx.serialization.b
    public r getDescriptor() {
        return y.a;
    }

    public void serialize(l l0, double f) {
        A.checkNotNullParameter(l0, "encoder");
        l0.encodeDouble(f);
    }

    @Override  // kotlinx.serialization.b
    public void serialize(l l0, Object object0) {
        this.serialize(l0, ((Number)object0).doubleValue());
    }
}

