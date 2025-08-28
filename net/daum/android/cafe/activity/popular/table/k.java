package net.daum.android.cafe.activity.popular.table;

import U7.a;
import androidx.compose.foundation.lazy.LazyListState;
import kotlinx.coroutines.flow.h;

public final class k implements a {
    public final int b;
    public final Object c;

    public k(Object object0, int v) {
        this.b = v;
        this.c = object0;
        super();
    }

    @Override  // U7.a
    public final Object invoke() {
        switch(this.b) {
            case 0: {
                return ((LazyListState)this.c).getFirstVisibleItemIndex() <= 0 ? false : true;
            }
            case 1: {
                LazyListState lazyListState0 = (LazyListState)this.c;
                return lazyListState0.getFirstVisibleItemIndex() != 0 || lazyListState0.getFirstVisibleItemScrollOffset() != 0 ? false : true;
            }
            default: {
                h h0 = ((PopularTableListViewModel)this.c).s.invoke(TableRequestType.TABLE_REQUEST.getType(), TableRequestType.TABLE_REQUEST.getSize());
                net.daum.android.cafe.activity.popular.table.PopularTableListViewModel.fetchTableList.1.1 popularTableListViewModel$fetchTableList$1$10 = new net.daum.android.cafe.activity.popular.table.PopularTableListViewModel.fetchTableList.1.1(null);
                return ((PopularTableListViewModel)this.c).mapData(h0, popularTableListViewModel$fetchTableList$1$10);
            }
        }
    }
}

