package net.daum.android.cafe.v5.presentation.screen.otable.home.latest;

import U7.l;
import kotlin.L;
import kotlin.jvm.internal.A;
import net.daum.android.cafe.v5.presentation.model.CommentShort;
import net.daum.android.cafe.v5.presentation.model.LatestPost;

public final class z implements l {
    public final int b;
    public final l c;

    public z(l l0, int v) {
        this.b = v;
        this.c = l0;
        super();
    }

    @Override  // U7.l
    public final Object invoke(Object object0) {
        if(this.b != 0) {
            A.checkNotNullParameter(((CommentShort)object0), "it");
            f f0 = new f(((CommentShort)object0));
            this.c.invoke(f0);
            return L.INSTANCE;
        }
        A.checkNotNullParameter(((LatestPost)object0), "it");
        g g0 = new g(((LatestPost)object0));
        this.c.invoke(g0);
        return L.INSTANCE;
    }
}

