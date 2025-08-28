package net.daum.android.cafe.v5.presentation.screen.home.composable.item;

import Fa.U;
import U7.l;
import U7.p;
import Vc.S;
import androidx.compose.foundation.BackgroundKt;
import androidx.compose.foundation.layout.BoxKt;
import androidx.compose.foundation.layout.PaddingKt;
import androidx.compose.foundation.layout.SizeKt;
import androidx.compose.foundation.pager.PagerState;
import androidx.compose.foundation.pager.PagerStateKt;
import androidx.compose.runtime.F;
import androidx.compose.runtime.RecomposeScopeImpl;
import androidx.compose.runtime.Updater;
import androidx.compose.runtime.internal.b;
import androidx.compose.runtime.k;
import androidx.compose.runtime.o;
import androidx.compose.runtime.s;
import androidx.compose.runtime.u1;
import androidx.compose.ui.g;
import androidx.compose.ui.graphics.e0;
import androidx.compose.ui.layout.B;
import androidx.compose.ui.layout.n0;
import androidx.compose.ui.n;
import androidx.compose.ui.node.f;
import androidx.compose.ui.t;
import androidx.compose.ui.w;
import com.google.common.base.z;
import kotlin.jvm.internal.A;
import net.daum.android.cafe.activity.cafe.menu.view.a;
import net.daum.android.cafe.extension.I;
import net.daum.android.cafe.v5.presentation.model.home.HomeBanner;
import net.daum.android.cafe.v5.presentation.model.home.HomeBannersItem;
import net.daum.android.cafe.v5.presentation.screen.composable.common.e;
import net.daum.android.cafe.v5.presentation.screen.composable.common.pager.CafeHorizontalPagerKt;
import ud.c;

public abstract class v {
    public static final void HomeBannerListItem(HomeBannersItem homeBannersItem0, l l0, o o0, int v) {
        A.checkNotNullParameter(homeBannersItem0, "item");
        A.checkNotNullParameter(l0, "onItemClick");
        o o1 = ((s)o0).startRestartGroup(-550203762);
        int v1 = (v & 6) == 0 ? (((s)o1).changedInstance(homeBannersItem0) ? 4 : 2) | v : v;
        if((v & 0x30) == 0) {
            v1 |= (((s)o1).changedInstance(l0) ? 0x20 : 16);
        }
        if((v1 & 19) != 18 || !((s)o1).getSkipping()) {
            s s0 = (s)o1;
            boolean z = s0.changedInstance(homeBannersItem0);
            Object object0 = s0.rememberedValue();
            if(z || object0 == o.Companion.getEmpty()) {
                object0 = new a(homeBannersItem0, 24);
                s0.updateRememberedValue(object0);
            }
            PagerState pagerState0 = PagerStateKt.rememberPagerState(0, 0.0f, ((U7.a)object0), s0, 0, 3);
            t t0 = w.Companion;
            n0 n00 = BoxKt.maybeCachedBoxMeasurePolicy(g.Companion.getBottomCenter(), false);
            int v2 = k.getCurrentCompositeKeyHash(s0, 0);
            F f0 = s0.getCurrentCompositionLocalMap();
            w w0 = n.materializeModifier(s0, t0);
            f f1 = androidx.compose.ui.node.g.Companion;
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
            p p0 = z.e(f1, s0, n00, s0, f0);
            if(s0.getInserting() || !A.areEqual(s0.rememberedValue(), v2)) {
                z.w(v2, s0, v2, p0);
            }
            Updater.set-impl(s0, w0, f1.getSetModifier());
            CafeHorizontalPagerKt.CafeHorizontalPager-6qCrX9Q(null, homeBannersItem0.getBanners(), pagerState0, null, null, 0.0f, 0, null, false, null, b.rememberComposableLambda(-945902637, true, new S(l0, 4), s0, 54), s0, 0, 6, 0x3F9);
            if(homeBannersItem0.getBanners().size() > 1) {
                s0.startReplaceGroup(0xD7913043);
                w w1 = PaddingKt.padding-qDBjuR0$default(t0, 0.0f, 0.0f, 0.0f, 12.0f, 7, null);
                int v3 = homeBannersItem0.getBanners().size();
                long v4 = c.INSTANCE.getColors(s0, 6).getIcOnlyBlack(s0, 0);
                long v5 = c.INSTANCE.getColors(s0, 6).getIcBannerPagingInactive(s0, 0);
                boolean z1 = s0.changed(pagerState0);
                Object object1 = s0.rememberedValue();
                if(z1 || object1 == o.Companion.getEmpty()) {
                    object1 = new net.daum.android.cafe.v5.presentation.screen.composable.common.pager.a(pagerState0, 2);
                    s0.updateRememberedValue(object1);
                }
                CafeHorizontalPagerKt.CafeHorizontalPagerIndicator-l69fT-s(w1, v3, ((U7.a)object1), v4, v5, 0.0f, 0.0f, 0.0f, 0.0f, s0, 6, 480);
            }
            else {
                s0.startReplaceGroup(-680114278);
            }
            s0.endReplaceGroup();
            s0.endNode();
        }
        else {
            ((s)o1).skipToGroupEnd();
        }
        u1 u10 = ((s)o1).endRestartGroup();
        if(u10 != null) {
            ((RecomposeScopeImpl)u10).updateScope(new U(homeBannersItem0, l0, v, 7));
        }
    }

    public static final void a(HomeBanner homeBanner0, U7.a a0, o o0, int v) {
        o o1 = ((s)o0).startRestartGroup(0x2438F9A1);
        int v1 = (v & 6) == 0 ? (((s)o1).changed(homeBanner0) ? 4 : 2) | v : v;
        if((v & 0x30) == 0) {
            v1 |= (((s)o1).changedInstance(a0) ? 0x20 : 16);
        }
        if((v1 & 19) != 18 || !((s)o1).getSkipping()) {
            t t0 = w.Companion;
            w w0 = I.buttonClickable-Vn3bF5k$default(BackgroundKt.background-bw27NRU$default(androidx.compose.ui.draw.f.clip(SizeKt.height-3ABfNKs(SizeKt.fillMaxWidth$default(PaddingKt.padding-VpY3zN4$default(t0, 18.0f, 0.0f, 2, null), 0.0f, 1, null), 108.0f), B.k.RoundedCornerShape-0680j_4(16.0f)), e0.Color(homeBanner0.getBgColor()), null, 2, null), null, null, a0, 3, null);
            n0 n00 = BoxKt.maybeCachedBoxMeasurePolicy(g.Companion.getTopStart(), false);
            int v2 = k.getCurrentCompositeKeyHash(o1, 0);
            F f0 = ((s)o1).getCurrentCompositionLocalMap();
            w w1 = n.materializeModifier(((s)o1), w0);
            f f1 = androidx.compose.ui.node.g.Companion;
            U7.a a1 = f1.getConstructor();
            if(((s)o1).getApplier() == null) {
                k.invalidApplier();
            }
            ((s)o1).startReusableNode();
            if(((s)o1).getInserting()) {
                ((s)o1).createNode(a1);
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
            e.CafeAsyncImage(SizeKt.fillMaxWidth$default(t0, 0.0f, 1, null), homeBanner0.getImageUrl(), null, homeBanner0.getName(), false, B.Companion.getFillHeight(), null, null, null, ((s)o1), 0x36186, 0x1C0);
            ((s)o1).endNode();
        }
        else {
            ((s)o1).skipToGroupEnd();
        }
        u1 u10 = ((s)o1).endRestartGroup();
        if(u10 != null) {
            ((RecomposeScopeImpl)u10).updateScope(new U(homeBanner0, a0, v, 8));
        }
    }
}

