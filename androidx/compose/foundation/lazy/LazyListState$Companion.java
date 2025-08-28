package androidx.compose.foundation.lazy;

import U7.l;
import U7.p;
import androidx.compose.runtime.saveable.ListSaverKt;
import androidx.compose.runtime.saveable.i;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.h0;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.s;

public final class LazyListState.Companion {
    public LazyListState.Companion(s s0) {
        super();
    }

    public final i getSaver() {
        return LazyListState.access$getSaver$cp();
    }

    public final i saver$foundation_release(androidx.compose.foundation.lazy.s s0) {
        androidx.compose.foundation.lazy.LazyListState.Companion.saver.4 lazyListState$Companion$saver$40 = new l() {
            final androidx.compose.foundation.lazy.s $prefetchStrategy;

            {
                this.$prefetchStrategy = s0;
                super(1);
            }

            public final LazyListState invoke(List list0) {
                return new LazyListState(((Number)list0.get(0)).intValue(), ((Number)list0.get(1)).intValue(), this.$prefetchStrategy);
            }

            @Override  // U7.l
            public Object invoke(Object object0) {
                return this.invoke(((List)object0));
            }
        };
        return ListSaverKt.listSaver(androidx.compose.foundation.lazy.LazyListState.Companion.saver.3.INSTANCE, lazyListState$Companion$saver$40);

        @Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0010\b\n\u0002\b\u0003\u0010\u0007\u001A\b\u0012\u0004\u0012\u00020\u00040\u0003*\u00020\u00002\u0006\u0010\u0002\u001A\u00020\u0001H\n¢\u0006\u0004\b\u0005\u0010\u0006"}, d2 = {"Landroidx/compose/runtime/saveable/l;", "Landroidx/compose/foundation/lazy/LazyListState;", "it", "", "", "invoke", "(Landroidx/compose/runtime/saveable/l;Landroidx/compose/foundation/lazy/LazyListState;)Ljava/util/List;", "<anonymous>"}, k = 3, mv = {1, 8, 0})
        final class androidx.compose.foundation.lazy.LazyListState.Companion.saver.3 extends Lambda implements p {
            public static final androidx.compose.foundation.lazy.LazyListState.Companion.saver.3 INSTANCE;

            static {
                androidx.compose.foundation.lazy.LazyListState.Companion.saver.3.INSTANCE = new androidx.compose.foundation.lazy.LazyListState.Companion.saver.3();
            }

            public androidx.compose.foundation.lazy.LazyListState.Companion.saver.3() {
                super(2);
            }

            @Override  // U7.p
            public Object invoke(Object object0, Object object1) {
                return this.invoke(((androidx.compose.runtime.saveable.l)object0), ((LazyListState)object1));
            }

            public final List invoke(androidx.compose.runtime.saveable.l l0, LazyListState lazyListState0) {
                return h0.listOf(new Integer[]{lazyListState0.getFirstVisibleItemIndex(), lazyListState0.getFirstVisibleItemScrollOffset()});
            }
        }

    }
}

