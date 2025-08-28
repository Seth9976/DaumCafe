package androidx.compose.material3;

import U7.q;
import U7.r;
import androidx.compose.runtime.D0;
import androidx.compose.runtime.S1;
import androidx.compose.ui.layout.W;
import androidx.compose.ui.layout.m0;
import androidx.compose.ui.layout.o0;
import androidx.compose.ui.layout.q0;
import androidx.compose.ui.w;
import g0.c;
import java.util.List;
import kotlin.collections.h0;

public final class TabRowKt.ScrollableTabRowImpl.1.scope.1.1 implements B2, z2 {
    public final D0 a;

    public TabRowKt.ScrollableTabRowImpl.1.scope.1.1() {
        super();
        this.a = S1.mutableStateOf$default(h0.emptyList(), null, 2, null);
    }

    public final D0 getTabPositions() {
        return this.a;
    }

    @Override  // androidx.compose.material3.B2
    public void setTabPositions(List list0) {
        this.a.setValue(list0);
    }

    @Override  // androidx.compose.material3.z2
    public w tabIndicatorLayout(w w0, r r0) {
        return W.layout(w0, new q(this) {
            final r $measure;

            {
                this.$measure = r0;
                TabRowKt.ScrollableTabRowImpl.1.scope.1.1.this = tabRowKt$ScrollableTabRowImpl$1$scope$1$10;
                super(3);
            }

            @Override  // U7.q
            public Object invoke(Object object0, Object object1, Object object2) {
                return this.invoke-3p2s80s(((q0)object0), ((m0)object1), ((c)object2).unbox-impl());
            }

            public final o0 invoke-3p2s80s(q0 q00, m0 m00, long v) {
                c c0 = c.box-impl(v);
                Object object0 = TabRowKt.ScrollableTabRowImpl.1.scope.1.1.this.getTabPositions().getValue();
                return (o0)this.$measure.invoke(q00, m00, c0, object0);
            }
        });
    }

    @Override  // androidx.compose.material3.z2
    public w tabIndicatorOffset(w w0, int v, boolean z) {
        return w0.then(new TabIndicatorModifier(this.a, v, z));
    }
}

