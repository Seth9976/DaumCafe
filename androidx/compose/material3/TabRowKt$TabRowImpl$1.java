package androidx.compose.material3;

import B.e;
import U7.p;
import U7.q;
import androidx.compose.animation.j0;
import androidx.compose.foundation.layout.SizeKt;
import androidx.compose.runtime.F;
import androidx.compose.runtime.Updater;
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
import androidx.compose.ui.w;
import com.google.common.base.z;
import java.util.List;
import kotlin.L;
import kotlin.Metadata;
import kotlin.collections.h0;
import kotlin.jvm.internal.A;
import kotlin.jvm.internal.Lambda;

@Metadata(d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0003\u001A\u00020\u0000H\u000B¢\u0006\u0004\b\u0001\u0010\u0002"}, d2 = {"Lkotlin/L;", "invoke", "(Landroidx/compose/runtime/o;I)V", "<anonymous>"}, k = 3, mv = {1, 8, 0})
final class TabRowKt.TabRowImpl.1 extends Lambda implements p {
    final p $divider;
    final q $indicator;
    final p $tabs;

    public TabRowKt.TabRowImpl.1(p p0, p p1, q q0) {
        this.$tabs = p0;
        this.$divider = p1;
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
        Object object0 = ((s)o0).rememberedValue();
        n n0 = o.Companion;
        if(object0 == n0.getEmpty()) {
            object0 = new TabRowKt.TabRowImpl.1.scope.1.1();
            ((s)o0).updateRememberedValue(object0);
        }
        w w0 = SizeKt.fillMaxWidth$default(w.Companion, 0.0f, 1, null);
        a a0 = b.rememberComposableLambda(1236693605, true, new p(((TabRowKt.TabRowImpl.1.scope.1.1)object0)) {
            final q $indicator;
            final TabRowKt.TabRowImpl.1.scope.1.1 $scope;

            {
                this.$indicator = q0;
                this.$scope = tabRowKt$TabRowImpl$1$scope$1$10;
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
        }, ((s)o0), 54);
        List list0 = h0.listOf(new p[]{this.$tabs, this.$divider, a0});
        Object object1 = ((s)o0).rememberedValue();
        if(object1 == n0.getEmpty()) {
            object1 = new TabRowKt.TabRowImpl.1.2.1(((TabRowKt.TabRowImpl.1.scope.1.1)object0));
            ((s)o0).updateRememberedValue(object1);
        }
        p p0 = LayoutKt.combineAsVirtualLayouts(list0);
        Object object2 = ((s)o0).rememberedValue();
        if(object2 == n0.getEmpty()) {
            object2 = y0.createMeasurePolicy(((w0)object1));
            ((s)o0).updateRememberedValue(object2);
        }
        int v1 = k.getCurrentCompositeKeyHash(((s)o0), 0);
        F f0 = ((s)o0).getCurrentCompositionLocalMap();
        w w1 = androidx.compose.ui.n.materializeModifier(((s)o0), w0);
        f f1 = g.Companion;
        U7.a a1 = f1.getConstructor();
        if(((s)o0).getApplier() == null) {
            k.invalidApplier();
        }
        ((s)o0).startReusableNode();
        if(((s)o0).getInserting()) {
            ((s)o0).createNode(a1);
        }
        else {
            ((s)o0).useNode();
        }
        o o1 = Updater.constructor-impl(((s)o0));
        p p1 = z.e(f1, o1, ((n0)object2), o1, f0);
        if(((s)o1).getInserting() || !A.areEqual(((s)o1).rememberedValue(), v1)) {
            z.w(v1, ((s)o1), v1, p1);
        }
        boolean z = !j0.A(p0, ((s)o0), e.g(f1, ((s)o1), w1, 0));
    }
}

