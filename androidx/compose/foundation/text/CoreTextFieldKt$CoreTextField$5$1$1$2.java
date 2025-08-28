package androidx.compose.foundation.text;

import U7.l;
import androidx.compose.runtime.snapshots.k;
import androidx.compose.ui.layout.K;
import androidx.compose.ui.layout.M0;
import androidx.compose.ui.layout.N;
import androidx.compose.ui.layout.c;
import androidx.compose.ui.layout.n0;
import androidx.compose.ui.layout.o0;
import androidx.compose.ui.layout.q0;
import androidx.compose.ui.text.a0;
import androidx.compose.ui.text.input.M;
import androidx.compose.ui.text.input.Y;
import androidx.compose.ui.unit.LayoutDirection;
import g0.e;
import java.util.List;
import kotlin.L;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.Triple;
import kotlin.collections.G0;
import kotlin.jvm.internal.A;
import kotlin.jvm.internal.Lambda;
import kotlin.t;

public final class CoreTextFieldKt.CoreTextField.5.1.1.2 implements n0 {
    public final LegacyTextFieldState a;
    public final l b;
    public final Y c;
    public final M d;
    public final e e;
    public final int f;

    public CoreTextFieldKt.CoreTextField.5.1.1.2(LegacyTextFieldState legacyTextFieldState0, l l0, Y y0, M m0, e e0, int v) {
        super();
        this.a = legacyTextFieldState0;
        this.b = l0;
        this.c = y0;
        this.d = m0;
        this.e = e0;
        this.f = v;
    }

    @Override  // androidx.compose.ui.layout.n0
    public int maxIntrinsicHeight(K k0, List list0, int v) {
        return n0.super.maxIntrinsicHeight(k0, list0, v);
    }

    @Override  // androidx.compose.ui.layout.n0
    public int maxIntrinsicWidth(K k0, List list0, int v) {
        this.a.getTextDelegate().layoutIntrinsics(k0.getLayoutDirection());
        return this.a.getTextDelegate().getMaxIntrinsicWidth();
    }

    @Override  // androidx.compose.ui.layout.n0
    public o0 measure-3p2s80s(q0 q00, List list0, long v) {
        d0 d00;
        k k0 = androidx.compose.runtime.snapshots.l.Companion;
        LegacyTextFieldState legacyTextFieldState0 = this.a;
        androidx.compose.runtime.snapshots.l l0 = k0.getCurrentThreadSnapshot();
        N n0 = null;
        l l1 = l0 == null ? null : l0.getReadObserver();
        androidx.compose.runtime.snapshots.l l2 = k0.makeCurrentNonObservable(l0);
        try {
            d00 = legacyTextFieldState0.getLayoutResult();
        }
        catch(Throwable throwable0) {
            k0.restoreNonObservable(l0, l2, l1);
            throw throwable0;
        }
        k0.restoreNonObservable(l0, l2, l1);
        a0 a00 = d00 == null ? null : d00.getValue();
        LayoutDirection layoutDirection0 = q00.getLayoutDirection();
        Triple triple0 = Q.Companion.layout-_EkL_-Y$foundation_release(legacyTextFieldState0.getTextDelegate(), v, layoutDirection0, a00);
        int v1 = ((Number)triple0.component1()).intValue();
        int v2 = ((Number)triple0.component2()).intValue();
        a0 a01 = (a0)triple0.component3();
        if(!A.areEqual(a00, a01)) {
            if(d00 != null) {
                n0 = d00.getDecorationBoxCoordinates();
            }
            legacyTextFieldState0.setLayoutResult(new d0(a01, null, n0, 2, null));
            this.b.invoke(a01);
            CoreTextFieldKt.access$notifyFocusedRect(legacyTextFieldState0, this.c, this.d);
        }
        int v3 = this.f == 1 ? O.ceilToIntPx(a01.getLineBottom(0)) : 0;
        legacyTextFieldState0.setMinHeightForSingleLineField-0680j_4(this.e.toDp-u2uoSUM(v3));
        return q00.layout(v1, v2, G0.mapOf(new Pair[]{t.to(c.getFirstBaseline(), Math.round(a01.getFirstBaseline())), t.to(c.getLastBaseline(), Math.round(a01.getLastBaseline()))}), androidx.compose.foundation.text.CoreTextFieldKt.CoreTextField.5.1.1.2.measure.2.INSTANCE);

        @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0004\u001A\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Landroidx/compose/ui/layout/M0;", "Lkotlin/L;", "invoke", "(Landroidx/compose/ui/layout/M0;)V", "<anonymous>"}, k = 3, mv = {1, 8, 0})
        final class androidx.compose.foundation.text.CoreTextFieldKt.CoreTextField.5.1.1.2.measure.2 extends Lambda implements l {
            public static final androidx.compose.foundation.text.CoreTextFieldKt.CoreTextField.5.1.1.2.measure.2 INSTANCE;

            static {
                androidx.compose.foundation.text.CoreTextFieldKt.CoreTextField.5.1.1.2.measure.2.INSTANCE = new androidx.compose.foundation.text.CoreTextFieldKt.CoreTextField.5.1.1.2.measure.2();
            }

            public androidx.compose.foundation.text.CoreTextFieldKt.CoreTextField.5.1.1.2.measure.2() {
                super(1);
            }

            @Override  // U7.l
            public Object invoke(Object object0) {
                this.invoke(((M0)object0));
                return L.INSTANCE;
            }

            public final void invoke(M0 m00) {
            }
        }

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

