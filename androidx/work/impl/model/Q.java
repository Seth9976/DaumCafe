package androidx.work.impl.model;

import java.util.List;
import kotlin.jvm.internal.A;

public interface q {
    static o access$getSystemIdInfo$jd(q q0, w w0) {
        return q0.super.getSystemIdInfo(w0);
    }

    static void access$removeSystemIdInfo$jd(q q0, w w0) {
        q0.super.removeSystemIdInfo(w0);
    }

    default o getSystemIdInfo(w w0) {
        A.checkNotNullParameter(w0, "id");
        return ((u)this).getSystemIdInfo(w0.getWorkSpecId(), w0.getGeneration());
    }

    o getSystemIdInfo(String arg1, int arg2);

    List getWorkSpecIds();

    void insertSystemIdInfo(o arg1);

    default void removeSystemIdInfo(w w0) {
        A.checkNotNullParameter(w0, "id");
        ((u)this).removeSystemIdInfo(w0.getWorkSpecId(), w0.getGeneration());
    }

    void removeSystemIdInfo(String arg1);

    void removeSystemIdInfo(String arg1, int arg2);
}

