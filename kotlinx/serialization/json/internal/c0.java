package kotlinx.serialization.json.internal;

import kotlin.NoWhenBranchMatchedException;
import kotlin.jvm.internal.A;
import kotlinx.serialization.a;
import kotlinx.serialization.json.B;
import kotlinx.serialization.json.H;
import kotlinx.serialization.json.JsonObject;
import kotlinx.serialization.json.b;
import kotlinx.serialization.json.d;
import kotlinx.serialization.json.m;
import kotlinx.serialization.json.u;

public abstract class c0 {
    public static final Object readJson(b b0, m m0, a a0) {
        A.checkNotNullParameter(b0, "json");
        A.checkNotNullParameter(m0, "element");
        A.checkNotNullParameter(a0, "deserializer");
        if(m0 instanceof JsonObject) {
            return new I(b0, ((JsonObject)m0), null, null, 12, null).decodeSerializableValue(a0);
        }
        if(m0 instanceof d) {
            return new K(b0, ((d)m0)).decodeSerializableValue(a0);
        }
        if(!(m0 instanceof u ? true : A.areEqual(m0, B.INSTANCE))) {
            throw new NoWhenBranchMatchedException();
        }
        return new D(b0, ((H)m0)).decodeSerializableValue(a0);
    }

    public static final Object readPolymorphicJson(b b0, String s, JsonObject jsonObject0, a a0) {
        A.checkNotNullParameter(b0, "<this>");
        A.checkNotNullParameter(s, "discriminator");
        A.checkNotNullParameter(jsonObject0, "element");
        A.checkNotNullParameter(a0, "deserializer");
        return new I(b0, jsonObject0, s, a0.getDescriptor()).decodeSerializableValue(a0);
    }
}

