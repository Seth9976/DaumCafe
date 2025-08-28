package Vc;

import U7.a;
import U7.p;
import Wc.l;
import android.content.res.Configuration;
import androidx.compose.animation.j0;
import androidx.compose.foundation.layout.Arrangement;
import androidx.compose.foundation.layout.BoxKt;
import androidx.compose.foundation.layout.SizeKt;
import androidx.compose.foundation.layout.W0;
import androidx.compose.foundation.layout.X0;
import androidx.compose.foundation.layout.Y0;
import androidx.compose.material3.IconKt;
import androidx.compose.material3.TextKt;
import androidx.compose.runtime.F;
import androidx.compose.runtime.Updater;
import androidx.compose.runtime.k;
import androidx.compose.runtime.o;
import androidx.compose.runtime.s;
import androidx.compose.ui.d;
import androidx.compose.ui.g;
import androidx.compose.ui.layout.B;
import androidx.compose.ui.layout.n0;
import androidx.compose.ui.n;
import androidx.compose.ui.node.f;
import androidx.compose.ui.platform.AndroidCompositionLocals_androidKt;
import androidx.compose.ui.t;
import androidx.compose.ui.w;
import com.google.common.base.z;
import kotlin.L;
import kotlin.jvm.internal.A;
import net.daum.android.cafe.S0;
import net.daum.android.cafe.Z0;
import net.daum.android.cafe.v5.presentation.screen.composable.common.Z;

public final class t0 implements p {
    public final int b;
    public final boolean c;
    public final String d;

    public t0(int v, String s, boolean z) {
        this.b = v;
        this.c = z;
        this.d = s;
        super();
    }

    public t0(String s, boolean z) {
        this.b = 0;
        super();
        this.d = s;
        this.c = z;
    }

    @Override  // U7.p
    public final Object invoke(Object object0, Object object1) {
        String s2;
        switch(this.b) {
            case 0: {
                if((((int)(((Integer)object1))) & 3) == 2 && ((s)(((o)object0))).getSkipping()) {
                    ((s)(((o)object0))).skipToGroupEnd();
                    return L.INSTANCE;
                }
                t t0 = w.Companion;
                s s0 = (s)(((o)object0));
                Configuration configuration0 = (Configuration)s0.consume(AndroidCompositionLocals_androidKt.getLocalConfiguration());
                d d0 = g.Companion;
                n0 n00 = BoxKt.maybeCachedBoxMeasurePolicy(d0.getTopStart(), false);
                int v = k.getCurrentCompositeKeyHash(s0, 0);
                F f0 = s0.getCurrentCompositionLocalMap();
                w w0 = n.materializeModifier(s0, t0);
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
                Updater.set-impl(s0, w0, f1.getSetModifier());
                boolean z = l.INSTANCE.isLargeScreen-0680j_4(((float)configuration0.screenWidthDp));
                w w1 = SizeKt.fillMaxWidth$default(t0, 0.0f, 1, null);
                n0 n01 = W0.rowMeasurePolicy(Arrangement.INSTANCE.getStart(), d0.getTop(), s0, 0);
                int v1 = k.getCurrentCompositeKeyHash(s0, 0);
                F f2 = s0.getCurrentCompositionLocalMap();
                w w2 = n.materializeModifier(s0, w1);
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
                Updater.set-impl(s0, w2, f1.getSetModifier());
                Y0 y00 = Y0.INSTANCE;
                w w3 = X0.weight$default(y00, t0, 1.0f, false, 2, null);
                androidx.compose.ui.layout.A a2 = B.Companion;
                boolean z1 = this.c;
                String s1 = this.d;
                Z.CafeLottieAnimation(w3, this.d, this.c, false, 0, a2.getCrop(), null, 0.0f, s0, 0x30000, 0xD8);
                if(z) {
                    s0.startReplaceGroup(0x649C3EB3);
                    Z.CafeLottieAnimation(X0.weight$default(y00, t0, 1.0f, false, 2, null), s1, z1, false, 0, a2.getCrop(), null, 0.5f, s0, 0xC30000, 88);
                }
                else {
                    s0.startReplaceGroup(0x6467F8DF);
                }
                s0.endReplaceGroup();
                boolean z2 = !j0.B(s0);
                return L.INSTANCE;
            }
            case 1: {
                if((((int)(((Integer)object1))) & 3) == 2 && ((s)(((o)object0))).getSkipping()) {
                    ((s)(((o)object0))).skipToGroupEnd();
                    return L.INSTANCE;
                }
                if(this.c) {
                    ((s)(((o)object0))).startReplaceGroup(0x5341B9A3);
                    s2 = Z.k.stringResource(Z0.OcafeProfileInfoFragment_restricted_table_title, ((s)(((o)object0))), 0);
                    ((s)(((o)object0))).endReplaceGroup();
                }
                else {
                    ((s)(((o)object0))).startReplaceGroup(0x53437B42);
                    ((s)(((o)object0))).endReplaceGroup();
                    s2 = this.d;
                }
                TextKt.Text--4IGK_g(s2, null, 0L, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, null, ((o)object0), 0, 0, 0x1FFFE);
                return L.INSTANCE;
            }
            default: {
                if((((int)(((Integer)object1))) & 3) == 2 && ((s)(((o)object0))).getSkipping()) {
                    ((s)(((o)object0))).skipToGroupEnd();
                    return L.INSTANCE;
                }
                IconKt.Icon-ww6aTOc(Z.g.painterResource((this.c ? S0.ic_44_arrow_up : S0.ic_44_table_create), ((o)object0), 0), this.d, null, 0L, ((o)object0), 0, 12);
                return L.INSTANCE;
            }
        }
    }
}

