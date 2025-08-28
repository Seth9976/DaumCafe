package kotlinx.serialization.json;

import J8.j;
import J8.l;
import U7.a;
import kotlin.jvm.internal.A;
import kotlin.jvm.internal.G;
import kotlinx.serialization.descriptors.r;

public abstract class q {
    public static final r access$defer(a a0) {
        return new p(a0);
    }

    public static final void access$verify(j j0) {
        q.asJsonDecoder(j0);
    }

    public static final void access$verify(l l0) {
        q.asJsonEncoder(l0);
    }

    public static final k asJsonDecoder(j j0) {
        A.checkNotNullParameter(j0, "<this>");
        k k0 = j0 instanceof k ? ((k)j0) : null;
        if(k0 == null) {
            throw new IllegalStateException("This serializer can be used only with Json format.Expected Decoder to be JsonDecoder, got " + G.getOrCreateKotlinClass(j0.getClass()));
        }
        return k0;
    }

    public static final kotlinx.serialization.json.r asJsonEncoder(l l0) {
        A.checkNotNullParameter(l0, "<this>");
        kotlinx.serialization.json.r r0 = l0 instanceof kotlinx.serialization.json.r ? ((kotlinx.serialization.json.r)l0) : null;
        if(r0 == null) {
            throw new IllegalStateException("This serializer can be used only with Json format.Expected Encoder to be JsonEncoder, got " + G.getOrCreateKotlinClass(l0.getClass()));
        }
        return r0;
    }
}

