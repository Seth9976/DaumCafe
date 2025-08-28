package kotlinx.serialization.internal;

import J8.j;
import kotlin.jvm.internal.A;
import kotlinx.serialization.b;
import kotlinx.serialization.descriptors.l;
import kotlinx.serialization.descriptors.r;

public final class S implements b {
    public static final S INSTANCE;
    public static final z0 a;

    static {
        S.INSTANCE = new S();  // 初始化器: Ljava/lang/Object;-><init>()V
        S.a = new z0("kotlin.Int", l.INSTANCE);
    }

    public Integer deserialize(j j0) {
        A.checkNotNullParameter(j0, "decoder");
        return j0.decodeInt();
    }

    @Override  // kotlinx.serialization.b
    public Object deserialize(j j0) {
        return this.deserialize(j0);
    }

    @Override  // kotlinx.serialization.b
    public r getDescriptor() {
        return S.a;
    }

    public void serialize(J8.l l0, int v) {
        A.checkNotNullParameter(l0, "encoder");
        l0.encodeInt(v);
    }

    @Override  // kotlinx.serialization.b
    public void serialize(J8.l l0, Object object0) {
        this.serialize(l0, ((Number)object0).intValue());
    }
}

