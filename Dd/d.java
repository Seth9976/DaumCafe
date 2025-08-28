package dd;

import Fa.F;
import Fa.M;
import U7.a;
import U7.l;
import U7.p;
import Vc.t0;
import android.content.Context;
import androidx.compose.foundation.ImageKt;
import androidx.compose.foundation.layout.Arrangement;
import androidx.compose.foundation.layout.PaddingKt;
import androidx.compose.foundation.layout.SizeKt;
import androidx.compose.foundation.layout.W0;
import androidx.compose.foundation.layout.Y0;
import androidx.compose.material3.TextKt;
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
import androidx.compose.ui.platform.AndroidCompositionLocals_androidKt;
import androidx.compose.ui.semantics.q;
import androidx.compose.ui.t;
import androidx.compose.ui.text.style.Q;
import androidx.compose.ui.w;
import java.time.OffsetDateTime;
import kotlin.jvm.internal.A;
import net.daum.android.cafe.S0;
import net.daum.android.cafe.Z0;
import net.daum.android.cafe.extension.I;
import net.daum.android.cafe.util.z;
import net.daum.android.cafe.v5.presentation.model.TableRestrictionStatus;
import net.daum.android.cafe.v5.presentation.screen.composable.common.K;
import net.daum.android.cafe.v5.presentation.screen.composable.ocafe.D;

public abstract class d {
    public static final void OcafeProfileTableListItem(w w0, String s, String s1, String s2, int v, OffsetDateTime offsetDateTime0, TableRestrictionStatus tableRestrictionStatus0, boolean z, a a0, o o0, int v1, int v2) {
        String s3;
        androidx.compose.runtime.internal.a a3;
        A.checkNotNullParameter(w0, "modifier");
        A.checkNotNullParameter(s, "tableImage");
        A.checkNotNullParameter(s1, "tableName");
        A.checkNotNullParameter(offsetDateTime0, "date");
        A.checkNotNullParameter(tableRestrictionStatus0, "restrictionStatus");
        A.checkNotNullParameter(a0, "onClickTable");
        o o1 = ((s)o0).startRestartGroup(0xA42FE80C);
        int v3 = (v1 & 6) == 0 ? (((s)o1).changed(w0) ? 4 : 2) | v1 : v1;
        if((v1 & 0x30) == 0) {
            v3 |= (((s)o1).changed(s) ? 0x20 : 16);
        }
        if((v1 & 0x180) == 0) {
            v3 |= (((s)o1).changed(s1) ? 0x100 : 0x80);
        }
        if((v2 & 8) != 0) {
            v3 |= 0xC00;
        }
        else if((v1 & 0xC00) == 0) {
            v3 |= (((s)o1).changed(s2) ? 0x800 : 0x400);
        }
        if((v1 & 0x6000) == 0) {
            v3 |= (((s)o1).changed(v) ? 0x4000 : 0x2000);
        }
        if((0x30000 & v1) == 0) {
            v3 |= (((s)o1).changedInstance(offsetDateTime0) ? 0x20000 : 0x10000);
        }
        if((0x180000 & v1) == 0) {
            v3 |= (((0x200000 & v1) == 0 ? ((s)o1).changed(tableRestrictionStatus0) : ((s)o1).changedInstance(tableRestrictionStatus0)) ? 0x100000 : 0x80000);
        }
        if((0xC00000 & v1) == 0) {
            v3 |= (((s)o1).changed(z) ? 0x800000 : 0x400000);
        }
        if((0x6000000 & v1) == 0) {
            v3 |= (((s)o1).changedInstance(a0) ? 0x4000000 : 0x2000000);
        }
        if((0x2492493 & v3) != 0x2492492 || !((s)o1).getSkipping()) {
            String s4 = (v2 & 8) == 0 ? s2 : null;
            Object object0 = ((s)o1).consume(AndroidCompositionLocals_androidKt.getLocalContext());
            boolean z1 = tableRestrictionStatus0.isRestricted();
            boolean z2 = tableRestrictionStatus0.isTableRestricted();
            String s5 = z.getDecimalFormatString(v);
            t t0 = w.Companion;
            Object object1 = ((s)o1).rememberedValue();
            if((v3 & 0xE000000) == 0x4000000 || object1 == o.Companion.getEmpty()) {
                object1 = new F(a0, 8);
                ((s)o1).updateRememberedValue(object1);
            }
            w w1 = I.buttonClickable-Vn3bF5k$default(t0, null, null, ((a)object1), 3, null).then(w0);
            androidx.compose.runtime.internal.a a1 = b.rememberComposableLambda(1080104645, true, new dd.a(z1, s), ((s)o1), 54);
            androidx.compose.runtime.internal.a a2 = b.rememberComposableLambda(-468072977, true, new t0(1, s1, z1), ((s)o1), 54);
            if(s4 == null) {
                ((s)o1).startReplaceGroup(0xA2FFDC98);
                ((s)o1).endReplaceGroup();
                a3 = null;
            }
            else {
                ((s)o1).startReplaceGroup(0xA2FFDC99);
                androidx.compose.runtime.internal.a a4 = b.rememberComposableLambda(1942935077, true, new Fa.t(s4, 2), ((s)o1), 54);
                ((s)o1).endReplaceGroup();
                a3 = a4;
            }
            D.OcafeTableListItem(w1, null, a1, a2, a3, b.rememberComposableLambda(0xE311FC71, true, new dd.b(z2, s5, ((Context)object0), offsetDateTime0, z), ((s)o1), 54), ((s)o1), 200064, 2);
            s3 = s4;
        }
        else {
            ((s)o1).skipToGroupEnd();
            s3 = s2;
        }
        u1 u10 = ((s)o1).endRestartGroup();
        if(u10 != null) {
            ((RecomposeScopeImpl)u10).updateScope(new c(w0, s, s1, s3, v, offsetDateTime0, tableRestrictionStatus0, z, a0, v1, v2));
        }
    }

    public static final void OcafeTextWithDate(w w0, String s, String s1, String s2, String s3, boolean z, o o0, int v, int v1) {
        boolean z1;
        String s7;
        String s6;
        String s5;
        w w2;
        String s11;
        s s10;
        String s4;
        w w1;
        int v2;
        A.checkNotNullParameter(s3, "date");
        o o1 = ((s)o0).startRestartGroup(0x264FC989);
        if((v1 & 1) != 0) {
            v2 = v | 6;
            w1 = w0;
        }
        else if((v & 6) == 0) {
            w1 = w0;
            v2 = (((s)o1).changed(w1) ? 4 : 2) | v;
        }
        else {
            w1 = w0;
            v2 = v;
        }
        if((v1 & 2) != 0) {
            v2 |= 0x30;
        }
        else if((v & 0x30) == 0) {
            v2 |= (((s)o1).changed(s) ? 0x20 : 16);
        }
        if((v1 & 4) != 0) {
            v2 |= 0x180;
        }
        else if((v & 0x180) == 0) {
            v2 |= (((s)o1).changed(s1) ? 0x100 : 0x80);
        }
        if((v1 & 8) != 0) {
            v2 |= 0xC00;
            s4 = s2;
        }
        else if((v & 0xC00) == 0) {
            s4 = s2;
            v2 |= (((s)o1).changed(s4) ? 0x800 : 0x400);
        }
        else {
            s4 = s2;
        }
        if((v & 0x6000) == 0) {
            v2 |= (((s)o1).changed(s3) ? 0x4000 : 0x2000);
        }
        if((v1 & 0x20) != 0) {
            v2 |= 0x30000;
        }
        else if((0x30000 & v) == 0) {
            v2 |= (((s)o1).changed(z) ? 0x20000 : 0x10000);
        }
        if((74899 & v2) != 74898 || !((s)o1).getSkipping()) {
            if((v1 & 1) != 0) {
                w1 = w.Companion;
            }
            String s8 = (v1 & 2) == 0 ? s : null;
            String s9 = (v1 & 4) == 0 ? s1 : null;
            if((v1 & 8) != 0) {
                s4 = null;
            }
            boolean z2 = (v1 & 0x20) == 0 ? z : false;
            n0 n00 = W0.rowMeasurePolicy(Arrangement.INSTANCE.getStart(), g.Companion.getCenterVertically(), o1, 0x30);
            int v3 = k.getCurrentCompositeKeyHash(o1, 0);
            androidx.compose.runtime.F f0 = ((s)o1).getCurrentCompositionLocalMap();
            w w3 = n.materializeModifier(((s)o1), w1);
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
            Updater.set-impl(((s)o2), w3, f1.getSetModifier());
            Y0 y00 = Y0.INSTANCE;
            if(s8 == null) {
                ((s)o1).startReplaceGroup(0x8A442673);
            }
            else {
                ((s)o1).startReplaceGroup(0x8A442674);
                TextKt.Text--4IGK_g(s8, y00.weight(w.Companion, 1.0f, false), 0L, 0L, null, null, null, 0L, null, null, 0L, Q.Companion.getEllipsis-gIe3tQ8(), false, 1, 0, null, null, ((s)o1), 0, 0xC30, 0x1D7FC);
                K.CafeSimpleTextDivider-Dt02yhY(14.0f, null, 0L, ((s)o1), 6, 6);
            }
            ((s)o1).endReplaceGroup();
            TextKt.Text--4IGK_g(s3, null, 0L, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, null, ((s)o1), v2 >> 12 & 14, 0, 0x1FFFE);
            if(z2) {
                s10 = (s)o1;
                s10.startReplaceGroup(0x8A48C416);
                w w4 = SizeKt.size-3ABfNKs(PaddingKt.padding-qDBjuR0$default(w.Companion, 3.0f, 0.0f, 0.0f, 0.0f, 14, null), 10.0f);
                ImageKt.Image(Z.g.painterResource(S0.badge_56_new, s10, 0), Z.k.stringResource(Z0.acc_new, s10, 0), w4, null, null, 0.0f, null, s10, 0x180, 120);
            }
            else {
                s10 = (s)o1;
                s10.startReplaceGroup(0x8A087A1D);
            }
            s10.endReplaceGroup();
            if(s9 == null) {
                s10.startReplaceGroup(0x8A4D98B1);
                s10.endReplaceGroup();
                s11 = s4;
            }
            else {
                s10.startReplaceGroup(0x8A4D98B2);
                K.CafeSimpleTextDivider-Dt02yhY(14.0f, null, 0L, s10, 6, 6);
                t t0 = w.Companion;
                Object object0 = s10.rememberedValue();
                if((v2 & 0x1C00) == 0x800 || object0 == o.Companion.getEmpty()) {
                    s11 = s4;
                    object0 = new M(s11, 5);
                    s10.updateRememberedValue(object0);
                }
                else {
                    s11 = s4;
                }
                TextKt.Text--4IGK_g(s9, q.semantics$default(t0, false, ((l)object0), 1, null), 0L, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, null, s10, 0, 0, 0x1FFFC);
                s10.endReplaceGroup();
            }
            s10.endNode();
            s7 = s11;
            s5 = s8;
            s6 = s9;
            z1 = z2;
            w2 = w1;
        }
        else {
            ((s)o1).skipToGroupEnd();
            w2 = w1;
            s5 = s;
            s6 = s1;
            s7 = s4;
            z1 = z;
        }
        u1 u10 = ((s)o1).endRestartGroup();
        if(u10 != null) {
            ((RecomposeScopeImpl)u10).updateScope(new Xc.a(w2, s5, s6, s7, s3, z1, v, v1, 1));
        }
    }
}

