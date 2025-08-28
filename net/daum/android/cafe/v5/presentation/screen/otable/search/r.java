package net.daum.android.cafe.v5.presentation.screen.otable.search;

import U7.a;

public final class r implements a {
    public final s b;
    public final j c;
    public final int d;
    public final f e;
    public final boolean f;

    public r(s s0, j j0, int v, f f0, boolean z) {
        super();
        this.b = s0;
        this.c = j0;
        this.d = v;
        this.e = f0;
        this.f = z;
    }

    @Override  // U7.a
    public final Object invoke() {
        return OtableSearchCommentsResultViewModel.searchComments.2.invokeSuspend$lambda$2(this.b, this.c, this.d, this.e, this.f);
    }
}

