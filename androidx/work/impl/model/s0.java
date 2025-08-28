package androidx.work.impl.model;

import java.util.Set;
import kotlin.jvm.internal.A;

public abstract class s0 {
    @Deprecated
    public static void insertTags(t0 t00, String s, Set set0) {
        A.checkNotNullParameter(s, "id");
        A.checkNotNullParameter(set0, "tags");
        t0.access$insertTags$jd(t00, s, set0);
    }
}

