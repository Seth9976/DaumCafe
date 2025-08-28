package net.daum.android.cafe.v5.presentation.screen.ocafe.search.shot;

import U7.a;
import androidx.compose.runtime.a2;
import kotlin.L;
import net.daum.android.cafe.v5.presentation.screen.ocafe.search.shot.result.v;

public final class i implements a {
    public final hd.i b;
    public final OcafeSearchShotFragment c;
    public final a2 d;

    public i(hd.i i0, OcafeSearchShotFragment ocafeSearchShotFragment0, a2 a20) {
        super();
        this.b = i0;
        this.c = ocafeSearchShotFragment0;
        this.d = a20;
    }

    @Override  // U7.a
    public final Object invoke() {
        a2 a20 = this.d;
        if(((v)a20.getValue()).getSearchQuery().length() > 0) {
            String s = ((v)a20.getValue()).getSearchQuery();
            this.b.clearFocus(s);
            return L.INSTANCE;
        }
        this.c.f();
        return L.INSTANCE;
    }
}

