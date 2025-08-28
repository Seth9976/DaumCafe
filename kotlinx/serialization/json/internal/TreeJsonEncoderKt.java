package kotlinx.serialization.json.internal;

import U7.l;
import kotlin.L;
import kotlin.jvm.internal.A;
import kotlin.jvm.internal.G;
import kotlin.jvm.internal.Ref.ObjectRef;
import kotlinx.serialization.descriptors.p;
import kotlinx.serialization.descriptors.r;
import kotlinx.serialization.descriptors.y;
import kotlinx.serialization.h;
import kotlinx.serialization.json.b;
import kotlinx.serialization.json.m;

public abstract class TreeJsonEncoderKt {
    public static final String PRIMITIVE_TAG = "primitive";

    public static final boolean access$getRequiresTopLevelTag(r r0) {
        return r0.getKind() instanceof p || r0.getKind() == y.INSTANCE;
    }

    public static final m cast(m m0, r r0) {
        A.checkNotNullParameter(m0, "value");
        A.checkNotNullParameter(r0, "descriptor");
        A.reifiedOperationMarker(3, "T");
        if(m0 != null) {
            return m0;
        }
        A.reifiedOperationMarker(4, "T");
        throw w.JsonDecodingException(-1, "Expected " + G.getOrCreateKotlinClass(m.class) + " as the serialized body of " + r0.getSerialName() + ", but had " + G.getOrCreateKotlinClass(null.getClass()));
    }

    public static final m writeJson(b b0, Object object0, h h0) {
        A.checkNotNullParameter(b0, "json");
        A.checkNotNullParameter(h0, "serializer");
        Ref.ObjectRef ref$ObjectRef0 = new Ref.ObjectRef();
        new J(b0, new l(ref$ObjectRef0) {
            final Ref.ObjectRef $result;

            {
                this.$result = ref$ObjectRef0;
                super(1);
            }

            @Override  // U7.l
            public Object invoke(Object object0) {
                this.invoke(((m)object0));
                return L.INSTANCE;
            }

            public final void invoke(m m0) {
                A.checkNotNullParameter(m0, "it");
                this.$result.element = m0;
            }
        }).encodeSerializableValue(h0, object0);
        Object object1 = ref$ObjectRef0.element;
        if(object1 == null) {
            A.throwUninitializedPropertyAccessException("result");
            return null;
        }
        return (m)object1;
    }
}

