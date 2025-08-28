package net.daum.android.cafe.activity.popular.table;

import Fa.P;
import U7.p;
import U7.r;
import Wc.l;
import androidx.compose.foundation.BackgroundKt;
import androidx.compose.foundation.layout.Arrangement;
import androidx.compose.foundation.layout.BoxKt;
import androidx.compose.foundation.layout.BoxScopeInstance;
import androidx.compose.foundation.layout.F;
import androidx.compose.foundation.layout.PaddingKt;
import androidx.compose.foundation.layout.SizeKt;
import androidx.compose.foundation.lazy.b;
import androidx.compose.runtime.Updater;
import androidx.compose.runtime.k;
import androidx.compose.runtime.o;
import androidx.compose.runtime.s;
import androidx.compose.ui.d;
import androidx.compose.ui.layout.n0;
import androidx.compose.ui.n;
import androidx.compose.ui.node.f;
import androidx.compose.ui.t;
import androidx.compose.ui.w;
import com.google.common.base.z;
import g0.j;
import kotlin.L;
import kotlin.jvm.internal.A;
import net.daum.android.cafe.v5.presentation.screen.composable.ad.e;
import net.daum.android.cafe.v5.presentation.screen.composable.common.pager.CafeHorizontalPagerKt;
import net.daum.android.cafe.v5.presentation.screen.home.composable.item.b0;
import net.daum.android.cafe.v5.presentation.screen.home.composable.item.g;
import ud.c;

public final class a implements r {
    public final int b;

    public a(int v) {
        this.b = v;
        super();
    }

    @Override  // U7.r
    public final Object invoke(Object object0, Object object1, Object object2, Object object3) {
        switch(this.b) {
            case 0: {
                ((Integer)object1).intValue();
                A.checkNotNullParameter(((b)object0), "$this$items");
                if((((int)(((Integer)object3))) & 0x81) == 0x80 && ((s)(((o)object2))).getSkipping()) {
                    ((s)(((o)object2))).skipToGroupEnd();
                    return L.INSTANCE;
                }
                P.PopularMoreProgressCardItem(((o)object2), 0);
                return L.INSTANCE;
            }
            case 1: {
                ((Integer)object1).getClass();
                A.checkNotNullParameter(((androidx.compose.foundation.lazy.grid.o)object0), "$this$items");
                if((((int)(((Integer)object3))) & 0x81) == 0x80 && ((s)(((o)object2))).getSkipping()) {
                    ((s)(((o)object2))).skipToGroupEnd();
                    return L.INSTANCE;
                }
                b0.access$HomeQuickIconGridItemLayout(null, g.b, g.c, ((o)object2), 0x1B0, 1);
                return L.INSTANCE;
            }
            default: {
                j j0 = (j)object0;
                int v = (int)(((Integer)object1));
                int v1 = (int)(((Integer)object3));
                if((v1 & 0x30) == 0) {
                    v1 |= (((s)(((o)object2))).changed(v) ? 0x20 : 16);
                }
                if((v1 & 0x91) == 0x90 && ((s)(((o)object2))).getSkipping()) {
                    ((s)(((o)object2))).skipToGroupEnd();
                    return L.INSTANCE;
                }
                t t0 = w.Companion;
                w w0 = PaddingKt.padding-VpY3zN4$default(SizeKt.fillMaxWidth$default(t0, 0.0f, 1, null), l.INSTANCE.getHorizontalPadding-D9Ej5fM(), 0.0f, 2, null);
                Arrangement arrangement0 = Arrangement.INSTANCE;
                androidx.compose.foundation.layout.t t1 = arrangement0.spacedBy-0680j_4(b0.access$getDefaultVerticalSpace$p());
                d d0 = androidx.compose.ui.g.Companion;
                n0 n00 = F.columnMeasurePolicy(t1, d0.getStart(), ((o)object2), 6);
                int v2 = k.getCurrentCompositeKeyHash(((o)object2), 0);
                s s0 = (s)(((o)object2));
                androidx.compose.runtime.F f0 = s0.getCurrentCompositionLocalMap();
                w w1 = n.materializeModifier(s0, w0);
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
                Updater.set-impl(s0, w1, f1.getSetModifier());
                w w2 = androidx.compose.ui.draw.f.clip(SizeKt.height-3ABfNKs(SizeKt.fillMaxWidth$default(t0, 0.0f, 1, null), b0.access$getTabItemHeight$p()), b0.access$getTabShape$p());
                c c0 = c.INSTANCE;
                BoxKt.Box(BackgroundKt.background-bw27NRU$default(w2, c0.getColors(s0, 6).getSkeleton(s0, 0), null, 2, null), s0, 0);
                w w3 = SizeKt.height-3ABfNKs(t0, b0.access$tabPageHeight(v * 2, v));
                n0 n01 = F.columnMeasurePolicy(arrangement0.spacedBy-0680j_4(b0.access$getDefaultVerticalSpace$p()), d0.getStart(), s0, 6);
                int v3 = k.getCurrentCompositeKeyHash(s0, 0);
                androidx.compose.runtime.F f2 = s0.getCurrentCompositionLocalMap();
                w w4 = n.materializeModifier(s0, w3);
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
                p p1 = z.e(f1, s0, n01, s0, f2);
                if(s0.getInserting() || !A.areEqual(s0.rememberedValue(), v3)) {
                    z.w(v3, s0, v3, p1);
                }
                Updater.set-impl(s0, w4, f1.getSetModifier());
                w w5 = SizeKt.fillMaxWidth$default(t0, 0.0f, 1, null);
                boolean z = s0.changed(v * 2);
                Object object4 = s0.rememberedValue();
                if(z || object4 == o.Companion.getEmpty()) {
                    object4 = new androidx.room.support.c(v * 2, 11);
                    s0.updateRememberedValue(object4);
                }
                b0.access$HomeQuickIconVerticalGrid(w5, v, ((U7.l)object4), s0, v1 & 0x70 | 6, 0);
                w w6 = SizeKt.fillMaxWidth$default(t0, 0.0f, 1, null);
                n0 n02 = BoxKt.maybeCachedBoxMeasurePolicy(d0.getCenter(), false);
                int v4 = k.getCurrentCompositeKeyHash(s0, 0);
                androidx.compose.runtime.F f3 = s0.getCurrentCompositionLocalMap();
                w w7 = n.materializeModifier(s0, w6);
                U7.a a2 = f1.getConstructor();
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
                p p2 = z.e(f1, s0, n02, s0, f3);
                if(s0.getInserting() || !A.areEqual(s0.rememberedValue(), v4)) {
                    z.w(v4, s0, v4, p2);
                }
                Updater.set-impl(s0, w7, f1.getSetModifier());
                BoxKt.Box(BackgroundKt.background-bw27NRU$default(SizeKt.size-VpY3zN4(BoxScopeInstance.INSTANCE.align(t0, d0.getCenterEnd()), 69.0f, 18.0f), c0.getColors(s0, 6).getSkeleton(s0, 0), null, 2, null), s0, 0);
                Object object5 = s0.rememberedValue();
                if(object5 == o.Companion.getEmpty()) {
                    object5 = new e(17);
                    s0.updateRememberedValue(object5);
                }
                CafeHorizontalPagerKt.CafeHorizontalPagerIndicator-l69fT-s(null, 5, ((U7.a)object5), c0.getColors(s0, 6).getIc1(s0, 0), c0.getColors(s0, 6).getIcDisable(s0, 0), 0.0f, 0.0f, 0.0f, 0.0f, s0, 0x1B0, 481);
                s0.endNode();
                s0.endNode();
                s0.endNode();
                return L.INSTANCE;
            }
        }
    }
}

