package net.daum.android.cafe.v5.presentation.screen.ocafe.explore.contents;

import U7.p;
import kotlin.jvm.internal.A;
import net.daum.android.cafe.v5.presentation.model.OtableExploreItem;
import net.daum.android.cafe.v5.presentation.model.OtableExploreRankingItem;

public final class d implements p {
    public final int b;

    public d(int v) {
        this.b = v;
        super();
    }

    @Override  // U7.p
    public final Object invoke(Object object0, Object object1) {
        ((Integer)object0).intValue();
        if(this.b != 0) {
            A.checkNotNullParameter(((OtableExploreRankingItem)object1), "item");
            return ((OtableExploreRankingItem)object1).getTable().getTableId();
        }
        A.checkNotNullParameter(((OtableExploreItem)object1), "item");
        return ((OtableExploreItem)object1).getTableId();
    }
}

