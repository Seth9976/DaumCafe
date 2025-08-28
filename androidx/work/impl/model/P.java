package androidx.work.impl.model;

import kotlin.jvm.internal.A;

public abstract class p {
    @Deprecated
    public static o getSystemIdInfo(q q0, w w0) {
        A.checkNotNullParameter(w0, "id");
        return q.access$getSystemIdInfo$jd(q0, w0);
    }

    @Deprecated
    public static void removeSystemIdInfo(q q0, w w0) {
        A.checkNotNullParameter(w0, "id");
        q.access$removeSystemIdInfo$jd(q0, w0);
    }
}

