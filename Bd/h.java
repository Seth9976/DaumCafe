package bd;

import Ca.b;
import Fa.M;
import U7.a;
import U7.l;
import U7.p;
import Vc.r0;
import Wc.q;
import androidx.compose.foundation.ImageKt;
import androidx.compose.foundation.layout.Arrangement;
import androidx.compose.foundation.layout.PaddingKt;
import androidx.compose.foundation.layout.SizeKt;
import androidx.compose.foundation.layout.W0;
import androidx.compose.foundation.layout.X0;
import androidx.compose.foundation.layout.Y0;
import androidx.compose.foundation.layout.i1;
import androidx.compose.material3.TextKt;
import androidx.compose.runtime.F;
import androidx.compose.runtime.RecomposeScopeImpl;
import androidx.compose.runtime.Updater;
import androidx.compose.runtime.k;
import androidx.compose.runtime.o;
import androidx.compose.runtime.s;
import androidx.compose.runtime.u1;
import androidx.compose.ui.d;
import androidx.compose.ui.g;
import androidx.compose.ui.graphics.painter.Painter;
import androidx.compose.ui.layout.n0;
import androidx.compose.ui.n;
import androidx.compose.ui.node.f;
import androidx.compose.ui.t;
import androidx.compose.ui.text.font.T;
import androidx.compose.ui.text.k0;
import androidx.compose.ui.text.style.P;
import androidx.compose.ui.text.style.Q;
import androidx.compose.ui.w;
import com.google.common.base.z;
import kotlin.NoWhenBranchMatchedException;
import kotlin.jvm.internal.A;
import net.daum.android.cafe.S0;
import net.daum.android.cafe.Z0;
import net.daum.android.cafe.favorite.FavoriteState;
import net.daum.android.cafe.v5.domain.model.OtableRankingInfoModel;
import net.daum.android.cafe.v5.domain.model.RankingChangedModel;
import net.daum.android.cafe.v5.presentation.model.OtableExploreItem;
import net.daum.android.cafe.v5.presentation.screen.composable.cafe.CafeFavoriteKt;
import net.daum.android.cafe.v5.presentation.screen.composable.common.e;
import net.daum.android.cafe.v5.presentation.screen.composable.common.i;
import ud.c;

public abstract class h {
    public static final void OtableExploreInfo(w w0, OtableRankingInfoModel otableRankingInfoModel0, OtableExploreItem otableExploreItem0, p p0, p p1, o o0, int v, int v1) {
        p p4;
        OtableRankingInfoModel otableRankingInfoModel2;
        w w2;
        p p8;
        String s1;
        p p5;
        p p3;
        p p2;
        OtableRankingInfoModel otableRankingInfoModel1;
        w w1;
        int v2;
        A.checkNotNullParameter(otableExploreItem0, "table");
        o o1 = ((s)o0).startRestartGroup(1092342951);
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
            otableRankingInfoModel1 = otableRankingInfoModel0;
        }
        else if((v & 0x30) == 0) {
            otableRankingInfoModel1 = otableRankingInfoModel0;
            v2 |= (((s)o1).changed(otableRankingInfoModel1) ? 0x20 : 16);
        }
        else {
            otableRankingInfoModel1 = otableRankingInfoModel0;
        }
        if((v & 0x180) == 0) {
            v2 |= (((s)o1).changedInstance(otableExploreItem0) ? 0x100 : 0x80);
        }
        if((v1 & 8) != 0) {
            v2 |= 0xC00;
            p2 = p0;
        }
        else if((v & 0xC00) == 0) {
            p2 = p0;
            v2 |= (((s)o1).changedInstance(p2) ? 0x800 : 0x400);
        }
        else {
            p2 = p0;
        }
        if((v1 & 16) != 0) {
            v2 |= 0x6000;
            p3 = p1;
        }
        else if((v & 0x6000) == 0) {
            p3 = p1;
            v2 |= (((s)o1).changedInstance(p3) ? 0x4000 : 0x2000);
        }
        else {
            p3 = p1;
        }
        if((v2 & 9363) != 9362 || !((s)o1).getSkipping()) {
            if((v1 & 1) != 0) {
                w1 = w.Companion;
            }
            if((v1 & 2) != 0) {
                otableRankingInfoModel1 = null;
            }
            if((v1 & 8) != 0) {
                Object object0 = ((s)o1).rememberedValue();
                if(object0 == o.Companion.getEmpty()) {
                    object0 = new b(16);
                    ((s)o1).updateRememberedValue(object0);
                }
                p2 = (p)object0;
            }
            if((v1 & 16) == 0) {
                p5 = p3;
            }
            else {
                Object object1 = ((s)o1).rememberedValue();
                if(object1 == o.Companion.getEmpty()) {
                    object1 = new b(17);
                    ((s)o1).updateRememberedValue(object1);
                }
                p5 = (p)object1;
            }
            if(otableExploreItem0.getName().length() > 15) {
                String s = otableExploreItem0.getName().substring(0, 15);
                A.checkNotNullExpressionValue(s, "substring(...)");
                s1 = s + "...";
            }
            else {
                s1 = otableExploreItem0.getName();
            }
            w w3 = SizeKt.defaultMinSize-VpY3zN4$default(PaddingKt.padding-3ABfNKs(SizeKt.wrapContentHeight$default(SizeKt.fillMaxWidth$default(w1, 0.0f, 1, null), null, false, 3, null), 16.0f), 0.0f, 74.0f, 1, null);
            Arrangement arrangement0 = Arrangement.INSTANCE;
            d d0 = g.Companion;
            n0 n00 = W0.rowMeasurePolicy(arrangement0.getStart(), d0.getTop(), o1, 0);
            int v3 = k.getCurrentCompositeKeyHash(o1, 0);
            s s2 = (s)o1;
            F f0 = s2.getCurrentCompositionLocalMap();
            w w4 = n.materializeModifier(s2, w3);
            f f1 = androidx.compose.ui.node.g.Companion;
            a a0 = f1.getConstructor();
            if(s2.getApplier() == null) {
                k.invalidApplier();
            }
            s2.startReusableNode();
            if(s2.getInserting()) {
                s2.createNode(a0);
            }
            else {
                s2.useNode();
            }
            p p6 = z.e(f1, s2, n00, s2, f0);
            if(s2.getInserting() || !A.areEqual(s2.rememberedValue(), v3)) {
                z.w(v3, s2, v3, p6);
            }
            Updater.set-impl(s2, w4, f1.getSetModifier());
            Y0 y00 = Y0.INSTANCE;
            t t0 = w.Companion;
            e.CafeCircleAsyncImage(SizeKt.size-3ABfNKs(t0, 48.0f), otableExploreItem0.getImageUrl().getSmall(), S0.img_placeholder_table_oval_120_120, false, "", null, e.getDefaultImageBorder(s2, 0), s2, 0x6006, 40);
            i1.Spacer(SizeKt.width-3ABfNKs(t0, 12.0f), s2, 6);
            w w5 = X0.weight$default(y00, t0, 1.0f, false, 2, null);
            n0 n01 = androidx.compose.foundation.layout.F.columnMeasurePolicy(arrangement0.spacedBy-0680j_4(2.0f), d0.getStart(), s2, 6);
            int v4 = k.getCurrentCompositeKeyHash(s2, 0);
            F f2 = s2.getCurrentCompositionLocalMap();
            w w6 = n.materializeModifier(s2, w5);
            a a1 = f1.getConstructor();
            if(s2.getApplier() == null) {
                k.invalidApplier();
            }
            s2.startReusableNode();
            if(s2.getInserting()) {
                s2.createNode(a1);
            }
            else {
                s2.useNode();
            }
            p p7 = z.e(f1, s2, n01, s2, f2);
            if(s2.getInserting()) {
                p8 = p2;
                z.w(v4, s2, v4, p7);
            }
            else {
                p8 = p2;
                if(!A.areEqual(s2.rememberedValue(), v4)) {
                    z.w(v4, s2, v4, p7);
                }
            }
            Updater.set-impl(s2, w6, f1.getSetModifier());
            n0 n02 = W0.rowMeasurePolicy(arrangement0.getStart(), d0.getCenterVertically(), s2, 0x30);
            int v5 = k.getCurrentCompositeKeyHash(s2, 0);
            F f3 = s2.getCurrentCompositionLocalMap();
            w w7 = n.materializeModifier(s2, t0);
            a a2 = f1.getConstructor();
            if(s2.getApplier() == null) {
                k.invalidApplier();
            }
            s2.startReusableNode();
            if(s2.getInserting()) {
                s2.createNode(a2);
            }
            else {
                s2.useNode();
            }
            p p9 = z.e(f1, s2, n02, s2, f3);
            if(s2.getInserting() || !A.areEqual(s2.rememberedValue(), v5)) {
                z.w(v5, s2, v5, p9);
            }
            Updater.set-impl(s2, w7, f1.getSetModifier());
            if(otableRankingInfoModel1 == null) {
                s2.startReplaceGroup(0x8DEEEA9D);
            }
            else {
                s2.startReplaceGroup(0x8E1F4CCF);
                h.c(null, otableRankingInfoModel1.getRanking(), otableRankingInfoModel1.getRankingChanged(), s2, 0);
                i1.Spacer(SizeKt.width-3ABfNKs(t0, 6.0f), s2, 6);
            }
            s2.endReplaceGroup();
            if(bd.g.$EnumSwitchMapping$0[otableExploreItem0.getTableType().ordinal()] == 1) {
                s2.startReplaceGroup(-1910194659);
                w w8 = SizeKt.size-VpY3zN4(t0, 16.0f, 16.0f);
                ImageKt.Image(Z.g.painterResource(S0.ic_badge_certified_16_16, s2, 0), Z.k.stringResource(Z0.acc_otable_certified_table, s2, 0), w8, null, null, 0.0f, null, s2, 0x180, 120);
                i1.Spacer(SizeKt.width-3ABfNKs(t0, 4.0f), s2, 6);
            }
            else {
                s2.startReplaceGroup(-1909766053);
            }
            s2.endReplaceGroup();
            w w9 = y00.weight(t0, 1.0f, false);
            c c0 = c.INSTANCE;
            long v6 = c0.getColors(s2, 6).getType1(s2, 0);
            P p10 = Q.Companion;
            TextKt.Text--4IGK_g(s1, w9, v6, g0.F.getSp(16), null, null, null, 0L, null, null, 0L, p10.getEllipsis-gIe3tQ8(), false, 1, 0, null, null, s2, 0xC00, 0xC30, 0x1D7F0);
            if(otableRankingInfoModel1 == null || !otableRankingInfoModel1.isHot()) {
                s2.startReplaceGroup(0x8DEEEA9D);
            }
            else {
                s2.startReplaceGroup(0x8E3160C5);
                i1.Spacer(SizeKt.width-3ABfNKs(t0, 4.0f), s2, 6);
                i.CafeBadgeText-JIo3BtE(null, "HOT", PaddingKt.PaddingValues-YgX7TsA(4.0f, 2.0f), k0.copy-p1EtxEg$default(i.getDefaultCafeBadgeTextStyle(s2, 0), 0L, net.daum.android.cafe.extension.o.getTextDp(8, s2, 6), null, null, null, null, null, 0L, null, null, null, 0L, null, null, null, 0, 0, 0L, null, null, null, 0, 0, null, 0xFFFFFD, null), 0L, 0L, 0L, null, s2, 0x1B0, 0xF1);
            }
            s2.endReplaceGroup();
            s2.endNode();
            TextKt.Text--4IGK_g(otableExploreItem0.getDescription(), SizeKt.fillMaxWidth$default(PaddingKt.padding-qDBjuR0$default(t0, 0.0f, 4.0f, 0.0f, 0.0f, 13, null), 0.0f, 1, null), c0.getColors(s2, 6).getType2(s2, 0), g0.F.getSp(13), null, null, null, 0L, null, null, 0L, p10.getEllipsis-gIe3tQ8(), false, 2, 0, null, null, s2, 0xC30, 0xC30, 0x1D7F0);
            h.b(PaddingKt.padding-qDBjuR0$default(t0, 0.0f, 8.0f, 0.0f, 0.0f, 13, null), otableExploreItem0.getGuestCount(), otableExploreItem0.getFavoriteUserCount(), otableExploreItem0.getPostCount(), s2, 6);
            s2.endNode();
            i1.Spacer(SizeKt.width-3ABfNKs(t0, 12.0f), s2, 6);
            if(otableExploreItem0.isCertified()) {
                s2.startReplaceGroup(0x1F766497);
            }
            else {
                s2.startReplaceGroup(0x1FC90846);
                CafeFavoriteKt.CafeFavoriteButtonWithPopupMenu(null, otableExploreItem0.getTableId(), ((FavoriteState)otableExploreItem0.getFavoriteState().getValue()), false, p8, p5, s2, v2 << 3 & 0x7E000, 9);
            }
            s2.endReplaceGroup();
            s2.endNode();
            otableRankingInfoModel2 = otableRankingInfoModel1;
            w2 = w1;
            p3 = p5;
            p4 = p8;
        }
        else {
            ((s)o1).skipToGroupEnd();
            w2 = w1;
            otableRankingInfoModel2 = otableRankingInfoModel1;
            p4 = p2;
        }
        u1 u10 = ((s)o1).endRestartGroup();
        if(u10 != null) {
            ((RecomposeScopeImpl)u10).updateScope(new r0(w2, otableRankingInfoModel2, otableExploreItem0, p4, p3, v, v1));
        }
    }

    public static final void a(w w0, String s, String s1, String s2, o o0, int v, int v1) {
        w w1;
        t t1;
        s s5;
        String s3;
        o o1 = ((s)o0).startRestartGroup(0x970F62FF);
        int v2 = (v & 0x30) == 0 ? v | 6 | (((s)o1).changed(s) ? 0x20 : 16) : v | 6;
        if((v & 0x180) == 0) {
            v2 |= (((s)o1).changed(s1) ? 0x100 : 0x80);
        }
        if((v1 & 8) != 0) {
            v2 |= 0xC00;
            s3 = s2;
        }
        else if((v & 0xC00) == 0) {
            s3 = s2;
            v2 |= (((s)o1).changed(s3) ? 0x800 : 0x400);
        }
        else {
            s3 = s2;
        }
        if((v2 & 0x493) != 1170 || !((s)o1).getSkipping()) {
            t t0 = w.Companion;
            String s4 = (v1 & 8) == 0 ? s3 : null;
            n0 n00 = W0.rowMeasurePolicy(Arrangement.INSTANCE.getStart(), g.Companion.getCenterVertically(), o1, 0x30);
            int v3 = k.getCurrentCompositeKeyHash(o1, 0);
            F f0 = ((s)o1).getCurrentCompositionLocalMap();
            w w2 = n.materializeModifier(((s)o1), t0);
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
            Y0 y00 = Y0.INSTANCE;
            TextKt.Text--4IGK_g(s, y00.alignByBaseline(t0), 0L, g0.F.getSp(12), null, null, null, 0L, null, null, 0L, 0, false, 1, 0, null, null, ((s)o1), v2 >> 3 & 14 | 0xC00, 0xC00, 0x1DFF4);
            i1.Spacer(SizeKt.width-3ABfNKs(t0, 2.0f), ((s)o1), 6);
            TextKt.Text--4IGK_g(s1, y00.alignByBaseline(t0), 0L, g0.F.getSp(11), null, null, null, 0L, null, null, 0L, Q.Companion.getEllipsis-gIe3tQ8(), false, 1, 0, null, null, ((s)o1), v2 >> 6 & 14 | 0xC00, 0xC30, 120820);
            if(s4 == null) {
                s5 = (s)o1;
                t1 = t0;
                s5.startReplaceGroup(-1052857305);
            }
            else {
                s5 = (s)o1;
                s5.startReplaceGroup(0xC1B8BFE8);
                t1 = t0;
                TextKt.Text--4IGK_g(s4, y00.alignByBaseline(t1), 0L, g0.F.getSp(11), null, null, null, 0L, null, null, 0L, 0, false, 1, 0, null, null, s5, v2 >> 9 & 14 | 0xC00, 0xC00, 0x1DFF4);
            }
            s5.endReplaceGroup();
            s5.endNode();
            s3 = s4;
            w1 = t1;
        }
        else {
            ((s)o1).skipToGroupEnd();
            w1 = w0;
        }
        u1 u10 = ((s)o1).endRestartGroup();
        if(u10 != null) {
            ((RecomposeScopeImpl)u10).updateScope(new q(w1, s, s1, s3, v, v1, 1));
        }
    }

    public static final void b(w w0, int v, int v1, long v2, o o0, int v3) {
        o o1 = ((s)o0).startRestartGroup(0x80F6E46B);
        int v4 = (v3 & 6) == 0 ? (((s)o1).changed(w0) ? 4 : 2) | v3 : v3;
        if((v3 & 0x30) == 0) {
            v4 |= (((s)o1).changed(v) ? 0x20 : 16);
        }
        if((v3 & 0x180) == 0) {
            v4 |= (((s)o1).changed(v1) ? 0x100 : 0x80);
        }
        if((v3 & 0xC00) == 0) {
            v4 |= (((s)o1).changed(v2) ? 0x800 : 0x400);
        }
        if((v4 & 0x493) != 1170 || !((s)o1).getSkipping()) {
            n0 n00 = W0.rowMeasurePolicy(Arrangement.INSTANCE.getStart(), g.Companion.getCenterVertically(), o1, 0x30);
            int v5 = k.getCurrentCompositeKeyHash(o1, 0);
            F f0 = ((s)o1).getCurrentCompositionLocalMap();
            w w1 = n.materializeModifier(((s)o1), w0);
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
            if(((s)o2).getInserting() || !A.areEqual(((s)o2).rememberedValue(), v5)) {
                z.w(v5, ((s)o2), v5, p0);
            }
            Updater.set-impl(((s)o2), w1, f1.getSetModifier());
            TextKt.ProvideTextStyle(k0.copy-p1EtxEg$default(((k0)((s)o1).consume(TextKt.getLocalTextStyle())), c.INSTANCE.getColors(((s)o1), 6).getType3(((s)o1), 0), 0L, null, null, null, null, null, 0L, null, null, null, 0L, null, null, null, 0, 0, 0L, null, null, null, 0, 0, null, 0xFFFFFE, null), androidx.compose.runtime.internal.b.rememberComposableLambda(0x9FE976C0, true, new bd.e(v, v1, v2), ((s)o1), 54), ((s)o1), 0x30);
            ((s)o1).endNode();
        }
        else {
            ((s)o1).skipToGroupEnd();
        }
        u1 u10 = ((s)o1).endRestartGroup();
        if(u10 != null) {
            ((RecomposeScopeImpl)u10).updateScope(new bd.f(w0, v, v1, v2, v3));
        }
    }

    public static final void c(w w0, int v, RankingChangedModel rankingChangedModel0, o o0, int v1) {
        w w1;
        String s1;
        int v4;
        o o1 = ((s)o0).startRestartGroup(0x1FFFA5AA);
        int v2 = (v1 & 0x30) == 0 ? v1 | 6 | (((s)o1).changed(v) ? 0x20 : 16) : v1 | 6;
        if((v1 & 0x180) == 0) {
            v2 |= (((s)o1).changed(rankingChangedModel0.ordinal()) ? 0x100 : 0x80);
        }
        if((v2 & 0x93) != 0x92 || !((s)o1).getSkipping()) {
            t t0 = w.Companion;
            String s = Z.k.stringResource(Z0.acc_otable_ranking_info, new Object[]{v}, o1, 0);
            n0 n00 = W0.rowMeasurePolicy(Arrangement.INSTANCE.getStart(), g.Companion.getCenterVertically(), o1, 0x30);
            int v3 = k.getCurrentCompositeKeyHash(o1, 0);
            F f0 = ((s)o1).getCurrentCompositionLocalMap();
            w w2 = n.materializeModifier(((s)o1), t0);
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
            boolean z = ((s)o1).changed(s);
            Object object0 = ((s)o1).rememberedValue();
            if(z || object0 == o.Companion.getEmpty()) {
                object0 = new M(s, 4);
                ((s)o1).updateRememberedValue(object0);
            }
            TextKt.Text--4IGK_g(String.valueOf(v), androidx.compose.ui.semantics.q.semantics$default(t0, false, ((l)object0), 1, null), c.INSTANCE.getColors(((s)o1), 6).getType1(((s)o1), 0), g0.F.getSp(16), null, T.Companion.getBold(), null, 0L, null, null, 0L, 0, false, 0, 0, null, null, ((s)o1), 0x30C00, 0, 0x1FFD0);
            i1.Spacer(SizeKt.width-3ABfNKs(t0, 4.0f), ((s)o1), 6);
            int[] arr_v = bd.g.$EnumSwitchMapping$1;
            switch(arr_v[rankingChangedModel0.ordinal()]) {
                case 1: {
                    v4 = S0.rank_up;
                    break;
                }
                case 2: {
                    v4 = S0.rank_down;
                    break;
                }
                case 3: {
                    v4 = S0.rank_no_change;
                    break;
                }
                default: {
                    throw new NoWhenBranchMatchedException();
                }
            }
            Painter painter0 = Z.g.painterResource(v4, ((s)o1), 0);
            switch(arr_v[rankingChangedModel0.ordinal()]) {
                case 1: {
                    ((s)o1).startReplaceGroup(0x25384181);
                    s1 = Z.k.stringResource(Z0.acc_otable_ranking_up, ((s)o1), 0);
                    ((s)o1).endReplaceGroup();
                    break;
                }
                case 2: {
                    ((s)o1).startReplaceGroup(0x25384D83);
                    s1 = Z.k.stringResource(Z0.acc_otable_ranking_down, ((s)o1), 0);
                    ((s)o1).endReplaceGroup();
                    break;
                }
                case 3: {
                    ((s)o1).startReplaceGroup(624450086);
                    s1 = Z.k.stringResource(Z0.acc_otable_ranking_neutral, ((s)o1), 0);
                    ((s)o1).endReplaceGroup();
                    break;
                }
                default: {
                    ((s)o1).startReplaceGroup(0x25383A5B);
                    ((s)o1).endReplaceGroup();
                    throw new NoWhenBranchMatchedException();
                }
            }
            ImageKt.Image(painter0, s1, null, null, null, 0.0f, null, ((s)o1), 0, 0x7C);
            ((s)o1).endNode();
            w1 = t0;
        }
        else {
            ((s)o1).skipToGroupEnd();
            w1 = w0;
        }
        u1 u10 = ((s)o1).endRestartGroup();
        if(u10 != null) {
            ((RecomposeScopeImpl)u10).updateScope(new Fa.k(w1, v, rankingChangedModel0, v1, 5));
        }
    }
}

