package net.daum.android.cafe.v5.presentation.screen.otable.shot;

import U7.l;
import Vc.W;
import android.content.Context;
import androidx.compose.animation.j0;
import androidx.compose.foundation.BackgroundKt;
import androidx.compose.foundation.ImageKt;
import androidx.compose.foundation.layout.Arrangement;
import androidx.compose.foundation.layout.BoxKt;
import androidx.compose.foundation.layout.BoxScopeInstance;
import androidx.compose.foundation.layout.FlowLayoutKt;
import androidx.compose.foundation.layout.PaddingKt;
import androidx.compose.foundation.layout.SizeKt;
import androidx.compose.foundation.layout.W0;
import androidx.compose.material3.SurfaceKt;
import androidx.compose.material3.TextKt;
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
import androidx.compose.ui.platform.AndroidCompositionLocals_androidKt;
import androidx.compose.ui.t;
import androidx.compose.ui.text.font.T;
import androidx.compose.ui.text.input.Y;
import androidx.compose.ui.text.k0;
import androidx.compose.ui.text.style.x;
import androidx.compose.ui.w;
import g0.F;
import java.util.List;
import kotlin.NoWhenBranchMatchedException;
import kotlin.jvm.internal.A;
import net.daum.android.cafe.S0;
import net.daum.android.cafe.Z0;
import net.daum.android.cafe.extension.I;
import net.daum.android.cafe.v5.domain.feature.r;
import net.daum.android.cafe.v5.presentation.model.Shot.Normal;
import net.daum.android.cafe.v5.presentation.model.Shot.User;
import net.daum.android.cafe.v5.presentation.model.Shot;
import net.daum.android.cafe.v5.presentation.model.Shots;
import net.daum.android.cafe.v5.presentation.screen.ocafe.main.composable.z;
import net.daum.android.cafe.v5.presentation.screen.otable.search.composable.j;
import sd.a;
import ud.c;
import ud.i;

public abstract class q {
    public static final void ErrorDesc(h h0, o o0, int v) {
        s s0;
        A.checkNotNullParameter(h0, "errorType");
        o o1 = ((s)o0).startRestartGroup(-2010735027);
        if((((v & 6) == 0 ? (((s)o1).changed(h0) ? 4 : 2) | v : v) & 3) != 2 || !((s)o1).getSkipping()) {
            if(h0 instanceof f) {
                s0 = (s)o1;
                s0.startReplaceGroup(101827271);
                TextKt.Text--4IGK_g(((f)h0).message(((Context)s0.consume(AndroidCompositionLocals_androidKt.getLocalContext()))), null, 0L, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, k0.copy-p1EtxEg$default(((k0)s0.consume(TextKt.getLocalTextStyle())), c.INSTANCE.getColors(s0, 6).getTypeRed(s0, 0), F.getSp(12), null, null, null, null, null, 0L, null, null, null, 0L, null, null, null, 0, 0, 0L, null, null, null, 0, 0, null, 0xFFFFFC, null), s0, 0, 0, 0xFFFE);
            }
            else {
                s0 = (s)o1;
                s0.startReplaceGroup(0x5BFD1B5);
            }
            s0.endReplaceGroup();
        }
        else {
            ((s)o1).skipToGroupEnd();
        }
        u1 u10 = ((s)o1).endRestartGroup();
        if(u10 != null) {
            ((RecomposeScopeImpl)u10).updateScope(new net.daum.android.cafe.v5.presentation.screen.otable.home.latest.o(h0, v, 5));
        }
    }

    public static final void OtableAddShotScreen(Y y0, l l0, a a0, Shots shots0, int v, h h0, boolean z, l l1, l l2, l l3, r r0, l l4, o o0, int v1, int v2) {
        A.checkNotNullParameter(y0, "textValue");
        A.checkNotNullParameter(l0, "onTextValueChanged");
        A.checkNotNullParameter(a0, "searchState");
        A.checkNotNullParameter(shots0, "shots");
        A.checkNotNullParameter(h0, "errorType");
        A.checkNotNullParameter(l1, "onFocusChanged");
        A.checkNotNullParameter(l2, "onShotDeleted");
        A.checkNotNullParameter(l3, "onAddShot");
        A.checkNotNullParameter(r0, "suggestShotQueriesState");
        A.checkNotNullParameter(l4, "onSubmitQuery");
        o o1 = ((s)o0).startRestartGroup(1970756290);
        int v3 = (v1 & 6) == 0 ? (((s)o1).changed(y0) ? 4 : 2) | v1 : v1;
        int v4 = 16;
        if((v1 & 0x30) == 0) {
            v3 |= (((s)o1).changedInstance(l0) ? 0x20 : 16);
        }
        if((v1 & 0x180) == 0) {
            v3 |= (((s)o1).changed(a0) ? 0x100 : 0x80);
        }
        if((v1 & 0xC00) == 0) {
            v3 |= (((s)o1).changedInstance(shots0) ? 0x800 : 0x400);
        }
        if((v1 & 0x6000) == 0) {
            v3 |= (((s)o1).changed(v) ? 0x4000 : 0x2000);
        }
        if((0x30000 & v1) == 0) {
            v3 |= (((s)o1).changed(h0) ? 0x20000 : 0x10000);
        }
        if((0x180000 & v1) == 0) {
            v3 |= (((s)o1).changed(z) ? 0x100000 : 0x80000);
        }
        if((0xC00000 & v1) == 0) {
            v3 |= (((s)o1).changedInstance(l1) ? 0x800000 : 0x400000);
        }
        if((0x6000000 & v1) == 0) {
            v3 |= (((s)o1).changedInstance(l2) ? 0x4000000 : 0x2000000);
        }
        if((0x30000000 & v1) == 0) {
            v3 |= (((s)o1).changedInstance(l3) ? 0x20000000 : 0x10000000);
        }
        int v5 = (v2 & 6) == 0 ? v2 | (((s)o1).changedInstance(r0) ? 4 : 2) : v2;
        if((v2 & 0x30) == 0) {
            if(((s)o1).changedInstance(l4)) {
                v4 = 0x20;
            }
            v5 |= v4;
        }
        if((306783379 & v3) != 306783378 || (v5 & 19) != 18 || !((s)o1).getSkipping()) {
            SurfaceKt.Surface-T9BRK9s(null, null, 0L, 0L, 0.0f, 0.0f, null, b.rememberComposableLambda(-240143907, true, new p(l1, a0, y0, l0, z, r0, l4, shots0, l2, v, l3, h0), o1, 54), o1, 0xC00000, 0x7F);
        }
        else {
            ((s)o1).skipToGroupEnd();
        }
        u1 u10 = ((s)o1).endRestartGroup();
        if(u10 != null) {
            ((RecomposeScopeImpl)u10).updateScope(new z(y0, l0, a0, shots0, v, h0, z, l1, l2, l3, r0, l4, v1, v2));
        }
    }

    public static final void OtableAddShotScreenPreview(o o0, int v) {
        o o1 = ((s)o0).startRestartGroup(0x8DBF03C4);
        if(v != 0 || !((s)o1).getSkipping()) {
            i.CafeTheme(false, false, net.daum.android.cafe.v5.presentation.screen.otable.shot.b.INSTANCE.getLambda$759164227$app_prodRelease(), o1, 0x180, 3);
        }
        else {
            ((s)o1).skipToGroupEnd();
        }
        u1 u10 = ((s)o1).endRestartGroup();
        if(u10 != null) {
            ((RecomposeScopeImpl)u10).updateScope(new Fa.f(v, 18));
        }
    }

    public static final void ShotEmptyLayout(w w0, o o0, int v, int v1) {
        w w1;
        int v2;
        o o1 = ((s)o0).startRestartGroup(0xBA9C9F1A);
        if((v1 & 1) == 0) {
            v2 = (v & 6) == 0 ? (((s)o1).changed(w0) ? 4 : 2) | v : v;
        }
        else {
            v2 = v | 6;
        }
        if((v2 & 3) != 2 || !((s)o1).getSkipping()) {
            w1 = (v1 & 1) == 0 ? w0 : w.Companion;
            w w2 = SizeKt.fillMaxWidth$default(w1, 0.0f, 1, null);
            n0 n00 = androidx.compose.foundation.layout.F.columnMeasurePolicy(Arrangement.INSTANCE.spacedBy-0680j_4(12.0f), g.Companion.getCenterHorizontally(), o1, 54);
            int v3 = k.getCurrentCompositeKeyHash(o1, 0);
            androidx.compose.runtime.F f0 = ((s)o1).getCurrentCompositionLocalMap();
            w w3 = n.materializeModifier(((s)o1), w2);
            androidx.compose.ui.node.f f1 = androidx.compose.ui.node.g.Companion;
            U7.a a0 = f1.getConstructor();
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
            U7.p p0 = com.google.common.base.z.e(f1, o2, n00, o2, f0);
            if(((s)o2).getInserting() || !A.areEqual(((s)o2).rememberedValue(), v3)) {
                com.google.common.base.z.w(v3, ((s)o2), v3, p0);
            }
            Updater.set-impl(((s)o2), w3, f1.getSetModifier());
            w w4 = SizeKt.size-3ABfNKs(w.Companion, 55.0f);
            ImageKt.Image(Z.g.painterResource(S0.write_55, ((s)o1), 0), "", w4, null, null, 0.0f, null, ((s)o1), 0x1B0, 120);
            String s = Z.k.stringResource(Z0.OtableShotAddFragment_empty_shots, ((s)o1), 0);
            int v4 = x.Companion.getCenter-e0LSkKk();
            T t0 = T.Companion.getW400();
            TextKt.Text--4IGK_g(s, null, c.INSTANCE.getColors(((s)o1), 6).getType3(((s)o1), 0), F.getSp(13), null, t0, null, 0L, null, x.box-impl(v4), 0L, 0, false, 0, 0, null, null, ((s)o1), 0x30C00, 0, 0x1FDD2);
            ((s)o1).endNode();
        }
        else {
            ((s)o1).skipToGroupEnd();
            w1 = w0;
        }
        u1 u10 = ((s)o1).endRestartGroup();
        if(u10 != null) {
            ((RecomposeScopeImpl)u10).updateScope(new net.daum.android.cafe.v5.presentation.screen.composable.cafe.a(w1, v, v1, 5));
        }
    }

    public static final void ShotItem(w w0, Shot shot0, l l0, o o0, int v, int v1) {
        long v4;
        w w1;
        int v2;
        A.checkNotNullParameter(shot0, "shotItem");
        A.checkNotNullParameter(l0, "onDeletedShot");
        o o1 = ((s)o0).startRestartGroup(-1323014119);
        if((v1 & 1) == 0) {
            v2 = (v & 6) == 0 ? (((s)o1).changed(w0) ? 4 : 2) | v : v;
        }
        else {
            v2 = v | 6;
        }
        if((v & 0x30) == 0) {
            v2 |= (((s)o1).changed(shot0) ? 0x20 : 16);
        }
        if((v & 0x180) == 0) {
            v2 |= (((s)o1).changedInstance(l0) ? 0x100 : 0x80);
        }
        if((v2 & 0x93) == 0x92 && ((s)o1).getSkipping()) {
            ((s)o1).skipToGroupEnd();
            w1 = w0;
            goto label_77;
        }
        w w2 = (v1 & 1) == 0 ? w0 : w.Companion;
        w w3 = PaddingKt.padding-qDBjuR0$default(w2, 0.0f, 0.0f, 4.5f, 10.0f, 3, null);
        d d0 = g.Companion;
        n0 n00 = BoxKt.maybeCachedBoxMeasurePolicy(d0.getTopStart(), false);
        int v3 = k.getCurrentCompositeKeyHash(o1, 0);
        s s0 = (s)o1;
        androidx.compose.runtime.F f0 = s0.getCurrentCompositionLocalMap();
        w w4 = n.materializeModifier(s0, w3);
        androidx.compose.ui.node.f f1 = androidx.compose.ui.node.g.Companion;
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
        U7.p p0 = com.google.common.base.z.e(f1, s0, n00, s0, f0);
        if(s0.getInserting() || !A.areEqual(s0.rememberedValue(), v3)) {
            com.google.common.base.z.w(v3, s0, v3, p0);
        }
        Updater.set-impl(s0, w4, f1.getSetModifier());
        BoxScopeInstance boxScopeInstance0 = BoxScopeInstance.INSTANCE;
        t t0 = w.Companion;
        w w5 = SizeKt.wrapContentWidth$default(androidx.compose.ui.draw.f.clip(SizeKt.height-3ABfNKs(t0, 34.0f), B.k.RoundedCornerShape(B.d.CornerSize-0680j_4(57.0f))), null, false, 3, null);
        boolean z1 = false;
        if(shot0 instanceof Normal) {
            z1 = true;
            s0.startReplaceGroup(-1718959303);
            v4 = c.INSTANCE.getColors(s0, 6).getBgShot(s0, 0);
            s0.endReplaceGroup();
        }
        else if(shot0 instanceof User) {
            z1 = true;
            s0.startReplaceGroup(0x998ACABD);
            v4 = c.INSTANCE.getColors(s0, 6).getBgAddShot8(s0, 0);
            s0.endReplaceGroup();
        }
        if(z1) {
            w w6 = boxScopeInstance0.align(PaddingKt.padding-qDBjuR0$default(BackgroundKt.background-bw27NRU$default(w5, v4, null, 2, null), 14.0f, 0.0f, 10.0f, 0.0f, 10, null), d0.getCenter());
            n0 n01 = W0.rowMeasurePolicy(Arrangement.INSTANCE.getStart(), d0.getCenterVertically(), s0, 0x30);
            int v5 = k.getCurrentCompositeKeyHash(s0, 0);
            androidx.compose.runtime.F f2 = s0.getCurrentCompositionLocalMap();
            w w7 = n.materializeModifier(s0, w6);
            U7.a a1 = f1.getConstructor();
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
            U7.p p1 = com.google.common.base.z.e(f1, s0, n01, s0, f2);
            if(s0.getInserting() || !A.areEqual(s0.rememberedValue(), v5)) {
                com.google.common.base.z.w(v5, s0, v5, p1);
            }
            Updater.set-impl(s0, w7, f1.getSetModifier());
            TextKt.Text--4IGK_g(shot0.getName(), null, c.INSTANCE.getColors(s0, 6).getType1(s0, 0), F.getSp(14), null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, null, s0, 0xC00, 0, 0x1FFF2);
            Object object0 = s0.rememberedValue();
            if((((v2 & 0x380) == 0x100 ? 1 : 0) | ((v2 & 0x70) == 0x20 ? 1 : 0)) != 0 || object0 == o.Companion.getEmpty()) {
                object0 = new j(2, l0, shot0);
                s0.updateRememberedValue(object0);
            }
            w w8 = I.noRippleClickable-XHw0xAI$default(t0, null, null, null, ((U7.a)object0), 7, null);
            ImageKt.Image(Z.g.painterResource(S0.ico_36_delete_g, s0, 0), "", w8, null, null, 0.0f, null, s0, 0x30, 120);
            boolean z = !j0.B(s0);
            w1 = w2;
        label_77:
            u1 u10 = ((s)o1).endRestartGroup();
            if(u10 != null) {
                ((RecomposeScopeImpl)u10).updateScope(new hd.s(v, w1, v1, shot0, 12, l0));
            }
            return;
        }
        s0.startReplaceGroup(0x998ABAB4);
        s0.endReplaceGroup();
        throw new NoWhenBranchMatchedException();
    }

    public static final void ShotItemFlowLayout(w w0, Shots shots0, l l0, String s, o o0, int v, int v1) {
        w w1;
        s s1;
        int v2;
        A.checkNotNullParameter(shots0, "shots");
        A.checkNotNullParameter(l0, "onDeletedShot");
        A.checkNotNullParameter(s, "label");
        o o1 = ((s)o0).startRestartGroup(0x4032A01);
        if((v1 & 1) == 0) {
            v2 = (v & 6) == 0 ? (((s)o1).changed(w0) ? 4 : 2) | v : v;
        }
        else {
            v2 = v | 6;
        }
        if((v & 0x30) == 0) {
            v2 |= (((s)o1).changedInstance(shots0) ? 0x20 : 16);
        }
        if((v & 0x180) == 0) {
            v2 |= (((s)o1).changedInstance(l0) ? 0x100 : 0x80);
        }
        if((v & 0xC00) == 0) {
            v2 |= (((s)o1).changed(s) ? 0x800 : 0x400);
        }
        if((v2 & 0x493) != 1170 || !((s)o1).getSkipping()) {
            w w2 = (v1 & 1) == 0 ? w0 : w.Companion;
            w w3 = PaddingKt.padding-qDBjuR0$default(SizeKt.fillMaxWidth$default(w2, 0.0f, 1, null), 17.0f, 12.0f, 13.0f, 0.0f, 8, null);
            Arrangement arrangement0 = Arrangement.INSTANCE;
            n0 n00 = androidx.compose.foundation.layout.F.columnMeasurePolicy(arrangement0.spacedBy-0680j_4(24.0f), g.Companion.getStart(), o1, 6);
            int v3 = k.getCurrentCompositeKeyHash(o1, 0);
            androidx.compose.runtime.F f0 = ((s)o1).getCurrentCompositionLocalMap();
            w w4 = n.materializeModifier(((s)o1), w3);
            androidx.compose.ui.node.f f1 = androidx.compose.ui.node.g.Companion;
            U7.a a0 = f1.getConstructor();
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
            U7.p p0 = com.google.common.base.z.e(f1, o2, n00, o2, f0);
            if(((s)o2).getInserting() || !A.areEqual(((s)o2).rememberedValue(), v3)) {
                com.google.common.base.z.w(v3, ((s)o2), v3, p0);
            }
            Updater.set-impl(((s)o2), w4, f1.getSetModifier());
            TextKt.Text--4IGK_g(s, null, c.INSTANCE.getColors(((s)o1), 6).getType1(((s)o1), 0), 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, null, ((s)o1), v2 >> 9 & 14, 0, 0x1FFFA);
            List list0 = shots0.all();
            if(list0.isEmpty()) {
                s1 = (s)o1;
                s1.startReplaceGroup(877811054);
                q.ShotEmptyLayout(PaddingKt.padding-qDBjuR0$default(SizeKt.fillMaxHeight$default(w.Companion, 0.0f, 1, null), 0.0f, 85.0f, 0.0f, 0.0f, 13, null), s1, 6, 0);
                s1.endReplaceGroup();
                w1 = w2;
            }
            else {
                s1 = (s)o1;
                s1.startReplaceGroup(0x34550B6B);
                w1 = w2;
                FlowLayoutKt.FlowRow(SizeKt.fillMaxWidth$default(w1, 0.0f, 1, null), arrangement0.getStart(), null, 0, 0, null, b.rememberComposableLambda(-1924782046, true, new W(11, list0, l0), s1, 54), s1, 0x180030, 60);
                s1.endReplaceGroup();
            }
            s1.endNode();
        }
        else {
            ((s)o1).skipToGroupEnd();
            w1 = w0;
        }
        u1 u10 = ((s)o1).endRestartGroup();
        if(u10 != null) {
            ((RecomposeScopeImpl)u10).updateScope(new Wc.q(w1, shots0, l0, s, v, v1, 15));
        }
    }
}

