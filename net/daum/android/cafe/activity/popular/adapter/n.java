package net.daum.android.cafe.activity.popular.adapter;

import U7.l;
import kotlin.L;
import net.daum.android.cafe.external.tiara.Layer;
import net.daum.android.cafe.external.tiara.Page;
import net.daum.android.cafe.external.tiara.Section;
import net.daum.android.cafe.external.tiara.t;

public final class n implements l {
    public final PopularListAdapter b;

    public n(PopularListAdapter popularListAdapter0) {
        super();
        this.b = popularListAdapter0;
    }

    @Override  // U7.l
    public final Object invoke(Object object0) {
        ((Integer)object0).intValue();
        this.b.e.invoke(f.INSTANCE);
        t.click$default(Section.top, Page.hot_article, Layer.table_rank, null, null, null, 56, null);
        return L.INSTANCE;
    }
}

