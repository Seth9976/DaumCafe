package net.daum.android.cafe.v5.presentation.screen.composable.ocafe;

import U7.a;
import U7.p;
import U7.q;
import androidx.compose.foundation.ImageKt;
import androidx.compose.foundation.layout.Arrangement;
import androidx.compose.foundation.layout.O0;
import androidx.compose.foundation.layout.PaddingKt;
import androidx.compose.foundation.layout.SizeKt;
import androidx.compose.foundation.layout.W0;
import androidx.compose.material3.TextKt;
import androidx.compose.runtime.F;
import androidx.compose.runtime.RecomposeScopeImpl;
import androidx.compose.runtime.Updater;
import androidx.compose.runtime.internal.b;
import androidx.compose.runtime.k;
import androidx.compose.runtime.o;
import androidx.compose.runtime.s;
import androidx.compose.runtime.u1;
import androidx.compose.ui.g;
import androidx.compose.ui.layout.n0;
import androidx.compose.ui.n;
import androidx.compose.ui.node.f;
import androidx.compose.ui.text.i;
import androidx.compose.ui.text.k0;
import com.google.common.base.z;
import kotlin.jvm.internal.A;
import net.daum.android.cafe.S0;
import net.daum.android.cafe.extension.I;
import ud.c;

public abstract class w {
    public static final void OcafeFilterButton(androidx.compose.ui.w w0, String s, String s1, a a0, o o0, int v, int v1) {
        String s2;
        androidx.compose.ui.w w1;
        int v2;
        A.checkNotNullParameter(s, "text");
        A.checkNotNullParameter(a0, "onClick");
        o o1 = ((s)o0).startRestartGroup(0x2A1EAE10);
        if((v1 & 1) == 0) {
            v2 = (v & 6) == 0 ? (((s)o1).changed(w0) ? 4 : 2) | v : v;
        }
        else {
            v2 = v | 6;
        }
        if((v & 0x30) == 0) {
            v2 |= (((s)o1).changed(s) ? 0x20 : 16);
        }
        if((v1 & 4) != 0) {
            v2 |= 0x180;
        }
        else if((v & 0x180) == 0) {
            v2 |= (((s)o1).changed(s1) ? 0x100 : 0x80);
        }
        if((v & 0xC00) == 0) {
            v2 |= (((s)o1).changedInstance(a0) ? 0x800 : 0x400);
        }
        if((v2 & 0x493) != 1170 || !((s)o1).getSkipping()) {
            androidx.compose.ui.w w2 = (v1 & 1) == 0 ? w0 : androidx.compose.ui.w.Companion;
            String s3 = (v1 & 4) == 0 ? s1 : null;
            androidx.compose.ui.w w3 = PaddingKt.padding-VpY3zN4(I.buttonClickable-Vn3bF5k$default(w2, s3, null, a0, 2, null), 10.0f, 3.0f);
            n0 n00 = W0.rowMeasurePolicy(Arrangement.INSTANCE.getStart(), g.Companion.getCenterVertically(), o1, 0x30);
            int v3 = k.getCurrentCompositeKeyHash(o1, 0);
            F f0 = ((s)o1).getCurrentCompositionLocalMap();
            androidx.compose.ui.w w4 = n.materializeModifier(((s)o1), w3);
            f f1 = androidx.compose.ui.node.g.Companion;
            a a1 = f1.getConstructor();
            if(((s)o1).getApplier() == null) {
                k.invalidApplier();
            }
            ((s)o1).startReusableNode();
            if(((s)o1).getInserting()) {
                ((s)o1).createNode(a1);
            }
            else {
                ((s)o1).useNode();
            }
            o o2 = Updater.constructor-impl(((s)o1));
            p p0 = z.e(f1, o2, n00, o2, f0);
            if(((s)o2).getInserting() || !A.areEqual(((s)o2).rememberedValue(), v3)) {
                z.w(v3, ((s)o2), v3, p0);
            }
            Updater.set-impl(((s)o2), w4, f1.getSetModifier());
            TextKt.Text--4IGK_g(s, null, 0L, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, null, ((s)o1), v2 >> 3 & 14, 0, 0x1FFFE);
            androidx.compose.ui.w w5 = SizeKt.size-3ABfNKs(androidx.compose.ui.w.Companion, 18.0f);
            ImageKt.Image(Z.g.painterResource(S0.ico_36_allow_down, ((s)o1), 0), "", w5, null, null, 0.0f, null, ((s)o1), 0x1B0, 120);
            ((s)o1).endNode();
            w1 = w2;
            s2 = s3;
        }
        else {
            ((s)o1).skipToGroupEnd();
            w1 = w0;
            s2 = s1;
        }
        u1 u10 = ((s)o1).endRestartGroup();
        if(u10 != null) {
            ((RecomposeScopeImpl)u10).updateScope(new v(w1, s, s2, a0, v, v1, 0));
        }
    }

    public static final void OcafeResultFilterItem(androidx.compose.ui.w w0, O0 o00, i i0, q q0, o o0, int v, int v1) {
        q q1;
        i i1;
        O0 o01;
        androidx.compose.ui.w w1;
        int v2;
        o o1 = ((s)o0).startRestartGroup(170690006);
        if((v1 & 1) == 0) {
            v2 = (v & 6) == 0 ? (((s)o1).changed(w0) ? 4 : 2) | v : v;
        }
        else {
            v2 = v | 6;
        }
        if((v1 & 2) != 0) {
            v2 |= 0x30;
        }
        else if((v & 0x30) == 0) {
            v2 |= (((s)o1).changed(o00) ? 0x20 : 16);
        }
        if((v1 & 4) != 0) {
            v2 |= 0x180;
        }
        else if((v & 0x180) == 0) {
            v2 |= (((s)o1).changed(i0) ? 0x100 : 0x80);
        }
        if((v1 & 8) != 0) {
            v2 |= 0xC00;
        }
        else if((v & 0xC00) == 0) {
            v2 |= (((s)o1).changedInstance(q0) ? 0x800 : 0x400);
        }
        if((v2 & 0x493) != 1170 || !((s)o1).getSkipping()) {
            androidx.compose.ui.w w2 = (v1 & 1) == 0 ? w0 : androidx.compose.ui.w.Companion;
            O0 o02 = (v1 & 2) == 0 ? o00 : PaddingKt.PaddingValues-a9UjIt4(18.0f, 10.0f, 8.0f, 10.0f);
            q q2 = null;
            i i2 = (v1 & 4) == 0 ? i0 : null;
            if((v1 & 8) == 0) {
                q2 = q0;
            }
            TextKt.ProvideTextStyle(k0.copy-p1EtxEg$default(((k0)((s)o1).consume(TextKt.getLocalTextStyle())), c.INSTANCE.getColors(((s)o1), 6).getType1(((s)o1), 0), ud.f.nonScaledSp(13, ((s)o1), 6), null, null, null, null, null, 0L, null, null, null, 0L, null, null, null, 0, 0, 0L, null, null, null, 0, 0, null, 0xFFFFFC, null), b.rememberComposableLambda(-674057529, true, new net.daum.android.cafe.v5.presentation.screen.composable.common.v(4, w2, o02, i2, q2), ((s)o1), 54), ((s)o1), 0x30);
            w1 = w2;
            o01 = o02;
            q1 = q2;
            i1 = i2;
        }
        else {
            ((s)o1).skipToGroupEnd();
            w1 = w0;
            o01 = o00;
            i1 = i0;
            q1 = q0;
        }
        u1 u10 = ((s)o1).endRestartGroup();
        if(u10 != null) {
            ((RecomposeScopeImpl)u10).updateScope(new Wc.q(w1, o01, i1, q1, v, v1));
        }
    }
}

