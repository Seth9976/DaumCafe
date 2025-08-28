package kotlinx.serialization.internal;

import J8.j;
import J8.l;
import kotlin.jvm.internal.A;
import kotlinx.serialization.b;
import kotlinx.serialization.descriptors.g;
import kotlinx.serialization.descriptors.r;

public final class i implements b {
    public static final i INSTANCE;
    public static final z0 a;

    static {
        i.INSTANCE = new i();  // 初始化器: Ljava/lang/Object;-><init>()V
        i.a = new z0("kotlin.Boolean", g.INSTANCE);
    }

    public Boolean deserialize(j j0) {
        A.checkNotNullParameter(j0, "decoder");
        return Boolean.valueOf(j0.decodeBoolean());
    }

    @Override  // kotlinx.serialization.b
    public Object deserialize(j j0) {
        return this.deserialize(j0);
    }

    @Override  // kotlinx.serialization.b
    public r getDescriptor() {
        return i.a;
    }

    @Override  // kotlinx.serialization.b
    public void serialize(l l0, Object object0) {
        this.serialize(l0, ((Boolean)object0).booleanValue());
    }

    public void serialize(l l0, boolean z) {
        A.checkNotNullParameter(l0, "encoder");
        l0.encodeBoolean(z);
    }
}

