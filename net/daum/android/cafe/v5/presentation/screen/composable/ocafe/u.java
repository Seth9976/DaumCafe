package net.daum.android.cafe.v5.presentation.screen.composable.ocafe;

import U7.a;
import U7.p;
import androidx.compose.foundation.ImageKt;
import androidx.compose.foundation.layout.Arrangement;
import androidx.compose.foundation.layout.PaddingKt;
import androidx.compose.foundation.layout.W0;
import androidx.compose.foundation.layout.Y0;
import androidx.compose.material3.TextKt;
import androidx.compose.runtime.F;
import androidx.compose.runtime.RecomposeScopeImpl;
import androidx.compose.runtime.Updater;
import androidx.compose.runtime.k;
import androidx.compose.runtime.o;
import androidx.compose.runtime.s;
import androidx.compose.runtime.u1;
import androidx.compose.ui.g;
import androidx.compose.ui.layout.n0;
import androidx.compose.ui.n;
import androidx.compose.ui.node.f;
import androidx.compose.ui.t;
import androidx.compose.ui.text.k0;
import androidx.compose.ui.text.style.Q;
import androidx.compose.ui.w;
import com.google.common.base.z;
import java.util.List;
import kotlin.collections.h0;
import kotlin.jvm.internal.A;
import net.daum.android.cafe.S0;
import ud.c;

public abstract class u {
    public static final void OcafeProfileInfoItem-sW7UJKQ(w w0, long v, k0 k00, List list0, o o0, int v1, int v2) {
        int v6;
        k0 k01;
        int v5;
        long v4;
        w w1;
        int v3;
        A.checkNotNullParameter(list0, "items");
        o o1 = ((s)o0).startRestartGroup(0x8DC0EF84);
        if((v2 & 1) != 0) {
            v3 = v1 | 6;
            w1 = w0;
        }
        else if((v1 & 6) == 0) {
            w1 = w0;
            v3 = (((s)o1).changed(w1) ? 4 : 2) | v1;
        }
        else {
            w1 = w0;
            v3 = v1;
        }
        if((v1 & 0x30) == 0) {
            if((v2 & 2) == 0) {
                v4 = v;
                v5 = ((s)o1).changed(v4) ? 0x20 : 16;
            }
            else {
                v4 = v;
                v5 = 16;
            }
            v3 |= v5;
        }
        else {
            v4 = v;
        }
        if((v1 & 0x180) == 0) {
            if((v2 & 4) == 0) {
                k01 = k00;
                v6 = ((s)o1).changed(k01) ? 0x100 : 0x80;
            }
            else {
                k01 = k00;
                v6 = 0x80;
            }
            v3 |= v6;
        }
        else {
            k01 = k00;
        }
        if((v1 & 0xC00) == 0) {
            v3 |= (((s)o1).changedInstance(list0) ? 0x800 : 0x400);
        }
        if((v3 & 0x493) != 1170 || !((s)o1).getSkipping()) {
            s s0 = (s)o1;
            s0.startDefaults();
            if((v1 & 1) == 0 || s0.getDefaultsInvalid()) {
                if((v2 & 1) != 0) {
                    w1 = w.Companion;
                }
                if((v2 & 2) != 0) {
                    v4 = c.INSTANCE.getColors(s0, 6).getType3(s0, 0);
                    v3 &= 0xFFFFFF8F;
                }
                if((v2 & 4) != 0) {
                    v3 &= -897;
                    k01 = c.INSTANCE.getTypography(s0, 6).getBody5();
                }
            }
            else {
                s0.skipToGroupEnd();
                if((v2 & 2) != 0) {
                    v3 &= 0xFFFFFF8F;
                }
                if((v2 & 4) != 0) {
                    v3 &= -897;
                }
            }
            s0.endDefaults();
            n0 n00 = W0.rowMeasurePolicy(Arrangement.INSTANCE.getStart(), g.Companion.getCenterVertically(), s0, 0x30);
            int v7 = k.getCurrentCompositeKeyHash(s0, 0);
            F f0 = s0.getCurrentCompositionLocalMap();
            w w2 = n.materializeModifier(s0, w1);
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
            if(s0.getInserting() || !A.areEqual(s0.rememberedValue(), v7)) {
                z.w(v7, s0, v7, p0);
            }
            Updater.set-impl(s0, w2, f1.getSetModifier());
            Y0 y00 = Y0.INSTANCE;
            s0.startReplaceGroup(0x8682AFE4);
            int v8 = 0;
            for(Object object0: list0) {
                if(v8 < 0) {
                    h0.throwIndexOverflow();
                }
                t t0 = w.Companion;
                TextKt.Text--4IGK_g(((String)object0), y00.alignByBaseline(t0), v4, 0L, null, null, null, 0L, null, null, 0L, Q.Companion.getEllipsis-gIe3tQ8(), false, 1, 0, null, k01, s0, v3 << 3 & 0x380, v3 << 12 & 0x380000 | 0xC30, 0xD7F8);
                if(v8 < list0.size() - 1) {
                    s0.startReplaceGroup(0x44D5FA37);
                    w w3 = PaddingKt.padding-VpY3zN4$default(t0, 4.0f, 0.0f, 2, null);
                    ImageKt.Image(Z.g.painterResource(S0.ic_2_gray_dot, s0, 0), "", w3, null, null, 0.0f, null, s0, 0x1B0, 120);
                }
                else {
                    s0.startReplaceGroup(0x44C02C28);
                }
                s0.endReplaceGroup();
                ++v8;
            }
            boolean z = !z.B(s0);
        }
        else {
            ((s)o1).skipToGroupEnd();
        }
        u1 u10 = ((s)o1).endRestartGroup();
        if(u10 != null) {
            ((RecomposeScopeImpl)u10).updateScope(new Wc.p(w1, v4, k01, list0, v1, v2));
        }
    }
}

