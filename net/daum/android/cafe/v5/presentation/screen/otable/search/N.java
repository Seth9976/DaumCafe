package net.daum.android.cafe.v5.presentation.screen.otable.search;

import U7.l;
import kotlin.L;
import kotlin.jvm.internal.A;
import net.daum.android.cafe.v5.presentation.base.CafeStateViewModel;

public final class n implements l {
    public final int b;
    public final s c;

    public n(s s0, int v) {
        this.b = v;
        this.c = s0;
        super();
    }

    @Override  // U7.l
    public final Object invoke(Object object0) {
        s s0 = this.c;
        if(this.b != 0) {
            A.checkNotNullParameter(((j)object0), "it");
            s0.getClass();
            CafeStateViewModel.launchWithState$default(s0, null, new OtableSearchCommentsResultViewModel.searchComments.2(1, s0, ((j)object0).getFilter(), null), 1, null);
            return L.INSTANCE;
        }
        A.checkNotNullParameter(((j)object0), "it");
        int v = ((j)object0).getPage();
        s0.getClass();
        CafeStateViewModel.launchWithState$default(s0, null, new OtableSearchCommentsResultViewModel.searchComments.2(v + 1, s0, ((j)object0).getFilter(), null), 1, null);
        return L.INSTANCE;
    }
}

