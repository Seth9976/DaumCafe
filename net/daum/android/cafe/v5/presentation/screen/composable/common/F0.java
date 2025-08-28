package net.daum.android.cafe.v5.presentation.screen.composable.common;

import B.e;
import U7.a;
import U7.p;
import U7.q;
import androidx.compose.foundation.layout.Arrangement;
import androidx.compose.foundation.layout.C;
import androidx.compose.foundation.layout.H;
import androidx.compose.foundation.layout.SizeKt;
import androidx.compose.foundation.layout.W0;
import androidx.compose.foundation.layout.Y0;
import androidx.compose.material3.TextKt;
import androidx.compose.runtime.F;
import androidx.compose.runtime.Updater;
import androidx.compose.runtime.internal.b;
import androidx.compose.runtime.k;
import androidx.compose.runtime.o;
import androidx.compose.runtime.s;
import androidx.compose.ui.d;
import androidx.compose.ui.g;
import androidx.compose.ui.layout.n0;
import androidx.compose.ui.n;
import androidx.compose.ui.node.f;
import androidx.compose.ui.t;
import androidx.compose.ui.w;
import com.google.common.base.z;
import kotlin.L;
import kotlin.jvm.internal.A;
import ud.c;

public final class f0 implements q {
    public final float b;
    public final q c;
    public final q d;
    public final q e;

    public f0(float f, q q0, q q1, q q2) {
        super();
        this.b = f;
        this.c = q0;
        this.d = q1;
        this.e = q2;
    }

    @Override  // U7.q
    public final Object invoke(Object object0, Object object1, Object object2) {
        int v = (int)(((Integer)object2));
        A.checkNotNullParameter(((C)object0), "$this$NavigationBar");
        if((v & 6) == 0) {
            v |= (((s)(((o)object1))).changed(((C)object0)) ? 4 : 2);
        }
        if((v & 19) == 18 && ((s)(((o)object1))).getSkipping()) {
            ((s)(((o)object1))).skipToGroupEnd();
            return L.INSTANCE;
        }
        t t0 = w.Companion;
        w w0 = SizeKt.fillMaxHeight$default(t0, 0.0f, 1, null);
        d d0 = g.Companion;
        w w1 = ((C)object0).align(w0, d0.getCenterStart());
        Arrangement arrangement0 = Arrangement.INSTANCE;
        float f = this.b;
        n0 n00 = W0.rowMeasurePolicy(arrangement0.spacedBy-D5KLDUw(f, d0.getEnd()), d0.getCenterVertically(), ((o)object1), 0x30);
        int v1 = k.getCurrentCompositeKeyHash(((o)object1), 0);
        s s0 = (s)(((o)object1));
        F f1 = s0.getCurrentCompositionLocalMap();
        w w2 = n.materializeModifier(s0, w1);
        f f2 = androidx.compose.ui.node.g.Companion;
        a a0 = f2.getConstructor();
        if(s0.getApplier() == null) {
            k.invalidApplier();
        }
        s0.startReusableNode();
        if(s0.getInserting()) {
            s0.createNode(a0);
        }
        else {
            s0.useNode();
        }
        p p0 = z.e(f2, s0, n00, s0, f1);
        if(s0.getInserting() || !A.areEqual(s0.rememberedValue(), v1)) {
            z.w(v1, s0, v1, p0);
        }
        Updater.set-impl(s0, w2, f2.getSetModifier());
        Y0 y00 = Y0.INSTANCE;
        this.c.invoke(y00, s0, 6);
        s0.endNode();
        w w3 = SizeKt.fillMaxSize$default(t0, 0.0f, 1, null);
        n0 n01 = androidx.compose.foundation.layout.F.columnMeasurePolicy(arrangement0.spacedBy-D5KLDUw(3.0f, d0.getCenterVertically()), d0.getCenterHorizontally(), s0, 54);
        int v2 = k.getCurrentCompositeKeyHash(s0, 0);
        F f3 = s0.getCurrentCompositionLocalMap();
        w w4 = n.materializeModifier(s0, w3);
        a a1 = f2.getConstructor();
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
        p p1 = z.e(f2, s0, n01, s0, f3);
        if(s0.getInserting() || !A.areEqual(s0.rememberedValue(), v2)) {
            z.w(v2, s0, v2, p1);
        }
        Updater.set-impl(s0, w4, f2.getSetModifier());
        TextKt.ProvideTextStyle(ud.k.color-4WTKRHQ(c.INSTANCE.getTypography(s0, 6).getBody1(), c.INSTANCE.getColors(s0, 6).getType1(s0, 0)), b.rememberComposableLambda(0xDC77FB31, true, new net.daum.android.cafe.v5.presentation.screen.composable.common.s(4, this.e, H.INSTANCE), s0, 54), s0, 0x30);
        s0.endNode();
        w w5 = ((C)object0).align(SizeKt.fillMaxHeight$default(t0, 0.0f, 1, null), d0.getCenterEnd());
        n0 n02 = W0.rowMeasurePolicy(arrangement0.spacedBy-D5KLDUw(f, d0.getEnd()), d0.getCenterVertically(), s0, 0x30);
        int v3 = k.getCurrentCompositeKeyHash(s0, 0);
        F f4 = s0.getCurrentCompositionLocalMap();
        w w6 = n.materializeModifier(s0, w5);
        a a2 = f2.getConstructor();
        if(s0.getApplier() == null) {
            k.invalidApplier();
        }
        s0.startReusableNode();
        if(s0.getInserting()) {
            s0.createNode(a2);
        }
        else {
            s0.useNode();
        }
        p p2 = z.e(f2, s0, n02, s0, f4);
        if(s0.getInserting() || !A.areEqual(s0.rememberedValue(), v3)) {
            z.w(v3, s0, v3, p2);
        }
        Integer integer0 = e.g(f2, s0, w6, 6);
        this.d.invoke(y00, s0, integer0);
        s0.endNode();
        return L.INSTANCE;
    }
}

