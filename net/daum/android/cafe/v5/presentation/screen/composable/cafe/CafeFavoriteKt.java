package net.daum.android.cafe.v5.presentation.screen.composable.cafe;

import Fa.M;
import U7.a;
import U7.l;
import U7.p;
import Vc.l0;
import Z.k;
import androidx.compose.foundation.ClickableKt;
import androidx.compose.foundation.layout.Arrangement;
import androidx.compose.foundation.layout.BoxKt;
import androidx.compose.foundation.layout.PaddingKt;
import androidx.compose.foundation.layout.SizeKt;
import androidx.compose.foundation.layout.W0;
import androidx.compose.foundation.layout.t;
import androidx.compose.material3.IconButtonKt;
import androidx.compose.material3.TextKt;
import androidx.compose.runtime.D0;
import androidx.compose.runtime.EffectsKt;
import androidx.compose.runtime.F;
import androidx.compose.runtime.RecomposeScopeImpl;
import androidx.compose.runtime.S1;
import androidx.compose.runtime.Updater;
import androidx.compose.runtime.internal.ComposableLambdaImpl;
import androidx.compose.runtime.internal.b;
import androidx.compose.runtime.n;
import androidx.compose.runtime.o;
import androidx.compose.runtime.s;
import androidx.compose.runtime.u1;
import androidx.compose.ui.g;
import androidx.compose.ui.layout.n0;
import androidx.compose.ui.node.f;
import androidx.compose.ui.semantics.q;
import androidx.compose.ui.text.k0;
import androidx.compose.ui.w;
import com.google.common.base.z;
import kotlin.L;
import kotlin.coroutines.d;
import kotlin.jvm.internal.A;
import kotlin.r;
import kotlinx.coroutines.V;
import net.daum.android.cafe.R0;
import net.daum.android.cafe.Z0;
import net.daum.android.cafe.favorite.FavoriteState.Favorite.Subscribed;
import net.daum.android.cafe.favorite.FavoriteState.Favorite.UnSubscribed;
import net.daum.android.cafe.favorite.FavoriteState;
import net.daum.android.cafe.v5.presentation.screen.composable.ad.e;
import net.daum.android.cafe.v5.presentation.screen.composable.common.O;
import ud.c;

public abstract class CafeFavoriteKt {
    public static final void CafeFavoriteButton(w w0, FavoriteState favoriteState0, a a0, o o0, int v, int v1) {
        a a1;
        w w1;
        String s;
        int v2;
        A.checkNotNullParameter(favoriteState0, "favoriteState");
        o o1 = ((s)o0).startRestartGroup(0xBBCC1693);
        if((v1 & 1) == 0) {
            v2 = (v & 6) == 0 ? (((s)o1).changed(w0) ? 4 : 2) | v : v;
        }
        else {
            v2 = v | 6;
        }
        if((v & 0x30) == 0) {
            v2 |= (((v & 0x40) == 0 ? ((s)o1).changed(favoriteState0) : ((s)o1).changedInstance(favoriteState0)) ? 0x20 : 16);
        }
        if((v1 & 4) != 0) {
            v2 |= 0x180;
        }
        else if((v & 0x180) == 0) {
            v2 |= (((s)o1).changedInstance(a0) ? 0x100 : 0x80);
        }
        if((v2 & 0x93) != 0x92 || !((s)o1).getSkipping()) {
            w w2 = (v1 & 1) == 0 ? w0 : w.Companion;
            if((v1 & 4) == 0) {
                a1 = a0;
            }
            else {
                Object object0 = ((s)o1).rememberedValue();
                if(object0 == o.Companion.getEmpty()) {
                    object0 = new e(1);
                    ((s)o1).updateRememberedValue(object0);
                }
                a1 = (a)object0;
            }
            if(A.areEqual(favoriteState0, UnSubscribed.INSTANCE)) {
                ((s)o1).startReplaceGroup(0xF920DB9E);
                s = k.stringResource(Z0.acc_is_favorite_on, ((s)o1), 0);
            }
            else if(A.areEqual(favoriteState0, Subscribed.INSTANCE)) {
                ((s)o1).startReplaceGroup(0xF920E6BF);
                s = k.stringResource(Z0.acc_is_subscribe_on, ((s)o1), 0);
            }
            else {
                ((s)o1).startReplaceGroup(0xF920EE66);
                s = k.stringResource(Z0.acc_favorite_and_subscribe, ((s)o1), 0);
            }
            ((s)o1).endReplaceGroup();
            w w3 = SizeKt.size-3ABfNKs(w2, 24.0f);
            boolean z = ((s)o1).changed(s);
            Object object1 = ((s)o1).rememberedValue();
            if(z || object1 == o.Companion.getEmpty()) {
                object1 = new M(s, 11);
                ((s)o1).updateRememberedValue(object1);
            }
            IconButtonKt.IconButton(a1, q.semantics$default(w3, false, ((l)object1), 1, null), false, null, null, b.rememberComposableLambda(0x369FD3D6, true, new h(2, favoriteState0), ((s)o1), 54), ((s)o1), v2 >> 6 & 14 | 0x30000, 28);
            w1 = w2;
        }
        else {
            ((s)o1).skipToGroupEnd();
            w1 = w0;
            a1 = a0;
        }
        u1 u10 = ((s)o1).endRestartGroup();
        if(u10 != null) {
            ((RecomposeScopeImpl)u10).updateScope(new hd.s(v, w1, v1, favoriteState0, 3, a1));
        }
    }

    public static final void CafeFavoriteButtonWithPopupMenu(w w0, long v, FavoriteState favoriteState0, boolean z, p p0, p p1, o o0, int v1, int v2) {
        p p3;
        p p2;
        boolean z1;
        w w2;
        w w4;
        p p5;
        p p4;
        w w1;
        int v3;
        A.checkNotNullParameter(favoriteState0, "favoriteState");
        o o1 = ((s)o0).startRestartGroup(0x371FE378);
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
            v3 |= (((s)o1).changed(v) ? 0x20 : 16);
        }
        if((v1 & 0x180) == 0) {
            v3 |= (((v1 & 0x200) == 0 ? ((s)o1).changed(favoriteState0) : ((s)o1).changedInstance(favoriteState0)) ? 0x100 : 0x80);
        }
        if((v2 & 8) != 0) {
            v3 |= 0xC00;
        }
        else if((v1 & 0xC00) == 0) {
            v3 |= (((s)o1).changed(z) ? 0x800 : 0x400);
        }
        if((v2 & 16) != 0) {
            v3 |= 0x6000;
        }
        else if((v1 & 0x6000) == 0) {
            v3 |= (((s)o1).changedInstance(p0) ? 0x4000 : 0x2000);
        }
        if((v2 & 0x20) != 0) {
            v3 |= 0x30000;
        }
        else if((0x30000 & v1) == 0) {
            v3 |= (((s)o1).changedInstance(p1) ? 0x20000 : 0x10000);
        }
        if((74899 & v3) != 74898 || !((s)o1).getSkipping()) {
            if((v2 & 1) != 0) {
                w1 = w.Companion;
            }
            boolean z2 = (v2 & 8) == 0 ? z : true;
            if((v2 & 16) == 0) {
                p4 = p0;
            }
            else {
                Object object0 = ((s)o1).rememberedValue();
                if(object0 == o.Companion.getEmpty()) {
                    object0 = new net.daum.android.cafe.appwidget.popular.a(7);
                    ((s)o1).updateRememberedValue(object0);
                }
                p4 = (p)object0;
            }
            if((v2 & 0x20) == 0) {
                p5 = p1;
            }
            else {
                Object object1 = ((s)o1).rememberedValue();
                if(object1 == o.Companion.getEmpty()) {
                    object1 = new net.daum.android.cafe.appwidget.popular.a(8);
                    ((s)o1).updateRememberedValue(object1);
                }
                p5 = (p)object1;
            }
            s s0 = (s)o1;
            Object object2 = s0.rememberedValue();
            n n0 = o.Companion;
            if(object2 == n0.getEmpty()) {
                object2 = S1.mutableStateOf$default(Boolean.FALSE, null, 2, null);
                s0.updateRememberedValue(object2);
            }
            if(z2) {
                s0.startReplaceGroup(-405433366);
            }
            else {
                s0.startReplaceGroup(-403850599);
                L l0 = L.INSTANCE;
                Object object3 = s0.rememberedValue();
                if(object3 == n0.getEmpty()) {
                    object3 = new p(((D0)object2), null) {
                        final D0 $popupVisible$delegate;
                        int label;

                        {
                            this.$popupVisible$delegate = d00;
                            super(2, d0);
                        }

                        @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                        public final d create(Object object0, d d0) {
                            return new net.daum.android.cafe.v5.presentation.screen.composable.cafe.CafeFavoriteKt.CafeFavoriteButtonWithPopupMenu.3.1(this.$popupVisible$delegate, d0);
                        }

                        @Override  // U7.p
                        public Object invoke(Object object0, Object object1) {
                            return this.invoke(((V)object0), ((d)object1));
                        }

                        public final Object invoke(V v0, d d0) {
                            return ((net.daum.android.cafe.v5.presentation.screen.composable.cafe.CafeFavoriteKt.CafeFavoriteButtonWithPopupMenu.3.1)this.create(v0, d0)).invokeSuspend(L.INSTANCE);
                        }

                        @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                        public final Object invokeSuspend(Object object0) {
                            if(this.label != 0) {
                                throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
                            }
                            r.throwOnFailure(object0);
                            CafeFavoriteKt.access$CafeFavoriteButtonWithPopupMenu$lambda$6(this.$popupVisible$delegate, false);
                            return L.INSTANCE;
                        }
                    };
                    s0.updateRememberedValue(object3);
                }
                EffectsKt.LaunchedEffect(l0, ((p)object3), s0, 6);
            }
            s0.endReplaceGroup();
            n0 n00 = BoxKt.maybeCachedBoxMeasurePolicy(g.Companion.getTopStart(), false);
            int v4 = androidx.compose.runtime.k.getCurrentCompositeKeyHash(s0, 0);
            F f0 = s0.getCurrentCompositionLocalMap();
            w w3 = androidx.compose.ui.n.materializeModifier(s0, w1);
            f f1 = androidx.compose.ui.node.g.Companion;
            a a0 = f1.getConstructor();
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
            if(s0.getInserting()) {
                w4 = w1;
                z.w(v4, s0, v4, p6);
            }
            else {
                w4 = w1;
                if(!A.areEqual(s0.rememberedValue(), v4)) {
                    z.w(v4, s0, v4, p6);
                }
            }
            Updater.set-impl(s0, w3, f1.getSetModifier());
            Object object4 = s0.rememberedValue();
            if(object4 == n0.getEmpty()) {
                object4 = new l0(((D0)object2), 2);
                s0.updateRememberedValue(object4);
            }
            CafeFavoriteKt.CafeFavoriteButton(null, favoriteState0, ((a)object4), s0, v3 >> 3 & 0x70 | 0x180, 1);
            boolean z3 = z2 && ((Boolean)((D0)object2).getValue()).booleanValue();
            Object object5 = s0.rememberedValue();
            if(object5 == n0.getEmpty()) {
                object5 = new l0(((D0)object2), 3);
                s0.updateRememberedValue(object5);
            }
            CafeFavoriteKt.CafeFavoriteDropdownMenu(null, z3, v, favoriteState0, ((a)object5), p4, p5, s0, v3 << 3 & 0x380 | 0x6000 | v3 << 3 & 0x1C00 | 0x70000 & v3 << 3 | v3 << 3 & 0x380000, 1);
            s0.endNode();
            w2 = w4;
            z1 = z2;
            p2 = p4;
            p3 = p5;
        }
        else {
            ((s)o1).skipToGroupEnd();
            w2 = w1;
            z1 = z;
            p2 = p0;
            p3 = p1;
        }
        u1 u10 = ((s)o1).endRestartGroup();
        if(u10 != null) {
            ((RecomposeScopeImpl)u10).updateScope(new j(w2, v, favoriteState0, z1, p2, p3, v1, v2));
        }
    }

    public static final void CafeFavoriteDropdownMenu(w w0, boolean z, long v, FavoriteState favoriteState0, a a0, p p0, p p1, o o0, int v1, int v2) {
        p p3;
        a a1;
        w w2;
        p p2;
        a a2;
        w w1;
        int v3;
        A.checkNotNullParameter(favoriteState0, "favoriteState");
        o o1 = ((s)o0).startRestartGroup(-628804167);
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
            v3 |= (((s)o1).changed(z) ? 0x20 : 16);
        }
        if((v1 & 0x180) == 0) {
            v3 |= (((s)o1).changed(v) ? 0x100 : 0x80);
        }
        if((v1 & 0xC00) == 0) {
            v3 |= (((v1 & 0x1000) == 0 ? ((s)o1).changed(favoriteState0) : ((s)o1).changedInstance(favoriteState0)) ? 0x800 : 0x400);
        }
        if((v2 & 16) != 0) {
            v3 |= 0x6000;
        }
        else if((v1 & 0x6000) == 0) {
            v3 |= (((s)o1).changedInstance(a0) ? 0x4000 : 0x2000);
        }
        if((v2 & 0x20) != 0) {
            v3 |= 0x30000;
        }
        else if((0x30000 & v1) == 0) {
            v3 |= (((s)o1).changedInstance(p0) ? 0x20000 : 0x10000);
        }
        if((v2 & 0x40) != 0) {
            v3 |= 0x180000;
        }
        else if((v1 & 0x180000) == 0) {
            v3 |= (((s)o1).changedInstance(p1) ? 0x100000 : 0x80000);
        }
        if((0x92493 & v3) != 0x92492 || !((s)o1).getSkipping()) {
            if((v2 & 1) != 0) {
                w1 = w.Companion;
            }
            if((v2 & 16) == 0) {
                a2 = a0;
            }
            else {
                Object object0 = ((s)o1).rememberedValue();
                if(object0 == o.Companion.getEmpty()) {
                    object0 = new e(2);
                    ((s)o1).updateRememberedValue(object0);
                }
                a2 = (a)object0;
            }
            if((v2 & 0x20) == 0) {
                p3 = p0;
            }
            else {
                Object object1 = ((s)o1).rememberedValue();
                if(object1 == o.Companion.getEmpty()) {
                    object1 = new net.daum.android.cafe.appwidget.popular.a(5);
                    ((s)o1).updateRememberedValue(object1);
                }
                p3 = (p)object1;
            }
            if((v2 & 0x40) == 0) {
                p2 = p1;
            }
            else {
                Object object2 = ((s)o1).rememberedValue();
                if(object2 == o.Companion.getEmpty()) {
                    object2 = new net.daum.android.cafe.appwidget.popular.a(6);
                    ((s)o1).updateRememberedValue(object2);
                }
                p2 = (p)object2;
            }
            w w3 = SizeKt.defaultMinSize-VpY3zN4$default(androidx.compose.foundation.p.border-xT4_qwU(w1, 0.5f, c.INSTANCE.getColors(o1, 6).getLine1(o1, 0), B.k.RoundedCornerShape-0680j_4(2.0f)), 140.0f, 0.0f, 2, null);
            long v4 = c.INSTANCE.getColors(o1, 6).getBg1White(o1, 0);
            O.CafeDropdownMenu-vd7gRls(w3, z, Z.h.dimensionResource(R0.favorite_popup_elevation, o1, 0), a2, g0.k.DpOffset-YgX7TsA(-8.0f, 0.0f), null, v4, b.rememberComposableLambda(1029923242, true, new net.daum.android.cafe.v5.presentation.screen.composable.cafe.e(favoriteState0, p3, v, a2, p2), o1, 54), o1, v3 & 0x70 | 0xC06000 | v3 >> 3 & 0x1C00, 0x20);
            a1 = a2;
            w2 = w1;
        }
        else {
            ((s)o1).skipToGroupEnd();
            p2 = p1;
            w2 = w1;
            a1 = a0;
            p3 = p0;
        }
        u1 u10 = ((s)o1).endRestartGroup();
        if(u10 != null) {
            ((RecomposeScopeImpl)u10).updateScope(new net.daum.android.cafe.v5.presentation.screen.composable.cafe.f(w2, z, v, favoriteState0, a1, p3, p2, v1, v2));
        }
    }

    public static final void a(FavoriteState favoriteState0, a a0, o o0, int v) {
        o o1 = ((s)o0).startRestartGroup(0x9E382B05);
        int v1 = (v & 6) == 0 ? (((v & 8) == 0 ? ((s)o1).changed(favoriteState0) : ((s)o1).changedInstance(favoriteState0)) ? 4 : 2) | v : v;
        if((v & 0x30) == 0) {
            v1 |= (((s)o1).changedInstance(a0) ? 0x20 : 16);
        }
        if((v1 & 19) != 18 || !((s)o1).getSkipping()) {
            CafeFavoriteKt.b(k.stringResource(Z0.favorite, o1, 0), b.rememberComposableLambda(0x1F8D4B37, true, new h(0, favoriteState0), o1, 54), a0, o1, v1 << 3 & 0x380 | 0x30);
        }
        else {
            ((s)o1).skipToGroupEnd();
        }
        u1 u10 = ((s)o1).endRestartGroup();
        if(u10 != null) {
            ((RecomposeScopeImpl)u10).updateScope(new i(favoriteState0, a0, v, 0));
        }
    }

    public static final void access$CafeFavoriteButtonWithPopupMenu$lambda$6(D0 d00, boolean z) {
        d00.setValue(Boolean.valueOf(z));
    }

    public static final void b(String s, androidx.compose.runtime.internal.a a0, a a1, o o0, int v) {
        o o1 = ((s)o0).startRestartGroup(0x572A0436);
        int v1 = (v & 6) == 0 ? (((s)o1).changed(s) ? 4 : 2) | v : v;
        if((v & 0x30) == 0) {
            v1 |= (((s)o1).changedInstance(a0) ? 0x20 : 16);
        }
        if((v & 0x180) == 0) {
            v1 |= (((s)o1).changedInstance(a1) ? 0x100 : 0x80);
        }
        if((v1 & 0x93) != 0x92 || !((s)o1).getSkipping()) {
            androidx.compose.ui.f f0 = g.Companion.getCenterVertically();
            t t0 = Arrangement.INSTANCE.getSpaceBetween();
            boolean z = true;
            w w0 = SizeKt.fillMaxWidth$default(SizeKt.height-3ABfNKs(w.Companion, 44.0f), 0.0f, 1, null);
            if((v1 & 0x380) != 0x100) {
                z = false;
            }
            Object object0 = ((s)o1).rememberedValue();
            if(z || object0 == o.Companion.getEmpty()) {
                object0 = new Fa.F(a1, 11);
                ((s)o1).updateRememberedValue(object0);
            }
            w w1 = PaddingKt.padding-qDBjuR0$default(ClickableKt.clickable-XHw0xAI$default(w0, false, null, null, ((a)object0), 7, null), 15.5f, 0.0f, 11.5f, 0.0f, 10, null);
            n0 n00 = W0.rowMeasurePolicy(t0, f0, ((s)o1), 54);
            int v2 = androidx.compose.runtime.k.getCurrentCompositeKeyHash(((s)o1), 0);
            F f1 = ((s)o1).getCurrentCompositionLocalMap();
            w w2 = androidx.compose.ui.n.materializeModifier(((s)o1), w1);
            f f2 = androidx.compose.ui.node.g.Companion;
            a a2 = f2.getConstructor();
            if(((s)o1).getApplier() == null) {
                androidx.compose.runtime.k.invalidApplier();
            }
            ((s)o1).startReusableNode();
            if(((s)o1).getInserting()) {
                ((s)o1).createNode(a2);
            }
            else {
                ((s)o1).useNode();
            }
            o o2 = Updater.constructor-impl(((s)o1));
            p p0 = z.e(f2, o2, n00, o2, f1);
            if(((s)o2).getInserting() || !A.areEqual(((s)o2).rememberedValue(), v2)) {
                z.w(v2, ((s)o2), v2, p0);
            }
            Updater.set-impl(((s)o2), w2, f2.getSetModifier());
            k0 k00 = c.INSTANCE.getTypography(((s)o1), 6).getBody2();
            TextKt.Text--4IGK_g(s, null, c.INSTANCE.getColors(((s)o1), 6).getType1(((s)o1), 0), 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, k00, ((s)o1), v1 & 14, 0, 0xFFFA);
            ((ComposableLambdaImpl)a0).invoke(((s)o1), ((int)(v1 >> 3 & 14)));
            ((s)o1).endNode();
        }
        else {
            ((s)o1).skipToGroupEnd();
        }
        u1 u10 = ((s)o1).endRestartGroup();
        if(u10 != null) {
            ((RecomposeScopeImpl)u10).updateScope(new V8.a(s, a0, a1, v, 6));
        }
    }

    public static final void c(FavoriteState favoriteState0, a a0, o o0, int v) {
        o o1 = ((s)o0).startRestartGroup(0x34D4DF97);
        int v1 = (v & 6) == 0 ? (((v & 8) == 0 ? ((s)o1).changed(favoriteState0) : ((s)o1).changedInstance(favoriteState0)) ? 4 : 2) | v : v;
        if((v & 0x30) == 0) {
            v1 |= (((s)o1).changedInstance(a0) ? 0x20 : 16);
        }
        if((v1 & 19) != 18 || !((s)o1).getSkipping()) {
            CafeFavoriteKt.b(k.stringResource(Z0.FavoriteDialog_button_subscribe, o1, 0), b.rememberComposableLambda(-568080987, true, new h(1, favoriteState0), o1, 54), a0, o1, v1 << 3 & 0x380 | 0x30);
        }
        else {
            ((s)o1).skipToGroupEnd();
        }
        u1 u10 = ((s)o1).endRestartGroup();
        if(u10 != null) {
            ((RecomposeScopeImpl)u10).updateScope(new i(favoriteState0, a0, v, 1));
        }
    }
}

