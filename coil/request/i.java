package coil.request;

import U7.l;
import U7.p;

public final class i implements k {
    public final l a;
    public final l b;
    public final p c;
    public final p d;

    public i(l l0, l l1, p p0, p p1) {
        this.a = l0;
        this.b = l1;
        this.c = p0;
        this.d = p1;
        super();
    }

    @Override  // coil.request.k
    public void onCancel(coil.request.l l0) {
        this.b.invoke(l0);
    }

    @Override  // coil.request.k
    public void onError(coil.request.l l0, e e0) {
        this.c.invoke(l0, e0);
    }

    @Override  // coil.request.k
    public void onStart(coil.request.l l0) {
        this.a.invoke(l0);
    }

    @Override  // coil.request.k
    public void onSuccess(coil.request.l l0, w w0) {
        this.d.invoke(l0, w0);
    }
}

