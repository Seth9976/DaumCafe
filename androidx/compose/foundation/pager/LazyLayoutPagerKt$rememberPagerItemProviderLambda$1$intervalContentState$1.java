package androidx.compose.foundation.pager;

import U7.a;
import U7.l;
import U7.r;
import androidx.compose.runtime.a2;
import kotlin.Metadata;
import kotlin.jvm.internal.Lambda;

@Metadata(d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0003\u001A\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, d2 = {"Landroidx/compose/foundation/pager/q;", "invoke", "()Landroidx/compose/foundation/pager/q;", "<anonymous>"}, k = 3, mv = {1, 8, 0})
final class LazyLayoutPagerKt.rememberPagerItemProviderLambda.1.intervalContentState.1 extends Lambda implements a {
    final a2 $latestContent;
    final a2 $latestKey;
    final a $pageCount;

    public LazyLayoutPagerKt.rememberPagerItemProviderLambda.1.intervalContentState.1(a2 a20, a2 a21, a a0) {
        this.$latestContent = a20;
        this.$latestKey = a21;
        this.$pageCount = a0;
        super(0);
    }

    public final q invoke() {
        return new q(((r)this.$latestContent.getValue()), ((l)this.$latestKey.getValue()), ((Number)this.$pageCount.invoke()).intValue());
    }

    @Override  // U7.a
    public Object invoke() {
        return this.invoke();
    }
}

