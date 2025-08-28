package net.daum.android.cafe.v5.presentation.screen.composable.common;

import B.j;
import B.k;
import U7.a;
import U7.p;
import U7.q;
import androidx.compose.foundation.BackgroundKt;
import androidx.compose.foundation.layout.Arrangement;
import androidx.compose.foundation.layout.O0;
import androidx.compose.foundation.layout.PaddingKt;
import androidx.compose.foundation.layout.W0;
import androidx.compose.foundation.layout.Y0;
import androidx.compose.runtime.F;
import androidx.compose.runtime.Updater;
import androidx.compose.runtime.o;
import androidx.compose.runtime.s;
import androidx.compose.ui.g;
import androidx.compose.ui.layout.n0;
import androidx.compose.ui.n;
import androidx.compose.ui.node.f;
import androidx.compose.ui.w;
import com.google.common.base.z;
import kotlin.L;
import kotlin.jvm.internal.A;

public final class u0 implements p {
    public final w b;
    public final boolean c;
    public final long d;
    public final long e;
    public final O0 f;
    public final q g;

    public u0(w w0, boolean z, long v, long v1, O0 o00, q q0) {
        super();
        this.b = w0;
        this.c = z;
        this.d = v;
        this.e = v1;
        this.f = o00;
        this.g = q0;
    }

    @Override  // U7.p
    public final Object invoke(Object object0, Object object1) {
        if((((int)(((Integer)object1))) & 3) == 2 && ((s)(((o)object0))).getSkipping()) {
            ((s)(((o)object0))).skipToGroupEnd();
            return L.INSTANCE;
        }
        j j0 = k.RoundedCornerShape(50);
        w w0 = PaddingKt.padding(BackgroundKt.background-bw27NRU(this.b, (this.c ? this.d : this.e), j0), this.f);
        n0 n00 = W0.rowMeasurePolicy(Arrangement.INSTANCE.getCenter(), g.Companion.getCenterVertically(), ((o)object0), 54);
        int v = androidx.compose.runtime.k.getCurrentCompositeKeyHash(((o)object0), 0);
        F f0 = ((s)(((o)object0))).getCurrentCompositionLocalMap();
        w w1 = n.materializeModifier(((s)(((o)object0))), w0);
        f f1 = androidx.compose.ui.node.g.Companion;
        a a0 = f1.getConstructor();
        if(((s)(((o)object0))).getApplier() == null) {
            androidx.compose.runtime.k.invalidApplier();
        }
        ((s)(((o)object0))).startReusableNode();
        if(((s)(((o)object0))).getInserting()) {
            ((s)(((o)object0))).createNode(a0);
        }
        else {
            ((s)(((o)object0))).useNode();
        }
        o o0 = Updater.constructor-impl(((s)(((o)object0))));
        p p0 = z.e(f1, o0, n00, o0, f0);
        if(((s)o0).getInserting() || !A.areEqual(((s)o0).rememberedValue(), v)) {
            z.w(v, ((s)o0), v, p0);
        }
        Updater.set-impl(((s)o0), w1, f1.getSetModifier());
        this.g.invoke(Y0.INSTANCE, ((s)(((o)object0))), 6);
        ((s)(((o)object0))).endNode();
        return L.INSTANCE;
    }
}

