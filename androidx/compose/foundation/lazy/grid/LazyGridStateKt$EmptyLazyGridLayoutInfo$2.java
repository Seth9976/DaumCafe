package androidx.compose.foundation.lazy.grid;

import U7.l;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.h0;
import kotlin.jvm.internal.Lambda;

@Metadata(d1 = {"\u0000\u0016\n\u0002\u0010\b\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0007\u001A\u0014\u0012\u0010\u0012\u000E\u0012\u0004\u0012\u00020\u0000\u0012\u0004\u0012\u00020\u00040\u00030\u00022\u0006\u0010\u0001\u001A\u00020\u0000H\n¢\u0006\u0004\b\u0005\u0010\u0006"}, d2 = {"", "it", "", "Lkotlin/Pair;", "Lg0/c;", "invoke", "(I)Ljava/util/List;", "<anonymous>"}, k = 3, mv = {1, 8, 0})
final class LazyGridStateKt.EmptyLazyGridLayoutInfo.2 extends Lambda implements l {
    public static final LazyGridStateKt.EmptyLazyGridLayoutInfo.2 INSTANCE;

    static {
        LazyGridStateKt.EmptyLazyGridLayoutInfo.2.INSTANCE = new LazyGridStateKt.EmptyLazyGridLayoutInfo.2();
    }

    public LazyGridStateKt.EmptyLazyGridLayoutInfo.2() {
        super(1);
    }

    @Override  // U7.l
    public Object invoke(Object object0) {
        return this.invoke(((Number)object0).intValue());
    }

    public final List invoke(int v) {
        return h0.emptyList();
    }
}

