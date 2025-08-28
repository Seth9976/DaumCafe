package Vc;

import B.e;
import U7.a;
import U7.l;
import U7.p;
import U7.q;
import androidx.compose.animation.k;
import androidx.compose.foundation.layout.Arrangement;
import androidx.compose.foundation.layout.F;
import androidx.compose.foundation.layout.G;
import androidx.compose.foundation.layout.PaddingKt;
import androidx.compose.foundation.layout.SizeKt;
import androidx.compose.foundation.layout.i1;
import androidx.compose.foundation.lazy.b;
import androidx.compose.runtime.Updater;
import androidx.compose.runtime.o;
import androidx.compose.runtime.s;
import androidx.compose.ui.d;
import androidx.compose.ui.g;
import androidx.compose.ui.layout.n0;
import androidx.compose.ui.t;
import androidx.compose.ui.w;
import com.google.common.base.z;
import java.util.List;
import kotlin.L;
import kotlin.NoWhenBranchMatchedException;
import kotlin.jvm.internal.A;
import net.daum.android.cafe.Z0;
import net.daum.android.cafe.external.tiara.n;
import net.daum.android.cafe.v5.presentation.model.WriteSelectTableInfo;
import net.daum.android.cafe.v5.presentation.model.WriteSelectTableListType;
import net.daum.android.cafe.v5.presentation.model.home.HomeBannersItem;
import net.daum.android.cafe.v5.presentation.model.home.HomeHeaderItem;
import net.daum.android.cafe.v5.presentation.model.home.HomeHeaderUnknownItem;
import net.daum.android.cafe.v5.presentation.model.home.HomeNoticeItem;
import net.daum.android.cafe.v5.presentation.model.home.HomeQuickIconsItem;
import net.daum.android.cafe.v5.presentation.screen.home.composable.item.S;
import net.daum.android.cafe.v5.presentation.screen.home.composable.item.b0;
import net.daum.android.cafe.v5.presentation.screen.home.composable.item.o0;
import net.daum.android.cafe.v5.presentation.screen.otable.write.selecttable.v;
import net.daum.android.cafe.v5.presentation.screen.otable.write.selecttable.x;

public final class f implements q {
    public final int b;
    public final boolean c;
    public final List d;
    public final Object e;
    public final Object f;

    public f(List list0, boolean z, l l0, n n0) {
        this.b = 0;
        super();
        this.d = list0;
        this.c = z;
        this.e = l0;
        this.f = n0;
    }

    public f(WriteSelectTableListType writeSelectTableListType0, boolean z, List list0, p p0) {
        this.b = 1;
        super();
        this.e = writeSelectTableListType0;
        this.c = z;
        this.d = list0;
        this.f = p0;
    }

    @Override  // U7.q
    public final Object invoke(Object object0, Object object1, Object object2) {
        androidx.compose.ui.node.f f2;
        int v2;
        if(this.b != 0) {
            A.checkNotNullParameter(((b)object0), "$this$item");
            if((((int)(((Integer)object2))) & 17) == 16 && ((s)(((o)object1))).getSkipping()) {
                ((s)(((o)object1))).skipToGroupEnd();
                return L.INSTANCE;
            }
            t t0 = w.Companion;
            w w0 = k.animateContentSize$default(t0, null, null, 3, null);
            Arrangement arrangement0 = Arrangement.INSTANCE;
            d d0 = g.Companion;
            n0 n00 = F.columnMeasurePolicy(arrangement0.getTop(), d0.getStart(), ((o)object1), 0);
            int v = androidx.compose.runtime.k.getCurrentCompositeKeyHash(((o)object1), 0);
            s s0 = (s)(((o)object1));
            androidx.compose.runtime.F f0 = s0.getCurrentCompositionLocalMap();
            w w1 = androidx.compose.ui.n.materializeModifier(s0, w0);
            androidx.compose.ui.node.f f1 = androidx.compose.ui.node.g.Companion;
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
            p p0 = z.e(f1, s0, n00, s0, f0);
            if(s0.getInserting() || !A.areEqual(s0.rememberedValue(), v)) {
                z.w(v, s0, v, p0);
            }
            Updater.set-impl(s0, w1, f1.getSetModifier());
            WriteSelectTableListType writeSelectTableListType0 = (WriteSelectTableListType)this.e;
            if(writeSelectTableListType0 == null) {
                f2 = f1;
                s0.startReplaceGroup(0xF6EBC80F);
            }
            else {
                s0.startReplaceGroup(0xF742B49C);
                int v1 = x.$EnumSwitchMapping$0[writeSelectTableListType0.ordinal()];
                if(v1 == 1) {
                    v2 = Z0.recommend_tables;
                }
                else {
                    switch(v1) {
                        case 2: {
                            v2 = Z0.recently_visited;
                            break;
                        }
                        case 3: {
                            v2 = Z0.favorite;
                            break;
                        }
                        default: {
                            if(v1 != 4) {
                                throw new NoWhenBranchMatchedException();
                            }
                            v2 = Z0.created_tables;
                            break;
                        }
                    }
                }
                f2 = f1;
                net.daum.android.cafe.v5.presentation.screen.drawer.composable.p.SideMenuSectionItem(null, Z.k.stringResource(v2, s0, 0), false, this.c, false, null, s0, 0x6180, 33);
            }
            s0.endReplaceGroup();
            n0 n01 = F.columnMeasurePolicy(arrangement0.getTop(), d0.getStart(), s0, 0);
            int v3 = androidx.compose.runtime.k.getCurrentCompositeKeyHash(s0, 0);
            androidx.compose.runtime.F f3 = s0.getCurrentCompositionLocalMap();
            w w2 = androidx.compose.ui.n.materializeModifier(s0, t0);
            a a1 = f2.getConstructor();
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
            p p1 = z.e(f2, s0, n01, s0, f3);
            if(s0.getInserting() || !A.areEqual(s0.rememberedValue(), v3)) {
                z.w(v3, s0, v3, p1);
            }
            e.B(f2, s0, w2, s0, 1308464065);
            for(Object object3: this.d) {
                p p2 = (p)this.f;
                boolean z = s0.changed(p2);
                boolean z1 = s0.changed((writeSelectTableListType0 == null ? -1 : writeSelectTableListType0.ordinal()));
                Object object4 = s0.rememberedValue();
                if((z | z1) != 0 || object4 == o.Companion.getEmpty()) {
                    object4 = new net.daum.android.cafe.v5.presentation.screen.otable.write.selecttable.w(2, p2, writeSelectTableListType0);
                    s0.updateRememberedValue(object4);
                }
                v.WriteSelectTableItem(null, ((WriteSelectTableInfo)object3), ((l)object4), s0, 0, 1);
            }
            s0.endReplaceGroup();
            i1.Spacer(SizeKt.height-3ABfNKs(SizeKt.fillMaxWidth$default(w.Companion, 0.0f, 1, null), 12.0f), s0, 6);
            s0.endNode();
            s0.endNode();
            return L.INSTANCE;
        }
        A.checkNotNullParameter(((G)object0), "$this$HomeHeaderLayout");
        if((((int)(((Integer)object2))) & 17) == 16 && ((s)(((o)object1))).getSkipping()) {
            ((s)(((o)object1))).skipToGroupEnd();
            return L.INSTANCE;
        }
        for(Object object5: this.d) {
            HomeHeaderItem homeHeaderItem0 = (HomeHeaderItem)object5;
            l l0 = (l)this.e;
            n n0 = (n)this.f;
            if(homeHeaderItem0 instanceof HomeNoticeItem) {
                ((s)(((o)object1))).startReplaceGroup(0x13E1BE91);
                boolean z2 = ((s)(((o)object1))).changed(l0);
                boolean z3 = ((s)(((o)object1))).changed(n0);
                Object object6 = ((s)(((o)object1))).rememberedValue();
                if((z2 | z3) != 0 || object6 == o.Companion.getEmpty()) {
                    object6 = new Vc.e(l0, n0, 0);
                    ((s)(((o)object1))).updateRememberedValue(object6);
                }
                S.HomeNoticeListItem(((HomeNoticeItem)homeHeaderItem0), this.c, ((l)object6), ((s)(((o)object1))), 0);
                ((s)(((o)object1))).endReplaceGroup();
                continue;
            }
            if(homeHeaderItem0 instanceof HomeBannersItem) {
                ((s)(((o)object1))).startReplaceGroup(0x13E820D9);
                if(((HomeBannersItem)homeHeaderItem0).getBanners().isEmpty()) {
                    ((s)(((o)object1))).startReplaceGroup(332181803);
                }
                else {
                    ((s)(((o)object1))).startReplaceGroup(334090783);
                    boolean z4 = ((s)(((o)object1))).changed(l0);
                    boolean z5 = ((s)(((o)object1))).changed(n0);
                    Object object7 = ((s)(((o)object1))).rememberedValue();
                    if((z4 | z5) != 0 || object7 == o.Companion.getEmpty()) {
                        object7 = new Vc.e(l0, n0, 1);
                        ((s)(((o)object1))).updateRememberedValue(object7);
                    }
                    net.daum.android.cafe.v5.presentation.screen.home.composable.item.v.HomeBannerListItem(((HomeBannersItem)homeHeaderItem0), ((l)object7), ((s)(((o)object1))), 0);
                }
                ((s)(((o)object1))).endReplaceGroup();
                ((s)(((o)object1))).endReplaceGroup();
                continue;
            }
            if(homeHeaderItem0 instanceof HomeQuickIconsItem) {
                s s1 = (s)(((o)object1));
                s1.startReplaceGroup(0x13F139D8);
                boolean z6 = s1.changed(l0);
                boolean z7 = s1.changed(n0);
                Object object8 = s1.rememberedValue();
                if((z6 | z7) != 0 || object8 == o.Companion.getEmpty()) {
                    object8 = new Vc.e(l0, n0, 2);
                    s1.updateRememberedValue(object8);
                }
                boolean z8 = s1.changed(l0);
                boolean z9 = s1.changed(n0);
                Object object9 = s1.rememberedValue();
                if((z8 | z9) != 0 || object9 == o.Companion.getEmpty()) {
                    object9 = new Vc.e(l0, n0, 3);
                    s1.updateRememberedValue(object9);
                }
                boolean z10 = s1.changed(n0);
                Object object10 = s1.rememberedValue();
                if(z10 || object10 == o.Companion.getEmpty()) {
                    object10 = new h(n0, 0);
                    s1.updateRememberedValue(object10);
                }
                boolean z11 = s1.changed(l0);
                boolean z12 = s1.changed(n0);
                Object object11 = s1.rememberedValue();
                if((z11 | z12) != 0 || object11 == o.Companion.getEmpty()) {
                    object11 = new Vc.e(l0, n0, 4);
                    s1.updateRememberedValue(object11);
                }
                boolean z13 = s1.changed(l0);
                boolean z14 = s1.changed(n0);
                Object object12 = s1.rememberedValue();
                if((z13 | z14) != 0 || object12 == o.Companion.getEmpty()) {
                    object12 = new Vc.e(l0, n0, 5);
                    s1.updateRememberedValue(object12);
                }
                b0.HomeQuickIconsListItem(((HomeQuickIconsItem)homeHeaderItem0), ((l)object8), ((l)object9), ((a)object10), ((l)object11), ((l)object12), s1, 0);
                s1.endReplaceGroup();
                continue;
            }
            if(homeHeaderItem0 instanceof HomeHeaderUnknownItem) {
                ((s)(((o)object1))).startReplaceGroup(0x42B65F3C);
                w w3 = PaddingKt.padding-VpY3zN4$default(w.Companion, 18.0f, 0.0f, 2, null);
                String s2 = ((HomeHeaderUnknownItem)homeHeaderItem0).getMessage();
                boolean z15 = ((HomeHeaderUnknownItem)homeHeaderItem0).isAppUpdatable();
                boolean z16 = ((s)(((o)object1))).changed(l0);
                Object object13 = ((s)(((o)object1))).rememberedValue();
                if(z16 || object13 == o.Companion.getEmpty()) {
                    object13 = new i(l0, 0);
                    ((s)(((o)object1))).updateRememberedValue(object13);
                }
                o0.HomeUnknownListItem(w3, s2, z15, ((a)object13), ((s)(((o)object1))), 6, 0);
                ((s)(((o)object1))).endReplaceGroup();
                continue;
            }
            ((s)(((o)object1))).startReplaceGroup(1119140477);
            ((s)(((o)object1))).endReplaceGroup();
            throw new NoWhenBranchMatchedException();
        }
        return L.INSTANCE;
    }
}

