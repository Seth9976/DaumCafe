package hd;

import U7.a;
import Va.e;

public final class b implements e {
    public final a a;
    public final a b;
    public final a c;

    public b(a a0, a a1, a a2) {
        super();
        this.a = a0;
        this.b = a1;
        this.c = a2;
    }

    @Override  // Va.e
    public void onRequestLogin() {
        this.b.invoke();
    }

    @Override  // Va.e
    public void onRequestVerification() {
        this.a.invoke();
    }

    @Override  // Va.e
    public void onRetry() {
        this.c.invoke();
    }
}

