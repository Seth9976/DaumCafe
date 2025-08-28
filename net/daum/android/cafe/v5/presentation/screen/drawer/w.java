package net.daum.android.cafe.v5.presentation.screen.drawer;

import U7.p;
import androidx.compose.foundation.ImageKt;
import androidx.compose.foundation.layout.Arrangement;
import androidx.compose.foundation.layout.PaddingKt;
import androidx.compose.foundation.layout.SizeKt;
import androidx.compose.foundation.layout.W0;
import androidx.compose.foundation.layout.i1;
import androidx.compose.material3.TextKt;
import androidx.compose.runtime.F;
import androidx.compose.runtime.Updater;
import androidx.compose.runtime.k;
import androidx.compose.runtime.o;
import androidx.compose.runtime.s;
import androidx.compose.ui.g;
import androidx.compose.ui.layout.n0;
import androidx.compose.ui.n;
import androidx.compose.ui.node.f;
import androidx.compose.ui.t;
import androidx.compose.ui.text.k0;
import com.google.common.base.z;
import kotlin.L;
import kotlin.jvm.internal.A;
import net.daum.android.cafe.S0;
import net.daum.android.cafe.Z0;
import net.daum.android.cafe.v5.presentation.screen.drawer.composable.a;

public final class w implements p {
    public final a b;

    public w(a a0) {
        super();
        this.b = a0;
    }

    @Override  // U7.p
    public final Object invoke(Object object0, Object object1) {
        if((((int)(((Integer)object1))) & 3) == 2 && ((s)(((o)object0))).getSkipping()) {
            ((s)(((o)object0))).skipToGroupEnd();
            return L.INSTANCE;
        }
        t t0 = androidx.compose.ui.w.Companion;
        n0 n00 = W0.rowMeasurePolicy(Arrangement.INSTANCE.getStart(), g.Companion.getTop(), ((o)object0), 0);
        int v = k.getCurrentCompositeKeyHash(((o)object0), 0);
        s s0 = (s)(((o)object0));
        F f0 = s0.getCurrentCompositionLocalMap();
        androidx.compose.ui.w w0 = n.materializeModifier(s0, t0);
        f f1 = androidx.compose.ui.node.g.Companion;
        U7.a a0 = f1.getConstructor();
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
        Updater.set-impl(s0, w0, f1.getSetModifier());
        androidx.compose.ui.w w1 = PaddingKt.padding-qDBjuR0$default(t0, 0.0f, 1.0f, 0.0f, 0.0f, 13, null);
        ImageKt.Image(Z.g.painterResource(S0.ic_24_search, s0, 0), Z.k.stringResource(Z0.search, s0, 0), w1, null, null, 0.0f, null, s0, 0x180, 120);
        if(this.b.getQuery().getText().length() == 0) {
            s0.startReplaceGroup(0x9EB24C2F);
            i1.Spacer(SizeKt.size-3ABfNKs(t0, 4.0f), s0, 6);
            TextKt.Text--4IGK_g(Z.k.stringResource(Z0.search_table, s0, 0), null, 0L, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, k0.copy-p1EtxEg$default(((k0)s0.consume(TextKt.getLocalTextStyle())), ud.a.INSTANCE.getType4(s0, 6), g0.F.getSp(16), null, null, null, null, null, 0L, null, null, null, 0L, null, null, null, 0, 0, 0L, null, null, null, 0, 0, null, 0xFFFFFC, null), s0, 0, 0, 0xFFFE);
        }
        else {
            s0.startReplaceGroup(0x9E440D3A);
        }
        s0.endReplaceGroup();
        s0.endNode();
        return L.INSTANCE;
    }
}

