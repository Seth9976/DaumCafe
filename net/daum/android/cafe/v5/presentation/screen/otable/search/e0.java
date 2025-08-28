package net.daum.android.cafe.v5.presentation.screen.otable.search;

import U7.l;
import java.util.List;
import kotlin.L;
import kotlin.jvm.internal.A;

public final class e0 implements l {
    public final int b;
    public final OtableSearchViewModel c;

    public e0(OtableSearchViewModel otableSearchViewModel0, int v) {
        this.b = v;
        this.c = otableSearchViewModel0;
        super();
    }

    @Override  // U7.l
    public final Object invoke(Object object0) {
        OtableSearchViewModel otableSearchViewModel0 = this.c;
        if(this.b != 0) {
            A.checkNotNullParameter(((List)object0), "searchHistories");
            otableSearchViewModel0.tryEmit(otableSearchViewModel0.t, ((List)object0));
            return L.INSTANCE;
        }
        return net.daum.android.cafe.v5.presentation.screen.otable.search.OtableSearchViewModel.requestSearch.1.invokeSuspend$lambda$0(otableSearchViewModel0, ((Boolean)object0).booleanValue());
    }
}

