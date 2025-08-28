package androidx.compose.material3;

import B.e;
import U7.p;
import U7.q;
import androidx.compose.animation.j0;
import androidx.compose.foundation.ScrollState;
import androidx.compose.runtime.EffectsKt;
import androidx.compose.runtime.F;
import androidx.compose.runtime.I;
import androidx.compose.runtime.internal.a;
import androidx.compose.runtime.internal.b;
import androidx.compose.runtime.k;
import androidx.compose.runtime.n;
import androidx.compose.runtime.o;
import androidx.compose.runtime.s;
import androidx.compose.ui.layout.LayoutKt;
import androidx.compose.ui.layout.n0;
import androidx.compose.ui.layout.w0;
import androidx.compose.ui.layout.y0;
import androidx.compose.ui.node.f;
import androidx.compose.ui.node.g;
import androidx.compose.ui.t;
import androidx.compose.ui.w;
import com.google.common.base.z;
import java.util.List;
import kotlin.L;
import kotlin.Metadata;
import kotlin.collections.h0;
import kotlin.coroutines.EmptyCoroutineContext;
import kotlin.jvm.internal.A;
import kotlin.jvm.internal.Lambda;
import kotlinx.coroutines.V;

@Metadata(d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0003\u001A\u00020\u0000H\u000B¢\u0006\u0004\b\u0001\u0010\u0002"}, d2 = {"Lkotlin/L;", "invoke", "(Landroidx/compose/runtime/o;I)V", "<anonymous>"}, k = 3, mv = {1, 8, 0})
final class TabRowKt.ScrollableTabRowImpl.1 extends Lambda implements p {
    final p $divider;
    final float $edgePadding;
    final q $indicator;
    final ScrollState $scrollState;
    final int $selectedTabIndex;
    final p $tabs;

    public TabRowKt.ScrollableTabRowImpl.1(ScrollState scrollState0, p p0, p p1, float f, int v, q q0) {
        this.$scrollState = scrollState0;
        this.$tabs = p0;
        this.$divider = p1;
        this.$edgePadding = f;
        this.$selectedTabIndex = v;
        this.$indicator = q0;
        super(2);
    }

    @Override  // U7.p
    public Object invoke(Object object0, Object object1) {
        this.invoke(((o)object0), ((Number)object1).intValue());
        return L.INSTANCE;
    }

    public final void invoke(o o0, int v) {
        if((v & 3) == 2 && ((s)o0).getSkipping()) {
            ((s)o0).skipToGroupEnd();
            return;
        }
        s s0 = (s)o0;
        Object object0 = s0.rememberedValue();
        n n0 = o.Companion;
        if(object0 == n0.getEmpty()) {
            object0 = e.f(EffectsKt.createCompositionCoroutineScope(EmptyCoroutineContext.INSTANCE, s0), s0);
        }
        V v1 = ((I)object0).getCoroutineScope();
        boolean z = s0.changed(this.$scrollState);
        boolean z1 = s0.changed(v1);
        ScrollState scrollState0 = this.$scrollState;
        Object object1 = s0.rememberedValue();
        if((z | z1) != 0 || object1 == n0.getEmpty()) {
            object1 = new ScrollableTabData(scrollState0, v1);
            s0.updateRememberedValue(object1);
        }
        Object object2 = s0.rememberedValue();
        if(object2 == n0.getEmpty()) {
            object2 = new TabRowKt.ScrollableTabRowImpl.1.scope.1.1();
            s0.updateRememberedValue(object2);
        }
        a a0 = b.rememberComposableLambda(-1530560661, true, new p(((TabRowKt.ScrollableTabRowImpl.1.scope.1.1)object2)) {
            final q $indicator;
            final TabRowKt.ScrollableTabRowImpl.1.scope.1.1 $scope;

            {
                this.$indicator = q0;
                this.$scope = tabRowKt$ScrollableTabRowImpl$1$scope$1$10;
                super(2);
            }

            @Override  // U7.p
            public Object invoke(Object object0, Object object1) {
                this.invoke(((o)object0), ((Number)object1).intValue());
                return L.INSTANCE;
            }

            public final void invoke(o o0, int v) {
                if((v & 3) == 2 && ((s)o0).getSkipping()) {
                    ((s)o0).skipToGroupEnd();
                    return;
                }
                this.$indicator.invoke(this.$scope, o0, 6);
            }
        }, s0, 54);
        List list0 = h0.listOf(new p[]{this.$tabs, this.$divider, a0});
        boolean z2 = s0.changed(this.$edgePadding);
        boolean z3 = s0.changed(this.$selectedTabIndex);
        boolean z4 = s0.changedInstance(((ScrollableTabData)object1));
        float f = this.$edgePadding;
        int v2 = this.$selectedTabIndex;
        Object object3 = s0.rememberedValue();
        if((z2 | z3 | z4) != 0 || object3 == n0.getEmpty()) {
            object3 = new TabRowKt.ScrollableTabRowImpl.1.2.1(f, ((TabRowKt.ScrollableTabRowImpl.1.scope.1.1)object2), v2, ((ScrollableTabData)object1));
            s0.updateRememberedValue(object3);
        }
        t t0 = w.Companion;
        p p0 = LayoutKt.combineAsVirtualLayouts(list0);
        boolean z5 = s0.changed(((w0)object3));
        Object object4 = s0.rememberedValue();
        if(z5 || object4 == n0.getEmpty()) {
            object4 = y0.createMeasurePolicy(((w0)object3));
            s0.updateRememberedValue(object4);
        }
        int v3 = k.getCurrentCompositeKeyHash(s0, 0);
        F f1 = s0.getCurrentCompositionLocalMap();
        w w0 = androidx.compose.ui.n.materializeModifier(s0, t0);
        f f2 = g.Companion;
        U7.a a1 = f2.getConstructor();
        if(s0.getApplier() == null) {
            k.invalidApplier();
        }
        s0.startReusableNode();
        if(s0.getInserting()) {
            s0.createNode(a1);
        }
        else {
            s0.useNode();
        }
        p p1 = z.e(f2, s0, ((n0)object4), s0, f1);
        if(s0.getInserting() || !A.areEqual(s0.rememberedValue(), v3)) {
            z.w(v3, s0, v3, p1);
        }
        boolean z6 = !j0.A(p0, s0, e.g(f2, s0, w0, 0));
    }
}

