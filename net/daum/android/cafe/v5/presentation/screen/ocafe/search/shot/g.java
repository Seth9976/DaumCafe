package net.daum.android.cafe.v5.presentation.screen.ocafe.search.shot;

import U7.l;
import androidx.compose.ui.text.input.Y;
import hd.i;
import kotlin.L;
import kotlin.jvm.internal.A;

public final class g implements l {
    public final int b;
    public final i c;
    public final OcafeSearchShotFragment d;

    public g(i i0, OcafeSearchShotFragment ocafeSearchShotFragment0) {
        this.b = 1;
        super();
        this.c = i0;
        this.d = ocafeSearchShotFragment0;
    }

    public g(OcafeSearchShotFragment ocafeSearchShotFragment0, i i0, int v) {
        this.b = v;
        this.d = ocafeSearchShotFragment0;
        this.c = i0;
        super();
    }

    @Override  // U7.l
    public final Object invoke(Object object0) {
        i i0 = this.c;
        OcafeSearchShotFragment ocafeSearchShotFragment0 = this.d;
        switch(this.b) {
            case 0: {
                A.checkNotNullParameter(((String)object0), "it");
                ocafeSearchShotFragment0.p().shotSearch(((String)object0));
                i0.clearFocus(((String)object0));
                return L.INSTANCE;
            }
            case 1: {
                A.checkNotNullParameter(((String)object0), "it");
                i0.setQuery(new Y(((String)object0), 0L, null, 6, null));
                ocafeSearchShotFragment0.p().shotSearch(((String)object0));
                return L.INSTANCE;
            }
            default: {
                A.checkNotNullParameter(((String)object0), "it");
                ocafeSearchShotFragment0.p().shotSearch(((String)object0));
                i0.clearFocus(((String)object0));
                return L.INSTANCE;
            }
        }
    }
}

