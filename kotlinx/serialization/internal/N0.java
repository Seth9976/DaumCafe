package kotlinx.serialization.internal;

import J8.j;
import J8.l;
import kotlin.jvm.internal.A;
import kotlinx.serialization.SerializationException;
import kotlinx.serialization.b;
import kotlinx.serialization.descriptors.r;

public final class n0 implements b {
    public static final n0 INSTANCE;
    public static final m0 a;

    static {
        n0.INSTANCE = new n0();  // 初始化器: Ljava/lang/Object;-><init>()V
        n0.a = m0.INSTANCE;
    }

    @Override  // kotlinx.serialization.b
    public Object deserialize(j j0) {
        return this.deserialize(j0);
    }

    public Void deserialize(j j0) {
        A.checkNotNullParameter(j0, "decoder");
        throw new SerializationException("\'kotlin.Nothing\' does not have instances");
    }

    @Override  // kotlinx.serialization.b
    public r getDescriptor() {
        return n0.a;
    }

    @Override  // kotlinx.serialization.b
    public void serialize(l l0, Object object0) {
        this.serialize(l0, ((Void)object0));
    }

    public void serialize(l l0, Void void0) {
        A.checkNotNullParameter(l0, "encoder");
        A.checkNotNullParameter(void0, "value");
        throw new SerializationException("\'kotlin.Nothing\' cannot be serialized");
    }
}

