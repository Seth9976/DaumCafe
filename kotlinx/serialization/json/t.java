package kotlinx.serialization.json;

import U7.l;
import kotlin.jvm.internal.A;
import kotlinx.serialization.j;

public abstract class t {
    public static final b Json(b b0, l l0) {
        A.checkNotNullParameter(b0, "from");
        A.checkNotNullParameter(l0, "builderAction");
        g g0 = new g(b0);
        l0.invoke(g0);
        return new s(g0.build$kotlinx_serialization_json(), g0.getSerializersModule());
    }

    public static b Json$default(b b0, l l0, int v, Object object0) {
        if((v & 1) != 0) {
            b0 = b.Default;
        }
        return t.Json(b0, l0);
    }

    public static final Object decodeFromJsonElement(b b0, m m0) {
        A.checkNotNullParameter(b0, "<this>");
        A.checkNotNullParameter(m0, "json");
        A.reifiedOperationMarker(6, "T");
        return b0.decodeFromJsonElement(j.serializer(b0.getSerializersModule(), null), m0);
    }

    public static final m encodeToJsonElement(b b0, Object object0) {
        A.checkNotNullParameter(b0, "<this>");
        A.reifiedOperationMarker(6, "T");
        return b0.encodeToJsonElement(j.serializer(b0.getSerializersModule(), null), object0);
    }
}

