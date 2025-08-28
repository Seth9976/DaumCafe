package androidx.compose.foundation.lazy.layout;

import android.os.Trace;
import java.util.List;
import kotlin.jvm.internal.A;

public final class l0 {
    public final List a;
    public final List[] b;
    public int c;
    public int d;
    public final m0 e;

    public l0(m0 m00, List list0) {
        this.e = m00;
        super();
        this.a = list0;
        this.b = new List[list0.size()];
        if(list0.isEmpty()) {
            throw new IllegalArgumentException("NestedPrefetchController shouldn\'t be created with no states");
        }
    }

    public final boolean executeNestedPrefetches(q0 q00) {
        List[] arr_list = this.b;
        List list0 = this.a;
        if(this.c >= list0.size()) {
            return false;
        }
        if(m0.access$isCanceled$p(this.e)) {
            throw new IllegalStateException("Should not execute nested prefetch on canceled request");
        }
        Trace.beginSection("compose:lazy:prefetch:nested");
        while(this.c < list0.size()) {
            try {
                if(arr_list[this.c] == null) {
                    if(((b)q00).availableTimeNanos() <= 0L) {
                        goto label_25;
                    }
                    int v = this.c;
                    arr_list[v] = ((c0)list0.get(v)).collectNestedPrefetchRequests$foundation_release();
                }
                List list1 = arr_list[this.c];
                A.checkNotNull(list1);
            label_13:
                if(this.d >= list1.size()) {
                    this.d = 0;
                    ++this.c;
                    continue;
                }
                if(!((m0)(((p0)list1.get(this.d)))).execute(q00)) {
                    ++this.d;
                    goto label_13;
                }
            }
            catch(Throwable throwable0) {
                Trace.endSection();
                throw throwable0;
            }
            Trace.endSection();
            return true;
        label_25:
            Trace.endSection();
            return true;
        }
        Trace.endSection();
        return false;
    }
}

