package retrofit2;

import Q3.K;

public final class u implements k {
    public final k b;
    public final v c;

    public u(v v0, k k0) {
        super();
        this.c = v0;
        this.b = k0;
    }

    @Override  // retrofit2.k
    public void onFailure(h h0, Throwable throwable0) {
        K k0 = new K(this, 13, this.b, throwable0);
        this.c.b.execute(k0);
    }

    @Override  // retrofit2.k
    public void onResponse(h h0, d0 d00) {
        K k0 = new K(this, 12, this.b, d00);
        this.c.b.execute(k0);
    }
}

