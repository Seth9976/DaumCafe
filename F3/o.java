package f3;

import android.content.Context;
import com.google.android.datatransport.runtime.dagger.internal.a;
import com.google.android.datatransport.runtime.dagger.internal.b;
import com.google.android.datatransport.runtime.dagger.internal.c;
import com.google.android.datatransport.runtime.dagger.internal.e;
import g3.l;
import g3.n;
import l3.d;
import m3.q;
import n3.g;
import n3.h;
import n3.j;
import n3.s;

public final class o implements J {
    public Context a;

    @Override  // f3.J
    public K build() {
        e.checkBuilderRequirement(this.a, Context.class);
        Context context0 = this.a;
        K k0 = new p();  // 初始化器: Ljava/lang/Object;-><init>()V
        k0.b = a.provider(w.create());
        b b0 = c.create(context0);
        k0.c = b0;
        l l0 = l.create(b0, p3.c.create(), p3.e.create());
        k0.d = a.provider(n.create(k0.c, l0));
        k0.e = n3.w.create(k0.c, g.create(), j.create());
        k0.f = a.provider(h.create(k0.c));
        k0.g = a.provider(s.create(p3.c.create(), p3.e.create(), n3.l.create(), k0.e, k0.f));
        d d0 = d.create(p3.c.create());
        l3.e e0 = l3.e.create(k0.c, k0.g, d0, p3.e.create());
        k0.h = e0;
        k0.i = l3.b.create(k0.b, k0.d, e0, k0.g, k0.g);
        k0.j = m3.o.create(k0.c, k0.d, k0.g, k0.h, k0.b, k0.g, p3.c.create(), p3.e.create(), k0.g);
        k0.k = q.create(k0.b, k0.g, k0.h, k0.g);
        k0.l = a.provider(L.create(p3.c.create(), p3.e.create(), k0.i, k0.j, k0.k));
        return k0;
    }

    @Override  // f3.J
    public J setApplicationContext(Context context0) {
        return this.setApplicationContext(context0);
    }

    public o setApplicationContext(Context context0) {
        this.a = (Context)e.checkNotNull(context0);
        return this;
    }
}

