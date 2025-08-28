package com.kakao.adfit.a;

import android.content.Context;
import android.graphics.Bitmap;
import android.util.LruCache;
import com.kakao.adfit.common.volley.f;
import com.kakao.adfit.q.h.e;
import com.kakao.adfit.q.h;
import com.kakao.adfit.q.m;
import com.kakao.adfit.q.n;
import java.util.List;

public class g {
    static abstract class a {
    }

    final class b implements e {
        private final LruCache a;
        final g b;

        private b(g g0, int v) {
            this.b = g0;
            super();
            this.a = new LruCache(v);
        }

        public b(g g0, int v, a g$a0) {
            this(g0, v);
        }

        @Override  // com.kakao.adfit.q.h$e
        public Bitmap a(String s) {
            return (Bitmap)this.a.get(s);
        }

        @Override  // com.kakao.adfit.q.h$e
        public void a(String s, Bitmap bitmap0) {
            this.a.put(s, bitmap0);
        }
    }

    private final Context a;
    private f b;
    private h c;
    private b d;
    private static g e;

    private g(Context context0) {
        super();
        this.d = new b(this, 20, null);
        com.kakao.adfit.common.volley.h.b = false;
        Context context1 = context0.getApplicationContext();
        this.a = context1;
        f f0 = n.a(context1);
        this.b = f0;
        this.c = new h(f0, this.d);
    }

    public static g a(Context context0) {
        Class class0 = g.class;
        __monitor_enter(class0);
        try {
            if(g.e == null) {
                g.e = new g(context0);
            }
        }
        catch(Throwable throwable0) {
            __monitor_exit(class0);
            throw throwable0;
        }
        __monitor_exit(class0);
        return g.e;
    }

    public h a() {
        return this.c;
    }

    public void a(com.kakao.adfit.common.volley.e e0) {
        this.b.a(e0);
    }

    public void a(String s) {
        m m0 = new m(s, null, null);
        m0.a(false);
        m0.a(new com.kakao.adfit.p.a(10000, 0, 1.0f));
        this.a(m0);
    }

    public void a(List list0) {
        for(Object object0: list0) {
            this.a(((String)object0));
        }
    }
}

