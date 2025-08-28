package net.daum.android.cafe.v5.presentation.screen.home.composable.item;

import U7.p;
import U7.q;
import androidx.compose.foundation.lazy.grid.e;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Lambda;

@Metadata(d1 = {"\u0000\u0016\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\u0010\u0000\u001A\u00020\u0001\"\u0004\b\u0000\u0010\u0002*\u00020\u00032\u0006\u0010\u0004\u001A\u00020\u0005H\n¢\u0006\u0004\b\u0006\u0010\u0007¨\u0006\b"}, d2 = {"<anonymous>", "Landroidx/compose/foundation/lazy/grid/GridItemSpan;", "T", "Landroidx/compose/foundation/lazy/grid/LazyGridItemSpanScope;", "it", "", "invoke-_-orMbw", "(Landroidx/compose/foundation/lazy/grid/LazyGridItemSpanScope;I)J", "androidx/compose/foundation/lazy/grid/LazyGridDslKt$itemsIndexed$3"}, k = 3, mv = {2, 2, 0}, xi = 0x30)
public final class HomeQuickIconsListItemKt.HomeQuickIconGridContent.lambda.50.lambda.49..inlined.itemsIndexed.default.2 extends Lambda implements p {
    final List $items;
    final q $span;

    public HomeQuickIconsListItemKt.HomeQuickIconGridContent.lambda.50.lambda.49..inlined.itemsIndexed.default.2(q q0, List list0) {
        this.$span = q0;
        this.$items = list0;
        super(2);
    }

    @Override  // U7.p
    public Object invoke(Object object0, Object object1) {
        return e.box-impl(this.invoke-_-orMbw(((androidx.compose.foundation.lazy.grid.q)object0), ((Number)object1).intValue()));
    }

    public final long invoke-_-orMbw(androidx.compose.foundation.lazy.grid.q q0, int v) {
        Object object0 = this.$items.get(v);
        return ((e)this.$span.invoke(q0, v, object0)).unbox-impl();
    }
}

