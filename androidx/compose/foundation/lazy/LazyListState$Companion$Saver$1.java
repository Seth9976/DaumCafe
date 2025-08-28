package androidx.compose.foundation.lazy;

import U7.p;
import androidx.compose.runtime.saveable.l;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.h0;
import kotlin.jvm.internal.Lambda;

@Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0010\b\n\u0002\b\u0003\u0010\u0007\u001A\b\u0012\u0004\u0012\u00020\u00040\u0003*\u00020\u00002\u0006\u0010\u0002\u001A\u00020\u0001H\n¢\u0006\u0004\b\u0005\u0010\u0006"}, d2 = {"Landroidx/compose/runtime/saveable/l;", "Landroidx/compose/foundation/lazy/LazyListState;", "it", "", "", "invoke", "(Landroidx/compose/runtime/saveable/l;Landroidx/compose/foundation/lazy/LazyListState;)Ljava/util/List;", "<anonymous>"}, k = 3, mv = {1, 8, 0})
final class LazyListState.Companion.Saver.1 extends Lambda implements p {
    public static final LazyListState.Companion.Saver.1 INSTANCE;

    static {
        LazyListState.Companion.Saver.1.INSTANCE = new LazyListState.Companion.Saver.1();
    }

    public LazyListState.Companion.Saver.1() {
        super(2);
    }

    @Override  // U7.p
    public Object invoke(Object object0, Object object1) {
        return this.invoke(((l)object0), ((LazyListState)object1));
    }

    public final List invoke(l l0, LazyListState lazyListState0) {
        return h0.listOf(new Integer[]{lazyListState0.getFirstVisibleItemIndex(), lazyListState0.getFirstVisibleItemScrollOffset()});
    }
}

