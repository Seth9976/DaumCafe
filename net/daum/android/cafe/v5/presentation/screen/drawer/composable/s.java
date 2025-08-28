package net.daum.android.cafe.v5.presentation.screen.drawer.composable;

import U7.l;
import U7.p;
import Z.g;
import Z.k;
import android.content.Context;
import androidx.compose.animation.j0;
import androidx.compose.foundation.BackgroundKt;
import androidx.compose.foundation.ImageKt;
import androidx.compose.foundation.layout.Arrangement;
import androidx.compose.foundation.layout.BoxKt;
import androidx.compose.foundation.layout.BoxScopeInstance;
import androidx.compose.foundation.layout.PaddingKt;
import androidx.compose.foundation.layout.SizeKt;
import androidx.compose.foundation.layout.W0;
import androidx.compose.foundation.layout.X0;
import androidx.compose.foundation.layout.Y0;
import androidx.compose.material3.TextKt;
import androidx.compose.runtime.F;
import androidx.compose.runtime.RecomposeScopeImpl;
import androidx.compose.runtime.Updater;
import androidx.compose.runtime.o;
import androidx.compose.runtime.u1;
import androidx.compose.ui.d;
import androidx.compose.ui.layout.n0;
import androidx.compose.ui.n;
import androidx.compose.ui.node.f;
import androidx.compose.ui.platform.AndroidCompositionLocals_androidKt;
import androidx.compose.ui.semantics.q;
import androidx.compose.ui.t;
import androidx.compose.ui.text.i;
import androidx.compose.ui.text.k0;
import androidx.compose.ui.text.style.Q;
import androidx.compose.ui.w;
import com.google.common.base.z;
import java.util.List;
import kotlin.NoWhenBranchMatchedException;
import kotlin.collections.h0;
import kotlin.collections.s0;
import kotlin.jvm.internal.A;
import net.daum.android.cafe.S0;
import net.daum.android.cafe.Z0;
import net.daum.android.cafe.favorite.FavoriteState.Favorite.Subscribed;
import net.daum.android.cafe.favorite.FavoriteState.Favorite.UnSubscribed;
import net.daum.android.cafe.favorite.FavoriteState.None;
import net.daum.android.cafe.favorite.FavoriteState;
import net.daum.android.cafe.v5.presentation.model.KeywordMatchInfoKt;
import net.daum.android.cafe.v5.presentation.model.SideMenuTableInfo;
import net.daum.android.cafe.v5.presentation.screen.composable.cafe.CafeFavoriteKt;
import net.daum.android.cafe.v5.presentation.screen.composable.cafe.a;
import net.daum.android.cafe.v5.presentation.screen.composable.common.I;
import net.daum.android.cafe.v5.presentation.screen.composable.common.e;
import ud.c;

public abstract class s {
    public static final void NewBadge(w w0, o o0, int v, int v1) {
        w w1;
        int v2;
        o o1 = ((androidx.compose.runtime.s)o0).startRestartGroup(-80652778);
        if((v1 & 1) == 0) {
            v2 = (v & 6) == 0 ? (((androidx.compose.runtime.s)o1).changed(w0) ? 4 : 2) | v : v;
        }
        else {
            v2 = v | 6;
        }
        if((v2 & 3) != 2 || !((androidx.compose.runtime.s)o1).getSkipping()) {
            w1 = (v1 & 1) == 0 ? w0 : w.Companion;
            String s = k.stringResource(Z0.acc_new, o1, 0);
            w w2 = SizeKt.size-3ABfNKs(w1, 10.0f);
            boolean z = ((androidx.compose.runtime.s)o1).changed(s);
            Object object0 = ((androidx.compose.runtime.s)o1).rememberedValue();
            if(z || object0 == o.Companion.getEmpty()) {
                object0 = new net.daum.android.cafe.v5.presentation.screen.drawer.composable.k(s, 1);
                ((androidx.compose.runtime.s)o1).updateRememberedValue(object0);
            }
            w w3 = q.semantics$default(w2, false, ((l)object0), 1, null);
            ImageKt.Image(g.painterResource(S0.badge_10_new, ((androidx.compose.runtime.s)o1), 0), null, w3, null, null, 0.0f, null, ((androidx.compose.runtime.s)o1), 0x30, 120);
        }
        else {
            ((androidx.compose.runtime.s)o1).skipToGroupEnd();
            w1 = w0;
        }
        u1 u10 = ((androidx.compose.runtime.s)o1).endRestartGroup();
        if(u10 != null) {
            ((RecomposeScopeImpl)u10).updateScope(new a(w1, v, v1, 2));
        }
    }

    public static final void SideMenuCircleImage(w w0, Object object0, o o0, int v, int v1) {
        w w1;
        int v2;
        o o1 = ((androidx.compose.runtime.s)o0).startRestartGroup(1910873408);
        if((v1 & 1) == 0) {
            v2 = (v & 6) == 0 ? v | (((androidx.compose.runtime.s)o1).changed(w0) ? 4 : 2) : v;
        }
        else {
            v2 = v | 6;
        }
        if((v & 0x30) == 0) {
            v2 |= (((androidx.compose.runtime.s)o1).changedInstance(object0) ? 0x20 : 16);
        }
        if((v2 & 19) != 18 || !((androidx.compose.runtime.s)o1).getSkipping()) {
            w w2 = (v1 & 1) == 0 ? w0 : w.Companion;
            w w3 = SizeKt.size-3ABfNKs(w2, 26.0f);
            n0 n00 = BoxKt.maybeCachedBoxMeasurePolicy(androidx.compose.ui.g.Companion.getTopStart(), false);
            int v3 = androidx.compose.runtime.k.getCurrentCompositeKeyHash(o1, 0);
            F f0 = ((androidx.compose.runtime.s)o1).getCurrentCompositionLocalMap();
            w w4 = n.materializeModifier(((androidx.compose.runtime.s)o1), w3);
            f f1 = androidx.compose.ui.node.g.Companion;
            U7.a a0 = f1.getConstructor();
            if(((androidx.compose.runtime.s)o1).getApplier() == null) {
                androidx.compose.runtime.k.invalidApplier();
            }
            ((androidx.compose.runtime.s)o1).startReusableNode();
            if(((androidx.compose.runtime.s)o1).getInserting()) {
                ((androidx.compose.runtime.s)o1).createNode(a0);
            }
            else {
                ((androidx.compose.runtime.s)o1).useNode();
            }
            o o2 = Updater.constructor-impl(((androidx.compose.runtime.s)o1));
            p p0 = z.e(f1, o2, n00, o2, f0);
            if(((androidx.compose.runtime.s)o2).getInserting() || !A.areEqual(((androidx.compose.runtime.s)o2).rememberedValue(), v3)) {
                z.w(v3, ((androidx.compose.runtime.s)o2), v3, p0);
            }
            Updater.set-impl(((androidx.compose.runtime.s)o2), w4, f1.getSetModifier());
            int v4 = S0.img_placeholder_table_oval_26_26;
            e.CafeCircleAsyncImage(SizeKt.fillMaxSize$default(w.Companion, 0.0f, 1, null), object0, v4, false, null, null, e.getDefaultImageBorder(((androidx.compose.runtime.s)o1), 0), ((androidx.compose.runtime.s)o1), v2 & 0x70 | 0x6006, 40);
            ((androidx.compose.runtime.s)o1).endNode();
            w1 = w2;
        }
        else {
            ((androidx.compose.runtime.s)o1).skipToGroupEnd();
            w1 = w0;
        }
        u1 u10 = ((androidx.compose.runtime.s)o1).endRestartGroup();
        if(u10 != null) {
            ((RecomposeScopeImpl)u10).updateScope(new Fa.k(w1, object0, v, v1, 11));
        }
    }

    public static final void SideMenuTableItem(w w0, SideMenuTableInfo sideMenuTableInfo0, boolean z, l l0, p p0, p p1, o o0, int v, int v1) {
        i i0;
        p p9;
        int v9;
        w w6;
        c c1;
        int v8;
        l l3;
        int v7;
        int v6;
        p p5;
        l l2;
        p p4;
        w w1;
        p p3;
        p p2;
        l l1;
        int v2;
        A.checkNotNullParameter(sideMenuTableInfo0, "table");
        o o1 = ((androidx.compose.runtime.s)o0).startRestartGroup(0x75D8B0A9);
        if((v1 & 1) == 0) {
            v2 = (v & 6) == 0 ? (((androidx.compose.runtime.s)o1).changed(w0) ? 4 : 2) | v : v;
        }
        else {
            v2 = v | 6;
        }
        if((v & 0x30) == 0) {
            v2 |= (((v & 0x40) == 0 ? ((androidx.compose.runtime.s)o1).changed(sideMenuTableInfo0) : ((androidx.compose.runtime.s)o1).changedInstance(sideMenuTableInfo0)) ? 0x20 : 16);
        }
        if((v & 0x180) == 0) {
            v2 |= (((androidx.compose.runtime.s)o1).changed(z) ? 0x100 : 0x80);
        }
        if((v1 & 8) != 0) {
            v2 |= 0xC00;
            l1 = l0;
        }
        else if((v & 0xC00) == 0) {
            l1 = l0;
            v2 |= (((androidx.compose.runtime.s)o1).changedInstance(l1) ? 0x800 : 0x400);
        }
        else {
            l1 = l0;
        }
        if((v1 & 16) != 0) {
            v2 |= 0x6000;
            p2 = p0;
        }
        else if((v & 0x6000) == 0) {
            p2 = p0;
            v2 |= (((androidx.compose.runtime.s)o1).changedInstance(p2) ? 0x4000 : 0x2000);
        }
        else {
            p2 = p0;
        }
        if((v1 & 0x20) != 0) {
            v2 |= 0x30000;
            p3 = p1;
        }
        else if((v & 0x30000) == 0) {
            p3 = p1;
            v2 |= (((androidx.compose.runtime.s)o1).changedInstance(p3) ? 0x20000 : 0x10000);
        }
        else {
            p3 = p1;
        }
        if((74899 & v2) == 74898 && ((androidx.compose.runtime.s)o1).getSkipping()) {
            ((androidx.compose.runtime.s)o1).skipToGroupEnd();
            w1 = w0;
            p4 = p2;
            l2 = l1;
            goto label_237;
        }
        w w2 = (v1 & 1) == 0 ? w0 : w.Companion;
        if((v1 & 8) != 0) {
            Object object0 = ((androidx.compose.runtime.s)o1).rememberedValue();
            if(object0 == o.Companion.getEmpty()) {
                object0 = new I(14);
                ((androidx.compose.runtime.s)o1).updateRememberedValue(object0);
            }
            l1 = (l)object0;
        }
        if((v1 & 16) != 0) {
            Object object1 = ((androidx.compose.runtime.s)o1).rememberedValue();
            if(object1 == o.Companion.getEmpty()) {
                object1 = new net.daum.android.cafe.appwidget.popular.a(25);
                ((androidx.compose.runtime.s)o1).updateRememberedValue(object1);
            }
            p2 = (p)object1;
        }
        if((v1 & 0x20) == 0) {
            p5 = p3;
        }
        else {
            Object object2 = ((androidx.compose.runtime.s)o1).rememberedValue();
            if(object2 == o.Companion.getEmpty()) {
                object2 = new net.daum.android.cafe.appwidget.popular.a(26);
                ((androidx.compose.runtime.s)o1).updateRememberedValue(object2);
            }
            p5 = (p)object2;
        }
        androidx.compose.runtime.s s0 = (androidx.compose.runtime.s)o1;
        Object object3 = s0.consume(AndroidCompositionLocals_androidKt.getLocalContext());
        List list0 = h0.mutableListOf(new String[]{sideMenuTableInfo0.getName()});
        if(sideMenuTableInfo0.isExistNewPost()) {
            s0.startReplaceGroup(0x1C827AB1);
            list0.add(k.stringResource(Z0.acc_new, s0, 0));
        }
        else {
            s0.startReplaceGroup(1936387028);
        }
        s0.endReplaceGroup();
        FavoriteState favoriteState0 = sideMenuTableInfo0.getFavoriteState();
        if(A.areEqual(favoriteState0, Subscribed.INSTANCE)) {
            s0.startReplaceGroup(478318052);
            list0.add(k.stringResource(Z0.acc_is_subscribe_on, s0, 0));
            s0.endReplaceGroup();
            goto label_90;
        }
        boolean z4 = false;
        if(A.areEqual(favoriteState0, UnSubscribed.INSTANCE)) {
            z4 = true;
            s0.startReplaceGroup(478321603);
            list0.add(k.stringResource(Z0.acc_is_favorite_on, s0, 0));
            s0.endReplaceGroup();
        }
        else if(A.areEqual(favoriteState0, None.INSTANCE)) {
            z4 = true;
            s0.startReplaceGroup(0x73D21BF2);
            s0.endReplaceGroup();
        }
        if(z4) {
        label_90:
            String s1 = s0.joinToString$default(list0, ",", null, null, 0, null, null, 62, null);
            w w3 = SizeKt.fillMaxWidth$default(w2, 0.0f, 1, null);
            c c0 = c.INSTANCE;
            w w4 = BackgroundKt.background-bw27NRU$default(w3, c0.getColors(s0, 6).getBg1White(s0, 0), null, 2, null);
            int v3 = (v2 & 0x70) == 0x20 || (v2 & 0x40) != 0 && s0.changedInstance(sideMenuTableInfo0) ? 1 : 0;
            Object object4 = s0.rememberedValue();
            if((((v2 & 0x1C00) == 0x800 ? 1 : 0) | v3) != 0 || object4 == o.Companion.getEmpty()) {
                object4 = new r(l1, sideMenuTableInfo0, 0);
                s0.updateRememberedValue(object4);
            }
            int v4 = v2 >> 3 & 14;
            w w5 = PaddingKt.padding-VpY3zN4(net.daum.android.cafe.extension.I.buttonClickable-Vn3bF5k$default(w4, null, null, ((U7.a)object4), 3, null), 16.0f, 6.0f);
            boolean z1 = s0.changed(s1);
            boolean z2 = s0.changedInstance(((Context)object3));
            int v5 = (v2 & 0x70) == 0x20 || (v2 & 0x40) != 0 && s0.changedInstance(sideMenuTableInfo0) ? 1 : 0;
            Object object5 = s0.rememberedValue();
            if((((v2 & 0x1C00) == 0x800 ? 1 : 0) | (z1 | z2) | v5 | ((v2 & 0xE000) == 0x4000 ? 1 : 0) | ((v2 & 0x70000) == 0x20000 ? 1 : 0)) != 0 || object5 == o.Companion.getEmpty()) {
                v6 = v2;
                l3 = l1;
                v8 = v4;
                v9 = v2 & 0x70000;
                v7 = v2 & 0xE000;
                c1 = c0;
                w6 = w2;
                net.daum.android.cafe.activity.myfeed.subscribe.g g0 = new net.daum.android.cafe.activity.myfeed.subscribe.g(s1, ((Context)object3), sideMenuTableInfo0, l1, p2, p5, 3);
                s0.updateRememberedValue(g0);
                object5 = g0;
            }
            else {
                v6 = v2;
                v7 = v2 & 0xE000;
                l3 = l1;
                v8 = v4;
                c1 = c0;
                w6 = w2;
                v9 = v2 & 0x70000;
            }
            w w7 = q.clearAndSetSemantics(w5, ((l)object5));
            d d0 = androidx.compose.ui.g.Companion;
            n0 n00 = BoxKt.maybeCachedBoxMeasurePolicy(d0.getTopStart(), false);
            int v10 = androidx.compose.runtime.k.getCurrentCompositeKeyHash(s0, 0);
            F f0 = s0.getCurrentCompositionLocalMap();
            w w8 = n.materializeModifier(s0, w7);
            f f1 = androidx.compose.ui.node.g.Companion;
            U7.a a0 = f1.getConstructor();
            if(s0.getApplier() == null) {
                androidx.compose.runtime.k.invalidApplier();
            }
            s0.startReusableNode();
            if(s0.getInserting()) {
                s0.createNode(a0);
            }
            else {
                s0.useNode();
            }
            p p6 = z.e(f1, s0, n00, s0, f0);
            if(s0.getInserting() || !A.areEqual(s0.rememberedValue(), v10)) {
                z.w(v10, s0, v10, p6);
            }
            Updater.set-impl(s0, w8, f1.getSetModifier());
            Arrangement arrangement0 = Arrangement.INSTANCE;
            androidx.compose.foundation.layout.s s2 = arrangement0.spacedBy-D5KLDUw(8.0f, d0.getStart());
            t t0 = w.Companion;
            w w9 = SizeKt.fillMaxWidth$default(BoxScopeInstance.INSTANCE.align(t0, d0.getTopStart()), 0.0f, 1, null);
            n0 n01 = W0.rowMeasurePolicy(s2, d0.getCenterVertically(), s0, 54);
            int v11 = androidx.compose.runtime.k.getCurrentCompositeKeyHash(s0, 0);
            F f2 = s0.getCurrentCompositionLocalMap();
            w w10 = n.materializeModifier(s0, w9);
            U7.a a1 = f1.getConstructor();
            if(s0.getApplier() == null) {
                androidx.compose.runtime.k.invalidApplier();
            }
            s0.startReusableNode();
            if(s0.getInserting()) {
                s0.createNode(a1);
            }
            else {
                s0.useNode();
            }
            p p7 = z.e(f1, s0, n01, s0, f2);
            if(s0.getInserting() || !A.areEqual(s0.rememberedValue(), v11)) {
                z.w(v11, s0, v11, p7);
            }
            Updater.set-impl(s0, w10, f1.getSetModifier());
            Y0 y00 = Y0.INSTANCE;
            s.SideMenuCircleImage(null, (sideMenuTableInfo0.getTableRestrictionStatus().isRestricted() ? null : sideMenuTableInfo0.getImage().getSmall()), s0, 0, 1);
            androidx.compose.foundation.layout.s s3 = arrangement0.spacedBy-D5KLDUw(4.0f, d0.getStart());
            w w11 = X0.weight$default(y00, t0, 1.0f, false, 2, null);
            n0 n02 = W0.rowMeasurePolicy(s3, d0.getCenterVertically(), s0, 54);
            int v12 = androidx.compose.runtime.k.getCurrentCompositeKeyHash(s0, 0);
            F f3 = s0.getCurrentCompositionLocalMap();
            w w12 = n.materializeModifier(s0, w11);
            U7.a a2 = f1.getConstructor();
            if(s0.getApplier() == null) {
                androidx.compose.runtime.k.invalidApplier();
            }
            s0.startReusableNode();
            if(s0.getInserting()) {
                s0.createNode(a2);
            }
            else {
                s0.useNode();
            }
            p p8 = z.e(f1, s0, n02, s0, f3);
            if(s0.getInserting()) {
                p9 = p2;
                z.w(v12, s0, v12, p8);
            }
            else {
                p9 = p2;
                if(!A.areEqual(s0.rememberedValue(), v12)) {
                    z.w(v12, s0, v12, p8);
                }
            }
            Updater.set-impl(s0, w12, f1.getSetModifier());
            n0 n03 = W0.rowMeasurePolicy(arrangement0.spacedBy-D5KLDUw(2.0f, d0.getStart()), d0.getCenterVertically(), s0, 54);
            int v13 = androidx.compose.runtime.k.getCurrentCompositeKeyHash(s0, 0);
            F f4 = s0.getCurrentCompositionLocalMap();
            w w13 = n.materializeModifier(s0, t0);
            U7.a a3 = f1.getConstructor();
            if(s0.getApplier() == null) {
                androidx.compose.runtime.k.invalidApplier();
            }
            s0.startReusableNode();
            if(s0.getInserting()) {
                s0.createNode(a3);
            }
            else {
                s0.useNode();
            }
            p p10 = z.e(f1, s0, n03, s0, f4);
            if(s0.getInserting() || !A.areEqual(s0.rememberedValue(), v13)) {
                z.w(v13, s0, v13, p10);
            }
            Updater.set-impl(s0, w13, f1.getSetModifier());
            if(sideMenuTableInfo0.getType().isCertified()) {
                s0.startReplaceGroup(0x6D222F09);
                ImageKt.Image(g.painterResource(S0.ic_16_certified, s0, 0), null, SizeKt.size-3ABfNKs(t0, 16.0f), null, null, 0.0f, null, s0, 0x1B0, 120);
            }
            else {
                s0.startReplaceGroup(0x6CE4748B);
            }
            s0.endReplaceGroup();
            if(sideMenuTableInfo0.getTableRestrictionStatus().isRestricted()) {
                s0.startReplaceGroup(0x6D282110);
                androidx.compose.ui.text.e e0 = new androidx.compose.ui.text.e(0, 1, null);
                e0.append(k.stringResource(Z0.OcafeActivity_sidemenu_restricted_table, s0, 0));
                i0 = e0.toAnnotatedString();
            }
            else {
                s0.startReplaceGroup(1831504300);
                i0 = KeywordMatchInfoKt.buildHighlightByKeywordMatchInfo(sideMenuTableInfo0, s0, v8);
            }
            s0.endReplaceGroup();
            long v14 = c1.getColors(s0, 6).getType1(s0, 0);
            int v15 = Q.Companion.getEllipsis-gIe3tQ8();
            TextKt.Text-IbK3jfQ(i0, y00.weight(t0, 1.0f, false), v14, 0L, null, null, null, 0L, null, null, 0L, v15, false, 1, 0, null, null, k0.copy-p1EtxEg$default(((k0)s0.consume(TextKt.getLocalTextStyle())), 0L, g0.F.getSp(15), null, null, null, null, null, 0L, null, null, null, 0L, null, null, null, 0, 0, 0L, null, null, null, 0, 0, null, 0xFFFFFD, null), s0, 0, 0xC30, 0x1D7F8);
            if(sideMenuTableInfo0.isExistNewPost()) {
                s0.startReplaceGroup(0x8FE8D9C1);
                s.NewBadge(null, s0, 0, 1);
            }
            else {
                s0.startReplaceGroup(0x6CE4748B);
            }
            s0.endReplaceGroup();
            s0.endNode();
            s0.endNode();
            CafeFavoriteKt.CafeFavoriteButtonWithPopupMenu(null, sideMenuTableInfo0.getTableId(), sideMenuTableInfo0.getFavoriteState(), z, p9, p5, s0, v6 << 3 & 0x1C00 | v7 | v9, 1);
            boolean z3 = !j0.B(s0);
            p3 = p5;
            p4 = p9;
            l2 = l3;
            w1 = w6;
        label_237:
            u1 u10 = ((androidx.compose.runtime.s)o1).endRestartGroup();
            if(u10 != null) {
                ((RecomposeScopeImpl)u10).updateScope(new net.daum.android.cafe.v5.presentation.screen.composable.common.t(w1, sideMenuTableInfo0, z, l2, p4, p3, v, v1));
            }
            return;
        }
        s0.startReplaceGroup(0x1C82848B);
        s0.endReplaceGroup();
        throw new NoWhenBranchMatchedException();
    }
}

