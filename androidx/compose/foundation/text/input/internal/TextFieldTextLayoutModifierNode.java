package androidx.compose.foundation.text.input.internal;

import U7.l;
import U7.p;
import androidx.compose.foundation.text.O;
import androidx.compose.ui.layout.J;
import androidx.compose.ui.layout.M0;
import androidx.compose.ui.layout.N0;
import androidx.compose.ui.layout.N;
import androidx.compose.ui.layout.m0;
import androidx.compose.ui.layout.o0;
import androidx.compose.ui.layout.q0;
import androidx.compose.ui.node.K;
import androidx.compose.ui.node.h;
import androidx.compose.ui.node.i;
import androidx.compose.ui.node.t;
import androidx.compose.ui.platform.CompositionLocalsKt;
import androidx.compose.ui.text.a0;
import androidx.compose.ui.text.font.s;
import androidx.compose.ui.text.k0;
import androidx.compose.ui.v;
import g0.A;
import g0.c;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.L;

public final class TextFieldTextLayoutModifierNode extends v implements K, h, t {
    public static final int $stable = 8;
    public TextLayoutState o;
    public boolean p;
    public Map q;

    public TextFieldTextLayoutModifierNode(TextLayoutState textLayoutState0, TransformedTextFieldState transformedTextFieldState0, k0 k00, boolean z, p p0) {
        super();
        this.o = textLayoutState0;
        this.p = z;
        textLayoutState0.setOnTextLayout(p0);
        this.o.updateNonMeasureInputs(transformedTextFieldState0, k00, this.p, !this.p);
    }

    @Override  // androidx.compose.ui.node.K
    public int maxIntrinsicHeight(androidx.compose.ui.layout.K k0, J j0, int v) {
        return K.super.maxIntrinsicHeight(k0, j0, v);
    }

    @Override  // androidx.compose.ui.node.K
    public int maxIntrinsicWidth(androidx.compose.ui.layout.K k0, J j0, int v) {
        return K.super.maxIntrinsicWidth(k0, j0, v);
    }

    @Override  // androidx.compose.ui.node.K
    public o0 measure-3p2s80s(q0 q00, m0 m00, long v) {
        a0 a00 = this.o.layoutWithNewMeasureInputs--hBUhpc(q00, q00.getLayoutDirection(), ((s)i.currentValueOf(this, CompositionLocalsKt.getLocalFontFamilyResolver())), v);
        N0 n00 = m00.measure-BRTryo0(c.Companion.fitPrioritizingWidth-Zbe2FdA(A.getWidth-impl(a00.getSize-YbymL2g()), A.getWidth-impl(a00.getSize-YbymL2g()), A.getHeight-impl(a00.getSize-YbymL2g()), A.getHeight-impl(a00.getSize-YbymL2g())));
        this.o.setMinHeightForSingleLineField-0680j_4((this.p ? q00.toDp-u2uoSUM(O.ceilToIntPx(a00.getLineBottom(0))) : 0.0f));
        Map map0 = this.q;
        if(map0 == null) {
            map0 = new LinkedHashMap(2);
        }
        map0.put(androidx.compose.ui.layout.c.getFirstBaseline(), Math.round(a00.getFirstBaseline()));
        map0.put(androidx.compose.ui.layout.c.getLastBaseline(), Math.round(a00.getLastBaseline()));
        this.q = map0;
        Map map1 = this.q;
        kotlin.jvm.internal.A.checkNotNull(map1);
        return q00.layout(A.getWidth-impl(a00.getSize-YbymL2g()), A.getHeight-impl(a00.getSize-YbymL2g()), map1, new l() {
            final N0 $placeable;

            {
                this.$placeable = n00;
                super(1);
            }

            @Override  // U7.l
            public Object invoke(Object object0) {
                this.invoke(((M0)object0));
                return L.INSTANCE;
            }

            public final void invoke(M0 m00) {
                M0.place$default(m00, this.$placeable, 0, 0, 0.0f, 4, null);
            }
        });
    }

    @Override  // androidx.compose.ui.node.K
    public int minIntrinsicHeight(androidx.compose.ui.layout.K k0, J j0, int v) {
        return K.super.minIntrinsicHeight(k0, j0, v);
    }

    @Override  // androidx.compose.ui.node.K
    public int minIntrinsicWidth(androidx.compose.ui.layout.K k0, J j0, int v) {
        return K.super.minIntrinsicWidth(k0, j0, v);
    }

    @Override  // androidx.compose.ui.node.t
    public void onGloballyPositioned(N n0) {
        this.o.setTextLayoutNodeCoordinates(n0);
    }

    public final void updateNode(TextLayoutState textLayoutState0, TransformedTextFieldState transformedTextFieldState0, k0 k00, boolean z, p p0) {
        this.o = textLayoutState0;
        textLayoutState0.setOnTextLayout(p0);
        this.p = z;
        this.o.updateNonMeasureInputs(transformedTextFieldState0, k00, z, !z);
    }
}

