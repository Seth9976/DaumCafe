package net.daum.android.cafe.v5.presentation.screen.home.composable.item;

import U7.l;
import U7.p;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Lambda;

@Metadata(d1 = {"\u0000\u0012\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\u0010\u0000\u001A\u00020\u0001\"\u0004\b\u0000\u0010\u00022\u0006\u0010\u0003\u001A\u00020\u0004H\n¢\u0006\u0002\b\u0005¨\u0006\u0006"}, d2 = {"<anonymous>", "", "T", "index", "", "invoke", "androidx/compose/foundation/lazy/LazyDslKt$itemsIndexed$2"}, k = 3, mv = {2, 2, 0}, xi = 0x30)
public final class HomeTrendKeywordListItemKt.TrendKeywordAnimationLazyColumn.lambda.24.lambda.23.lambda.22.lambda.21..inlined.itemsIndexed.default.1 extends Lambda implements l {
    final List $items;
    final p $key;

    public HomeTrendKeywordListItemKt.TrendKeywordAnimationLazyColumn.lambda.24.lambda.23.lambda.22.lambda.21..inlined.itemsIndexed.default.1(p p0, List list0) {
        this.$key = p0;
        this.$items = list0;
        super(1);
    }

    public final Object invoke(int v) {
        Object object0 = this.$items.get(v);
        return this.$key.invoke(v, object0);
    }

    @Override  // U7.l
    public Object invoke(Object object0) {
        return this.invoke(((Number)object0).intValue());
    }
}

