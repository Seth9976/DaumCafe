package kotlinx.serialization;

import J8.f;
import J8.l;
import kotlin.KotlinNothingValueException;
import kotlin.jvm.internal.A;
import kotlin.jvm.internal.G;
import kotlinx.serialization.internal.b;
import kotlinx.serialization.internal.c;

public abstract class d {
    public static final a findPolymorphicSerializer(b b0, f f0, String s) {
        A.checkNotNullParameter(b0, "<this>");
        A.checkNotNullParameter(f0, "decoder");
        a a0 = b0.findPolymorphicSerializerOrNull(f0, s);
        if(a0 != null) {
            return a0;
        }
        c.throwSubtypeNotRegistered(s, b0.getBaseClass());
        throw new KotlinNothingValueException();
    }

    public static final h findPolymorphicSerializer(b b0, l l0, Object object0) {
        A.checkNotNullParameter(b0, "<this>");
        A.checkNotNullParameter(l0, "encoder");
        A.checkNotNullParameter(object0, "value");
        h h0 = b0.findPolymorphicSerializerOrNull(l0, object0);
        if(h0 != null) {
            return h0;
        }
        c.throwSubtypeNotRegistered(G.getOrCreateKotlinClass(object0.getClass()), b0.getBaseClass());
        throw new KotlinNothingValueException();
    }
}

