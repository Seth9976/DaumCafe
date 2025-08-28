package net.daum.android.cafe.v5.presentation.screen.ocafe.search.shot.query;

import U7.l;
import java.util.List;
import net.daum.android.cafe.v5.domain.feature.r;

public final class b implements l {
    public final int b;
    public final Object c;

    public b(Object object0, int v) {
        this.b = v;
        this.c = object0;
        super();
    }

    @Override  // U7.l
    public final Object invoke(Object object0) {
        return this.b == 0 ? net.daum.android.cafe.v5.presentation.screen.ocafe.search.shot.query.OcafeSearchShotQueryViewModel.observeRecentShotQueries.1.1.invokeSuspend$lambda$0(((List)this.c), ((a)object0)) : net.daum.android.cafe.v5.presentation.screen.ocafe.search.shot.query.OcafeSearchShotQueryViewModel.observeSuggestShotQueries.1.1.invokeSuspend$lambda$0(((r)this.c), ((a)object0));
    }
}

