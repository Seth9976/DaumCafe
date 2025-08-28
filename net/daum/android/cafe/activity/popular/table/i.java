package net.daum.android.cafe.activity.popular.table;

import U7.a;
import androidx.compose.foundation.lazy.LazyListState;
import androidx.compose.runtime.D0;
import kotlin.L;
import kotlinx.coroutines.V;
import kotlinx.coroutines.l;
import net.daum.android.cafe.external.tiara.Layer;
import net.daum.android.cafe.external.tiara.TiaraSectionKt;
import net.daum.android.cafe.external.tiara.n;

public final class i implements a {
    public final V b;
    public final n c;
    public final LazyListState d;
    public final D0 e;

    public i(V v0, n n0, LazyListState lazyListState0, D0 d00) {
        super();
        this.b = v0;
        this.c = n0;
        this.d = lazyListState0;
        this.e = d00;
    }

    @Override  // U7.a
    public final Object invoke() {
        net.daum.android.cafe.activity.popular.table.PopularTableItemListScreenKt.PopularTableItemListScreen.2.1.4.1.1 popularTableItemListScreenKt$PopularTableItemListScreen$2$1$4$1$10 = new net.daum.android.cafe.activity.popular.table.PopularTableItemListScreenKt.PopularTableItemListScreen.2.1.4.1.1(this.d, this.e, null);
        l.launch$default(this.b, null, null, popularTableItemListScreenKt$PopularTableItemListScreen$2$1$4$1$10, 3, null);
        TiaraSectionKt.clickCode$default(this.c, Layer.top_btn_4, null, null, null, 14, null);
        return L.INSTANCE;
    }
}

