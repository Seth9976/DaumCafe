package androidx.work.impl.model;

import C1.m;
import kotlin.jvm.internal.A;
import kotlinx.coroutines.L;
import kotlinx.coroutines.flow.h;

public abstract class k {
    public static final h getWorkInfoPojosFlow(j j0, L l0, m m0) {
        A.checkNotNullParameter(j0, "<this>");
        A.checkNotNullParameter(l0, "dispatcher");
        A.checkNotNullParameter(m0, "query");
        return O.dedup(((n)j0).getWorkInfoPojosFlow(m0), l0);
    }
}

