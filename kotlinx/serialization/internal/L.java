package kotlinx.serialization.internal;

import J8.j;
import kotlin.jvm.internal.A;
import kotlinx.serialization.b;
import kotlinx.serialization.descriptors.h;
import kotlinx.serialization.descriptors.r;

public final class l implements b {
    public static final l INSTANCE;
    public static final z0 a;

    static {
        l.INSTANCE = new l();  // 初始化器: Ljava/lang/Object;-><init>()V
        l.a = new z0("kotlin.Byte", h.INSTANCE);
    }

    public Byte deserialize(j j0) {
        A.checkNotNullParameter(j0, "decoder");
        return j0.decodeByte();
    }

    @Override  // kotlinx.serialization.b
    public Object deserialize(j j0) {
        return this.deserialize(j0);
    }

    @Override  // kotlinx.serialization.b
    public r getDescriptor() {
        return l.a;
    }

    public void serialize(J8.l l0, byte b) {
        A.checkNotNullParameter(l0, "encoder");
        l0.encodeByte(b);
    }

    @Override  // kotlinx.serialization.b
    public void serialize(J8.l l0, Object object0) {
        this.serialize(l0, ((Number)object0).byteValue());
    }
}

