package net.daum.android.cafe.v5.presentation.screen.ocafe.profile.info.articles.composable;

import U7.l;
import kotlin.L;
import net.daum.android.cafe.v5.presentation.screen.ocafe.profile.info.articles.c;

public final class a implements U7.a {
    public final int b;
    public final l c;
    public final c d;

    public a(l l0, c c0, int v) {
        this.b = v;
        this.c = l0;
        this.d = c0;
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

