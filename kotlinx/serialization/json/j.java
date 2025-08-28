package kotlinx.serialization.json;

import kotlin.jvm.internal.A;
import kotlinx.serialization.json.internal.s;

public abstract class J {
    public static final s getSchemaCache(b b0) {
        A.checkNotNullParameter(b0, "<this>");
        return b0.get_schemaCache$kotlinx_serialization_json();
    }

    public static void getSchemaCache$annotations(b b0) {
    }
}

