package net.daum.android.cafe.v5.presentation.screen.ocafe.explore.contents;

import U7.l;

public final class j implements l {
    public final int b;

    public j(int v) {
        this.b = v;
        super();
    }

    @Override  // U7.l
    public final Object invoke(Object object0) {
        switch(this.b) {
            case 0: {
                return OcafeTableCategoryViewModel.fetchMorePage.1.invokeSuspend$lambda$1(((w)object0));
            }
            case 1: {
                return OcafeTableCategoryViewModel.fetchTableIdsAndFirstPage.1.invokeSuspend$lambda$1(((w)object0));
            }
            case 2: {
                return OcafeTableRankingViewModel.fetchMorePage.1.invokeSuspend$lambda$2(((x)object0));
            }
            default: {
                return OcafeTableRankingViewModel.fetchRankingInfoAndFirstPage.1.invokeSuspend$lambda$1(((x)object0));
            }
        }
    }
}

