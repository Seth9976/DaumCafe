package net.daum.android.cafe.v5.presentation.screen.composable.ocafe;

import Fa.N;
import U7.a;
import U7.p;
import androidx.compose.foundation.layout.Arrangement;
import androidx.compose.foundation.layout.F;
import androidx.compose.foundation.layout.SizeKt;
import androidx.compose.material3.TextKt;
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
import androidx.compose.ui.text.i;
import androidx.compose.ui.text.style.Q;
import androidx.compose.ui.w;
import com.google.common.base.z;
import kotlin.jvm.internal.A;
import kotlin.text.T;
import net.daum.android.cafe.v5.presentation.screen.composable.common.A0;
import ud.c;

public abstract class j {
    public static final void OcafePostContent(w w0, i i0, i i1, boolean z, int v, o o0, int v1, int v2) {
        w w1;
        s s1;
        s s0;
        int v5;
        w w4;
        int v3;
        A.checkNotNullParameter(i1, "content");
        o o1 = ((s)o0).startRestartGroup(0x156CEC2A);
        if((v2 & 1) == 0) {
            v3 = (v1 & 6) == 0 ? (((s)o1).changed(w0) ? 4 : 2) | v1 : v1;
        }
        else {
            v3 = v1 | 6;
        }
        if((v1 & 0x30) == 0) {
            v3 |= (((s)o1).changed(i0) ? 0x20 : 16);
        }
        if((v1 & 0x180) == 0) {
            v3 |= (((s)o1).changed(i1) ? 0x100 : 0x80);
        }
        if((v1 & 0xC00) == 0) {
            v3 |= (((s)o1).changed(z) ? 0x800 : 0x400);
        }
        if((v1 & 0x6000) == 0) {
            v3 |= (((s)o1).changed(v) ? 0x4000 : 0x2000);
        }
        if((v3 & 9363) != 9362 || !((s)o1).getSkipping()) {
            w w2 = (v2 & 1) == 0 ? w0 : w.Companion;
            n0 n00 = F.columnMeasurePolicy(Arrangement.INSTANCE.spacedBy-0680j_4(8.0f), g.Companion.getStart(), o1, 6);
            int v4 = k.getCurrentCompositeKeyHash(o1, 0);
            androidx.compose.runtime.F f0 = ((s)o1).getCurrentCompositionLocalMap();
            w w3 = n.materializeModifier(((s)o1), w2);
            f f1 = androidx.compose.ui.node.g.Companion;
            a a0 = f1.getConstructor();
            if(((s)o1).getApplier() == null) {
                k.invalidApplier();
            }
            ((s)o1).startReusableNode();
            if(((s)o1).getInserting()) {
                ((s)o1).createNode(a0);
            }
            else {
                ((s)o1).useNode();
            }
            o o2 = Updater.constructor-impl(((s)o1));
            p p0 = z.e(f1, o2, n00, o2, f0);
            if(((s)o2).getInserting() || !A.areEqual(((s)o2).rememberedValue(), v4)) {
                z.w(v4, ((s)o2), v4, p0);
            }
            Updater.set-impl(((s)o2), w3, f1.getSetModifier());
            if(i0 == null) {
                s0 = (s)o1;
                w4 = w2;
                v5 = v3;
                s0.startReplaceGroup(0x7F82BE02);
                s0.endReplaceGroup();
            }
            else {
                ((s)o1).startReplaceGroup(0x7F989564);
                w4 = w2;
                v5 = v3;
                TextKt.Text-IbK3jfQ(i0, SizeKt.fillMaxWidth$default(w.Companion, 0.0f, 1, null), c.INSTANCE.getColors(((s)o1), 6).getType1(((s)o1), 0), g0.F.getSp(16), null, null, null, 0L, null, null, 0L, Q.Companion.getEllipsis-gIe3tQ8(), false, 2, 0, null, null, null, ((s)o1), v3 >> 3 & 14 | 0xC30, 0xC30, 0x3D7F0);
                ((s)o1).endReplaceGroup();
                s0 = (s)o1;
            }
            if(T.isBlank(i1)) {
                s1 = s0;
                s1.startReplaceGroup(0x7F82BE02);
                s1.endReplaceGroup();
            }
            else {
                s0.startReplaceGroup(0x7F9D7334);
                A0.CafeShowMoreTextFixed-Y8mpdm0(i1, SizeKt.fillMaxWidth$default(w.Companion, 0.0f, 1, null), c.INSTANCE.getColors(s0, 6).getType3(s0, 0), g0.F.getSp(13), null, null, null, 0L, null, 0L, v, false, null, null, z, s0, v5 >> 6 & 14 | 0xC30, v5 >> 12 & 14 | 0xE000 & v5 << 3, 0x3BF0);
                s0.endReplaceGroup();
                s1 = s0;
            }
            s1.endNode();
            w1 = w4;
        }
        else {
            ((s)o1).skipToGroupEnd();
            w1 = w0;
        }
        u1 u10 = ((s)o1).endRestartGroup();
        if(u10 != null) {
            ((RecomposeScopeImpl)u10).updateScope(new N(w1, i0, i1, z, v, v1, v2, 2));
        }
    }

    public static final void OcafePostContent(w w0, String s, String s1, boolean z, int v, o o0, int v1, int v2) {
        w w1;
        int v3;
        A.checkNotNullParameter(s1, "content");
        o o1 = ((s)o0).startRestartGroup(0x91073190);
        if((v2 & 1) == 0) {
            v3 = (v1 & 6) == 0 ? (((s)o1).changed(w0) ? 4 : 2) | v1 : v1;
        }
        else {
            v3 = v1 | 6;
        }
        if((v1 & 0x30) == 0) {
            v3 |= (((s)o1).changed(s) ? 0x20 : 16);
        }
        if((v1 & 0x180) == 0) {
            v3 |= (((s)o1).changed(s1) ? 0x100 : 0x80);
        }
        if((v1 & 0xC00) == 0) {
            v3 |= (((s)o1).changed(z) ? 0x800 : 0x400);
        }
        if((v1 & 0x6000) == 0) {
            v3 |= (((s)o1).changed(v) ? 0x4000 : 0x2000);
        }
        if((v3 & 9363) != 9362 || !((s)o1).getSkipping()) {
            w w2 = (v2 & 1) == 0 ? w0 : w.Companion;
            j.OcafePostContent(w2, (s == null ? null : new i(s, null, null, 6, null)), new i(s1, null, null, 6, null), z, v, o1, 0xFC0E & v3, 0);
            w1 = w2;
        }
        else {
            ((s)o1).skipToGroupEnd();
            w1 = w0;
        }
        u1 u10 = ((s)o1).endRestartGroup();
        if(u10 != null) {
            ((RecomposeScopeImpl)u10).updateScope(new N(w1, s, s1, z, v, v1, v2, 3));
        }
    }
}

