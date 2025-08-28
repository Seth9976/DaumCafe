package net.daum.android.cafe.v5.presentation.screen.home.composable.item;

import U7.a;
import U7.l;
import U7.p;
import U7.q;
import androidx.compose.foundation.layout.Arrangement;
import androidx.compose.foundation.layout.BoxKt;
import androidx.compose.foundation.layout.BoxScopeInstance;
import androidx.compose.foundation.layout.G;
import androidx.compose.foundation.layout.PaddingKt;
import androidx.compose.foundation.layout.SizeKt;
import androidx.compose.foundation.layout.i1;
import androidx.compose.material3.TextKt;
import androidx.compose.runtime.A0;
import androidx.compose.runtime.F;
import androidx.compose.runtime.Updater;
import androidx.compose.runtime.k;
import androidx.compose.runtime.o;
import androidx.compose.runtime.s;
import androidx.compose.ui.d;
import androidx.compose.ui.g;
import androidx.compose.ui.layout.n0;
import androidx.compose.ui.n;
import androidx.compose.ui.node.f;
import androidx.compose.ui.t;
import androidx.compose.ui.text.k0;
import androidx.compose.ui.text.style.Q;
import androidx.compose.ui.w;
import com.google.common.base.z;
import java.util.List;
import kotlin.L;
import kotlin.collections.s0;
import kotlin.jvm.internal.A;
import net.daum.android.cafe.extension.I;
import net.daum.android.cafe.v5.presentation.model.home.HomeAllCafePopularArticleItem.Chunked;
import net.daum.android.cafe.v5.presentation.model.home.HomeCategoryPopularArticleItem.CategoryAndArticles;
import net.daum.android.cafe.v5.presentation.model.home.HomeCategoryPopularArticleItem;
import net.daum.android.cafe.v5.presentation.model.home.HomeMyCafePopularArticleItem;
import net.daum.android.cafe.v5.presentation.screen.composable.common.K;
import net.daum.android.cafe.v5.presentation.screen.composable.common.V;
import ud.c;

public final class r implements q {
    public final int b;
    public final l c;
    public final Object d;
    public final Object e;

    public r(Object object0, l l0, l l1, int v) {
        this.b = v;
        this.d = object0;
        this.c = l0;
        this.e = l1;
        super();
    }

    public r(List list0, A0 a00, l l0) {
        this.b = 0;
        super();
        this.d = list0;
        this.e = a00;
        this.c = l0;
    }

    @Override  // U7.q
    public final Object invoke(Object object0, Object object1, Object object2) {
        switch(this.b) {
            case 0: {
                A.checkNotNullParameter(((G)object0), "$this$HomeLayout");
                if((((int)(((Integer)object2))) & 17) == 16 && ((s)(((o)object1))).getSkipping()) {
                    ((s)(((o)object1))).skipToGroupEnd();
                    return L.INSTANCE;
                }
                int v = ((A0)this.e).getIntValue();
                Chunked homeAllCafePopularArticleItem$Chunked0 = (Chunked)s0.getOrNull(((List)this.d), v);
                if(homeAllCafePopularArticleItem$Chunked0 == null) {
                    ((s)(((o)object1))).startReplaceGroup(0xBA576984);
                }
                else {
                    ((s)(((o)object1))).startReplaceGroup(0xBA576985);
                    u.a(homeAllCafePopularArticleItem$Chunked0, this.c, ((s)(((o)object1))), 0);
                }
                ((s)(((o)object1))).endReplaceGroup();
                i1.Spacer(SizeKt.size-3ABfNKs(w.Companion, 16.0f), ((o)object1), 6);
                return L.INSTANCE;
            }
            case 1: {
                A.checkNotNullParameter(((G)object0), "$this$HomeLayout");
                if((((int)(((Integer)object2))) & 17) == 16 && ((s)(((o)object1))).getSkipping()) {
                    ((s)(((o)object1))).skipToGroupEnd();
                    return L.INSTANCE;
                }
                net.daum.android.cafe.v5.presentation.screen.home.composable.item.A.c(((HomeCategoryPopularArticleItem)this.d), this.c, ((l)this.e), ((o)object1), 0);
                return L.INSTANCE;
            }
            case 2: {
                A.checkNotNullParameter(((G)object0), "$this$Card");
                if((((int)(((Integer)object2))) & 17) == 16 && ((s)(((o)object1))).getSkipping()) {
                    ((s)(((o)object1))).skipToGroupEnd();
                    return L.INSTANCE;
                }
                t t0 = w.Companion;
                d d0 = g.Companion;
                n0 n00 = BoxKt.maybeCachedBoxMeasurePolicy(d0.getTopStart(), false);
                int v1 = k.getCurrentCompositeKeyHash(((o)object1), 0);
                s s0 = (s)(((o)object1));
                F f0 = s0.getCurrentCompositionLocalMap();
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
                if(s0.getInserting() || !A.areEqual(s0.rememberedValue(), v1)) {
                    z.w(v1, s0, v1, p0);
                }
                Updater.set-impl(s0, w0, f1.getSetModifier());
                BoxScopeInstance boxScopeInstance0 = BoxScopeInstance.INSTANCE;
                Arrangement arrangement0 = Arrangement.INSTANCE;
                n0 n01 = androidx.compose.foundation.layout.F.columnMeasurePolicy(arrangement0.getTop(), d0.getStart(), s0, 0);
                int v2 = k.getCurrentCompositeKeyHash(s0, 0);
                F f2 = s0.getCurrentCompositionLocalMap();
                w w1 = n.materializeModifier(s0, t0);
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
                if(s0.getInserting() || !A.areEqual(s0.rememberedValue(), v2)) {
                    z.w(v2, s0, v2, p1);
                }
                Updater.set-impl(s0, w1, f1.getSetModifier());
                w w2 = PaddingKt.padding-VpY3zN4$default(t0, 18.0f, 0.0f, 2, null);
                n0 n02 = androidx.compose.foundation.layout.F.columnMeasurePolicy(arrangement0.getTop(), d0.getStart(), s0, 0);
                int v3 = k.getCurrentCompositeKeyHash(s0, 0);
                F f3 = s0.getCurrentCompositionLocalMap();
                w w3 = n.materializeModifier(s0, w2);
                a a2 = f1.getConstructor();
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
                if(s0.getInserting() || !A.areEqual(s0.rememberedValue(), v3)) {
                    z.w(v3, s0, v3, p2);
                }
                Updater.set-impl(s0, w3, f1.getSetModifier());
                w w4 = PaddingKt.padding-qDBjuR0$default(t0, 0.0f, 24.0f, 0.0f, 16.0f, 5, null);
                k0 k00 = ud.k.bold$default(c.INSTANCE.getTypography(s0, 6).getTitle4(), false, 1, null);
                TextKt.Text--4IGK_g(((CategoryAndArticles)((Sc.a)this.d).getData()).getCategory().getName(), w4, 0L, 0L, null, null, null, 0L, null, null, 0L, Q.Companion.getEllipsis-gIe3tQ8(), false, 1, 0, null, k00, s0, 0x30, 0xC30, 0xD7FC);
                K.CafeSimpleLineDivider-aM-cp0Q(null, 0L, 0.0f, s0, 0, 7);
                c c0 = c.INSTANCE;
                net.daum.android.cafe.v5.presentation.screen.home.composable.item.A.a(PaddingKt.padding-qDBjuR0$default(t0, 0.0f, 24.0f, 0.0f, 16.0f, 5, null), ((CategoryAndArticles)((Sc.a)this.d).getData()).getArticles(), ((l)this.e), s0, 6);
                K.CafeSimpleLineDivider-aM-cp0Q(null, 0L, 0.0f, s0, 0, 7);
                s0.endNode();
                Sc.a a3 = (Sc.a)this.d;
                boolean z = s0.changedInstance(a3);
                l l0 = this.c;
                boolean z1 = s0.changed(l0);
                Object object3 = s0.rememberedValue();
                if((z | z1) != 0 || object3 == o.Companion.getEmpty()) {
                    object3 = new net.daum.android.cafe.activity.select.fragment.adapter.type.a(8, a3, l0);
                    s0.updateRememberedValue(object3);
                }
                Wc.g.HomeRefreshButton(((a)object3), s0, 0);
                s0.endNode();
                if(A.areEqual(a3.getLoadState(), Tc.t.INSTANCE)) {
                    s0.startReplaceGroup(0xF67FEABD);
                    w w5 = boxScopeInstance0.matchParentSize(I.blockClickable(t0));
                    n0 n03 = BoxKt.maybeCachedBoxMeasurePolicy(d0.getCenter(), false);
                    int v4 = k.getCurrentCompositeKeyHash(s0, 0);
                    F f4 = s0.getCurrentCompositionLocalMap();
                    w w6 = n.materializeModifier(s0, w5);
                    a a4 = f1.getConstructor();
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
                    p p3 = z.e(f1, s0, n03, s0, f4);
                    if(s0.getInserting() || !A.areEqual(s0.rememberedValue(), v4)) {
                        z.w(v4, s0, v4, p3);
                    }
                    Updater.set-impl(s0, w6, f1.getSetModifier());
                    V.CafeLoadingBar-dgg9oW8(0L, c0.getColors(s0, 6).getBg2(s0, 0), s0, 0, 1);
                    s0.endNode();
                }
                else {
                    s0.startReplaceGroup(0xF636FF88);
                }
                s0.endReplaceGroup();
                s0.endNode();
                return L.INSTANCE;
            }
            default: {
                A.checkNotNullParameter(((G)object0), "$this$HomeLayout");
                if((((int)(((Integer)object2))) & 17) == 16 && ((s)(((o)object1))).getSkipping()) {
                    ((s)(((o)object1))).skipToGroupEnd();
                    return L.INSTANCE;
                }
                net.daum.android.cafe.v5.presentation.screen.home.composable.item.Q.a(((HomeMyCafePopularArticleItem)this.d).getArticles(), this.c, ((l)this.e), ((o)object1), 0);
                return L.INSTANCE;
            }
        }
    }
}

