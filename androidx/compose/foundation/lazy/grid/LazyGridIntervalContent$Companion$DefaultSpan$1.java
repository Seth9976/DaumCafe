package androidx.compose.foundation.lazy.grid;

import U7.p;
import kotlin.Metadata;
import kotlin.jvm.internal.Lambda;

@Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0006\u001A\u00020\u0003*\u00020\u00002\u0006\u0010\u0002\u001A\u00020\u0001H\n¢\u0006\u0004\b\u0004\u0010\u0005"}, d2 = {"Landroidx/compose/foundation/lazy/grid/q;", "", "it", "Landroidx/compose/foundation/lazy/grid/e;", "invoke-_-orMbw", "(Landroidx/compose/foundation/lazy/grid/q;I)J", "<anonymous>"}, k = 3, mv = {1, 8, 0})
final class LazyGridIntervalContent.Companion.DefaultSpan.1 extends Lambda implements p {
    public static final LazyGridIntervalContent.Companion.DefaultSpan.1 INSTANCE;

    static {
        LazyGridIntervalContent.Companion.DefaultSpan.1.INSTANCE = new LazyGridIntervalContent.Companion.DefaultSpan.1();
    }

    public LazyGridIntervalContent.Companion.DefaultSpan.1() {
        super(2);
    }

    @Override  // U7.p
    public Object invoke(Object object0, Object object1) {
        return e.box-impl(this.invoke-_-orMbw(((q)object0), ((Number)object1).intValue()));
    }

    public final long invoke-_-orMbw(q q0, int v) {
        return F.GridItemSpan(1);
    }
}

