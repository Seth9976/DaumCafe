package net.daum.android.cafe.v5.presentation.screen.ocafe.latest;

import U7.a;

public final class s implements a {
    public final OcafeLatestPostListViewModel b;
    public final String c;

    public s(OcafeLatestPostListViewModel ocafeLatestPostListViewModel0, String s) {
        super();
        this.b = ocafeLatestPostListViewModel0;
        this.c = s;
    }

    @Override  // U7.a
    public final Object invoke() {
        return net.daum.android.cafe.v5.presentation.screen.ocafe.latest.OcafeLatestPostListViewModel.fetchMoreLatestItems.1.invokeSuspend$lambda$0(this.b, this.c);
    }
}

