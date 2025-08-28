package F2;

import D2.m;
import W2.o;
import android.annotation.SuppressLint;
import com.bumptech.glide.load.engine.G;
import com.bumptech.glide.load.engine.X;

public final class p extends o implements r {
    public q e;

    public p(long v) {
        super(v);
    }

    @Override  // W2.o
    public final int a(Object object0) {
        return ((X)object0) == null ? 1 : ((X)object0).getSize();
    }

    @Override  // W2.o
    public final void b(Object object0, Object object1) {
        m m0 = (m)object0;
        q q0 = this.e;
        if(q0 != null && ((X)object1) != null) {
            ((G)q0).onResourceRemoved(((X)object1));
        }
    }

    @Override  // F2.r
    public X put(m m0, X x0) {
        return (X)super.put(m0, x0);
    }

    @Override  // F2.r
    public X remove(m m0) {
        return (X)super.remove(m0);
    }

    @Override  // F2.r
    public void setResourceRemovedListener(q q0) {
        this.e = q0;
    }

    @Override  // F2.r
    @SuppressLint({"InlinedApi"})
    public void trimMemory(int v) {
        if(v >= 40) {
            this.clearMemory();
            return;
        }
        if(v >= 20 || v == 15) {
            this.c(this.getMaxSize() / 2L);
        }
    }
}

