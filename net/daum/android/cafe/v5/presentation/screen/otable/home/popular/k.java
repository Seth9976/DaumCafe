package net.daum.android.cafe.v5.presentation.screen.otable.home.popular;

import U7.a;
import U7.l;
import kotlin.L;
import net.daum.android.cafe.v5.presentation.model.OtablePopularPost;

public final class k implements a {
    public final int b;
    public final l c;
    public final OtablePopularPost d;

    public k(l l0, OtablePopularPost otablePopularPost0, int v) {
        this.b = v;
        this.c = l0;
        this.d = otablePopularPost0;
        super();
    }

    @Override  // U7.a
    public final Object invoke() {
        if(this.b != 0) {
            B b0 = new B(this.d);
            this.c.invoke(b0);
            return L.INSTANCE;
        }
        E e0 = new E(this.d.getAuthorId());
        this.c.invoke(e0);
        return L.INSTANCE;
    }
}

