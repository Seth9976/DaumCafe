package net.daum.android.cafe.v5.presentation.screen.composable.common.lazy;

import U7.l;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Lambda;

@Metadata(d1 = {"\u0000\u0012\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\u0010\u0000\u001A\u0004\u0018\u00010\u0001\"\u0004\b\u0000\u0010\u00022\u0006\u0010\u0003\u001A\u00020\u0004H\n¢\u0006\u0002\b\u0005¨\u0006\u0006"}, d2 = {"<anonymous>", "", "T", "index", "", "invoke", "androidx/compose/foundation/lazy/LazyDslKt$items$3"}, k = 3, mv = {2, 2, 0}, xi = 0x30)
public final class ComposableSingletons.CafePagingLazyColumnKt.lambda__792620642.lambda.9.lambda.8.lambda.7..inlined.items.default.3 extends Lambda implements l {
    final l $contentType;
    final List $items;

    public ComposableSingletons.CafePagingLazyColumnKt.lambda__792620642.lambda.9.lambda.8.lambda.7..inlined.items.default.3(l l0, List list0) {
        this.$contentType = l0;
        this.$items = list0;
        super(1);
    }

    public final Object invoke(int v) {
        Object object0 = this.$items.get(v);
        return this.$contentType.invoke(object0);
    }

    @Override  // U7.l
    public Object invoke(Object object0) {
        return this.invoke(((Number)object0).intValue());
    }
}

