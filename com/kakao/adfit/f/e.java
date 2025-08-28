package com.kakao.adfit.f;

import com.kakao.adfit.h.a;
import com.kakao.adfit.i.m;
import com.kakao.adfit.k.f;
import com.kakao.adfit.k.h;
import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.internal.A;

public final class e implements c {
    private final h a;
    private final f b;

    public e(h h0, f f0) {
        A.checkNotNullParameter(h0, "threadFactory");
        A.checkNotNullParameter(f0, "exceptionFactory");
        super();
        this.a = h0;
        this.b = f0;
    }

    private final String a() [...] // Inlined contents

    private final void a(com.kakao.adfit.f.h h0) {
        if(h0.i() == null) {
            h0.d("AdFit-kakao@3.15.3+@a9a6b89d-e184-435b-a9c0-c5672809071d");
        }
        if(h0.k() == null) {
            h0.e("kakao");
        }
        if(h0.j() == null) {
            h0.a(this.b());
        }
        if(h0.m() == null) {
            List list0 = h0.f();
            List list1 = null;
            if(list0 != null) {
                for(Object object0: list0) {
                    Long long0 = ((com.kakao.adfit.i.h)object0).a();
                    if(((com.kakao.adfit.i.h)object0).b() != null && long0 != null) {
                        if(list1 == null) {
                            list1 = new ArrayList();
                        }
                        list1.add(long0);
                    }
                }
            }
            h0.c(this.a.a(list1));
        }
    }

    @Override  // com.kakao.adfit.f.c
    public com.kakao.adfit.f.h a(com.kakao.adfit.f.h h0, Object object0) {
        A.checkNotNullParameter(h0, "event");
        if(h0.h() == null) {
            h0.c("java");
        }
        Throwable throwable0 = h0.n();
        if(throwable0 != null) {
            h0.b(this.b.b(throwable0));
        }
        if(!(object0 instanceof a)) {
            this.a(h0);
        }
        return h0;
    }

    private final m b() {
        return new m("com.kakao.adfit.ads", "3.15.3", null, 4, null);
    }

    private final String c() [...] // Inlined contents
}

