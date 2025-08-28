package net.daum.android.cafe.v5.presentation.screen.ocafe.explore.contents;

import U7.l;
import U7.p;
import androidx.compose.foundation.lazy.LazyListScope;
import java.util.List;
import kotlin.L;
import kotlin.jvm.internal.A;

public final class c implements p {
    public final int b;
    public final l c;
    public final l d;
    public final p e;
    public final p f;

    public c(l l0, l l1, p p0, p p1, int v) {
        this.b = v;
        this.c = l0;
        this.d = l1;
        this.e = p0;
        this.f = p1;
        super();
    }

    @Override  // U7.p
    public final Object invoke(Object object0, Object object1) {
        if(this.b != 0) {
            A.checkNotNullParameter(((LazyListScope)object0), "$this$OcafeTableExploreContents");
            A.checkNotNullParameter(((List)object1), "items");
            OcafeTableRankingPageKt.useRankingTableItems(((LazyListScope)object0), ((List)object1), this.c, this.d, this.e, this.f);
            return L.INSTANCE;
        }
        A.checkNotNullParameter(((LazyListScope)object0), "$this$OcafeTableExploreContents");
        A.checkNotNullParameter(((List)object1), "items");
        OcafeTableCategoryPageKt.useCategoryTableItems(((LazyListScope)object0), ((List)object1), this.c, this.d, this.e, this.f);
        return L.INSTANCE;
    }
}

