package androidx.compose.foundation.pager;

import U7.a;
import androidx.compose.foundation.lazy.layout.NearestRangeKeyIndexMap;
import androidx.compose.runtime.a2;
import kotlin.Metadata;
import kotlin.jvm.internal.Lambda;

@Metadata(d1 = {"\u0000\b\n\u0000\n\u0002\u0018\u0002\n\u0000\u0010\u0000\u001A\u00020\u0001H\n¢\u0006\u0002\b\u0002"}, d2 = {"<anonymous>", "Landroidx/compose/foundation/pager/PagerLazyLayoutItemProvider;", "invoke"}, k = 3, mv = {1, 8, 0}, xi = 0x30)
final class LazyLayoutPagerKt.rememberPagerItemProviderLambda.1.itemProviderState.1 extends Lambda implements a {
    final a2 $intervalContentState;
    final PagerState $state;

    public LazyLayoutPagerKt.rememberPagerItemProviderLambda.1.itemProviderState.1(a2 a20, PagerState pagerState0) {
        this.$intervalContentState = a20;
        this.$state = pagerState0;
        super(0);
    }

    public final PagerLazyLayoutItemProvider invoke() {
        q q0 = (q)this.$intervalContentState.getValue();
        NearestRangeKeyIndexMap nearestRangeKeyIndexMap0 = new NearestRangeKeyIndexMap(this.$state.getNearestRange$foundation_release(), q0);
        return new PagerLazyLayoutItemProvider(this.$state, q0, nearestRangeKeyIndexMap0);
    }

    @Override  // U7.a
    public Object invoke() {
        return this.invoke();
    }
}

