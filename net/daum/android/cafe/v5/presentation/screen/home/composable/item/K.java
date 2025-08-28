package net.daum.android.cafe.v5.presentation.screen.home.composable.item;

import B.e;
import U7.a;
import U7.p;
import U7.q;
import Wc.t;
import androidx.compose.foundation.BackgroundKt;
import androidx.compose.foundation.ImageKt;
import androidx.compose.foundation.layout.Arrangement;
import androidx.compose.foundation.layout.BoxKt;
import androidx.compose.foundation.layout.F;
import androidx.compose.foundation.layout.G;
import androidx.compose.foundation.layout.PaddingKt;
import androidx.compose.foundation.layout.SizeKt;
import androidx.compose.foundation.layout.X0;
import androidx.compose.foundation.lazy.b;
import androidx.compose.material3.TextKt;
import androidx.compose.runtime.Updater;
import androidx.compose.runtime.o;
import androidx.compose.runtime.s;
import androidx.compose.ui.g;
import androidx.compose.ui.layout.n0;
import androidx.compose.ui.n;
import androidx.compose.ui.node.f;
import androidx.compose.ui.w;
import com.google.common.base.z;
import kotlin.L;
import kotlin.jvm.internal.A;
import net.daum.android.cafe.S0;
import net.daum.android.cafe.Z0;
import net.daum.android.cafe.v5.domain.feature.d;
import net.daum.android.cafe.v5.presentation.screen.composable.common.K;
import ud.c;

public final class k implements q {
    public final int b;

    public k(int v) {
        this.b = v;
        super();
    }

    @Override  // U7.q
    public final Object invoke(Object object0, Object object1, Object object2) {
        switch(this.b) {
            case 0: {
                A.checkNotNullParameter(((X0)object0), "$this$HomeTitle");
                if((((int)(((Integer)object2))) & 17) == 16 && ((s)(((o)object1))).getSkipping()) {
                    ((s)(((o)object1))).skipToGroupEnd();
                    return L.INSTANCE;
                }
                t.HomeTitleText-cf5BqRc(null, Z.k.stringResource(Z0.home_recommend_table, ((o)object1), 0), 0L, null, ((o)object1), 0, 13);
                return L.INSTANCE;
            }
            case 1: {
                A.checkNotNullParameter(((X0)object0), "$this$HomeTitle");
                if((((int)(((Integer)object2))) & 17) == 16 && ((s)(((o)object1))).getSkipping()) {
                    ((s)(((o)object1))).skipToGroupEnd();
                    return L.INSTANCE;
                }
                t.HomeTitleText-cf5BqRc(null, Z.k.stringResource(Z0.daum_cafe_trends, ((o)object1), 0), 0L, null, ((o)object1), 0, 13);
                return L.INSTANCE;
            }
            case 2: {
                A.checkNotNullParameter(((G)object0), "$this$HomeLayout");
                if((((int)(((Integer)object2))) & 17) == 16 && ((s)(((o)object1))).getSkipping()) {
                    ((s)(((o)object1))).skipToGroupEnd();
                    return L.INSTANCE;
                }
                t.HomeTitlePlaceholder(((o)object1), 0);
                return L.INSTANCE;
            }
            case 3: {
                A.checkNotNullParameter(((G)object0), "$this$HomeLayout");
                if((((int)(((Integer)object2))) & 17) == 16 && ((s)(((o)object1))).getSkipping()) {
                    ((s)(((o)object1))).skipToGroupEnd();
                    return L.INSTANCE;
                }
                K.CafeSimpleLineDivider-aM-cp0Q(null, 0L, 0.0f, ((o)object1), 0, 7);
                w w0 = PaddingKt.padding-qDBjuR0$default(w.Companion, 0.0f, 8.0f, 0.0f, 0.0f, 13, null);
                n0 n00 = F.columnMeasurePolicy(Arrangement.INSTANCE.getTop(), g.Companion.getStart(), ((o)object1), 0);
                int v = androidx.compose.runtime.k.getCurrentCompositeKeyHash(((o)object1), 0);
                androidx.compose.runtime.F f0 = ((s)(((o)object1))).getCurrentCompositionLocalMap();
                w w1 = n.materializeModifier(((s)(((o)object1))), w0);
                f f1 = androidx.compose.ui.node.g.Companion;
                a a0 = f1.getConstructor();
                if(((s)(((o)object1))).getApplier() == null) {
                    androidx.compose.runtime.k.invalidApplier();
                }
                ((s)(((o)object1))).startReusableNode();
                if(((s)(((o)object1))).getInserting()) {
                    ((s)(((o)object1))).createNode(a0);
                }
                else {
                    ((s)(((o)object1))).useNode();
                }
                o o1 = Updater.constructor-impl(((s)(((o)object1))));
                p p0 = z.e(f1, o1, n00, o1, f0);
                if(((s)o1).getInserting() || !A.areEqual(((s)o1).rememberedValue(), v)) {
                    z.w(v, ((s)o1), v, p0);
                }
                e.B(f1, ((s)o1), w1, ((s)(((o)object1))), -1654385041);
                for(int v1 = 0; v1 < 3; ++v1) {
                    BoxKt.Box(BackgroundKt.background-bw27NRU$default(SizeKt.height-3ABfNKs(SizeKt.fillMaxWidth$default(PaddingKt.padding-VpY3zN4$default(w.Companion, 0.0f, 12.0f, 1, null), 0.0f, 1, null), 24.0f), c.INSTANCE.getColors(((s)(((o)object1))), 6).getSkeleton(((s)(((o)object1))), 0), null, 2, null), ((s)(((o)object1))), 0);
                }
                boolean z = !z.B(((s)(((o)object1))));
                return L.INSTANCE;
            }
            case 4: {
                A.checkNotNullParameter(((String)object0), "it");
                if((((int)(((Integer)object2))) & 17) == 16 && ((s)(((o)object1))).getSkipping()) {
                    ((s)(((o)object1))).skipToGroupEnd();
                    return L.INSTANCE;
                }
                ImageKt.Image(Z.g.painterResource(S0.ic_24_like_only_red, ((o)object1), 0), null, null, null, null, 0.0f, null, ((o)object1), 0x30, 0x7C);
                return L.INSTANCE;
            }
            case 5: {
                A.checkNotNullParameter(((String)object0), "it");
                if((((int)(((Integer)object2))) & 17) == 16 && ((s)(((o)object1))).getSkipping()) {
                    ((s)(((o)object1))).skipToGroupEnd();
                    return L.INSTANCE;
                }
                w w2 = PaddingKt.padding-qDBjuR0$default(w.Companion, 0.0f, 0.0f, 4.0f, 0.0f, 11, null);
                n0 n01 = BoxKt.maybeCachedBoxMeasurePolicy(g.Companion.getTopStart(), false);
                int v2 = androidx.compose.runtime.k.getCurrentCompositeKeyHash(((o)object1), 0);
                androidx.compose.runtime.F f2 = ((s)(((o)object1))).getCurrentCompositionLocalMap();
                w w3 = n.materializeModifier(((s)(((o)object1))), w2);
                f f3 = androidx.compose.ui.node.g.Companion;
                a a1 = f3.getConstructor();
                if(((s)(((o)object1))).getApplier() == null) {
                    androidx.compose.runtime.k.invalidApplier();
                }
                ((s)(((o)object1))).startReusableNode();
                if(((s)(((o)object1))).getInserting()) {
                    ((s)(((o)object1))).createNode(a1);
                }
                else {
                    ((s)(((o)object1))).useNode();
                }
                o o2 = Updater.constructor-impl(((s)(((o)object1))));
                p p1 = z.e(f3, o2, n01, o2, f2);
                if(((s)o2).getInserting() || !A.areEqual(((s)o2).rememberedValue(), v2)) {
                    z.w(v2, ((s)o2), v2, p1);
                }
                Updater.set-impl(((s)o2), w3, f3.getSetModifier());
                ImageKt.Image(Z.g.painterResource(S0.badge_h_28_original, ((s)(((o)object1))), 0), "", null, null, null, 0.0f, null, ((s)(((o)object1))), 0x30, 0x7C);
                ((s)(((o)object1))).endNode();
                return L.INSTANCE;
            }
            case 6: {
                A.checkNotNullParameter(((b)object0), "$this$CafeLazyRow");
                if((((int)(((Integer)object2))) & 17) == 16 && ((s)(((o)object1))).getSkipping()) {
                    ((s)(((o)object1))).skipToGroupEnd();
                    return L.INSTANCE;
                }
                w w4 = PaddingKt.padding-VpY3zN4$default(w.Companion, 0.0f, 5.0f, 1, null);
                TextKt.Text--4IGK_g(Z.k.stringResource(Z0.OcafeSearchShotFragment_relate_shot, ((o)object1), 0), w4, c.INSTANCE.getColors(((o)object1), 6).getType1(((o)object1), 0), 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, ud.k.bold$default(c.INSTANCE.getTypography(((o)object1), 6).getBody4(), false, 1, null), ((o)object1), 0x30, 0, 0xFFF8);
                return L.INSTANCE;
            }
            case 7: {
                A.checkNotNullParameter(((d)object0), "it");
                rd.a.OtableRestrictedHomeBottomTabBar(((d)object0), ((o)object1), ((int)(((Integer)object2))) & 14);
                return L.INSTANCE;
            }
            case 8: {
                A.checkNotNullParameter(((G)object0), "$this$CafeNavigationBar");
                if((((int)(((Integer)object2))) & 17) == 16 && ((s)(((o)object1))).getSkipping()) {
                    ((s)(((o)object1))).skipToGroupEnd();
                    return L.INSTANCE;
                }
                TextKt.Text--4IGK_g(Z.k.stringResource(Z0.my_cafe, ((o)object1), 0), null, 0L, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, null, ((o)object1), 0, 0, 0x1FFFE);
                return L.INSTANCE;
            }
            default: {
                o o0 = (o)object1;
                ((Integer)object2).intValue();
                A.checkNotNullParameter(((d)object0), "it");
                return L.INSTANCE;
            }
        }
    }
}

