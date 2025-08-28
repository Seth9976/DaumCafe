package net.daum.android.cafe.v5.presentation.screen.home.composable.item;

import B.j;
import Fa.D;
import Fa.G;
import Fa.U;
import Fa.X;
import U7.a;
import U7.l;
import U7.p;
import Va.i;
import Z7.B;
import androidx.compose.foundation.layout.Arrangement;
import androidx.compose.foundation.layout.BoxKt;
import androidx.compose.foundation.layout.SizeKt;
import androidx.compose.material3.TextKt;
import androidx.compose.runtime.A0;
import androidx.compose.runtime.F;
import androidx.compose.runtime.RecomposeScopeImpl;
import androidx.compose.runtime.Updater;
import androidx.compose.runtime.internal.b;
import androidx.compose.runtime.k;
import androidx.compose.runtime.o;
import androidx.compose.runtime.s;
import androidx.compose.runtime.saveable.RememberSaveableKt;
import androidx.compose.runtime.u1;
import androidx.compose.ui.d;
import androidx.compose.ui.g;
import androidx.compose.ui.layout.n0;
import androidx.compose.ui.n;
import androidx.compose.ui.node.f;
import androidx.compose.ui.text.k0;
import androidx.compose.ui.text.style.Q;
import androidx.compose.ui.w;
import com.google.common.base.z;
import java.util.List;
import kotlin.NoWhenBranchMatchedException;
import kotlin.jvm.internal.A;
import net.daum.android.cafe.S0;
import net.daum.android.cafe.extension.I;
import net.daum.android.cafe.v5.presentation.model.home.HomeAllCafePopularArticle;
import net.daum.android.cafe.v5.presentation.model.home.HomeAllCafePopularArticleItem.Chunked.Package;
import net.daum.android.cafe.v5.presentation.model.home.HomeAllCafePopularArticleItem.Chunked.Single;
import net.daum.android.cafe.v5.presentation.model.home.HomeAllCafePopularArticleItem.Chunked;
import net.daum.android.cafe.v5.presentation.model.home.HomeAllCafePopularArticleItem;
import net.daum.android.cafe.v5.presentation.screen.composable.ad.e;
import ud.c;

public abstract class u {
    public static final void HomeAllCafePopularListItem(HomeAllCafePopularArticleItem homeAllCafePopularArticleItem0, a a0, a a1, l l0, o o0, int v) {
        A.checkNotNullParameter(homeAllCafePopularArticleItem0, "item");
        A.checkNotNullParameter(a0, "onClickTitle");
        A.checkNotNullParameter(a1, "onClickRefresh");
        A.checkNotNullParameter(l0, "onClickArticle");
        o o1 = ((s)o0).startRestartGroup(1773311066);
        int v1 = (v & 6) == 0 ? (((s)o1).changedInstance(homeAllCafePopularArticleItem0) ? 4 : 2) | v : v;
        if((v & 0x30) == 0) {
            v1 |= (((s)o1).changedInstance(a0) ? 0x20 : 16);
        }
        if((v & 0x180) == 0) {
            v1 |= (((s)o1).changedInstance(a1) ? 0x100 : 0x80);
        }
        if((v & 0xC00) == 0) {
            v1 |= (((s)o1).changedInstance(l0) ? 0x800 : 0x400);
        }
        if((v1 & 0x493) != 1170 || !((s)o1).getSkipping()) {
            List list0 = homeAllCafePopularArticleItem0.getArticles();
            int v2 = B.coerceAtLeast(list0.size(), 1);
            Object object0 = ((s)o1).rememberedValue();
            if(object0 == o.Companion.getEmpty()) {
                object0 = new e(25);
                ((s)o1).updateRememberedValue(object0);
            }
            A0 a00 = (A0)RememberSaveableKt.rememberSaveable(new Object[0], null, null, ((a)object0), ((s)o1), 0, 6);
            Wc.o.HomeLayout-X-z6DiA(null, null, null, 0L, 0L, b.rememberComposableLambda(0x75BB45AF, true, new i(a0, 2), ((s)o1), 54), b.rememberComposableLambda(0x991B30CE, true, new D(v2, a1, a00), ((s)o1), 54), b.rememberComposableLambda(0xBC7B1BED, true, new r(list0, a00, l0), ((s)o1), 54), ((s)o1), 0xDB0000, 0x1F);
        }
        else {
            ((s)o1).skipToGroupEnd();
        }
        u1 u10 = ((s)o1).endRestartGroup();
        if(u10 != null) {
            ((RecomposeScopeImpl)u10).updateScope(new X(homeAllCafePopularArticleItem0, a0, a1, l0, v, 3));
        }
    }

    public static final void a(Chunked homeAllCafePopularArticleItem$Chunked0, l l0, o o0, int v) {
        o o1 = ((s)o0).startRestartGroup(0xD456FA1B);
        int v1 = (v & 6) == 0 ? (((s)o1).changed(homeAllCafePopularArticleItem$Chunked0) ? 4 : 2) | v : v;
        if((v & 0x30) == 0) {
            v1 |= (((s)o1).changedInstance(l0) ? 0x20 : 16);
        }
        if((v1 & 19) == 18 && ((s)o1).getSkipping()) {
            ((s)o1).skipToGroupEnd();
            goto label_36;
        }
        w w0 = SizeKt.height-3ABfNKs(SizeKt.fillMaxWidth$default(w.Companion, 0.0f, 1, null), 240.0f);
        n0 n00 = BoxKt.maybeCachedBoxMeasurePolicy(g.Companion.getTopStart(), false);
        int v2 = k.getCurrentCompositeKeyHash(o1, 0);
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
        if(((s)o2).getInserting() || !A.areEqual(((s)o2).rememberedValue(), v2)) {
            z.w(v2, ((s)o2), v2, p0);
        }
        Updater.set-impl(((s)o2), w1, f1.getSetModifier());
        boolean z = false;
        if(homeAllCafePopularArticleItem$Chunked0 instanceof Single) {
            z = true;
            ((s)o1).startReplaceGroup(0xBBC57795);
            u.d(((Single)homeAllCafePopularArticleItem$Chunked0), l0, ((s)o1), v1 & 0x70);
            ((s)o1).endReplaceGroup();
        }
        else if(homeAllCafePopularArticleItem$Chunked0 instanceof Package) {
            z = true;
            ((s)o1).startReplaceGroup(0xBBC58FD7);
            u.b(((Package)homeAllCafePopularArticleItem$Chunked0), l0, ((s)o1), v1 & 0x70);
            ((s)o1).endReplaceGroup();
        }
        if(z) {
            ((s)o1).endNode();
        label_36:
            u1 u10 = ((s)o1).endRestartGroup();
            if(u10 != null) {
                ((RecomposeScopeImpl)u10).updateScope(new U(homeAllCafePopularArticleItem$Chunked0, l0, v, 4));
            }
            return;
        }
        ((s)o1).startReplaceGroup(0xBBC56EF1);
        ((s)o1).endReplaceGroup();
        throw new NoWhenBranchMatchedException();
    }

    public static final void b(Package homeAllCafePopularArticleItem$Chunked$Package0, l l0, o o0, int v) {
        o o1 = ((s)o0).startRestartGroup(0xDF61F6DB);
        int v1 = (v & 6) == 0 ? (((s)o1).changedInstance(homeAllCafePopularArticleItem$Chunked$Package0) ? 4 : 2) | v : v;
        if((v & 0x30) == 0) {
            v1 |= (((s)o1).changedInstance(l0) ? 0x20 : 16);
        }
        if((v1 & 19) != 18 || !((s)o1).getSkipping()) {
            w w0 = SizeKt.fillMaxSize$default(w.Companion, 0.0f, 1, null);
            n0 n00 = androidx.compose.foundation.layout.F.columnMeasurePolicy(Arrangement.INSTANCE.spacedBy-0680j_4(12.0f), g.Companion.getStart(), o1, 6);
            int v2 = k.getCurrentCompositeKeyHash(o1, 0);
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
            if(((s)o2).getInserting() || !A.areEqual(((s)o2).rememberedValue(), v2)) {
                z.w(v2, ((s)o2), v2, p0);
            }
            B.e.B(f1, ((s)o2), w1, ((s)o1), 0xD43C6868);
            for(Object object0: homeAllCafePopularArticleItem$Chunked$Package0.getArticles()) {
                HomeAllCafePopularArticle homeAllCafePopularArticle0 = (HomeAllCafePopularArticle)object0;
                androidx.compose.runtime.internal.a a1 = b.rememberComposableLambda(0x81502525, true, new t(homeAllCafePopularArticle0, 0), ((s)o1), 54);
                androidx.compose.runtime.internal.a a2 = b.rememberComposableLambda(0xFDD8B6A6, true, new t(homeAllCafePopularArticle0, 1), ((s)o1), 54);
                androidx.compose.runtime.internal.a a3 = b.rememberComposableLambda(2053195815, true, new t(homeAllCafePopularArticle0, 2), ((s)o1), 54);
                boolean z = ((s)o1).changed(homeAllCafePopularArticle0);
                Object object1 = ((s)o1).rememberedValue();
                if(((v1 & 0x70) == 0x20 | z) != 0 || object1 == o.Companion.getEmpty()) {
                    object1 = new net.daum.android.cafe.v5.presentation.screen.home.composable.item.s(l0, homeAllCafePopularArticle0, 1);
                    ((s)o1).updateRememberedValue(object1);
                }
                Wc.e.HomeArticleListItem(null, null, a1, a2, a3, true, ((a)object1), ((s)o1), 0x36D80, 3);
            }
            boolean z1 = !z.B(((s)o1));
        }
        else {
            ((s)o1).skipToGroupEnd();
        }
        u1 u10 = ((s)o1).endRestartGroup();
        if(u10 != null) {
            ((RecomposeScopeImpl)u10).updateScope(new U(homeAllCafePopularArticleItem$Chunked$Package0, l0, v, 6));
        }
    }

    public static final void c(int v, int v1, a a0, o o0, int v2) {
        o o1 = ((s)o0).startRestartGroup(0xA7147830);
        int v3 = (v2 & 6) == 0 ? (((s)o1).changed(v) ? 4 : 2) | v2 : v2;
        if((v2 & 0x30) == 0) {
            v3 |= (((s)o1).changed(v1) ? 0x20 : 16);
        }
        if((v2 & 0x180) == 0) {
            v3 |= (((s)o1).changedInstance(a0) ? 0x100 : 0x80);
        }
        if((v3 & 0x93) != 0x92 || !((s)o1).getSkipping()) {
            Wc.g.HomeButton(null, true, a0, b.rememberComposableLambda(0x1F5F76D9, true, new q(v, v1), o1, 54), o1, v3 & 0x380 | 0xC30, 1);
        }
        else {
            ((s)o1).skipToGroupEnd();
        }
        u1 u10 = ((s)o1).endRestartGroup();
        if(u10 != null) {
            ((RecomposeScopeImpl)u10).updateScope(new Wc.b(v, v1, a0, v2));
        }
    }

    public static final void d(Single homeAllCafePopularArticleItem$Chunked$Single0, l l0, o o0, int v) {
        o o1 = ((s)o0).startRestartGroup(311143401);
        int v1 = (v & 6) == 0 ? (((s)o1).changed(homeAllCafePopularArticleItem$Chunked$Single0) ? 4 : 2) | v : v;
        if((v & 0x30) == 0) {
            v1 |= (((s)o1).changedInstance(l0) ? 0x20 : 16);
        }
        if((v1 & 19) != 18 || !((s)o1).getSkipping()) {
            HomeAllCafePopularArticle homeAllCafePopularArticle0 = homeAllCafePopularArticleItem$Chunked$Single0.getArticle();
            androidx.compose.ui.t t0 = w.Companion;
            w w0 = SizeKt.fillMaxSize$default(t0, 0.0f, 1, null);
            s s0 = (s)o1;
            boolean z = s0.changed(homeAllCafePopularArticle0);
            Object object0 = s0.rememberedValue();
            if(((v1 & 0x70) == 0x20 | z) != 0 || object0 == o.Companion.getEmpty()) {
                object0 = new net.daum.android.cafe.v5.presentation.screen.home.composable.item.s(l0, homeAllCafePopularArticle0, 0);
                s0.updateRememberedValue(object0);
            }
            w w1 = I.buttonClickable-Vn3bF5k$default(w0, null, null, ((a)object0), 3, null);
            Arrangement arrangement0 = Arrangement.INSTANCE;
            d d0 = g.Companion;
            n0 n00 = androidx.compose.foundation.layout.F.columnMeasurePolicy(arrangement0.getSpaceBetween(), d0.getStart(), s0, 6);
            int v2 = k.getCurrentCompositeKeyHash(s0, 0);
            F f0 = s0.getCurrentCompositionLocalMap();
            w w2 = n.materializeModifier(s0, w1);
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
            Updater.set-impl(s0, w2, f1.getSetModifier());
            n0 n01 = androidx.compose.foundation.layout.F.columnMeasurePolicy(arrangement0.spacedBy-0680j_4(2.0f), d0.getStart(), s0, 6);
            int v3 = k.getCurrentCompositeKeyHash(s0, 0);
            F f2 = s0.getCurrentCompositionLocalMap();
            w w3 = n.materializeModifier(s0, t0);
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
            if(s0.getInserting() || !A.areEqual(s0.rememberedValue(), v3)) {
                z.w(v3, s0, v3, p1);
            }
            Updater.set-impl(s0, w3, f1.getSetModifier());
            int v4 = Q.Companion.getEllipsis-gIe3tQ8();
            k0 k00 = ud.k.nonScaledSp(c.INSTANCE.getTypography(s0, 6).getBody1(), false, s0, 0, 1);
            TextKt.Text--4IGK_g(homeAllCafePopularArticle0.getTitle(), null, c.INSTANCE.getColors(s0, 6).getType1(s0, 0), 0L, null, null, null, 0L, null, null, 0L, v4, false, 2, 0, null, k00, s0, 0, 0xC30, 0xD7FA);
            int v5 = Q.Companion.getEllipsis-gIe3tQ8();
            k0 k01 = ud.k.nonScaledSp(c.INSTANCE.getTypography(s0, 6).getBody4(), false, s0, 0, 1);
            TextKt.Text--4IGK_g(homeAllCafePopularArticle0.getGrpName(), null, c.INSTANCE.getColors(s0, 6).getType3(s0, 0), 0L, null, null, null, 0L, null, null, 0L, v5, false, 1, 0, null, k01, s0, 0, 0xC30, 0xD7FA);
            s0.endNode();
            w w4 = SizeKt.height-3ABfNKs(SizeKt.fillMaxWidth$default(t0, 0.0f, 1, null), 160.0f);
            int v6 = S0.img_placeholder_cafe_160;
            j j0 = B.k.RoundedCornerShape-0680j_4(12.0f);
            net.daum.android.cafe.v5.presentation.screen.composable.common.e.CafeAsyncImage(w4, homeAllCafePopularArticle0.getLargeImage(), v6, "", false, null, net.daum.android.cafe.v5.presentation.screen.composable.common.e.getDefaultImageBorder(s0, 0), j0, null, s0, 0x6C06, 0x120);
            s0.endNode();
        }
        else {
            ((s)o1).skipToGroupEnd();
        }
        u1 u10 = ((s)o1).endRestartGroup();
        if(u10 != null) {
            ((RecomposeScopeImpl)u10).updateScope(new U(homeAllCafePopularArticleItem$Chunked$Single0, l0, v, 5));
        }
    }

    public static final void e(a a0, o o0, int v) {
        o o1 = ((s)o0).startRestartGroup(0x1EE623D5);
        int v1 = (v & 6) == 0 ? (((s)o1).changedInstance(a0) ? 4 : 2) | v : v;
        if((v1 & 3) != 2 || !((s)o1).getSkipping()) {
            Wc.t.HomeTitle(a0, net.daum.android.cafe.v5.presentation.screen.home.composable.item.b.INSTANCE.getLambda$-82944574$app_prodRelease(), null, net.daum.android.cafe.v5.presentation.screen.home.composable.item.b.INSTANCE.getLambda$1745899992$app_prodRelease(), o1, v1 & 14 | 0xC30, 4);
        }
        else {
            ((s)o1).skipToGroupEnd();
        }
        u1 u10 = ((s)o1).endRestartGroup();
        if(u10 != null) {
            ((RecomposeScopeImpl)u10).updateScope(new G(a0, v, 2));
        }
    }
}

