package net.daum.android.cafe.v5.presentation.screen.home.composable.item;

import U7.a;
import U7.l;
import kotlin.L;
import net.daum.android.cafe.v5.presentation.model.home.HomeAllCafePopularArticle;

public final class s implements a {
    public final int b;
    public final l c;
    public final HomeAllCafePopularArticle d;

    public s(l l0, HomeAllCafePopularArticle homeAllCafePopularArticle0, int v) {
        this.b = v;
        this.c = l0;
        this.d = homeAllCafePopularArticle0;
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

