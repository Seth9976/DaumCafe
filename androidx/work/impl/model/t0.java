package androidx.work.impl.model;

import java.util.List;
import java.util.Set;
import kotlin.jvm.internal.A;

public interface t0 {
    static void access$insertTags$jd(t0 t00, String s, Set set0) {
        t00.super.insertTags(s, set0);
    }

    void deleteByWorkSpecId(String arg1);

    List getTagsForWorkSpecId(String arg1);

    List getWorkSpecIdsWithTag(String arg1);

    void insert(r0 arg1);

    default void insertTags(String s, Set set0) {
        A.checkNotNullParameter(s, "id");
        A.checkNotNullParameter(set0, "tags");
        for(Object object0: set0) {
            ((w0)this).insert(new r0(((String)object0), s));
        }
    }
}

