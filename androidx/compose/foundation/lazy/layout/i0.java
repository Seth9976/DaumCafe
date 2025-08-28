package androidx.compose.foundation.lazy.layout;

import U7.l;
import androidx.compose.runtime.collection.e;
import net.daum.android.cafe.widget.errorlayout.d;

public final class i0 implements h {
    public static final int $stable = 8;
    public final e a;
    public int b;
    public g c;

    public i0() {
        super();
        this.a = new e(new g[16], 0);
    }

    public final void a(int v) {
        if(v >= 0 && v < this.getSize()) {
            return;
        }
        StringBuilder stringBuilder0 = d.f(v, "Index ", ", size ");
        stringBuilder0.append(this.getSize());
        throw new IndexOutOfBoundsException(stringBuilder0.toString());
    }

    public final void addInterval(int v, Object object0) {
        if(v < 0) {
            throw new IllegalArgumentException(("size should be >=0, but was " + v).toString());
        }
        if(v == 0) {
            return;
        }
        g g0 = new g(this.getSize(), v, object0);
        this.b = this.getSize() + v;
        this.a.add(g0);
    }

    @Override  // androidx.compose.foundation.lazy.layout.h
    public void forEach(int v, int v1, l l0) {
        this.a(v);
        this.a(v1);
        if(v1 < v) {
            throw new IllegalArgumentException(("toIndex (" + v1 + ") should be not smaller than fromIndex (" + v + ')').toString());
        }
        e e0 = this.a;
        int v2 = i.access$binarySearch(e0, v);
        int v3 = ((g)e0.getContent()[v2]).getStartIndex();
        while(v3 <= v1) {
            g g0 = (g)e0.getContent()[v2];
            l0.invoke(g0);
            v3 += g0.getSize();
            ++v2;
        }
    }

    @Override  // androidx.compose.foundation.lazy.layout.h
    public g get(int v) {
        this.a(v);
        g g0 = this.c;
        if(g0 == null || (v >= g0.getSize() + g0.getStartIndex() || g0.getStartIndex() > v)) {
            g0 = (g)this.a.getContent()[i.access$binarySearch(this.a, v)];
            this.c = g0;
        }
        return g0;
    }

    @Override  // androidx.compose.foundation.lazy.layout.h
    public int getSize() {
        return this.b;
    }
}

