package kotlin.random;

import java.util.Random;
import kotlin.jvm.internal.A;

public abstract class f {
    public static final Random asJavaRandom(g g0) {
        A.checkNotNullParameter(g0, "<this>");
        a a0 = g0 instanceof a ? ((a)g0) : null;
        if(a0 != null) {
            Random random0 = a0.getImpl();
            if(random0 != null) {
                return random0;
            }
        }
        return new KotlinRandom(g0);
    }

    public static final g asKotlinRandom(Random random0) {
        A.checkNotNullParameter(random0, "<this>");
        KotlinRandom kotlinRandom0 = random0 instanceof KotlinRandom ? ((KotlinRandom)random0) : null;
        if(kotlinRandom0 != null) {
            g g0 = kotlinRandom0.getImpl();
            if(g0 != null) {
                return g0;
            }
        }
        return new PlatformRandom(random0);
    }

    public static final double doubleFromParts(int v, int v1) {
        return ((double)((((long)v) << 27) + ((long)v1))) / 9007199254740992.0;
    }
}

