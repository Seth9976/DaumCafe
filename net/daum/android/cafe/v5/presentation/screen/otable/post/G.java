package net.daum.android.cafe.v5.presentation.screen.otable.post;

import U7.a;
import kotlin.L;
import net.daum.android.cafe.extension.ViewKt;

public final class g implements a {
    public final int b;
    public final OcafePostFavoriteGuidePopupComposeView c;

    public g(OcafePostFavoriteGuidePopupComposeView ocafePostFavoriteGuidePopupComposeView0, int v) {
        this.b = v;
        this.c = ocafePostFavoriteGuidePopupComposeView0;
        super();
    }

    @Override  // U7.a
    public final Object invoke() {
        if(this.b != 0) {
            OcafePostFavoriteGuidePopupComposeView ocafePostFavoriteGuidePopupComposeView0 = this.c;
            i i0 = ocafePostFavoriteGuidePopupComposeView0.j;
            if(i0 != null) {
                ((Q)i0).onClickFavorite();
            }
            ViewKt.setGone(ocafePostFavoriteGuidePopupComposeView0);
            return L.INSTANCE;
        }
        OcafePostFavoriteGuidePopupComposeView ocafePostFavoriteGuidePopupComposeView1 = this.c;
        i i1 = ocafePostFavoriteGuidePopupComposeView1.j;
        if(i1 != null) {
            ((Q)i1).onClickPostpone();
        }
        ViewKt.setGone(ocafePostFavoriteGuidePopupComposeView1);
        return L.INSTANCE;
    }
}

