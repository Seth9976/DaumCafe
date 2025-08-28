package kotlinx.serialization.internal;

import I8.a;
import J8.j;
import J8.l;
import kotlin.jvm.internal.A;
import kotlin.jvm.internal.y;
import kotlin.z;
import kotlinx.serialization.b;
import kotlinx.serialization.descriptors.r;

public final class Q0 implements b {
    public static final Q0 INSTANCE;
    public static final r a;

    static {
        Q0.INSTANCE = new Q0();  // 初始化器: Ljava/lang/Object;-><init>()V
        Q0.a = O.InlinePrimitiveDescriptor("kotlin.UInt", a.serializer(y.INSTANCE));
    }

    @Override  // kotlinx.serialization.b
    public Object deserialize(j j0) {
        return z.box-impl(this.deserialize-OGnWXxg(j0));
    }

    public int deserialize-OGnWXxg(j j0) {
        A.checkNotNullParameter(j0, "decoder");
        return z.constructor-impl(j0.decodeInline(this.getDescriptor()).decodeInt());
    }

    @Override  // kotlinx.serialization.b
    public r getDescriptor() {
        return Q0.a;
    }

    @Override  // kotlinx.serialization.b
    public void serialize(l l0, Object object0) {
        this.serialize-Qn1smSk(l0, ((z)object0).unbox-impl());
    }

    public void serialize-Qn1smSk(l l0, int v) {
        A.checkNotNullParameter(l0, "encoder");
        l0.encodeInline(this.getDescriptor()).encodeInt(v);
    }
}

