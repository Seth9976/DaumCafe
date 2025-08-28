package net.daum.android.cafe.v5.presentation.screen.otable.search;

import U7.l;

public final class q implements l {
    public final int b;

    public q(int v) {
        this.b = v;
        super();
    }

    @Override  // U7.l
    public final Object invoke(Object object0) {
        switch(this.b) {
            case 0: {
                return Boolean.valueOf(OtableSearchCommentsResultViewModel.searchComments.2.invokeSuspend$lambda$2$lambda$1(((k0)object0)));
            }
            case 1: {
                return OtableSearchCommentsResultViewModel.searchComments.2.invokeSuspend$lambda$3(((j)object0));
            }
            case 2: {
                return Boolean.valueOf(OtableSearchPostsResultViewModel.searchPosts.2.invokeSuspend$lambda$2$lambda$1(((m0)object0)));
            }
            default: {
                return OtableSearchPostsResultViewModel.searchPosts.2.invokeSuspend$lambda$3(((G)object0));
            }
        }
    }
}

