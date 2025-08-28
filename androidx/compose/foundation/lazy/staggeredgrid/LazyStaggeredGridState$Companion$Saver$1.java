package androidx.compose.foundation.lazy.staggeredgrid;

import U7.p;
import androidx.compose.runtime.saveable.l;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.h0;
import kotlin.jvm.internal.Lambda;

@Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0010\u0015\n\u0002\b\u0003\u0010\u0007\u001A\b\u0012\u0004\u0012\u00020\u00040\u0003*\u00020\u00002\u0006\u0010\u0002\u001A\u00020\u0001H\n¢\u0006\u0004\b\u0005\u0010\u0006"}, d2 = {"Landroidx/compose/runtime/saveable/l;", "Landroidx/compose/foundation/lazy/staggeredgrid/LazyStaggeredGridState;", "state", "", "", "invoke", "(Landroidx/compose/runtime/saveable/l;Landroidx/compose/foundation/lazy/staggeredgrid/LazyStaggeredGridState;)Ljava/util/List;", "<anonymous>"}, k = 3, mv = {1, 8, 0})
final class LazyStaggeredGridState.Companion.Saver.1 extends Lambda implements p {
    public static final LazyStaggeredGridState.Companion.Saver.1 INSTANCE;

    static {
        LazyStaggeredGridState.Companion.Saver.1.INSTANCE = new LazyStaggeredGridState.Companion.Saver.1();
    }

    public LazyStaggeredGridState.Companion.Saver.1() {
        super(2);
    }

    @Override  // U7.p
    public Object invoke(Object object0, Object object1) {
        return this.invoke(((l)object0), ((LazyStaggeredGridState)object1));
    }

    public final List invoke(l l0, LazyStaggeredGridState lazyStaggeredGridState0) {
        return h0.listOf(new int[][]{lazyStaggeredGridState0.getScrollPosition$foundation_release().getIndices(), lazyStaggeredGridState0.getScrollPosition$foundation_release().getScrollOffsets()});
    }
}

