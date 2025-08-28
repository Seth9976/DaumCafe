package kotlin.reflect.jvm.internal.impl.utils;

import java.util.ConcurrentModificationException;

public final class n extends o {
    public final int c;
    public final p d;

    public n(p p0) {
        this.d = p0;
        super();
        this.c = p.b(p0);
    }

    @Override  // kotlin.reflect.jvm.internal.impl.utils.o
    public final void a() {
        p p0 = this.d;
        int v = this.c;
        if(p.e(p0) != v) {
            throw new ConcurrentModificationException("ModCount: " + p.f(p0) + "; expected: " + v);
        }
    }

    @Override
    public void remove() {
        this.a();
        this.d.clear();
    }
}

