package androidx.compose.material3;

import U7.a;
import U7.p;
import U7.q;
import androidx.compose.foundation.layout.Arrangement;
import androidx.compose.foundation.layout.W0;
import androidx.compose.foundation.layout.Y0;
import androidx.compose.runtime.F;
import androidx.compose.runtime.Updater;
import androidx.compose.runtime.k;
import androidx.compose.runtime.o;
import androidx.compose.runtime.s;
import androidx.compose.ui.g;
import androidx.compose.ui.layout.n0;
import androidx.compose.ui.n;
import androidx.compose.ui.node.f;
import androidx.compose.ui.w;
import com.google.common.base.z;
import kotlin.L;
import kotlin.Metadata;
import kotlin.jvm.internal.A;
import kotlin.jvm.internal.Lambda;

@Metadata(d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0003\u001A\u00020\u0000H\u000B¢\u0006\u0004\b\u0001\u0010\u0002"}, d2 = {"Lkotlin/L;", "invoke", "(Landroidx/compose/runtime/o;I)V", "<anonymous>"}, k = 3, mv = {1, 8, 0})
final class AppBarKt.SingleRowTopAppBar.actionsRow.1 extends Lambda implements p {
    final q $actions;

    public AppBarKt.SingleRowTopAppBar.actionsRow.1(q q0) {
        this.$actions = q0;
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
        q q0 = this.$actions;
        n0 n00 = W0.rowMeasurePolicy(Arrangement.INSTANCE.getEnd(), g.Companion.getCenterVertically(), o0, 54);
        int v1 = k.getCurrentCompositeKeyHash(o0, 0);
        F f0 = ((s)o0).getCurrentCompositionLocalMap();
        w w0 = n.materializeModifier(((s)o0), w.Companion);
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
        p p0 = z.e(f1, o1, n00, o1, f0);
        if(((s)o1).getInserting() || !A.areEqual(((s)o1).rememberedValue(), v1)) {
            z.w(v1, ((s)o1), v1, p0);
        }
        Updater.set-impl(((s)o1), w0, f1.getSetModifier());
        q0.invoke(Y0.INSTANCE, ((s)o0), 6);
        ((s)o0).endNode();
    }
}

