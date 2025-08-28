package net.daum.android.cafe.v5.presentation.screen.otable.search;

import U7.a;

public final class d0 implements a {
    public final OtableSearchViewModel b;
    public final String c;

    public d0(OtableSearchViewModel otableSearchViewModel0, String s) {
        super();
        this.b = otableSearchViewModel0;
        this.c = s;
    }

    @Override  // U7.a
    public final Object invoke() {
        return net.daum.android.cafe.v5.presentation.screen.otable.search.OtableSearchViewModel.removeSearchHistory.1.invokeSuspend$lambda$0(this.b, this.c);
    }
}

