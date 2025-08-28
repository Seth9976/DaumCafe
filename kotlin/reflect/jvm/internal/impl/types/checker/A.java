package kotlin.reflect.jvm.internal.impl.types.checker;

import kotlin.jvm.internal.A;
import kotlin.reflect.jvm.internal.impl.types.w0;

public abstract class a {
    public static final w0 createClassicTypeCheckerState(boolean z, boolean z1, d d0, KotlinTypePreparator kotlinTypePreparator0, k k0) {
        A.checkNotNullParameter(d0, "typeSystemContext");
        A.checkNotNullParameter(kotlinTypePreparator0, "kotlinTypePreparator");
        A.checkNotNullParameter(k0, "kotlinTypeRefiner");
        return new w0(z, z1, true, d0, kotlinTypePreparator0, k0);
    }

    public static w0 createClassicTypeCheckerState$default(boolean z, boolean z1, d d0, KotlinTypePreparator kotlinTypePreparator0, k k0, int v, Object object0) {
        if((v & 2) != 0) {
            z1 = true;
        }
        if((v & 4) != 0) {
            d0 = t.INSTANCE;
        }
        if((v & 8) != 0) {
            kotlinTypePreparator0 = i.INSTANCE;
        }
        if((v & 16) != 0) {
            k0 = j.INSTANCE;
        }
        return a.createClassicTypeCheckerState(z, z1, d0, kotlinTypePreparator0, k0);
    }
}

