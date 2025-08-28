package net.daum.android.cafe.v5.presentation.screen.composable.ocafe;

import U7.a;
import U7.p;
import android.content.Context;
import androidx.compose.animation.j0;
import androidx.compose.foundation.ImageKt;
import androidx.compose.foundation.layout.Arrangement;
import androidx.compose.foundation.layout.SizeKt;
import androidx.compose.foundation.layout.W0;
import androidx.compose.foundation.layout.Y0;
import androidx.compose.foundation.layout.i1;
import androidx.compose.material3.TextKt;
import androidx.compose.runtime.F;
import androidx.compose.runtime.RecomposeScopeImpl;
import androidx.compose.runtime.Updater;
import androidx.compose.runtime.internal.b;
import androidx.compose.runtime.k;
import androidx.compose.runtime.o;
import androidx.compose.runtime.s;
import androidx.compose.runtime.u1;
import androidx.compose.ui.d;
import androidx.compose.ui.g;
import androidx.compose.ui.layout.n0;
import androidx.compose.ui.n;
import androidx.compose.ui.node.f;
import androidx.compose.ui.platform.AndroidCompositionLocals_androidKt;
import androidx.compose.ui.text.k0;
import androidx.compose.ui.text.style.Q;
import androidx.compose.ui.w;
import com.google.common.base.z;
import java.time.OffsetDateTime;
import kotlin.jvm.internal.A;
import net.daum.android.cafe.S0;
import net.daum.android.cafe.v5.presentation.model.TableType;
import net.daum.android.cafe.v5.presentation.screen.composable.common.e;
import ud.c;

public abstract class t {
    public static final void OcafePostAuthorAndDate-8V94_ZQ(w w0, long v, String s, OffsetDateTime offsetDateTime0, boolean z, o o0, int v1, int v2) {
        boolean z1;
        long v6;
        w w1;
        w w2;
        boolean z2;
        long v7;
        int v5;
        long v4;
        int v3;
        A.checkNotNullParameter(s, "author");
        A.checkNotNullParameter(offsetDateTime0, "date");
        o o1 = ((s)o0).startRestartGroup(0x98C4B7C1);
        if((v2 & 1) == 0) {
            v3 = (v1 & 6) == 0 ? (((s)o1).changed(w0) ? 4 : 2) | v1 : v1;
        }
        else {
            v3 = v1 | 6;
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
            v3 |= (((s)o1).changed(s) ? 0x100 : 0x80);
        }
        if((v1 & 0xC00) == 0) {
            v3 |= (((s)o1).changedInstance(offsetDateTime0) ? 0x800 : 0x400);
        }
        if((v2 & 16) != 0) {
            v3 |= 0x6000;
        }
        else if((v1 & 0x6000) == 0) {
            v3 |= (((s)o1).changed(z) ? 0x4000 : 0x2000);
        }
        if((v3 & 9363) != 9362 || !((s)o1).getSkipping()) {
            ((s)o1).startDefaults();
            if((v1 & 1) == 0 || ((s)o1).getDefaultsInvalid()) {
                w w3 = (v2 & 1) == 0 ? w0 : w.Companion;
                if((v2 & 2) != 0) {
                    v4 = c.INSTANCE.getColors(((s)o1), 6).getType3(((s)o1), 0);
                }
                if((v2 & 16) == 0) {
                    v7 = v4;
                    z2 = z;
                    w2 = w3;
                }
                else {
                    w2 = w3;
                    v7 = v4;
                    z2 = false;
                }
            }
            else {
                ((s)o1).skipToGroupEnd();
                v7 = v4;
                z2 = z;
                w2 = w0;
            }
            ((s)o1).endDefaults();
            Object object0 = ((s)o1).consume(AndroidCompositionLocals_androidKt.getLocalContext());
            n0 n00 = W0.rowMeasurePolicy(Arrangement.INSTANCE.getStart(), g.Companion.getCenterVertically(), ((s)o1), 0x30);
            int v8 = k.getCurrentCompositeKeyHash(((s)o1), 0);
            F f0 = ((s)o1).getCurrentCompositionLocalMap();
            w w4 = n.materializeModifier(((s)o1), w2);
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
            if(((s)o2).getInserting() || !A.areEqual(((s)o2).rememberedValue(), v8)) {
                z.w(v8, ((s)o2), v8, p0);
            }
            Updater.set-impl(((s)o2), w4, f1.getSetModifier());
            TextKt.ProvideTextStyle(k0.copy-p1EtxEg$default(((k0)((s)o1).consume(TextKt.getLocalTextStyle())), 0L, g0.F.getSp(12), null, null, null, null, null, 0L, null, null, null, 0L, null, null, null, 0, 0, 0L, null, null, null, 0, 0, null, 0xFFFFFD, null), b.rememberComposableLambda(0x6E71DB56, true, new r(Y0.INSTANCE, s, v7, ((Context)object0), offsetDateTime0, z2), ((s)o1), 54), ((s)o1), 0x30);
            ((s)o1).endNode();
            w1 = w2;
            v6 = v7;
            z1 = z2;
        }
        else {
            ((s)o1).skipToGroupEnd();
            w1 = w0;
            v6 = v4;
            z1 = z;
        }
        u1 u10 = ((s)o1).endRestartGroup();
        if(u10 != null) {
            ((RecomposeScopeImpl)u10).updateScope(new net.daum.android.cafe.v5.presentation.screen.composable.common.n0(w1, v6, s, offsetDateTime0, z1, v1, v2));
        }
    }

    public static final void OcafePostTitle-gF0flNs(w w0, androidx.compose.foundation.layout.s s0, String s1, long v, String s2, String s3, OffsetDateTime offsetDateTime0, TableType tableType0, boolean z, o o0, int v1, int v2) {
        boolean z1;
        TableType tableType1;
        long v4;
        androidx.compose.foundation.layout.s s4;
        w w1;
        w w5;
        androidx.compose.foundation.layout.s s8;
        int v9;
        f f2;
        androidx.compose.foundation.layout.s s6;
        int v6;
        long v5;
        boolean z2;
        TableType tableType2;
        w w2;
        long v7;
        int v3;
        A.checkNotNullParameter(s1, "title");
        A.checkNotNullParameter(s2, "image");
        A.checkNotNullParameter(s3, "author");
        A.checkNotNullParameter(offsetDateTime0, "date");
        o o1 = ((s)o0).startRestartGroup(0x8FEBCCF7);
        if((v2 & 1) == 0) {
            v3 = (v1 & 6) == 0 ? (((s)o1).changed(w0) ? 4 : 2) | v1 : v1;
        }
        else {
            v3 = v1 | 6;
        }
        if((v2 & 2) != 0) {
            v3 |= 0x30;
        }
        else if((v1 & 0x30) == 0) {
            v3 |= (((s)o1).changed(s0) ? 0x20 : 16);
        }
        if((v1 & 0x180) == 0) {
            v3 |= (((s)o1).changed(s1) ? 0x100 : 0x80);
        }
        if((v1 & 0xC00) == 0) {
            v3 |= ((v2 & 8) != 0 || !((s)o1).changed(v) ? 0x400 : 0x800);
        }
        if((v1 & 0x6000) == 0) {
            v3 |= (((s)o1).changed(s2) ? 0x4000 : 0x2000);
        }
        if((0x30000 & v1) == 0) {
            v3 |= (((s)o1).changed(s3) ? 0x20000 : 0x10000);
        }
        if((0x180000 & v1) == 0) {
            v3 |= (((s)o1).changedInstance(offsetDateTime0) ? 0x100000 : 0x80000);
        }
        if((v2 & 0x80) != 0) {
            v3 |= 0xC00000;
        }
        else if((v1 & 0xC00000) == 0) {
            v3 |= (((s)o1).changed((tableType0 == null ? -1 : tableType0.ordinal())) ? 0x800000 : 0x400000);
        }
        if((v2 & 0x100) != 0) {
            v3 |= 0x6000000;
        }
        else if((0x6000000 & v1) == 0) {
            v3 |= (((s)o1).changed(z) ? 0x4000000 : 0x2000000);
        }
        if((0x2492493 & v3) != 0x2492492 || !((s)o1).getSkipping()) {
            s s5 = (s)o1;
            s5.startDefaults();
            if((v1 & 1) == 0 || s5.getDefaultsInvalid()) {
                w w3 = (v2 & 1) == 0 ? w0 : w.Companion;
                androidx.compose.foundation.layout.s s7 = (v2 & 2) == 0 ? s0 : Arrangement.INSTANCE.spacedBy-0680j_4(11.0f);
                if((v2 & 8) == 0) {
                    v7 = v;
                }
                else {
                    v7 = c.INSTANCE.getColors(s5, 6).getType1(s5, 0);
                    v3 &= 0xFFFFE3FF;
                }
                TableType tableType3 = (v2 & 0x80) == 0 ? tableType0 : TableType.Public;
                if((v2 & 0x100) == 0) {
                    z2 = z;
                    w2 = w3;
                }
                else {
                    w2 = w3;
                    z2 = false;
                }
                s6 = s7;
                tableType2 = tableType3;
                v5 = v7;
                v6 = v3;
            }
            else {
                s5.skipToGroupEnd();
                if((v2 & 8) != 0) {
                    v3 &= 0xFFFFE3FF;
                }
                w2 = w0;
                tableType2 = tableType0;
                z2 = z;
                v5 = v;
                v6 = v3;
                s6 = s0;
            }
            s5.endDefaults();
            d d0 = g.Companion;
            n0 n00 = W0.rowMeasurePolicy(s6, d0.getCenterVertically(), s5, (v6 & 14 | 0x180 | v6 & 0x70) >> 3 & 14 | 0x30);
            int v8 = k.getCurrentCompositeKeyHash(s5, 0);
            F f0 = s5.getCurrentCompositionLocalMap();
            w w4 = n.materializeModifier(s5, w2);
            f f1 = androidx.compose.ui.node.g.Companion;
            a a0 = f1.getConstructor();
            if(s5.getApplier() == null) {
                k.invalidApplier();
            }
            s5.startReusableNode();
            if(s5.getInserting()) {
                s5.createNode(a0);
            }
            else {
                s5.useNode();
            }
            p p0 = z.e(f1, s5, n00, s5, f0);
            if(s5.getInserting() || !A.areEqual(s5.rememberedValue(), v8)) {
                z.w(v8, s5, v8, p0);
            }
            Updater.set-impl(s5, w4, f1.getSetModifier());
            if(s2.length() > 0) {
                s5.startReplaceGroup(-2009870619);
                f2 = f1;
                v9 = v6;
                s8 = s6;
                w5 = w2;
                e.CafeCircleAsyncImage(SizeKt.size-3ABfNKs(w.Companion, 40.0f), s2, S0.img_placeholder_table_oval_40_40, false, "", null, e.getDefaultImageBorder(s5, 0), s5, v6 >> 9 & 0x70 | 0x6006, 40);
            }
            else {
                f2 = f1;
                v9 = v6;
                s8 = s6;
                w5 = w2;
                s5.startReplaceGroup(-2011717041);
            }
            s5.endReplaceGroup();
            androidx.compose.ui.t t0 = w.Companion;
            Arrangement arrangement0 = Arrangement.INSTANCE;
            n0 n01 = androidx.compose.foundation.layout.F.columnMeasurePolicy(arrangement0.getTop(), d0.getStart(), s5, 0);
            int v10 = k.getCurrentCompositeKeyHash(s5, 0);
            F f3 = s5.getCurrentCompositionLocalMap();
            w w6 = n.materializeModifier(s5, t0);
            a a1 = f2.getConstructor();
            if(s5.getApplier() == null) {
                k.invalidApplier();
            }
            s5.startReusableNode();
            if(s5.getInserting()) {
                s5.createNode(a1);
            }
            else {
                s5.useNode();
            }
            p p1 = z.e(f2, s5, n01, s5, f3);
            if(s5.getInserting() || !A.areEqual(s5.rememberedValue(), v10)) {
                z.w(v10, s5, v10, p1);
            }
            Updater.set-impl(s5, w6, f2.getSetModifier());
            n0 n02 = W0.rowMeasurePolicy(arrangement0.getStart(), d0.getCenterVertically(), s5, 0x30);
            int v11 = k.getCurrentCompositeKeyHash(s5, 0);
            F f4 = s5.getCurrentCompositionLocalMap();
            w w7 = n.materializeModifier(s5, t0);
            a a2 = f2.getConstructor();
            if(s5.getApplier() == null) {
                k.invalidApplier();
            }
            s5.startReusableNode();
            if(s5.getInserting()) {
                s5.createNode(a2);
            }
            else {
                s5.useNode();
            }
            p p2 = z.e(f2, s5, n02, s5, f4);
            if(s5.getInserting() || !A.areEqual(s5.rememberedValue(), v11)) {
                z.w(v11, s5, v11, p2);
            }
            Updater.set-impl(s5, w7, f2.getSetModifier());
            if(net.daum.android.cafe.v5.presentation.screen.composable.ocafe.s.$EnumSwitchMapping$0[tableType2.ordinal()] == 1) {
                s5.startReplaceGroup(2090484485);
                t.a(S0.ic_badge_certified_16_16, s5, 0);
            }
            else {
                s5.startReplaceGroup(2090609415);
            }
            s5.endReplaceGroup();
            TextKt.Text--4IGK_g(s1, SizeKt.fillMaxWidth$default(t0, 0.0f, 1, null), v5, g0.F.getSp(14), null, null, null, 0L, null, null, 0L, Q.Companion.getEllipsis-gIe3tQ8(), false, 1, 0, null, null, s5, v9 >> 6 & 14 | 0xC30 | v9 >> 3 & 0x380, 0xC30, 0x1D7F0);
            s5.endNode();
            t.OcafePostAuthorAndDate-8V94_ZQ(SizeKt.fillMaxWidth$default(t0, 0.0f, 1, null), 0L, s3, offsetDateTime0, z2, s5, v9 >> 9 & 0x1C00 | (v9 >> 9 & 0x380 | 6) | v9 >> 12 & 0xE000, 2);
            boolean z3 = !j0.B(s5);
            v4 = v5;
            tableType1 = tableType2;
            z1 = z2;
            s4 = s8;
            w1 = w5;
        }
        else {
            ((s)o1).skipToGroupEnd();
            w1 = w0;
            s4 = s0;
            v4 = v;
            tableType1 = tableType0;
            z1 = z;
        }
        u1 u10 = ((s)o1).endRestartGroup();
        if(u10 != null) {
            ((RecomposeScopeImpl)u10).updateScope(new q(w1, s4, s1, v4, s2, s3, offsetDateTime0, tableType1, z1, v1, v2));
        }
    }

    public static final void a(int v, o o0, int v1) {
        o o1 = ((s)o0).startRestartGroup(1304938110);
        int v2 = (v1 & 6) == 0 ? (((s)o1).changed(v) ? 4 : 2) | v1 : v1;
        if((v2 & 3) != 2 || !((s)o1).getSkipping()) {
            w w0 = SizeKt.size-3ABfNKs(w.Companion, 16.0f);
            ImageKt.Image(Z.g.painterResource(v, o1, v2 & 14), null, w0, null, null, 0.0f, null, o1, 0x1B0, 120);
            i1.Spacer(SizeKt.size-3ABfNKs(w.Companion, 2.0f), o1, 6);
        }
        else {
            ((s)o1).skipToGroupEnd();
        }
        u1 u10 = ((s)o1).endRestartGroup();
        if(u10 != null) {
            ((RecomposeScopeImpl)u10).updateScope(new Wc.s(v, v1, 3));
        }
    }
}

