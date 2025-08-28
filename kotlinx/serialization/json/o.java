package kotlinx.serialization.json;

import J8.j;
import J8.l;
import kotlin.jvm.internal.A;
import kotlinx.serialization.b;
import kotlinx.serialization.descriptors.SerialDescriptorsKt;
import kotlinx.serialization.descriptors.e;
import kotlinx.serialization.descriptors.r;

public final class o implements b {
    public static final o INSTANCE;
    public static final r a;

    static {
        o.INSTANCE = new o();  // 初始化器: Ljava/lang/Object;-><init>()V
        o.a = SerialDescriptorsKt.buildSerialDescriptor("kotlinx.serialization.json.JsonElement", e.INSTANCE, new r[0], JsonElementSerializer.descriptor.1.INSTANCE);
    }

    @Override  // kotlinx.serialization.b
    public Object deserialize(j j0) {
        return this.deserialize(j0);
    }

    public m deserialize(j j0) {
        A.checkNotNullParameter(j0, "decoder");
        return q.asJsonDecoder(j0).decodeJsonElement();
    }

    @Override  // kotlinx.serialization.b
    public r getDescriptor() {
        return o.a;
    }

    @Override  // kotlinx.serialization.b
    public void serialize(l l0, Object object0) {
        this.serialize(l0, ((m)object0));
    }

    public void serialize(l l0, m m0) {
        A.checkNotNullParameter(l0, "encoder");
        A.checkNotNullParameter(m0, "value");
        q.access$verify(l0);
        if(m0 instanceof H) {
            l0.encodeSerializableValue(I.INSTANCE, m0);
            return;
        }
        if(m0 instanceof JsonObject) {
            l0.encodeSerializableValue(F.INSTANCE, m0);
            return;
        }
        if(m0 instanceof d) {
            l0.encodeSerializableValue(f.INSTANCE, m0);
        }
    }
}

