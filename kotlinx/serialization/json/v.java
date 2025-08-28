package kotlinx.serialization.json;

import I8.a;
import J8.j;
import J8.l;
import kotlin.D;
import kotlin.jvm.internal.A;
import kotlin.jvm.internal.G;
import kotlin.text.L;
import kotlin.text.M;
import kotlin.text.T;
import kotlin.text.a0;
import kotlinx.serialization.b;
import kotlinx.serialization.descriptors.SerialDescriptorsKt;
import kotlinx.serialization.descriptors.o;
import kotlinx.serialization.descriptors.r;
import kotlinx.serialization.json.internal.w;

public final class v implements b {
    public static final v INSTANCE;
    public static final r a;

    static {
        v.INSTANCE = new v();  // 初始化器: Ljava/lang/Object;-><init>()V
        v.a = SerialDescriptorsKt.PrimitiveSerialDescriptor("kotlinx.serialization.json.JsonLiteral", o.INSTANCE);
    }

    @Override  // kotlinx.serialization.b
    public Object deserialize(j j0) {
        return this.deserialize(j0);
    }

    public u deserialize(j j0) {
        A.checkNotNullParameter(j0, "decoder");
        m m0 = q.asJsonDecoder(j0).decodeJsonElement();
        if(!(m0 instanceof u)) {
            throw w.JsonDecodingException(-1, "Unexpected JSON element, expected JsonLiteral, had " + G.getOrCreateKotlinClass(m0.getClass()), m0.toString());
        }
        return (u)m0;
    }

    @Override  // kotlinx.serialization.b
    public r getDescriptor() {
        return v.a;
    }

    @Override  // kotlinx.serialization.b
    public void serialize(l l0, Object object0) {
        this.serialize(l0, ((u)object0));
    }

    public void serialize(l l0, u u0) {
        A.checkNotNullParameter(l0, "encoder");
        A.checkNotNullParameter(u0, "value");
        q.access$verify(l0);
        if(u0.isString()) {
            l0.encodeString(u0.getContent());
            return;
        }
        if(u0.getCoerceToInlineType$kotlinx_serialization_json() != null) {
            l0.encodeInline(u0.getCoerceToInlineType$kotlinx_serialization_json()).encodeString(u0.getContent());
            return;
        }
        Long long0 = M.toLongOrNull(u0.getContent());
        if(long0 != null) {
            l0.encodeLong(long0.longValue());
            return;
        }
        D d0 = a0.toULongOrNull(u0.getContent());
        if(d0 != null) {
            l0.encodeInline(a.serializer(D.Companion).getDescriptor()).encodeLong(d0.unbox-impl());
            return;
        }
        Double double0 = L.toDoubleOrNull(u0.getContent());
        if(double0 != null) {
            l0.encodeDouble(double0.doubleValue());
            return;
        }
        Boolean boolean0 = T.toBooleanStrictOrNull(u0.getContent());
        if(boolean0 != null) {
            l0.encodeBoolean(boolean0.booleanValue());
            return;
        }
        l0.encodeString(u0.getContent());
    }
}

