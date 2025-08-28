package kd;

import Aa.b;
import U7.p;
import Wc.c;
import androidx.compose.foundation.layout.BoxKt;
import androidx.compose.foundation.layout.SizeKt;
import androidx.compose.runtime.F;
import androidx.compose.runtime.N1;
import androidx.compose.runtime.RecomposeScopeImpl;
import androidx.compose.runtime.Updater;
import androidx.compose.runtime.a2;
import androidx.compose.runtime.k;
import androidx.compose.runtime.o;
import androidx.compose.runtime.s;
import androidx.compose.runtime.u1;
import androidx.compose.ui.g;
import androidx.compose.ui.layout.n0;
import androidx.compose.ui.n;
import androidx.compose.ui.node.f;
import androidx.compose.ui.w;
import com.google.common.base.z;
import java.util.List;
import kotlin.jvm.internal.A;
import net.daum.android.cafe.Z0;

public abstract class a {
    public static final void OtableFilteredPostItem(w w0, List list0, String s, boolean z, U7.a a0, U7.a a1, p p0, o o0, int v, int v1) {
        w w1;
        w w5;
        w w4;
        int v2;
        A.checkNotNullParameter(s, "profileId");
        A.checkNotNullParameter(a0, "onUnblock");
        A.checkNotNullParameter(a1, "onPeekBlind");
        A.checkNotNullParameter(p0, "itemContent");
        o o1 = ((s)o0).startRestartGroup(0x977D45BD);
        if((v1 & 1) == 0) {
            v2 = (v & 6) == 0 ? (((s)o1).changed(w0) ? 4 : 2) | v : v;
        }
        else {
            v2 = v | 6;
        }
        if((v & 0x30) == 0) {
            v2 |= (((s)o1).changedInstance(list0) ? 0x20 : 16);
        }
        if((v & 0x180) == 0) {
            v2 |= (((s)o1).changed(s) ? 0x100 : 0x80);
        }
        if((v & 0xC00) == 0) {
            v2 |= (((s)o1).changed(z) ? 0x800 : 0x400);
        }
        if((v & 0x6000) == 0) {
            v2 |= (((s)o1).changedInstance(a0) ? 0x4000 : 0x2000);
        }
        if((0x30000 & v) == 0) {
            v2 |= (((s)o1).changedInstance(a1) ? 0x20000 : 0x10000);
        }
        if((0x180000 & v) == 0) {
            v2 |= (((s)o1).changedInstance(p0) ? 0x100000 : 0x80000);
        }
        if((0x92493 & v2) != 0x92492 || !((s)o1).getSkipping()) {
            w w2 = (v1 & 1) == 0 ? w0 : w.Companion;
            s s1 = (s)o1;
            boolean z1 = s1.changed(list0);
            Object object0 = s1.rememberedValue();
            if(z1 || object0 == o.Companion.getEmpty()) {
                object0 = N1.derivedStateOf(new b(23, list0, s));
                s1.updateRememberedValue(object0);
            }
            n0 n00 = BoxKt.maybeCachedBoxMeasurePolicy(g.Companion.getTopStart(), false);
            int v3 = k.getCurrentCompositeKeyHash(s1, 0);
            F f0 = s1.getCurrentCompositionLocalMap();
            w w3 = n.materializeModifier(s1, w2);
            f f1 = androidx.compose.ui.node.g.Companion;
            U7.a a2 = f1.getConstructor();
            if(s1.getApplier() == null) {
                k.invalidApplier();
            }
            s1.startReusableNode();
            if(s1.getInserting()) {
                s1.createNode(a2);
            }
            else {
                s1.useNode();
            }
            p p1 = z.e(f1, s1, n00, s1, f0);
            if(s1.getInserting()) {
                w4 = w2;
                z.w(v3, s1, v3, p1);
            }
            else {
                w4 = w2;
                if(!A.areEqual(s1.rememberedValue(), v3)) {
                    z.w(v3, s1, v3, p1);
                }
            }
            Updater.set-impl(s1, w3, f1.getSetModifier());
            if(((Boolean)((a2)object0).getValue()).booleanValue()) {
                s1.startReplaceGroup(0xCC3F1E56);
                w5 = w4;
                net.daum.android.cafe.v5.presentation.screen.composable.ocafe.A.OcafeTableCommentBlindItem(SizeKt.fillMaxWidth$default(w.Companion, 0.0f, 1, null), Z.k.stringResource(Z0.OtableHomeFragment_written_by_blocked_user, s1, 0), Z.k.stringResource(Z0.OtableCommentsActivity_blind_delete, s1, 0), a0, s1, v2 >> 3 & 0x1C00 | 6, 0);
            }
            else {
                w5 = w4;
                if(z) {
                    s1.startReplaceGroup(0xCC44FBE6);
                    net.daum.android.cafe.v5.presentation.screen.composable.ocafe.A.OcafeTableCommentBlindItem(SizeKt.fillMaxWidth$default(w.Companion, 0.0f, 1, null), Z.k.stringResource(Z0.OtableHomeFragment_blinded_post, s1, 0), Z.k.stringResource(Z0.see_original_post_underlined, s1, 0), a1, s1, v2 >> 6 & 0x1C00 | 6, 0);
                }
                else {
                    s1.startReplaceGroup(0x92FA2430);
                    p0.invoke(s1, ((int)(v2 >> 18 & 14)));
                }
            }
            s1.endReplaceGroup();
            s1.endNode();
            w1 = w5;
        }
        else {
            ((s)o1).skipToGroupEnd();
            w1 = w0;
        }
        u1 u10 = ((s)o1).endRestartGroup();
        if(u10 != null) {
            ((RecomposeScopeImpl)u10).updateScope(new c(w1, list0, s, z, a0, a1, p0, v, v1));
        }
    }
}

