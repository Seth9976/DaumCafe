package androidx.compose.ui.draw;

import U7.a;
import kotlin.L;
import kotlin.Metadata;
import kotlin.jvm.internal.Lambda;

@Metadata(d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0003\u001A\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, d2 = {"Lkotlin/L;", "invoke", "()V", "<anonymous>"}, k = 3, mv = {1, 8, 0})
final class CacheDrawModifierNodeImpl.getOrBuildCachedDrawBlock.1.1 extends Lambda implements a {
    final CacheDrawScope $this_apply;

    public CacheDrawModifierNodeImpl.getOrBuildCachedDrawBlock.1.1(CacheDrawModifierNodeImpl cacheDrawModifierNodeImpl0, CacheDrawScope cacheDrawScope0) {
        CacheDrawModifierNodeImpl.this = cacheDrawModifierNodeImpl0;
        this.$this_apply = cacheDrawScope0;
        super(0);
    }

    @Override  // U7.a
    public Object invoke() {
        this.invoke();
        return L.INSTANCE;
    }

    public final void invoke() {
        CacheDrawModifierNodeImpl.this.getBlock().invoke(this.$this_apply);
    }
}

