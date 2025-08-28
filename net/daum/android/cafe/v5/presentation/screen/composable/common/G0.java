package net.daum.android.cafe.v5.presentation.screen.composable.common;

import U7.p;
import Z.h;
import androidx.compose.foundation.ImageKt;
import androidx.compose.foundation.layout.BoxKt;
import androidx.compose.foundation.layout.BoxScopeInstance;
import androidx.compose.foundation.layout.O0;
import androidx.compose.foundation.layout.PaddingKt;
import androidx.compose.foundation.layout.SizeKt;
import androidx.compose.material3.TextKt;
import androidx.compose.runtime.F;
import androidx.compose.runtime.Updater;
import androidx.compose.runtime.internal.a;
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
import net.daum.android.cafe.R0;
import net.daum.android.cafe.S0;
import net.daum.android.cafe.extension.I;
import ud.c;

public final class g0 implements p {
    public final boolean b;
    public final boolean c;
    public final O0 d;
    public final a e;
    public final boolean f;
    public final boolean g;

    public g0(boolean z, boolean z1, O0 o00, a a0, boolean z2, boolean z3) {
        super();
        this.b = z;
        this.c = z1;
        this.d = o00;
        this.e = a0;
        this.f = z2;
        this.g = z3;
    }

    @Override  // U7.p
    public final Object invoke(Object object0, Object object1) {
        if((((int)(((Integer)object1))) & 3) == 2 && ((s)(((o)object0))).getSkipping()) {
            ((s)(((o)object0))).skipToGroupEnd();
            return L.INSTANCE;
        }
        t t0 = w.Companion;
        Ca.a a0 = new Ca.a(27);
        w w0 = SizeKt.height-3ABfNKs(SizeKt.fillMaxWidth$default(I.conditional(t0, this.b, a0, ((o)object0), 6), 0.0f, 1, null), h.dimensionResource(R0.navigation_bar_height, ((o)object0), 0));
        Ca.a a1 = new Ca.a(28);
        w w1 = PaddingKt.padding(I.conditional(w0, this.c, a1, ((o)object0), 0), this.d);
        d d0 = g.Companion;
        n0 n00 = BoxKt.maybeCachedBoxMeasurePolicy(d0.getTopStart(), false);
        int v = k.getCurrentCompositeKeyHash(((o)object0), 0);
        s s0 = (s)(((o)object0));
        F f0 = s0.getCurrentCompositionLocalMap();
        w w2 = n.materializeModifier(s0, w1);
        f f1 = androidx.compose.ui.node.g.Companion;
        U7.a a2 = f1.getConstructor();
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
        p p0 = z.e(f1, s0, n00, s0, f0);
        if(s0.getInserting() || !A.areEqual(s0.rememberedValue(), v)) {
            z.w(v, s0, v, p0);
        }
        Updater.set-impl(s0, w2, f1.getSetModifier());
        BoxScopeInstance boxScopeInstance0 = BoxScopeInstance.INSTANCE;
        this.e.invoke(boxScopeInstance0, s0, 6);
        if(this.f) {
            s0.startReplaceGroup(0x52A80781);
            TextKt.Text--4IGK_g("301635", boxScopeInstance0.align(PaddingKt.padding-qDBjuR0$default(t0, 0.0f, 3.0f, 0.0f, 0.0f, 13, null), d0.getTopCenter()), c.INSTANCE.getColors(s0, 6).getTypeRed(s0, 0), 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, ud.k.nonScaledSp(c.INSTANCE.getTypography(s0, 6).getCaption(), false, s0, 0, 1), s0, 6, 0, 0xFFF8);
        }
        else {
            s0.startReplaceGroup(0x52575220);
        }
        s0.endReplaceGroup();
        if(this.g) {
            s0.startReplaceGroup(0x52AE6301);
            w w3 = boxScopeInstance0.align(SizeKt.size-VpY3zN4(PaddingKt.padding-qDBjuR0$default(t0, 0.0f, 0.0f, 0.0f, 3.0f, 7, null), 28.5f, 11.5f), d0.getBottomCenter());
            ImageKt.Image(Z.g.painterResource(S0.ic_nav_26_beta, s0, 0), "", w3, null, null, 0.0f, null, s0, 0x30, 120);
        }
        else {
            s0.startReplaceGroup(0x52575220);
        }
        s0.endReplaceGroup();
        s0.endNode();
        return L.INSTANCE;
    }
}

