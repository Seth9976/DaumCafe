package net.daum.android.cafe.activity.cafe.home.tabs.recent;

import A7.g;
import U7.l;
import kotlin.jvm.internal.A;
import net.daum.android.cafe.model.Articles;

public final class i implements g {
    public final int b;
    public final j c;
    public final l d;

    public i(l l0, j j0, int v) {
        this.b = v;
        this.d = l0;
        this.c = j0;
        super();
    }

    public i(j j0, l l0) {
        this.b = 1;
        super();
        this.c = j0;
        this.d = l0;
    }

    @Override  // A7.g
    public final void accept(Object object0) {
        switch(this.b) {
            case 0: {
                A.checkNotNull(((Throwable)object0));
                this.d.invoke(((Throwable)object0));
                this.c.f = false;
                return;
            }
            case 1: {
                A.checkNotNullParameter(((Articles)object0), "articles");
                this.c.f = false;
                this.c.a(((Articles)object0));
                this.d.invoke(((Articles)object0));
                return;
            }
            default: {
                A.checkNotNullParameter(((Throwable)object0), "throwable");
                this.d.invoke(((Throwable)object0));
                this.c.f = false;
            }
        }
    }
}

