package androidx.compose.foundation.text;

import B.e;
import U7.l;
import androidx.compose.ui.layout.K;
import androidx.compose.ui.layout.M0;
import androidx.compose.ui.layout.N0;
import androidx.compose.ui.layout.m0;
import androidx.compose.ui.layout.n0;
import androidx.compose.ui.layout.o0;
import androidx.compose.ui.layout.q0;
import g0.c;
import java.util.ArrayList;
import java.util.List;
import kotlin.L;

public final class AnnotatedStringResolveInlineContentKt.InlineChildren.1.2 implements n0 {
    public static final AnnotatedStringResolveInlineContentKt.InlineChildren.1.2 INSTANCE;

    static {
        AnnotatedStringResolveInlineContentKt.InlineChildren.1.2.INSTANCE = new AnnotatedStringResolveInlineContentKt.InlineChildren.1.2();  // 初始化器: Ljava/lang/Object;-><init>()V
    }

    @Override  // androidx.compose.ui.layout.n0
    public int maxIntrinsicHeight(K k0, List list0, int v) {
        return n0.super.maxIntrinsicHeight(k0, list0, v);
    }

    @Override  // androidx.compose.ui.layout.n0
    public int maxIntrinsicWidth(K k0, List list0, int v) {
        return n0.super.maxIntrinsicWidth(k0, list0, v);
    }

    @Override  // androidx.compose.ui.layout.n0
    public final o0 measure-3p2s80s(q0 q00, List list0, long v) {
        ArrayList arrayList0 = new ArrayList(list0.size());
        int v1 = list0.size();
        for(int v2 = 0; v2 < v1; v2 = e.d(((m0)list0.get(v2)), v, arrayList0, v2, 1)) {
        }
        return q0.layout$default(q00, c.getMaxWidth-impl(v), c.getMaxHeight-impl(v), null, new l() {
            final List $placeables;

            {
                this.$placeables = list0;
                super(1);
            }

            @Override  // U7.l
            public Object invoke(Object object0) {
                this.invoke(((M0)object0));
                return L.INSTANCE;
            }

            public final void invoke(M0 m00) {
                List list0 = this.$placeables;
                int v = list0.size();
                for(int v1 = 0; v1 < v; ++v1) {
                    M0.placeRelative$default(m00, ((N0)list0.get(v1)), 0, 0, 0.0f, 4, null);
                }
            }
        }, 4, null);
    }

    @Override  // androidx.compose.ui.layout.n0
    public int minIntrinsicHeight(K k0, List list0, int v) {
        return n0.super.minIntrinsicHeight(k0, list0, v);
    }

    @Override  // androidx.compose.ui.layout.n0
    public int minIntrinsicWidth(K k0, List list0, int v) {
        return n0.super.minIntrinsicWidth(k0, list0, v);
    }
}

