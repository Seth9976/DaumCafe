package kotlinx.serialization.internal;

import J8.j;
import J8.l;
import kotlin.jvm.internal.A;
import kotlinx.serialization.b;
import kotlinx.serialization.descriptors.i;

public final class r implements b {
    public static final r INSTANCE;
    public static final z0 a;

    static {
        r.INSTANCE = new r();  // 初始化器: Ljava/lang/Object;-><init>()V
        r.a = new z0("kotlin.Char", i.INSTANCE);
    }

    public Character deserialize(j j0) {
        A.checkNotNullParameter(j0, "decoder");
        return Character.valueOf(j0.decodeChar());
    }

    @Override  // kotlinx.serialization.b
    public Object deserialize(j j0) {
        return this.deserialize(j0);
    }

    @Override  // kotlinx.serialization.b
    public kotlinx.serialization.descriptors.r getDescriptor() {
        return r.a;
    }

    public void serialize(l l0, char c) {
        A.checkNotNullParameter(l0, "encoder");
        l0.encodeChar(c);
    }

    @Override  // kotlinx.serialization.b
    public void serialize(l l0, Object object0) {
        this.serialize(l0, ((Character)object0).charValue());
    }
}

