package com.kakao.adfit.f;

import com.kakao.adfit.h.a;
import com.kakao.adfit.i.b;
import com.kakao.adfit.n.f;
import java.io.IOException;
import java.util.List;
import java.util.Queue;
import kotlin.collections.s0;
import kotlin.jvm.internal.A;

public final class g implements d {
    private final List a;
    private final com.kakao.adfit.j.d b;
    private final Queue c;

    public g(List list0, com.kakao.adfit.j.d d0, Queue queue0) {
        A.checkNotNullParameter(list0, "eventProcessors");
        A.checkNotNullParameter(d0, "connection");
        A.checkNotNullParameter(queue0, "breadcrumbs");
        super();
        this.a = list0;
        this.b = d0;
        this.c = queue0;
    }

    private final h a(h h0) {
        List list0 = h0.a();
        if(list0 == null) {
            h0.a(s0.toList(this.c));
            return h0;
        }
        h0.a(s0.plus(list0, this.c));
        return h0;
    }

    @Override  // com.kakao.adfit.f.d
    public i a(h h0, Object object0) {
        A.checkNotNullParameter(h0, "event");
        i i0 = h0.g();
        if(i0 == null) {
            i0 = i.b.b();
            h0.a(i0);
        }
        if(!(object0 instanceof a) && this.a(h0) == null) {
            f.a(("Event was dropped: " + i0));
            return i.b.a();
        }
        for(Object object1: this.a) {
            c c0 = (c)object1;
            if(c0.a(h0, object0) == null) {
                f.a(("Event was dropped by processor: " + i0 + ", " + c0.getClass().getName()));
                return i.b.a();
            }
            if(false) {
                break;
            }
        }
        try {
            this.b.a(h0, object0);
        }
        catch(IOException iOException0) {
            f.c(("Capturing event " + i0 + " failed."), iOException0);
        }
        return i0;
    }

    @Override  // com.kakao.adfit.f.d
    public void a(b b0) {
        A.checkNotNullParameter(b0, "breadcrumb");
        this.c.add(b0);
    }
}

