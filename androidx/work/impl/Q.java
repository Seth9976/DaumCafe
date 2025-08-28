package androidx.work.impl;

import androidx.lifecycle.S;
import androidx.lifecycle.X;
import androidx.work.E;
import androidx.work.G;
import androidx.work.H;
import androidx.work.I;
import androidx.work.impl.utils.futures.i;
import com.google.common.util.concurrent.l1;

public final class q implements I {
    public final X a;
    public final i b;

    public q() {
        super();
        this.a = new X();
        this.b = i.create();
        this.markState(I.IN_PROGRESS);
    }

    @Override  // androidx.work.I
    public l1 getResult() {
        return this.b;
    }

    @Override  // androidx.work.I
    public S getState() {
        return this.a;
    }

    public void markState(H h0) {
        this.a.postValue(h0);
        i i0 = this.b;
        if(h0 instanceof G) {
            i0.set(((G)h0));
            return;
        }
        if(h0 instanceof E) {
            i0.setException(((E)h0).getThrowable());
        }
    }
}

