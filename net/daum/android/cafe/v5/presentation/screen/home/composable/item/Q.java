package net.daum.android.cafe.v5.presentation.screen.home.composable.item;

import U7.a;
import U7.p;
import Z.g;
import androidx.compose.animation.j0;
import androidx.compose.foundation.ImageKt;
import androidx.compose.foundation.layout.Arrangement;
import androidx.compose.foundation.layout.PaddingKt;
import androidx.compose.foundation.layout.W0;
import androidx.compose.foundation.layout.X0;
import androidx.compose.foundation.layout.Y0;
import androidx.compose.material3.TextKt;
import androidx.compose.runtime.F;
import androidx.compose.runtime.Updater;
import androidx.compose.runtime.k;
import androidx.compose.runtime.o;
import androidx.compose.runtime.s;
import androidx.compose.ui.d;
import androidx.compose.ui.layout.n0;
import androidx.compose.ui.n;
import androidx.compose.ui.node.f;
import androidx.compose.ui.t;
import androidx.compose.ui.w;
import com.google.common.base.z;
import kotlin.L;
import kotlin.jvm.internal.A;
import net.daum.android.cafe.S0;
import net.daum.android.cafe.Z0;
import ud.c;

public final class q implements U7.q {
    public final int b;
    public final int c;

    public q(int v, int v1) {
        super();
        this.b = v;
        this.c = v1;
    }

    @Override  // U7.q
    public final Object invoke(Object object0, Object object1, Object object2) {
        A.checkNotNullParameter(((X0)object0), "$this$HomeButton");
        if((((int)(((Integer)object2))) & 17) == 16 && ((s)(((o)object1))).getSkipping()) {
            ((s)(((o)object1))).skipToGroupEnd();
            return L.INSTANCE;
        }
        t t0 = w.Companion;
        w w0 = PaddingKt.padding-qDBjuR0$default(t0, 0.0f, 0.0f, 0.0f, 1.0f, 7, null);
        ImageKt.Image(g.painterResource(S0.ic_24_refresh, ((o)object1), 0), "", w0, null, null, 0.0f, null, ((o)object1), 0x1B0, 120);
        Arrangement arrangement0 = Arrangement.INSTANCE;
        androidx.compose.foundation.layout.t t1 = arrangement0.spacedBy-0680j_4(2.0f);
        d d0 = androidx.compose.ui.g.Companion;
        n0 n00 = W0.rowMeasurePolicy(t1, d0.getTop(), ((o)object1), 6);
        int v = k.getCurrentCompositeKeyHash(((o)object1), 0);
        s s0 = (s)(((o)object1));
        F f0 = s0.getCurrentCompositionLocalMap();
        w w1 = n.materializeModifier(s0, t0);
        f f1 = androidx.compose.ui.node.g.Companion;
        a a0 = f1.getConstructor();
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
        p p0 = z.e(f1, s0, n00, s0, f0);
        if(s0.getInserting() || !A.areEqual(s0.rememberedValue(), v)) {
            z.w(v, s0, v, p0);
        }
        Updater.set-impl(s0, w1, f1.getSetModifier());
        w w2 = Y0.INSTANCE.alignByBaseline(t0);
        String s1 = Z.k.stringResource(Z0.popular_posts, s0, 0);
        c c0 = c.INSTANCE;
        TextKt.Text--4IGK_g(s1, w2, c0.getColors(s0, 6).getTypeRed(s0, 0), 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, null, s0, 0, 0, 0x1FFF8);
        w w3 = Y0.INSTANCE.alignByBaseline(t0);
        TextKt.Text--4IGK_g(Z.k.stringResource(Z0.more, s0, 0), w3, c0.getColors(s0, 6).getType1(s0, 0), 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, null, s0, 0, 0, 0x1FFF8);
        w w4 = PaddingKt.padding-VpY3zN4$default(t0, 4.0f, 0.0f, 2, null);
        w w5 = Y0.INSTANCE.alignByBaseline(w4);
        n0 n01 = W0.rowMeasurePolicy(arrangement0.spacedBy-0680j_4(2.0f), d0.getTop(), s0, 6);
        int v1 = k.getCurrentCompositeKeyHash(s0, 0);
        F f2 = s0.getCurrentCompositionLocalMap();
        w w6 = n.materializeModifier(s0, w5);
        a a1 = f1.getConstructor();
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
        p p1 = z.e(f1, s0, n01, s0, f2);
        if(s0.getInserting() || !A.areEqual(s0.rememberedValue(), v1)) {
            z.w(v1, s0, v1, p1);
        }
        Updater.set-impl(s0, w6, f1.getSetModifier());
        long v2 = c0.getColors(s0, 6).getType1(s0, 0);
        TextKt.Text--4IGK_g(String.valueOf(this.b + 1), null, v2, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, null, s0, 0, 0, 0x1FFFA);
        TextKt.Text--4IGK_g("/", null, c0.getColors(s0, 6).getType3(s0, 0), 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, null, s0, 6, 0, 0x1FFFA);
        long v3 = c0.getColors(s0, 6).getType3(s0, 0);
        TextKt.Text--4IGK_g(String.valueOf(this.c), null, v3, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, null, s0, 0, 0, 0x1FFFA);
        boolean z = !j0.B(s0);
        return L.INSTANCE;
    }
}

