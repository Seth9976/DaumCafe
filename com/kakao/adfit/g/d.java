package com.kakao.adfit.g;

import com.kakao.adfit.f.h;
import java.util.Iterator;
import kotlin.collections.h0;
import kotlin.jvm.internal.A;

public final class d implements c {
    public static final d a;

    static {
        d.a = new d();
    }

    private d() {
        super();
    }

    @Override  // com.kakao.adfit.g.c
    public void a(h h0) {
        A.checkNotNullParameter(h0, "event");
    }

    @Override  // com.kakao.adfit.g.c
    public void b(h h0) {
        A.checkNotNullParameter(h0, "event");
    }

    @Override
    public Iterator iterator() {
        return h0.emptyList().iterator();
    }
}

