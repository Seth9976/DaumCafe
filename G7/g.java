package g7;

import dagger.internal.e;

public final class g {
    public e a;
    public e b;
    public e c;
    public e d;

    public g(b b0, a a0, h h0) {
        super();
        this.a(b0, h0);
    }

    public final void a(b b0, h h0) {
        this.a = dagger.internal.a.provider(new g7.e(b0));
        this.b = dagger.internal.a.provider(new d(b0));
        this.c = dagger.internal.a.provider(new b2.a(dagger.internal.a.provider(new c(b0))));
        this.d = dagger.internal.a.provider(new i(h0, dagger.internal.a.provider(new j(h0))));
    }
}

