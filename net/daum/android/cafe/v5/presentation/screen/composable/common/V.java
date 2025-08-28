package net.daum.android.cafe.v5.presentation.screen.composable.common;

import A9.c;
import U7.a;
import U7.l;
import U7.p;
import U7.q;
import Vc.j0;
import android.content.Context;
import androidx.compose.animation.AnimatedVisibilityKt;
import androidx.compose.animation.core.b0;
import androidx.compose.animation.x;
import androidx.compose.foundation.BackgroundKt;
import androidx.compose.foundation.ImageKt;
import androidx.compose.foundation.layout.Arrangement;
import androidx.compose.foundation.layout.BoxKt;
import androidx.compose.foundation.layout.F;
import androidx.compose.foundation.layout.O0;
import androidx.compose.foundation.layout.PaddingKt;
import androidx.compose.foundation.layout.SizeKt;
import androidx.compose.foundation.layout.W0;
import androidx.compose.foundation.layout.X0;
import androidx.compose.foundation.layout.Y0;
import androidx.compose.foundation.lazy.LazyListStateKt;
import androidx.compose.material3.TextKt;
import androidx.compose.material3.U2;
import androidx.compose.runtime.D0;
import androidx.compose.runtime.Updater;
import androidx.compose.runtime.a2;
import androidx.compose.runtime.internal.b;
import androidx.compose.runtime.k;
import androidx.compose.runtime.o;
import androidx.compose.runtime.s;
import androidx.compose.ui.g;
import androidx.compose.ui.layout.SubcomposeLayoutKt;
import androidx.compose.ui.layout.n0;
import androidx.compose.ui.n;
import androidx.compose.ui.node.f;
import androidx.compose.ui.platform.AndroidCompositionLocals_androidKt;
import androidx.compose.ui.t;
import androidx.compose.ui.text.i;
import androidx.compose.ui.w;
import com.google.common.base.z;
import g0.e;
import kotlin.L;
import kotlin.jvm.internal.A;
import net.daum.android.cafe.S0;
import net.daum.android.cafe.Z0;
import net.daum.android.cafe.v5.domain.feature.d;
import net.daum.android.cafe.v5.presentation.model.OcafeError;
import net.daum.android.cafe.v5.presentation.model.OcafeProfile;
import net.daum.android.cafe.v5.presentation.model.UserSideMenu;
import net.daum.android.cafe.v5.presentation.screen.drawer.composable.h;
import net.daum.android.cafe.v5.presentation.screen.drawer.composable.u;
import net.daum.android.cafe.v5.presentation.screen.drawer.y;
import net.daum.android.cafe.v5.presentation.screen.ocafe.search.shot.OcafeSearchShotFragment;

public final class v implements p {
    public final int b;
    public final Object c;
    public final Object d;
    public final Object e;
    public final Object f;

    public v(int v, Object object0, Object object1, Object object2, Object object3) {
        this.b = v;
        this.c = object0;
        this.d = object1;
        this.e = object2;
        this.f = object3;
        super();
    }

    @Override  // U7.p
    public final Object invoke(Object object0, Object object1) {
        L l0;
        Object object2 = this.f;
        Object object3 = this.e;
        Object object4 = this.d;
        Object object5 = this.c;
        switch(this.b) {
            case 0: {
                if((3 & ((int)(((Integer)object1)))) == 2 && ((s)(((o)object0))).getSkipping()) {
                    ((s)(((o)object0))).skipToGroupEnd();
                    return L.INSTANCE;
                }
                n0 n00 = F.columnMeasurePolicy(Arrangement.INSTANCE.getTop(), g.Companion.getStart(), ((o)object0), 0);
                int v = k.getCurrentCompositeKeyHash(((o)object0), 0);
                androidx.compose.runtime.F f0 = ((s)(((o)object0))).getCurrentCompositionLocalMap();
                w w0 = n.materializeModifier(((s)(((o)object0))), w.Companion);
                f f1 = androidx.compose.ui.node.g.Companion;
                a a1 = f1.getConstructor();
                if(((s)(((o)object0))).getApplier() == null) {
                    k.invalidApplier();
                }
                ((s)(((o)object0))).startReusableNode();
                if(((s)(((o)object0))).getInserting()) {
                    ((s)(((o)object0))).createNode(a1);
                }
                else {
                    ((s)(((o)object0))).useNode();
                }
                o o0 = Updater.constructor-impl(((s)(((o)object0))));
                p p0 = z.e(f1, o0, n00, o0, f0);
                if(((s)o0).getInserting() || !A.areEqual(((s)o0).rememberedValue(), v)) {
                    z.w(v, ((s)o0), v, p0);
                }
                Updater.set-impl(((s)o0), w0, f1.getSetModifier());
                net.daum.android.cafe.v5.presentation.screen.composable.common.w.b(null, b.rememberComposableLambda(0x44D5932D, true, new Fa.v(((d)object5), 5, ((a)object3), ((q)object2)), ((s)(((o)object0))), 54), ((s)(((o)object0))), 0x30, 1);
                boolean z = ((s)(((o)object0))).changedInstance(((Context)object4));
                Object object6 = ((s)(((o)object0))).rememberedValue();
                if(z || object6 == o.Companion.getEmpty()) {
                    object6 = new j0(((Context)object4), 4);
                    ((s)(((o)object0))).updateRememberedValue(object6);
                }
                d0.CafeMainTabBar(null, ((d)object5), ((p)object6), ((s)(((o)object0))), 0, 1);
                ((s)(((o)object0))).endNode();
                return L.INSTANCE;
            }
            case 1: {
                if((3 & ((int)(((Integer)object1)))) == 2 && ((s)(((o)object0))).getSkipping()) {
                    ((s)(((o)object0))).skipToGroupEnd();
                    return L.INSTANCE;
                }
                boolean z1 = ((s)(((o)object0))).changed(((p)object4));
                boolean z2 = ((s)(((o)object0))).changed(((e)object3));
                Object object7 = ((s)(((o)object0))).rememberedValue();
                if((z1 | z2) != 0 || object7 == o.Companion.getEmpty()) {
                    object7 = new c(((p)object4), 9, ((e)object3), ((D0)object2));
                    ((s)(((o)object0))).updateRememberedValue(object7);
                }
                SubcomposeLayoutKt.SubcomposeLayout(((w)object5), ((p)object7), ((s)(((o)object0))), 0, 0);
                return L.INSTANCE;
            }
            case 2: {
                if((3 & ((int)(((Integer)object1)))) == 2 && ((s)(((o)object0))).getSkipping()) {
                    ((s)(((o)object0))).skipToGroupEnd();
                    return L.INSTANCE;
                }
                AnimatedVisibilityKt.AnimatedVisibility(((b0)object5), null, ((x)object4), ((androidx.compose.animation.A)object3), null, b.rememberComposableLambda(0xDE1A0BF1, true, new E(((p)object2), 1), ((o)object0), 54), ((o)object0), b0.$stable | 0x30000, 18);
                return L.INSTANCE;
            }
            case 3: {
                if((3 & ((int)(((Integer)object1)))) == 2 && ((s)(((o)object0))).getSkipping()) {
                    ((s)(((o)object0))).skipToGroupEnd();
                    return L.INSTANCE;
                }
                t t0 = w.Companion;
                w w1 = PaddingKt.padding-3ABfNKs(t0, 16.0f);
                Arrangement arrangement0 = Arrangement.INSTANCE;
                androidx.compose.foundation.layout.t t1 = arrangement0.spacedBy-0680j_4(9.0f);
                androidx.compose.ui.d d0 = g.Companion;
                n0 n01 = F.columnMeasurePolicy(t1, d0.getStart(), ((o)object0), 6);
                int v1 = k.getCurrentCompositeKeyHash(((o)object0), 0);
                s s0 = (s)(((o)object0));
                androidx.compose.runtime.F f2 = s0.getCurrentCompositionLocalMap();
                w w2 = n.materializeModifier(s0, w1);
                f f3 = androidx.compose.ui.node.g.Companion;
                a a2 = f3.getConstructor();
                if(s0.getApplier() == null) {
                    k.invalidApplier();
                }
                s0.startReusableNode();
                if(s0.getInserting()) {
                    s0.createNode(a2);
                }
                else {
                    s0.useNode();
                }
                p p1 = z.e(f3, s0, n01, s0, f2);
                if(s0.getInserting() || !A.areEqual(s0.rememberedValue(), v1)) {
                    z.w(v1, s0, v1, p1);
                }
                Updater.set-impl(s0, w2, f3.getSetModifier());
                n0 n02 = W0.rowMeasurePolicy(arrangement0.spacedBy-0680j_4(20.0f), d0.getCenterVertically(), s0, 54);
                int v2 = k.getCurrentCompositeKeyHash(s0, 0);
                androidx.compose.runtime.F f4 = s0.getCurrentCompositionLocalMap();
                w w3 = n.materializeModifier(s0, t0);
                a a3 = f3.getConstructor();
                if(s0.getApplier() == null) {
                    k.invalidApplier();
                }
                s0.startReusableNode();
                if(s0.getInserting()) {
                    s0.createNode(a3);
                }
                else {
                    s0.useNode();
                }
                p p2 = z.e(f3, s0, n02, s0, f4);
                if(s0.getInserting() || !A.areEqual(s0.rememberedValue(), v2)) {
                    z.w(v2, s0, v2, p2);
                }
                Updater.set-impl(s0, w3, f3.getSetModifier());
                w w4 = X0.weight$default(Y0.INSTANCE, t0, 1.0f, false, 2, null);
                n0 n03 = BoxKt.maybeCachedBoxMeasurePolicy(d0.getTopStart(), false);
                int v3 = k.getCurrentCompositeKeyHash(s0, 0);
                androidx.compose.runtime.F f5 = s0.getCurrentCompositionLocalMap();
                w w5 = n.materializeModifier(s0, w4);
                a a4 = f3.getConstructor();
                if(s0.getApplier() == null) {
                    k.invalidApplier();
                }
                s0.startReusableNode();
                if(s0.getInserting()) {
                    s0.createNode(a4);
                }
                else {
                    s0.useNode();
                }
                p p3 = z.e(f3, s0, n03, s0, f5);
                if(s0.getInserting() || !A.areEqual(s0.rememberedValue(), v3)) {
                    z.w(v3, s0, v3, p3);
                }
                Updater.set-impl(s0, w5, f3.getSetModifier());
                if(((p)object2) == null) {
                    s0.startReplaceGroup(0x959324ED);
                }
                else {
                    s0.startReplaceGroup(0x96058030);
                    TextKt.ProvideTextStyle(ud.k.bold$default(ud.k.color-4WTKRHQ(ud.k.nonScaledSp(ud.c.INSTANCE.getTypography(s0, 6).getBody3(), false, s0, 0, 1), ud.c.INSTANCE.getColors(s0, 6).getType1(s0, 0)), false, 1, null), ((p)object2), s0, 0);
                }
                s0.endReplaceGroup();
                s0.endNode();
                if(((a)object3) == null) {
                    s0.startReplaceGroup(-690826701);
                }
                else {
                    s0.startReplaceGroup(0xD74B6065);
                    D.CafeImageButton(SizeKt.size-3ABfNKs(t0, 24.0f), Z.g.painterResource(S0.ic_24_close, s0, 0), false, Z.k.stringResource(Z0.close, s0, 0), null, null, ((a)object3), s0, 6, 52);
                }
                s0.endReplaceGroup();
                s0.endNode();
                ud.c c0 = ud.c.INSTANCE;
                TextKt.ProvideTextStyle(ud.k.nonScaledSp(ud.k.color-4WTKRHQ(c0.getTypography(s0, 6).getBody3(), c0.getColors(s0, 6).getType2(s0, 0)), false, s0, 0, 1), ((p)object5), s0, 0);
                if(((p)object4) == null) {
                    s0.startReplaceGroup(1402746743);
                }
                else {
                    s0.startReplaceGroup(0x541DF4D1);
                    w w6 = PaddingKt.padding-qDBjuR0$default(t0, 0.0f, 7.0f, 0.0f, 0.0f, 13, null);
                    n0 n04 = W0.rowMeasurePolicy(arrangement0.spacedBy-0680j_4(2.0f), d0.getCenterVertically(), s0, 54);
                    int v4 = k.getCurrentCompositeKeyHash(s0, 0);
                    androidx.compose.runtime.F f6 = s0.getCurrentCompositionLocalMap();
                    w w7 = n.materializeModifier(s0, w6);
                    a a5 = f3.getConstructor();
                    if(s0.getApplier() == null) {
                        k.invalidApplier();
                    }
                    s0.startReusableNode();
                    if(s0.getInserting()) {
                        s0.createNode(a5);
                    }
                    else {
                        s0.useNode();
                    }
                    p p4 = z.e(f3, s0, n04, s0, f6);
                    if(s0.getInserting() || !A.areEqual(s0.rememberedValue(), v4)) {
                        z.w(v4, s0, v4, p4);
                    }
                    Updater.set-impl(s0, w7, f3.getSetModifier());
                    TextKt.ProvideTextStyle(ud.k.nonScaledSp(ud.k.color-4WTKRHQ(c0.getTypography(s0, 6).getBody5(), c0.getColors(s0, 6).getTypeBlue(s0, 0)), false, s0, 0, 1), ((p)object4), s0, 0);
                    ImageKt.Image(Z.g.painterResource(S0.ic_12_right, s0, 0), "", null, null, null, 0.0f, null, s0, 0x30, 0x7C);
                    s0.endNode();
                }
                s0.endReplaceGroup();
                s0.endNode();
                return L.INSTANCE;
            }
            case 4: {
                if((3 & ((int)(((Integer)object1)))) == 2 && ((s)(((o)object0))).getSkipping()) {
                    ((s)(((o)object0))).skipToGroupEnd();
                    return L.INSTANCE;
                }
                w w8 = PaddingKt.padding(((w)object5), ((O0)object4));
                androidx.compose.foundation.layout.t t2 = Arrangement.INSTANCE.spacedBy-0680j_4(6.0f);
                androidx.compose.ui.d d1 = g.Companion;
                n0 n05 = W0.rowMeasurePolicy(t2, d1.getCenterVertically(), ((o)object0), 54);
                int v5 = k.getCurrentCompositeKeyHash(((o)object0), 0);
                s s1 = (s)(((o)object0));
                androidx.compose.runtime.F f7 = s1.getCurrentCompositionLocalMap();
                w w9 = n.materializeModifier(s1, w8);
                f f8 = androidx.compose.ui.node.g.Companion;
                a a6 = f8.getConstructor();
                if(s1.getApplier() == null) {
                    k.invalidApplier();
                }
                s1.startReusableNode();
                if(s1.getInserting()) {
                    s1.createNode(a6);
                }
                else {
                    s1.useNode();
                }
                p p5 = z.e(f8, s1, n05, s1, f7);
                if(s1.getInserting() || !A.areEqual(s1.rememberedValue(), v5)) {
                    z.w(v5, s1, v5, p5);
                }
                Updater.set-impl(s1, w9, f8.getSetModifier());
                Y0 y00 = Y0.INSTANCE;
                if(((i)object3) == null) {
                    s1.startReplaceGroup(0x3030C457);
                }
                else {
                    s1.startReplaceGroup(0x30489FB4);
                    w w10 = X0.weight$default(y00, w.Companion, 1.0f, false, 2, null);
                    n0 n06 = BoxKt.maybeCachedBoxMeasurePolicy(d1.getTopStart(), false);
                    int v6 = k.getCurrentCompositeKeyHash(s1, 0);
                    androidx.compose.runtime.F f9 = s1.getCurrentCompositionLocalMap();
                    w w11 = n.materializeModifier(s1, w10);
                    a a7 = f8.getConstructor();
                    if(s1.getApplier() == null) {
                        k.invalidApplier();
                    }
                    s1.startReusableNode();
                    if(s1.getInserting()) {
                        s1.createNode(a7);
                    }
                    else {
                        s1.useNode();
                    }
                    p p6 = z.e(f8, s1, n06, s1, f9);
                    if(s1.getInserting() || !A.areEqual(s1.rememberedValue(), v6)) {
                        z.w(v6, s1, v6, p6);
                    }
                    Updater.set-impl(s1, w11, f8.getSetModifier());
                    TextKt.Text-IbK3jfQ(((i)object3), null, 0L, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, null, null, s1, 0, 0, 0x3FFFE);
                    s1.endNode();
                }
                s1.endReplaceGroup();
                if(((q)object2) == null) {
                    s1.startReplaceGroup(0x3030C457);
                }
                else {
                    s1.startReplaceGroup(0x304B884F);
                    ((q)object2).invoke(y00, s1, 6);
                }
                s1.endReplaceGroup();
                s1.endNode();
                return L.INSTANCE;
            }
            case 5: {
                if((((int)(((Integer)object1))) & 3) == 2 && ((s)(((o)object0))).getSkipping()) {
                    ((s)(((o)object0))).skipToGroupEnd();
                    return L.INSTANCE;
                }
                t t3 = w.Companion;
                w w12 = BackgroundKt.background-bw27NRU$default(t3, ud.a.INSTANCE.getBg1White(((o)object0), 6), null, 2, null);
                n0 n07 = F.columnMeasurePolicy(Arrangement.INSTANCE.getTop(), g.Companion.getStart(), ((o)object0), 0);
                int v7 = k.getCurrentCompositeKeyHash(((o)object0), 0);
                s s2 = (s)(((o)object0));
                androidx.compose.runtime.F f10 = s2.getCurrentCompositionLocalMap();
                w w13 = n.materializeModifier(s2, w12);
                f f11 = androidx.compose.ui.node.g.Companion;
                a a8 = f11.getConstructor();
                if(s2.getApplier() == null) {
                    k.invalidApplier();
                }
                s2.startReusableNode();
                if(s2.getInserting()) {
                    s2.createNode(a8);
                }
                else {
                    s2.useNode();
                }
                p p7 = z.e(f11, s2, n07, s2, f10);
                if(s2.getInserting() || !A.areEqual(s2.rememberedValue(), v7)) {
                    z.w(v7, s2, v7, p7);
                }
                Updater.set-impl(s2, w13, f11.getSetModifier());
                boolean z3 = s2.changed(((l)object5));
                Object object8 = s2.rememberedValue();
                if(z3 || object8 == o.Companion.getEmpty()) {
                    object8 = new y(((l)object5), 0);
                    s2.updateRememberedValue(object8);
                }
                boolean z4 = s2.changed(((l)object5));
                Object object9 = s2.rememberedValue();
                if(z4 || object9 == o.Companion.getEmpty()) {
                    object9 = new y(((l)object5), 1);
                    s2.updateRememberedValue(object9);
                }
                net.daum.android.cafe.v5.presentation.screen.drawer.composable.v.SideMenuTopBar(null, ((a)object8), ((a)object9), s2, 0, 1);
                boolean z5 = s2.changedInstance(((OcafeProfile)object4));
                boolean z6 = s2.changed(((l)object5));
                Object object10 = s2.rememberedValue();
                if((z5 | z6) != 0 || object10 == o.Companion.getEmpty()) {
                    object10 = new net.daum.android.cafe.v5.presentation.screen.drawer.z(((OcafeProfile)object4), ((l)object5), 0);
                    s2.updateRememberedValue(object10);
                }
                boolean z7 = s2.changedInstance(((OcafeProfile)object4));
                boolean z8 = s2.changed(((l)object5));
                Object object11 = s2.rememberedValue();
                if((z7 | z8) != 0 || object11 == o.Companion.getEmpty()) {
                    object11 = new net.daum.android.cafe.v5.presentation.screen.drawer.z(((OcafeProfile)object4), ((l)object5), 1);
                    s2.updateRememberedValue(object11);
                }
                u.SideMenuTableMyProfile(null, ((OcafeProfile)object4), ((a)object10), ((a)object11), s2, 0, 1);
                w w14 = SizeKt.fillMaxWidth$default(t3, 0.0f, 1, null);
                boolean z9 = s2.changed(((net.daum.android.cafe.v5.presentation.screen.drawer.composable.a)object3));
                Object object12 = s2.rememberedValue();
                if(z9 || object12 == o.Companion.getEmpty()) {
                    object12 = new net.daum.android.cafe.v5.presentation.screen.drawer.u(((net.daum.android.cafe.v5.presentation.screen.drawer.composable.a)object3), 1);
                    s2.updateRememberedValue(object12);
                }
                boolean z10 = s2.changed(((net.daum.android.cafe.v5.presentation.screen.drawer.composable.a)object3));
                Object object13 = s2.rememberedValue();
                if(z10 || object13 == o.Companion.getEmpty()) {
                    object13 = new net.daum.android.cafe.v5.presentation.screen.drawer.x(((net.daum.android.cafe.v5.presentation.screen.drawer.composable.a)object3), 1);
                    s2.updateRememberedValue(object13);
                }
                boolean z11 = s2.changed(((net.daum.android.cafe.v5.presentation.screen.drawer.composable.a)object3));
                boolean z12 = s2.changed(((l)object5));
                Object object14 = s2.rememberedValue();
                if((z11 | z12) != 0 || object14 == o.Companion.getEmpty()) {
                    object14 = new net.daum.android.cafe.v5.presentation.screen.drawer.v(((net.daum.android.cafe.v5.presentation.screen.drawer.composable.a)object3), ((l)object5), 1);
                    s2.updateRememberedValue(object14);
                }
                net.daum.android.cafe.v5.presentation.screen.drawer.A.c(w14, ((net.daum.android.cafe.v5.presentation.screen.drawer.composable.a)object3), ((l)object12), ((a)object13), ((l)object14), s2, 6);
                if(((net.daum.android.cafe.v5.presentation.screen.drawer.E)object2).isTablesEmpty()) {
                    s2.startReplaceGroup(-602420481);
                    net.daum.android.cafe.v5.presentation.screen.drawer.A.b(s2, 0);
                }
                else if(((net.daum.android.cafe.v5.presentation.screen.drawer.composable.a)object3).isFilterMode()) {
                    s2.startReplaceGroup(-602258630);
                    OcafeError ocafeError0 = ((net.daum.android.cafe.v5.presentation.screen.drawer.composable.a)object3).getFilteredError();
                    if(ocafeError0 == null) {
                        s2.startReplaceGroup(-602221462);
                        s2.endReplaceGroup();
                        l0 = null;
                    }
                    else {
                        s2.startReplaceGroup(-602221461);
                        net.daum.android.cafe.v5.presentation.screen.drawer.A.a(ocafeError0.displayMessage(((Context)s2.consume(AndroidCompositionLocals_androidKt.getLocalContext()))), null, s2, 0, 2);
                        s2.endReplaceGroup();
                        l0 = L.INSTANCE;
                    }
                    if(l0 == null) {
                        h.SideMenuFilteredList(null, ((net.daum.android.cafe.v5.presentation.screen.drawer.composable.a)object3).getFilteredSideMenuList(), ((net.daum.android.cafe.v5.presentation.screen.drawer.E)object2).isDrawerOpen(), ((l)object5), null, s2, 0, 17);
                    }
                }
                else {
                    s2.startReplaceGroup(-601654998);
                    net.daum.android.cafe.v5.presentation.screen.drawer.composable.n.SideMenuItemList(null, ((UserSideMenu)((net.daum.android.cafe.v5.presentation.screen.drawer.E)object2).getUserSideMenuState().getData()), ((net.daum.android.cafe.v5.presentation.screen.drawer.E)object2).getUserSideMenuState().getLoadState(), ((net.daum.android.cafe.v5.presentation.screen.drawer.E)object2).isDrawerOpen(), ((net.daum.android.cafe.v5.presentation.screen.drawer.E)object2).getSideMenuFoldedInfo(), LazyListStateKt.rememberLazyListState(0, 0, s2, 0, 3), ((l)object5), s2, 0, 1);
                }
                s2.endReplaceGroup();
                s2.endNode();
                return L.INSTANCE;
            }
            default: {
                if((((int)(((Integer)object1))) & 3) == 2 && ((s)(((o)object0))).getSkipping()) {
                    ((s)(((o)object0))).skipToGroupEnd();
                    return L.INSTANCE;
                }
                androidx.compose.ui.input.nestedscroll.a a0 = ((U2)object5).getNestedScrollConnection();
                t0.CafeScaffold-DTcfvLk(androidx.compose.ui.input.nestedscroll.b.nestedScroll$default(w.Companion, a0, null, 2, null), 0L, 0L, b.rememberComposableLambda(0x1F70CA8B, true, new net.daum.android.cafe.v5.presentation.screen.ocafe.search.shot.k(((hd.i)object4), ((U2)object5), ((OcafeSearchShotFragment)object3)), ((o)object0), 54), b.rememberComposableLambda(0x33264F47, true, new net.daum.android.cafe.v5.presentation.screen.ocafe.search.shot.l(((hd.i)object4), ((OcafeSearchShotFragment)object3), ((a2)object2)), ((o)object0), 54), ((o)object0), 0x6C00, 6);
                return L.INSTANCE;
            }
        }
    }
}

