package ma;

import A7.g;
import net.daum.android.cafe.model.bookmark.ListBookmarksResult;

public final class b implements g {
    public final int b;
    public final g c;
    public final d d;

    public b(g g0, d d0) {
        this.b = 1;
        super();
        this.c = g0;
        this.d = d0;
    }

    public b(d d0, g g0) {
        this.b = 0;
        super();
        this.d = d0;
        this.c = g0;
    }

    @Override  // A7.g
    public final void accept(Object object0) {
        if(this.b != 0) {
            this.c.accept(((Throwable)object0));
            this.d.c.set(true);
            return;
        }
        ++this.d.d;
        this.c.accept(((ListBookmarksResult)object0));
        this.d.c.set(true);
    }
}

