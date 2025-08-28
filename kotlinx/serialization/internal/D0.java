package kotlinx.serialization.internal;

import J8.j;
import J8.l;
import kotlin.jvm.internal.A;
import kotlinx.serialization.b;
import kotlinx.serialization.descriptors.m;
import kotlinx.serialization.descriptors.r;

public final class d0 implements b {
    public static final d0 INSTANCE;
    public static final z0 a;

    static {
        d0.INSTANCE = new d0();  // 初始化器: Ljava/lang/Object;-><init>()V
        d0.a = new z0("kotlin.Long", m.INSTANCE);
    }

    public Long deserialize(j j0) {
        A.checkNotNullParameter(j0, "decoder");
        return j0.decodeLong();
    }

    @Override  // kotlinx.serialization.b
    public Object deserialize(j j0) {
        return this.deserialize(j0);
    }

    @Override  // kotlinx.serialization.b
    public r getDescriptor() {
        return d0.a;
    }

    public void serialize(l l0, long v) {
        A.checkNotNullParameter(l0, "encoder");
        l0.encodeLong(v);
    }

    @Override  // kotlinx.serialization.b
    public void serialize(l l0, Object object0) {
        this.serialize(l0, ((Number)object0).longValue());
    }
}

