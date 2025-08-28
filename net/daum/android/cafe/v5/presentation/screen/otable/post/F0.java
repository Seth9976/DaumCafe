package net.daum.android.cafe.v5.presentation.screen.otable.post;

import U7.a;
import kotlin.L;

public final class f0 implements a {
    public final int b;
    public final OtablePostJavascriptInterface c;
    public final String d;
    public final boolean e;

    public f0(OtablePostJavascriptInterface otablePostJavascriptInterface0, String s, boolean z, int v) {
        this.b = v;
        this.c = otablePostJavascriptInterface0;
        this.d = s;
        this.e = z;
        super();
    }

    @Override  // U7.a
    public final Object invoke() {
        switch(this.b) {
            case 0: {
                ((P)this.c.b).recommendComment(this.d, this.e);
                return L.INSTANCE;
            }
            case 1: {
                ((P)this.c.b).unRecommendPost(this.d, this.e);
                return L.INSTANCE;
            }
            default: {
                ((P)this.c.b).recommendPost(this.d, this.e);
                return L.INSTANCE;
            }
        }
    }
}

