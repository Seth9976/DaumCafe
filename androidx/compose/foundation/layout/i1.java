package androidx.compose.foundation.layout;

import U7.a;
import U7.p;
import androidx.compose.runtime.F;
import androidx.compose.runtime.Updater;
import androidx.compose.runtime.k;
import androidx.compose.runtime.o;
import androidx.compose.runtime.s;
import androidx.compose.ui.n;
import androidx.compose.ui.node.f;
import androidx.compose.ui.node.g;
import androidx.compose.ui.w;
import com.google.common.base.z;
import kotlin.jvm.internal.A;

public abstract class i1 {
    public static final void Spacer(w w0, o o0, int v) {
        SpacerMeasurePolicy spacerMeasurePolicy0 = SpacerMeasurePolicy.INSTANCE;
        int v1 = k.getCurrentCompositeKeyHash(o0, 0);
        w w1 = n.materializeModifier(o0, w0);
        F f0 = ((s)o0).getCurrentCompositionLocalMap();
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
        Updater.set-impl(o1, spacerMeasurePolicy0, f1.getSetMeasurePolicy());
        Updater.set-impl(o1, f0, f1.getSetResolvedCompositionLocals());
        Updater.set-impl(o1, w1, f1.getSetModifier());
        p p0 = f1.getSetCompositeKeyHash();
        if(((s)o1).getInserting() || !A.areEqual(((s)o1).rememberedValue(), v1)) {
            z.w(v1, ((s)o1), v1, p0);
        }
        ((s)o0).endNode();
    }
}

