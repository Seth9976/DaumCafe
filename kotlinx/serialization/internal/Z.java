package kotlinx.serialization.internal;

import J8.j;
import J8.l;
import kotlin.jvm.internal.A;
import kotlin.time.g;
import kotlinx.serialization.b;
import kotlinx.serialization.descriptors.o;
import kotlinx.serialization.descriptors.r;

public final class z implements b {
    public static final z INSTANCE;
    public static final z0 a;

    static {
        z.INSTANCE = new z();  // 初始化器: Ljava/lang/Object;-><init>()V
        z.a = new z0("kotlin.time.Duration", o.INSTANCE);
    }

    @Override  // kotlinx.serialization.b
    public Object deserialize(j j0) {
        return g.box-impl(this.deserialize-5sfh64U(j0));
    }

    public long deserialize-5sfh64U(j j0) {
        A.checkNotNullParameter(j0, "decoder");
        String s = j0.decodeString();
        return g.Companion.parseIsoString-UwyO8pc(s);
    }

    @Override  // kotlinx.serialization.b
    public r getDescriptor() {
        return z.a;
    }

    @Override  // kotlinx.serialization.b
    public void serialize(l l0, Object object0) {
        this.serialize-HG0u8IE(l0, ((g)object0).unbox-impl());
    }

    public void serialize-HG0u8IE(l l0, long v) {
        A.checkNotNullParameter(l0, "encoder");
        l0.encodeString(g.toIsoString-impl(v));
    }
}

