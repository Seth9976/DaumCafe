package net.daum.android.cafe.activity.search.main;

import Aa.b;
import Fa.N;
import U7.a;
import U7.p;
import U7.q;
import Vc.m0;
import android.content.Context;
import androidx.compose.foundation.ClickableKt;
import androidx.compose.foundation.ImageKt;
import androidx.compose.foundation.layout.Arrangement;
import androidx.compose.foundation.layout.BoxKt;
import androidx.compose.foundation.layout.BoxScopeInstance;
import androidx.compose.foundation.layout.F;
import androidx.compose.foundation.layout.PaddingKt;
import androidx.compose.foundation.layout.SizeKt;
import androidx.compose.foundation.layout.W0;
import androidx.compose.foundation.layout.X0;
import androidx.compose.foundation.layout.Y0;
import androidx.compose.foundation.layout.i1;
import androidx.compose.material3.TextKt;
import androidx.compose.runtime.RecomposeScopeImpl;
import androidx.compose.runtime.Updater;
import androidx.compose.runtime.k;
import androidx.compose.runtime.o;
import androidx.compose.runtime.s;
import androidx.compose.runtime.u1;
import androidx.compose.ui.d;
import androidx.compose.ui.g;
import androidx.compose.ui.layout.B;
import androidx.compose.ui.layout.n0;
import androidx.compose.ui.n;
import androidx.compose.ui.node.f;
import androidx.compose.ui.platform.AndroidCompositionLocals_androidKt;
import androidx.compose.ui.t;
import androidx.compose.ui.text.k0;
import androidx.compose.ui.text.style.Q;
import androidx.compose.ui.w;
import com.google.common.base.z;
import kotlin.collections.h0;
import kotlin.jvm.internal.A;
import net.daum.android.cafe.S0;
import net.daum.android.cafe.Z0;
import net.daum.android.cafe.v5.presentation.model.home.HomeTrendKeywordItem.Keyword;
import net.daum.android.cafe.v5.presentation.model.home.HomeTrendKeywordItem;
import ud.c;

public abstract class l {
    public static final void SearchTrendList(w w0, HomeTrendKeywordItem homeTrendKeywordItem0, U7.l l0, o o0, int v, int v1) {
        U7.l l1;
        w w1;
        int v2;
        A.checkNotNullParameter(homeTrendKeywordItem0, "trendKeywordItem");
        o o1 = ((s)o0).startRestartGroup(0x85DAD70);
        if((v1 & 1) == 0) {
            v2 = (v & 6) == 0 ? (((s)o1).changed(w0) ? 4 : 2) | v : v;
        }
        else {
            v2 = v | 6;
        }
        if((v & 0x30) == 0) {
            v2 |= (((s)o1).changedInstance(homeTrendKeywordItem0) ? 0x20 : 16);
        }
        if((v1 & 4) != 0) {
            v2 |= 0x180;
        }
        else if((v & 0x180) == 0) {
            v2 |= (((s)o1).changedInstance(l0) ? 0x100 : 0x80);
        }
        if((v2 & 0x93) != 0x92 || !((s)o1).getSkipping()) {
            w w2 = (v1 & 1) == 0 ? w0 : w.Companion;
            U7.l l2 = (v1 & 4) == 0 ? l0 : null;
            w w3 = SizeKt.fillMaxWidth$default(PaddingKt.padding-qDBjuR0$default(w2, 0.0f, 12.0f, 0.0f, 8.0f, 5, null), 0.0f, 1, null);
            Arrangement arrangement0 = Arrangement.INSTANCE;
            d d0 = g.Companion;
            n0 n00 = F.columnMeasurePolicy(arrangement0.getTop(), d0.getStart(), o1, 0);
            int v3 = k.getCurrentCompositeKeyHash(o1, 0);
            s s0 = (s)o1;
            androidx.compose.runtime.F f0 = s0.getCurrentCompositionLocalMap();
            w w4 = n.materializeModifier(s0, w3);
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
            if(s0.getInserting() || !A.areEqual(s0.rememberedValue(), v3)) {
                z.w(v3, s0, v3, p0);
            }
            Updater.set-impl(s0, w4, f1.getSetModifier());
            if(homeTrendKeywordItem0.getSearchTerms().isEmpty()) {
                s0.startReplaceGroup(2570314);
                w w5 = SizeKt.fillMaxWidth$default(w.Companion, 0.0f, 1, null);
                ImageKt.Image(Z.g.painterResource(S0.search_trend_skeleton, s0, 0), "", w5, null, B.Companion.getFillBounds(), 0.0f, null, s0, 25008, 104);
            }
            else {
                s0.startReplaceGroup(0x2C03B2);
                t t0 = w.Companion;
                w w6 = PaddingKt.padding-VpY3zN4(SizeKt.fillMaxWidth$default(t0, 0.0f, 1, null), 18.0f, 4.0f);
                n0 n01 = W0.rowMeasurePolicy(arrangement0.getStart(), d0.getCenterVertically(), s0, 0x30);
                int v4 = k.getCurrentCompositeKeyHash(s0, 0);
                androidx.compose.runtime.F f2 = s0.getCurrentCompositionLocalMap();
                w w7 = n.materializeModifier(s0, w6);
                a a1 = f1.getConstructor();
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
                p p1 = z.e(f1, s0, n01, s0, f2);
                if(s0.getInserting() || !A.areEqual(s0.rememberedValue(), v4)) {
                    z.w(v4, s0, v4, p1);
                }
                Updater.set-impl(s0, w7, f1.getSetModifier());
                l.a(null, net.daum.android.cafe.activity.search.main.a.INSTANCE.getLambda$1388676220$app_prodRelease(), s0, 0x30, 1);
                w w8 = PaddingKt.padding-qDBjuR0$default(t0, 6.0f, 0.0f, 0.0f, 0.0f, 14, null);
                w w9 = X0.weight$default(Y0.INSTANCE, w8, 1.0f, false, 2, null);
                String s1 = Z.k.stringResource(Z0.search_keyword_trend, s0, 0);
                k0 k00 = ud.k.bold$default(c.INSTANCE.getTypography(s0, 6).getTitle3(), false, 1, null);
                TextKt.Text--4IGK_g(s1, w9, c.INSTANCE.getColors(s0, 6).getType1(s0, 0), 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, k00, s0, 0, 0, 0xFFF8);
                w w10 = Y0.INSTANCE.align(t0, d0.getBottom());
                long v5 = c.INSTANCE.getColors(s0, 6).getType2(s0, 0);
                k0 k01 = ud.k.nonScaledSp(c.INSTANCE.getTypography(s0, 6).getBody4(), false, s0, 0, 1);
                TextKt.Text--4IGK_g(homeTrendKeywordItem0.toTimeText(((Context)s0.consume(AndroidCompositionLocals_androidKt.getLocalContext()))), w10, v5, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, k01, s0, 0, 0, 0xFFF8);
                s0.endNode();
                int v6 = 0;
                for(Object object0: homeTrendKeywordItem0.getSearchTerms()) {
                    if(v6 < 0) {
                        h0.throwIndexOverflow();
                    }
                    Object object1 = s0.rememberedValue();
                    if((v2 & 0x380) == 0x100 || object1 == o.Companion.getEmpty()) {
                        object1 = new m0(l2, 7);
                        s0.updateRememberedValue(object1);
                    }
                    l.TrendKeywordListItem(null, v6, ((Keyword)object0), false, ((U7.l)object1), s0, 0, 9);
                    ++v6;
                }
            }
            s0.endReplaceGroup();
            s0.endNode();
            w1 = w2;
            l1 = l2;
        }
        else {
            ((s)o1).skipToGroupEnd();
            w1 = w0;
            l1 = l0;
        }
        u1 u10 = ((s)o1).endRestartGroup();
        if(u10 != null) {
            ((RecomposeScopeImpl)u10).updateScope(new hd.s(v, w1, v1, homeTrendKeywordItem0, 1, l1));
        }
    }

    public static final void TrendKeywordListItem(w w0, int v, Keyword homeTrendKeywordItem$Keyword0, boolean z, U7.l l0, o o0, int v1, int v2) {
        boolean z2;
        w w2;
        w w6;
        boolean z1;
        w w1;
        int v3;
        A.checkNotNullParameter(homeTrendKeywordItem$Keyword0, "keyword");
        A.checkNotNullParameter(l0, "onClick");
        o o1 = ((s)o0).startRestartGroup(1805011504);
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
            v3 |= (((s)o1).changed(homeTrendKeywordItem$Keyword0) ? 0x100 : 0x80);
        }
        if((v2 & 8) != 0) {
            v3 |= 0xC00;
            z1 = z;
        }
        else if((v1 & 0xC00) == 0) {
            z1 = z;
            v3 |= (((s)o1).changed(z1) ? 0x800 : 0x400);
        }
        else {
            z1 = z;
        }
        if((v1 & 0x6000) == 0) {
            v3 |= (((s)o1).changedInstance(l0) ? 0x4000 : 0x2000);
        }
        if((v3 & 9363) != 9362 || !((s)o1).getSkipping()) {
            if((v2 & 1) != 0) {
                w1 = w.Companion;
            }
            if((v2 & 8) != 0) {
                z1 = false;
            }
            w w3 = SizeKt.fillMaxWidth$default(w1, 0.0f, 1, null);
            s s0 = (s)o1;
            Object object0 = s0.rememberedValue();
            if((((v3 & 0x380) == 0x100 ? 1 : 0) | ((0xE000 & v3) == 0x4000 ? 1 : 0)) != 0 || object0 == o.Companion.getEmpty()) {
                object0 = new b(29, l0, homeTrendKeywordItem$Keyword0);
                s0.updateRememberedValue(object0);
            }
            w w4 = PaddingKt.padding-VpY3zN4(ClickableKt.clickable-XHw0xAI$default(w3, false, null, null, ((a)object0), 7, null), 18.0f, 12.0f);
            d d0 = g.Companion;
            Arrangement arrangement0 = Arrangement.INSTANCE;
            n0 n00 = W0.rowMeasurePolicy(arrangement0.getStart(), d0.getCenterVertically(), s0, 0x30);
            int v4 = k.getCurrentCompositeKeyHash(s0, 0);
            androidx.compose.runtime.F f0 = s0.getCurrentCompositionLocalMap();
            w w5 = n.materializeModifier(s0, w4);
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
            if(s0.getInserting()) {
                w6 = w1;
                z.w(v4, s0, v4, p0);
            }
            else {
                w6 = w1;
                if(!A.areEqual(s0.rememberedValue(), v4)) {
                    z.w(v4, s0, v4, p0);
                }
            }
            Updater.set-impl(s0, w5, f1.getSetModifier());
            Y0 y00 = Y0.INSTANCE;
            t t0 = w.Companion;
            n0 n01 = W0.rowMeasurePolicy(arrangement0.getStart(), d0.getCenterVertically(), s0, 0x30);
            int v5 = k.getCurrentCompositeKeyHash(s0, 0);
            androidx.compose.runtime.F f2 = s0.getCurrentCompositionLocalMap();
            w w7 = n.materializeModifier(s0, t0);
            a a1 = f1.getConstructor();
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
            p p1 = z.e(f1, s0, n01, s0, f2);
            if(s0.getInserting() || !A.areEqual(s0.rememberedValue(), v5)) {
                z.w(v5, s0, v5, p1);
            }
            Updater.set-impl(s0, w7, f1.getSetModifier());
            l.a(y00.alignByBaseline(t0), androidx.compose.runtime.internal.b.rememberComposableLambda(0x48F79A86, true, new i(v, z1, v < 3), s0, 54), s0, 0x30, 0);
            i1.Spacer(SizeKt.width-3ABfNKs(t0, 6.0f), s0, 6);
            w w8 = y00.alignByBaseline(y00.weight(t0, 1.0f, false));
            k0 k00 = ud.k.nonScaledSp(c.INSTANCE.getTypography(s0, 6).getBody1(), z1, s0, v3 >> 6 & 0x70, 0);
            TextKt.Text--4IGK_g(homeTrendKeywordItem$Keyword0.getTerm(), w8, c.INSTANCE.getColors(s0, 6).getType1(s0, 0), 0L, null, null, null, 0L, null, null, 0L, Q.Companion.getEllipsis-gIe3tQ8(), false, 1, 0, null, k00, s0, 0, 0xC30, 0xD7F8);
            s0.endNode();
            i1.Spacer(X0.weight$default(y00, t0, 1.0f, false, 2, null), s0, 0);
            l.UpDownIcon(homeTrendKeywordItem$Keyword0, z1, s0, v3 >> 6 & 0x7E);
            s0.endNode();
            z2 = z1;
            w2 = w6;
        }
        else {
            ((s)o1).skipToGroupEnd();
            w2 = w1;
            z2 = z1;
        }
        u1 u10 = ((s)o1).endRestartGroup();
        if(u10 != null) {
            ((RecomposeScopeImpl)u10).updateScope(new N(w2, v, homeTrendKeywordItem$Keyword0, z2, l0, v1, v2));
        }
    }

    public static final void UpDownIcon(Keyword homeTrendKeywordItem$Keyword0, boolean z, o o0, int v) {
        s s2;
        long v4;
        A.checkNotNullParameter(homeTrendKeywordItem$Keyword0, "keyword");
        o o1 = ((s)o0).startRestartGroup(-1528252460);
        int v1 = (v & 6) == 0 ? (((s)o1).changed(homeTrendKeywordItem$Keyword0) ? 4 : 2) | v : v;
        if((v & 0x30) == 0) {
            v1 |= (((s)o1).changed(z) ? 0x20 : 16);
        }
        if((v1 & 19) != 18 || !((s)o1).getSkipping()) {
            t t0 = w.Companion;
            n0 n00 = W0.rowMeasurePolicy(Arrangement.INSTANCE.getEnd(), g.Companion.getCenterVertically(), o1, 54);
            int v2 = k.getCurrentCompositeKeyHash(o1, 0);
            s s0 = (s)o1;
            androidx.compose.runtime.F f0 = s0.getCurrentCompositionLocalMap();
            w w0 = n.materializeModifier(s0, t0);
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
            if(s0.getInserting() || !A.areEqual(s0.rememberedValue(), v2)) {
                z.w(v2, s0, v2, p0);
            }
            Updater.set-impl(s0, w0, f1.getSetModifier());
            boolean z1 = homeTrendKeywordItem$Keyword0.isNew();
            int v3 = homeTrendKeywordItem$Keyword0.getRankChange();
            if(z1) {
                s0.startReplaceGroup(0x15EAD6B6);
                l.b(S0.new_trend, Z0.acc_otable_ranking_new, s0, 0);
            }
            else if(v3 > 0) {
                s0.startReplaceGroup(0x15EAE35C);
                l.b(S0.ic_16_ranking_up, Z0.acc_otable_ranking_up, s0, 0);
            }
            else if(v3 < 0) {
                s0.startReplaceGroup(0x15EAF0C0);
                l.b(S0.ic_16_ranking_down, Z0.acc_otable_ranking_down, s0, 0);
            }
            else {
                s0.startReplaceGroup(0x15EAFD68);
                l.b(S0.ic_16_ranking_maintain, Z0.acc_otable_ranking_maintain, s0, 0);
            }
            s0.endReplaceGroup();
            if(z1 || v3 == 0) {
                s2 = s0;
                s2.startReplaceGroup(-1490810222);
            }
            else {
                s0.startReplaceGroup(0xA776FBC1);
                i1.Spacer(SizeKt.width-3ABfNKs(t0, 1.0f), s0, 6);
                String s1 = String.valueOf(Math.abs(v3));
                c c0 = c.INSTANCE;
                k0 k00 = ud.k.nonScaledSp(ud.k.bold$default(c0.getTypography(s0, 6).getCaption(), false, 1, null), z, s0, v1 & 0x70, 0);
                androidx.compose.ui.text.font.t t1 = ud.k.getRobotoFont();
                if(v3 > 0) {
                    s0.startReplaceGroup(0x15EB3557);
                    v4 = c0.getColors(s0, 6).getTypeRed(s0, 0);
                }
                else {
                    s0.startReplaceGroup(0x15EB3918);
                    v4 = c0.getColors(s0, 6).getTypeBlue(s0, 0);
                }
                s0.endReplaceGroup();
                s2 = s0;
                TextKt.Text--4IGK_g(s1, null, v4, 0L, null, null, t1, 0L, null, null, 0L, 0, false, 0, 0, null, k00, s2, 0x180000, 0, 0xFFBA);
            }
            s2.endReplaceGroup();
            s2.endNode();
        }
        else {
            ((s)o1).skipToGroupEnd();
        }
        u1 u10 = ((s)o1).endRestartGroup();
        if(u10 != null) {
            ((RecomposeScopeImpl)u10).updateScope(new j(homeTrendKeywordItem$Keyword0, z, v));
        }
    }

    public static final void a(w w0, q q0, o o0, int v, int v1) {
        int v2;
        o o1 = ((s)o0).startRestartGroup(0x43D6808F);
        if((v1 & 1) == 0) {
            v2 = (v & 6) == 0 ? (((s)o1).changed(w0) ? 4 : 2) | v : v;
        }
        else {
            v2 = v | 6;
        }
        if((v & 0x30) == 0) {
            v2 |= (((s)o1).changedInstance(q0) ? 0x20 : 16);
        }
        if((v2 & 19) != 18 || !((s)o1).getSkipping()) {
            if((v1 & 1) != 0) {
                w0 = w.Companion;
            }
            w w1 = SizeKt.sizeIn-qDBjuR0$default(w0, 24.0f, 24.0f, 0.0f, 0.0f, 12, null);
            n0 n00 = BoxKt.maybeCachedBoxMeasurePolicy(g.Companion.getCenter(), false);
            int v3 = k.getCurrentCompositeKeyHash(o1, 0);
            androidx.compose.runtime.F f0 = ((s)o1).getCurrentCompositionLocalMap();
            w w2 = n.materializeModifier(((s)o1), w1);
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
            if(((s)o2).getInserting() || !A.areEqual(((s)o2).rememberedValue(), v3)) {
                z.w(v3, ((s)o2), v3, p0);
            }
            Updater.set-impl(((s)o2), w2, f1.getSetModifier());
            q0.invoke(BoxScopeInstance.INSTANCE, ((s)o1), ((int)(v2 & 0x70 | 6)));
            ((s)o1).endNode();
        }
        else {
            ((s)o1).skipToGroupEnd();
        }
        u1 u10 = ((s)o1).endRestartGroup();
        if(u10 != null) {
            ((RecomposeScopeImpl)u10).updateScope(new Fa.q(w0, q0, v, v1, 1));
        }
    }

    public static final void b(int v, int v1, o o0, int v2) {
        o o1 = ((s)o0).startRestartGroup(-2050847922);
        int v3 = (v2 & 6) == 0 ? (((s)o1).changed(v) ? 4 : 2) | v2 : v2;
        if((v2 & 0x30) == 0) {
            v3 |= (((s)o1).changed(v1) ? 0x20 : 16);
        }
        if((v3 & 19) != 18 || !((s)o1).getSkipping()) {
            ImageKt.Image(Z.g.painterResource(v, o1, v3 & 14), Z.k.stringResource(v1, o1, v3 >> 3 & 14), null, null, null, 0.0f, null, o1, 0, 0x7C);
        }
        else {
            ((s)o1).skipToGroupEnd();
        }
        u1 u10 = ((s)o1).endRestartGroup();
        if(u10 != null) {
            ((RecomposeScopeImpl)u10).updateScope(new net.daum.android.cafe.activity.search.main.k(v, v1, v2, 0));
        }
    }
}

