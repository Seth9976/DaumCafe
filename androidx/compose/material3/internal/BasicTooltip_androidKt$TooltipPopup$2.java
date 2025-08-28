package androidx.compose.material3.internal;

import B.e;
import U7.a;
import U7.l;
import U7.p;
import androidx.compose.animation.j0;
import androidx.compose.foundation.layout.BoxKt;
import androidx.compose.runtime.F;
import androidx.compose.runtime.Updater;
import androidx.compose.runtime.k;
import androidx.compose.runtime.o;
import androidx.compose.runtime.s;
import androidx.compose.ui.g;
import androidx.compose.ui.layout.n0;
import androidx.compose.ui.n;
import androidx.compose.ui.node.f;
import androidx.compose.ui.semantics.SemanticsPropertiesKt;
import androidx.compose.ui.semantics.h;
import androidx.compose.ui.semantics.q;
import androidx.compose.ui.t;
import androidx.compose.ui.w;
import com.google.common.base.z;
import kotlin.L;
import kotlin.Metadata;
import kotlin.jvm.internal.A;
import kotlin.jvm.internal.Lambda;

@Metadata(d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0003\u001A\u00020\u0000H\u000B¢\u0006\u0004\b\u0001\u0010\u0002"}, d2 = {"Lkotlin/L;", "invoke", "(Landroidx/compose/runtime/o;I)V", "<anonymous>"}, k = 3, mv = {1, 8, 0})
final class BasicTooltip_androidKt.TooltipPopup.2 extends Lambda implements p {
    final p $content;
    final String $tooltipDescription;

    public BasicTooltip_androidKt.TooltipPopup.2(String s, p p0) {
        this.$tooltipDescription = s;
        this.$content = p0;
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
        t t0 = w.Companion;
        boolean z = ((s)o0).changed(this.$tooltipDescription);
        String s = this.$tooltipDescription;
        Object object0 = ((s)o0).rememberedValue();
        if(z || object0 == o.Companion.getEmpty()) {
            object0 = new l() {
                final String $tooltipDescription;

                {
                    this.$tooltipDescription = s;
                    super(1);
                }

                @Override  // U7.l
                public Object invoke(Object object0) {
                    this.invoke(((androidx.compose.ui.semantics.w)object0));
                    return L.INSTANCE;
                }

                public final void invoke(androidx.compose.ui.semantics.w w0) {
                    SemanticsPropertiesKt.setLiveRegion-hR3wRGc(w0, h.Companion.getAssertive-0phEisY());
                    SemanticsPropertiesKt.setPaneTitle(w0, this.$tooltipDescription);
                }
            };
            ((s)o0).updateRememberedValue(object0);
        }
        w w0 = q.semantics$default(t0, false, ((l)object0), 1, null);
        p p0 = this.$content;
        n0 n00 = BoxKt.maybeCachedBoxMeasurePolicy(g.Companion.getTopStart(), false);
        int v1 = k.getCurrentCompositeKeyHash(((s)o0), 0);
        F f0 = ((s)o0).getCurrentCompositionLocalMap();
        w w1 = n.materializeModifier(((s)o0), w0);
        f f1 = androidx.compose.ui.node.g.Companion;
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
        p p1 = z.e(f1, o1, n00, o1, f0);
        if(((s)o1).getInserting() || !A.areEqual(((s)o1).rememberedValue(), v1)) {
            z.w(v1, ((s)o1), v1, p1);
        }
        boolean z1 = !j0.A(p0, ((s)o0), e.g(f1, ((s)o1), w1, 0));
    }
}

