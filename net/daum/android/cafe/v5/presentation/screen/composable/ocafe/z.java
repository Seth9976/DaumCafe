package net.daum.android.cafe.v5.presentation.screen.composable.ocafe;

import U7.a;
import U7.p;
import androidx.compose.foundation.layout.BoxKt;
import androidx.compose.foundation.layout.O0;
import androidx.compose.foundation.layout.PaddingKt;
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
import androidx.compose.ui.text.i;
import androidx.compose.ui.w;
import kotlin.jvm.internal.A;
import ud.c;

public abstract class z {
    public static final void OcafeSortingItem(w w0, O0 o00, i i0, o o0, int v, int v1) {
        O0 o01;
        w w1;
        int v2;
        A.checkNotNullParameter(i0, "text");
        o o1 = ((s)o0).startRestartGroup(0x814A8BF9);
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
        if((v & 0x180) == 0) {
            v2 |= (((s)o1).changed(i0) ? 0x100 : 0x80);
        }
        if((v2 & 0x93) != 0x92 || !((s)o1).getSkipping()) {
            w w2 = (v1 & 1) == 0 ? w0 : w.Companion;
            O0 o02 = (v1 & 2) == 0 ? o00 : PaddingKt.PaddingValues-a9UjIt4(18.0f, 11.0f, 18.0f, 13.0f);
            w w3 = PaddingKt.padding(w2, o02);
            n0 n00 = BoxKt.maybeCachedBoxMeasurePolicy(g.Companion.getTopStart(), false);
            int v3 = k.getCurrentCompositeKeyHash(o1, 0);
            F f0 = ((s)o1).getCurrentCompositionLocalMap();
            w w4 = n.materializeModifier(((s)o1), w3);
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
            p p0 = com.google.common.base.z.e(f1, o2, n00, o2, f0);
            if(((s)o2).getInserting() || !A.areEqual(((s)o2).rememberedValue(), v3)) {
                com.google.common.base.z.w(v3, ((s)o2), v3, p0);
            }
            Updater.set-impl(((s)o2), w4, f1.getSetModifier());
            TextKt.Text-IbK3jfQ(i0, null, c.INSTANCE.getColors(((s)o1), 6).getType1(((s)o1), 0), ud.f.nonScaledSp(13, ((s)o1), 6), null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, null, null, ((s)o1), v2 >> 6 & 14, 0, 0x3FFF2);
            ((s)o1).endNode();
            o01 = o02;
            w1 = w2;
        }
        else {
            ((s)o1).skipToGroupEnd();
            w1 = w0;
            o01 = o00;
        }
        u1 u10 = ((s)o1).endRestartGroup();
        if(u10 != null) {
            ((RecomposeScopeImpl)u10).updateScope(new hd.s(v, w1, v1, o01, 7, i0));
        }
    }
}

