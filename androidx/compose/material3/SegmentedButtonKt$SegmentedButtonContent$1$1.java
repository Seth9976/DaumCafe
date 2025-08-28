package androidx.compose.material3;

import B.e;
import U7.a;
import U7.p;
import androidx.compose.animation.j0;
import androidx.compose.foundation.layout.IntrinsicKt;
import androidx.compose.foundation.layout.IntrinsicSize;
import androidx.compose.runtime.EffectsKt;
import androidx.compose.runtime.F;
import androidx.compose.runtime.I;
import androidx.compose.runtime.Updater;
import androidx.compose.runtime.k;
import androidx.compose.runtime.n;
import androidx.compose.runtime.o;
import androidx.compose.runtime.s;
import androidx.compose.ui.layout.LayoutKt;
import androidx.compose.ui.layout.n0;
import androidx.compose.ui.layout.y0;
import androidx.compose.ui.node.f;
import androidx.compose.ui.node.g;
import androidx.compose.ui.w;
import com.google.common.base.z;
import kotlin.L;
import kotlin.Metadata;
import kotlin.collections.h0;
import kotlin.coroutines.EmptyCoroutineContext;
import kotlin.jvm.internal.A;
import kotlin.jvm.internal.Lambda;
import kotlinx.coroutines.V;

@Metadata(d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0003\u001A\u00020\u0000H\u000B¢\u0006\u0004\b\u0001\u0010\u0002"}, d2 = {"Lkotlin/L;", "invoke", "(Landroidx/compose/runtime/o;I)V", "<anonymous>"}, k = 3, mv = {1, 8, 0})
final class SegmentedButtonKt.SegmentedButtonContent.1.1 extends Lambda implements p {
    final p $content;
    final p $icon;

    public SegmentedButtonKt.SegmentedButtonContent.1.1(p p0, p p1) {
        this.$icon = p0;
        this.$content = p1;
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
            object0 = e.f(EffectsKt.createCompositionCoroutineScope(EmptyCoroutineContext.INSTANCE, ((s)o0)), ((s)o0));
        }
        V v1 = ((I)object0).getCoroutineScope();
        Object object1 = ((s)o0).rememberedValue();
        if(object1 == n0.getEmpty()) {
            object1 = new SegmentedButtonContentMeasurePolicy(v1);
            ((s)o0).updateRememberedValue(object1);
        }
        w w0 = IntrinsicKt.height(w.Companion, IntrinsicSize.Min);
        p p0 = LayoutKt.combineAsVirtualLayouts(h0.listOf(new p[]{this.$icon, this.$content}));
        Object object2 = ((s)o0).rememberedValue();
        if(object2 == n0.getEmpty()) {
            object2 = y0.createMeasurePolicy(((SegmentedButtonContentMeasurePolicy)object1));
            ((s)o0).updateRememberedValue(object2);
        }
        int v2 = k.getCurrentCompositeKeyHash(((s)o0), 0);
        F f0 = ((s)o0).getCurrentCompositionLocalMap();
        w w1 = androidx.compose.ui.n.materializeModifier(((s)o0), w0);
        f f1 = g.Companion;
        a a0 = f1.getConstructor();
        if(((s)o0).getApplier() == null) {
            k.invalidApplier();
        }
        ((s)o0).startReusableNode();
        if(((s)o0).getInserting()) {
            ((s)o0).createNode(a0);
        }
        else {
            ((s)o0).useNode();
        }
        o o1 = Updater.constructor-impl(((s)o0));
        p p1 = z.e(f1, o1, ((n0)object2), o1, f0);
        if(((s)o1).getInserting() || !A.areEqual(((s)o1).rememberedValue(), v2)) {
            z.w(v2, ((s)o1), v2, p1);
        }
        boolean z = !j0.A(p0, ((s)o0), e.g(f1, ((s)o1), w1, 0));
    }
}

