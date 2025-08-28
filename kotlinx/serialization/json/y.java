package kotlinx.serialization.json;

import kotlinx.serialization.descriptors.r;

public final class y implements A {
    @Override  // kotlinx.serialization.json.A
    public String serialNameForJson(r r0, int v, String s) {
        kotlin.jvm.internal.A.checkNotNullParameter(r0, "descriptor");
        kotlin.jvm.internal.A.checkNotNullParameter(s, "serialName");
        return z.access$convertCamelCase(z.a, s, '_');
    }

    @Override
    public String toString() {
        return "kotlinx.serialization.json.JsonNamingStrategy.SnakeCase";
    }
}

