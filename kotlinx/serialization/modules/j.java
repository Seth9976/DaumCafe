package kotlinx.serialization.modules;

import kotlin.collections.G0;
import kotlin.jvm.internal.A;

public abstract class j {
    public static final e a;

    static {
        j.a = new e(G0.emptyMap(), G0.emptyMap(), G0.emptyMap(), G0.emptyMap(), G0.emptyMap());
    }

    public static final f getEmptySerializersModule() {
        return j.a;
    }

    @kotlin.f
    public static void getEmptySerializersModule$annotations() {
    }

    public static final f overwriteWith(f f0, f f1) {
        A.checkNotNullParameter(f0, "<this>");
        A.checkNotNullParameter(f1, "other");
        g g0 = new g();
        g0.include(f0);
        f1.dumpTo(new i(g0));
        return g0.build();
    }

    public static final f plus(f f0, f f1) {
        A.checkNotNullParameter(f0, "<this>");
        A.checkNotNullParameter(f1, "other");
        g g0 = new g();
        g0.include(f0);
        g0.include(f1);
        return g0.build();
    }
}

