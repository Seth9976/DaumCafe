package net.daum.android.cafe.activity.cafe.home.tabs.best;

import A7.g;
import U7.l;
import kotlin.jvm.internal.A;
import net.daum.android.cafe.model.Articles;

public final class i implements g {
    public final int b;
    public final l c;
    public final j d;

    public i(l l0, j j0, int v) {
        this.b = v;
        this.c = l0;
        this.d = j0;
        super();
    }

    @Override  // A7.g
    public final void accept(Object object0) {
        if(this.b != 0) {
            A.checkNotNull(((Throwable)object0));
            this.c.invoke(((Throwable)object0));
            this.d.e = false;
            return;
        }
        A.checkNotNull(((Articles)object0));
        this.c.invoke(((Articles)object0));
        this.d.e = false;
        ++this.d.b;
    }
}

