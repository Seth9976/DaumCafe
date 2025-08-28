package androidx.compose.foundation.lazy.staggeredgrid;

import U7.a;
import androidx.compose.runtime.o;
import androidx.compose.runtime.s;
import androidx.compose.runtime.saveable.RememberSaveableKt;
import androidx.compose.runtime.saveable.i;

public abstract class LazyStaggeredGridStateKt {
    public static final LazyStaggeredGridState rememberLazyStaggeredGridState(int v, int v1, o o0, int v2, int v3) {
        int v4 = 0;
        if((v3 & 1) != 0) {
            v = 0;
        }
        if((v3 & 2) != 0) {
            v1 = 0;
        }
        i i0 = LazyStaggeredGridState.Companion.getSaver();
        int v5 = ((v2 & 14 ^ 6) <= 4 || !((s)o0).changed(v)) && (v2 & 6) != 4 ? 0 : 1;
        if((v2 & 0x70 ^ 0x30) > 0x20 && ((s)o0).changed(v1) || (v2 & 0x30) == 0x20) {
            v4 = 1;
        }
        Object object0 = ((s)o0).rememberedValue();
        if((v5 | v4) != 0 || object0 == o.Companion.getEmpty()) {
            object0 = new a(v, v1) {
                final int $initialFirstVisibleItemIndex;
                final int $initialFirstVisibleItemScrollOffset;

                {
                    this.$initialFirstVisibleItemIndex = v;
                    this.$initialFirstVisibleItemScrollOffset = v1;
                    super(0);
                }

                public final LazyStaggeredGridState invoke() {
                    return new LazyStaggeredGridState(this.$initialFirstVisibleItemIndex, this.$initialFirstVisibleItemScrollOffset);
                }

                @Override  // U7.a
                public Object invoke() {
                    return this.invoke();
                }
            };
            ((s)o0).updateRememberedValue(object0);
        }
        return (LazyStaggeredGridState)RememberSaveableKt.rememberSaveable(new Object[0], i0, null, ((a)object0), ((s)o0), 0, 4);
    }
}

