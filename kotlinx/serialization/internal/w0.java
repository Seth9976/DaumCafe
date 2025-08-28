package kotlinx.serialization.internal;

import I8.a;
import J8.j;
import J8.l;
import kotlin.I;
import kotlin.jvm.internal.A;
import kotlin.jvm.internal.J;
import kotlinx.serialization.b;
import kotlinx.serialization.descriptors.r;

public final class W0 implements b {
    public static final W0 INSTANCE;
    public static final r a;

    static {
        W0.INSTANCE = new W0();  // 初始化器: Ljava/lang/Object;-><init>()V
        W0.a = O.InlinePrimitiveDescriptor("kotlin.UShort", a.serializer(J.INSTANCE));
    }

    @Override  // kotlinx.serialization.b
    public Object deserialize(j j0) {
        return I.box-impl(this.deserialize-BwKQO78(j0));
    }

    public short deserialize-BwKQO78(j j0) {
        A.checkNotNullParameter(j0, "decoder");
        return I.constructor-impl(j0.decodeInline(this.getDescriptor()).decodeShort());
    }

    @Override  // kotlinx.serialization.b
    public r getDescriptor() {
        return W0.a;
    }

    @Override  // kotlinx.serialization.b
    public void serialize(l l0, Object object0) {
        this.serialize-i8woANY(l0, ((I)object0).unbox-impl());
    }

    public void serialize-i8woANY(l l0, short v) {
        A.checkNotNullParameter(l0, "encoder");
        l0.encodeInline(this.getDescriptor()).encodeShort(v);
    }
}

