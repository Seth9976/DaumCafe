package net.daum.android.cafe.v5.presentation.screen.otable.search;

import U7.a;
import kotlin.L;
import kotlin.jvm.internal.A;

public final class c0 implements a {
    public final int b;
    public final Object c;

    public c0(Object object0, int v) {
        this.b = v;
        this.c = object0;
        super();
    }

    @Override  // U7.a
    public final Object invoke() {
        Object object0 = this.c;
        switch(this.b) {
            case 0: {
                return net.daum.android.cafe.v5.presentation.screen.otable.search.OtableSearchViewModel.removeAllSearchHistories.1.invokeSuspend$lambda$0(((OtableSearchViewModel)object0));
            }
            case 1: {
                Object object1 = ((OtableSearchCommentsResultFragment)object0).requireParentFragment();
                A.checkNotNullExpressionValue(object1, "requireParentFragment(...)");
                return object1;
            }
            case 2: {
                Object object2 = ((OtableSearchPostsResultFragment)object0).requireParentFragment();
                A.checkNotNullExpressionValue(object2, "requireParentFragment(...)");
                return object2;
            }
            default: {
                ((OtableSearchResultFragment)object0).o();
                return L.INSTANCE;
            }
        }
    }
}

