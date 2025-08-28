package net.daum.android.cafe.v5.presentation.screen.otable.post;

import U7.a;
import kotlin.L;

public final class g0 implements a {
    public final int b;
    public final OtablePostJavascriptInterface c;

    public g0(OtablePostJavascriptInterface otablePostJavascriptInterface0, int v) {
        this.b = v;
        this.c = otablePostJavascriptInterface0;
        super();
    }

    @Override  // U7.a
    public final Object invoke() {
        switch(this.b) {
            case 0: {
                ((P)this.c.b).refreshComments();
                return L.INSTANCE;
            }
            case 1: {
                ((P)this.c.b).writeComment();
                return L.INSTANCE;
            }
            case 2: {
                ((P)this.c.b).openAddShot();
                return L.INSTANCE;
            }
            case 3: {
                ((P)this.c.b).requireRealName();
                return L.INSTANCE;
            }
            default: {
                ((P)this.c.b).requireAuth();
                return L.INSTANCE;
            }
        }
    }
}

