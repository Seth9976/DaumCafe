package net.daum.android.cafe.activity.search.result.comment.adapter;

import U7.a;
import U7.l;
import kotlin.L;
import net.daum.android.cafe.activity.search.result.post.y;

public final class f implements a {
    public final int b;
    public final l c;
    public final y d;

    public f(l l0, y y0, int v) {
        this.b = v;
        this.c = l0;
        this.d = y0;
        super();
    }

    @Override  // U7.a
    public final Object invoke() {
        if(this.b != 0) {
            this.c.invoke(this.d);
            return L.INSTANCE;
        }
        this.c.invoke(this.d);
        return L.INSTANCE;
    }
}

