package net.daum.android.cafe.activity.cafe.home.tabs.imagegrid;

import A7.g;
import U7.l;
import kotlin.jvm.internal.A;
import net.daum.android.cafe.model.Articles;

public final class n implements g {
    public final int b;
    public final l c;
    public final o d;

    public n(l l0, o o0, int v) {
        this.b = v;
        this.c = l0;
        this.d = o0;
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

