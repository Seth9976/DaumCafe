package Ca;

import B.e;
import Fa.y;
import U7.a;
import U7.l;
import U7.p;
import U7.q;
import Vc.i;
import Vc.u0;
import Z.g;
import Z.k;
import androidx.compose.animation.AnimatedVisibilityScope;
import androidx.compose.foundation.BackgroundKt;
import androidx.compose.foundation.layout.Arrangement;
import androidx.compose.foundation.layout.BoxKt;
import androidx.compose.foundation.layout.F;
import androidx.compose.foundation.layout.SizeKt;
import androidx.compose.foundation.layout.X0;
import androidx.compose.foundation.layout.i1;
import androidx.compose.material3.DividerKt;
import androidx.compose.material3.TextKt;
import androidx.compose.material3.n;
import androidx.compose.runtime.Updater;
import androidx.compose.runtime.internal.b;
import androidx.compose.runtime.o;
import androidx.compose.runtime.s;
import androidx.compose.ui.d;
import androidx.compose.ui.graphics.painter.Painter;
import androidx.compose.ui.layout.n0;
import androidx.compose.ui.t;
import androidx.compose.ui.text.k0;
import androidx.compose.ui.w;
import com.google.common.base.z;
import java.util.List;
import kotlin.L;
import kotlin.h;
import kotlin.jvm.internal.A;
import net.daum.android.cafe.S0;
import net.daum.android.cafe.Z0;
import net.daum.android.cafe.model.popular.PopularContent;
import net.daum.android.cafe.v5.presentation.model.SideMenuTableInfo;
import net.daum.android.cafe.v5.presentation.screen.composable.common.o0;
import net.daum.android.cafe.v5.presentation.screen.composable.common.x;
import net.daum.android.cafe.v5.presentation.screen.ocafe.main.composable.OcafeMainNavigationBarKt;
import ud.c;

public final class f implements q {
    public final int b;
    public final boolean c;
    public final boolean d;
    public final Object e;
    public final Object f;

    public f(w w0, PopularContent popularContent0, boolean z, boolean z1) {
        this.b = 1;
        super();
        this.e = w0;
        this.f = popularContent0;
        this.c = z;
        this.d = z1;
    }

    public f(List list0, boolean z, l l0, boolean z1) {
        this.b = 2;
        super();
        this.e = list0;
        this.c = z;
        this.f = l0;
        this.d = z1;
    }

    public f(boolean z, h h0, boolean z1, Object object0, int v) {
        this.b = v;
        this.c = z;
        this.e = h0;
        this.d = z1;
        this.f = object0;
        super();
    }

    @Override  // U7.q
    public final Object invoke(Object object0, Object object1, Object object2) {
        switch(this.b) {
            case 0: {
                o o0 = (o)object1;
                int v3 = (int)(((Integer)object2));
                A.checkNotNullParameter(((X0)object0), "$this$CafeBottomBar");
                if((v3 & 6) == 0) {
                    v3 |= (((s)o0).changed(((X0)object0)) ? 4 : 2);
                }
                if((v3 & 19) == 18 && ((s)o0).getSkipping()) {
                    ((s)o0).skipToGroupEnd();
                    return L.INSTANCE;
                }
                net.daum.android.cafe.v5.presentation.screen.composable.common.w.CafeBottomIconButton-nBX6wN0(BackgroundKt.background-bw27NRU$default(SizeKt.fillMaxHeight$default(SizeKt.width-3ABfNKs(w.Companion, 60.0f), 0.0f, 1, null), c.INSTANCE.getColors(o0, 6).getBtnRed(o0, 0), null, 2, null), g.painterResource((this.c ? S0.ico_24_check_on : S0.ico_24_check_off), o0, 0), false, "", c.INSTANCE.getColors(o0, 6).getIcOnlyWhite(o0, 0), 0L, ((a)this.e), o0, 0xC00, 36);
                DividerKt.VerticalDivider-9IZ8Weo(null, 0.5f, c.INSTANCE.getColors(o0, 6).getLineOnlyWhite70(o0, 0), o0, 0x30, 1);
                String s3 = k.stringResource(Z0.TabBar_button_delete_long, o0, 0);
                long v4 = c.INSTANCE.getColors(o0, 6).getBtnRed(o0, 0);
                long v5 = c.INSTANCE.getColors(o0, 6).getTypeOnlyWhite(o0, 0);
                long v6 = c.INSTANCE.getColors(o0, 6).getBtnRed(o0, 0);
                long v7 = c.INSTANCE.getColors(o0, 6).getTypeWhiteDisable30(o0, 0);
                n n0 = x.INSTANCE.buttonColors-ro_MJ88(v4, v5, v6, v7, o0, 0x6000, 0);
                k0 k00 = k0.copy-p1EtxEg$default(((k0)((s)o0).consume(TextKt.getLocalTextStyle())), 0L, ud.f.nonScaledSp(16, ((s)o0), 6), null, null, null, null, null, 0L, null, null, null, 0L, null, null, null, 0, 0, 0L, null, null, null, 0, 0, null, 0xFFFFFD, null);
                net.daum.android.cafe.v5.presentation.screen.composable.common.w.CafeBottomTextButton(((X0)object0), null, s3, this.d, n0, null, k00, ((a)this.f), ((s)o0), v3 & 14, 17);
                return L.INSTANCE;
            }
            case 1: {
                int v8 = (int)(((Integer)object2));
                A.checkNotNullParameter(((X0)object0), "$this$PopularCardRow");
                int v9 = 2;
                if((v8 & 6) == 0) {
                    v8 |= (((s)(((o)object1))).changed(((X0)object0)) ? 4 : 2);
                }
                if((v8 & 19) == 18 && ((s)(((o)object1))).getSkipping()) {
                    ((s)(((o)object1))).skipToGroupEnd();
                    return L.INSTANCE;
                }
                w w1 = (w)this.e;
                w w2 = X0.weight$default(((X0)object0), w1, 1.0f, false, 2, null);
                Arrangement arrangement0 = Arrangement.INSTANCE;
                d d0 = androidx.compose.ui.g.Companion;
                n0 n01 = F.columnMeasurePolicy(arrangement0.getTop(), d0.getStart(), ((o)object1), 0);
                int v10 = androidx.compose.runtime.k.getCurrentCompositeKeyHash(((o)object1), 0);
                s s4 = (s)(((o)object1));
                androidx.compose.runtime.F f2 = s4.getCurrentCompositionLocalMap();
                w w3 = androidx.compose.ui.n.materializeModifier(s4, w2);
                androidx.compose.ui.node.f f3 = androidx.compose.ui.node.g.Companion;
                a a1 = f3.getConstructor();
                if(s4.getApplier() == null) {
                    androidx.compose.runtime.k.invalidApplier();
                }
                s4.startReusableNode();
                if(s4.getInserting()) {
                    s4.createNode(a1);
                }
                else {
                    s4.useNode();
                }
                p p1 = z.e(f3, s4, n01, s4, f2);
                if(s4.getInserting() || !A.areEqual(s4.rememberedValue(), v10)) {
                    z.w(v10, s4, v10, p1);
                }
                Updater.set-impl(s4, w3, f3.getSetModifier());
                PopularContent popularContent0 = (PopularContent)this.f;
                y.PopularCardRowNumber(null, popularContent0.getTwoDigitRnum(), this.c, null, s4, 0, 9);
                t t0 = w.Companion;
                i1.Spacer(SizeKt.size-3ABfNKs(t0, 2.0f), s4, 6);
                n0 n02 = F.columnMeasurePolicy(arrangement0.getTop(), d0.getStart(), s4, 0);
                int v11 = androidx.compose.runtime.k.getCurrentCompositeKeyHash(s4, 0);
                androidx.compose.runtime.F f4 = s4.getCurrentCompositionLocalMap();
                w w4 = androidx.compose.ui.n.materializeModifier(s4, w1);
                a a2 = f3.getConstructor();
                if(s4.getApplier() == null) {
                    androidx.compose.runtime.k.invalidApplier();
                }
                s4.startReusableNode();
                if(s4.getInserting()) {
                    s4.createNode(a2);
                }
                else {
                    s4.useNode();
                }
                p p2 = z.e(f3, s4, n02, s4, f4);
                if(s4.getInserting() || !A.areEqual(s4.rememberedValue(), v11)) {
                    z.w(v11, s4, v11, p2);
                }
                Updater.set-impl(s4, w4, f3.getSetModifier());
                String s5 = popularContent0.title;
                Integer integer0 = 1;
                boolean z3 = this.d;
                if(!z3) {
                    integer0 = null;
                }
                if(integer0 != null) {
                    v9 = (int)integer0;
                }
                y.PopularCardTitle-6n_KYRE(null, s5, 0, 0L, v9, 0L, null, s4, 0, 109);
                i1.Spacer(SizeKt.size-3ABfNKs(t0, 8.0f), s4, 6);
                y.PopularCardGrpName-mhOCef0(null, (popularContent0.getGrpname() == null ? popularContent0.getTableName() : popularContent0.getGrpname()), 0L, 0L, s4, 0, 13);
                s4.endNode();
                s4.endNode();
                String s6 = popularContent0.getImgurl();
                if(s6 == null || s6.length() == 0) {
                    s4.startReplaceGroup(905282086);
                }
                else {
                    s4.startReplaceGroup(907568243);
                    i1.Spacer(SizeKt.size-3ABfNKs(t0, 8.0f), s4, 6);
                    n0 n03 = F.columnMeasurePolicy(arrangement0.getTop(), d0.getStart(), s4, 0);
                    int v12 = androidx.compose.runtime.k.getCurrentCompositeKeyHash(s4, 0);
                    androidx.compose.runtime.F f5 = s4.getCurrentCompositionLocalMap();
                    w w5 = androidx.compose.ui.n.materializeModifier(s4, t0);
                    a a3 = f3.getConstructor();
                    if(s4.getApplier() == null) {
                        androidx.compose.runtime.k.invalidApplier();
                    }
                    s4.startReusableNode();
                    if(s4.getInserting()) {
                        s4.createNode(a3);
                    }
                    else {
                        s4.useNode();
                    }
                    p p3 = z.e(f3, s4, n03, s4, f5);
                    if(s4.getInserting() || !A.areEqual(s4.rememberedValue(), v12)) {
                        z.w(v12, s4, v12, p3);
                    }
                    Updater.set-impl(s4, w5, f3.getSetModifier());
                    y.PopularCardImage-uFdPcIQ(null, 0.0f, popularContent0.getImgurl(), s4, 0, 3);
                    if(z3) {
                        s4.startReplaceGroup(-54068907);
                    }
                    else {
                        s4.startReplaceGroup(-51618202);
                        i1.Spacer(SizeKt.size-3ABfNKs(t0, 10.0f), s4, 6);
                    }
                    s4.endReplaceGroup();
                    s4.endNode();
                }
                s4.endReplaceGroup();
                return L.INSTANCE;
            }
            case 2: {
                ((Integer)object2).intValue();
                A.checkNotNullParameter(((AnimatedVisibilityScope)object0), "$this$AnimatedVisibility");
                n0 n04 = F.columnMeasurePolicy(Arrangement.INSTANCE.getTop(), androidx.compose.ui.g.Companion.getStart(), ((o)object1), 0);
                int v13 = androidx.compose.runtime.k.getCurrentCompositeKeyHash(((o)object1), 0);
                s s7 = (s)(((o)object1));
                androidx.compose.runtime.F f6 = s7.getCurrentCompositionLocalMap();
                w w6 = androidx.compose.ui.n.materializeModifier(s7, w.Companion);
                androidx.compose.ui.node.f f7 = androidx.compose.ui.node.g.Companion;
                a a4 = f7.getConstructor();
                if(s7.getApplier() == null) {
                    androidx.compose.runtime.k.invalidApplier();
                }
                s7.startReusableNode();
                if(s7.getInserting()) {
                    s7.createNode(a4);
                }
                else {
                    s7.useNode();
                }
                p p4 = z.e(f7, s7, n04, s7, f6);
                if(s7.getInserting() || !A.areEqual(s7.rememberedValue(), v13)) {
                    z.w(v13, s7, v13, p4);
                }
                e.B(f7, s7, w6, s7, 0xB7BF0658);
                for(Object object6: ((List)this.e)) {
                    l l1 = (l)this.f;
                    boolean z4 = s7.changed(l1);
                    Object object7 = s7.rememberedValue();
                    if(z4 || object7 == o.Companion.getEmpty()) {
                        object7 = new net.daum.android.cafe.v5.presentation.screen.drawer.composable.k(l1, 0);
                        s7.updateRememberedValue(object7);
                    }
                    boolean z5 = s7.changed(l1);
                    Object object8 = s7.rememberedValue();
                    if(z5 || object8 == o.Companion.getEmpty()) {
                        object8 = new net.daum.android.cafe.v5.presentation.screen.drawer.composable.l(l1, 0);
                        s7.updateRememberedValue(object8);
                    }
                    boolean z6 = s7.changed(l1);
                    Object object9 = s7.rememberedValue();
                    if(z6 || object9 == o.Companion.getEmpty()) {
                        object9 = new net.daum.android.cafe.v5.presentation.screen.drawer.composable.l(l1, 1);
                        s7.updateRememberedValue(object9);
                    }
                    net.daum.android.cafe.v5.presentation.screen.drawer.composable.s.SideMenuTableItem(null, ((SideMenuTableInfo)object6), this.c, ((l)object7), ((p)object8), ((p)object9), s7, 0, 1);
                }
                s7.endReplaceGroup();
                if(this.d) {
                    s7.startReplaceGroup(1071300084);
                }
                else {
                    s7.startReplaceGroup(0xB7BF84DE);
                    i1.Spacer(SizeKt.height-3ABfNKs(SizeKt.fillMaxWidth$default(w.Companion, 0.0f, 1, null), 12.0f), s7, 6);
                }
                s7.endReplaceGroup();
                s7.endNode();
                return L.INSTANCE;
            }
            default: {
                A.checkNotNullParameter(((X0)object0), "$this$CafeNavigationBar");
                if((((int)(((Integer)object2))) & 17) == 16 && ((s)(((o)object1))).getSkipping()) {
                    ((s)(((o)object1))).skipToGroupEnd();
                    return L.INSTANCE;
                }
                Painter painter0 = g.painterResource(S0.ic_nav_44_search, ((o)object1), 0);
                String s = k.stringResource(Z0.search, ((o)object1), 0);
                c c0 = c.INSTANCE;
                long v = c0.getColors(((o)object1), 6).getIcOnlyWhite(((o)object1), 0);
                s s1 = (s)(((o)object1));
                l l0 = (l)this.e;
                boolean z = s1.changed(l0);
                Object object3 = s1.rememberedValue();
                if(z || object3 == o.Companion.getEmpty()) {
                    object3 = new i(l0, 17);
                    s1.updateRememberedValue(object3);
                }
                o0.CafeNavigationIconButton-sTxsimY(null, painter0, s, false, v, 0L, 0L, this.c, ((a)object3), s1, 0, 105);
                n0 n00 = BoxKt.maybeCachedBoxMeasurePolicy(androidx.compose.ui.g.Companion.getTopStart(), false);
                int v1 = androidx.compose.runtime.k.getCurrentCompositeKeyHash(s1, 0);
                androidx.compose.runtime.F f0 = s1.getCurrentCompositionLocalMap();
                w w0 = androidx.compose.ui.n.materializeModifier(s1, w.Companion);
                androidx.compose.ui.node.f f1 = androidx.compose.ui.node.g.Companion;
                a a0 = f1.getConstructor();
                if(s1.getApplier() == null) {
                    androidx.compose.runtime.k.invalidApplier();
                }
                s1.startReusableNode();
                if(s1.getInserting()) {
                    s1.createNode(a0);
                }
                else {
                    s1.useNode();
                }
                p p0 = z.e(f1, s1, n00, s1, f0);
                if(s1.getInserting() || !A.areEqual(s1.rememberedValue(), v1)) {
                    z.w(v1, s1, v1, p0);
                }
                Updater.set-impl(s1, w0, f1.getSetModifier());
                Painter painter1 = g.painterResource(S0.ic_nav_44_write, s1, 0);
                String s2 = k.stringResource(Z0.write, s1, 0);
                long v2 = c0.getColors(s1, 6).getIcOnlyWhite(s1, 0);
                boolean z1 = s1.changed(l0);
                Object object4 = s1.rememberedValue();
                if(z1 || object4 == o.Companion.getEmpty()) {
                    object4 = new i(l0, 18);
                    s1.updateRememberedValue(object4);
                }
                o0.CafeNavigationIconButton-sTxsimY(null, painter1, s2, false, v2, 0L, 0L, false, ((a)object4), s1, 0, 0xE9);
                if(this.d) {
                    s1.startReplaceGroup(0x5D6DA424);
                    OcafeMainNavigationBarKt.WriteFirstTooltipPopup(s1, 0);
                }
                else {
                    s1.startReplaceGroup(0x5D30D264);
                }
                s1.endReplaceGroup();
                s1.endNode();
                boolean z2 = s1.changed(l0);
                Object object5 = s1.rememberedValue();
                if(z2 || object5 == o.Companion.getEmpty()) {
                    object5 = new i(l0, 19);
                    s1.updateRememberedValue(object5);
                }
                o0.CafeNavigationButton-T042LqI(null, false, 0L, ((a)object5), b.rememberComposableLambda(560362873, true, new u0(((net.daum.android.cafe.v5.presentation.screen.view.t)this.f), 17), s1, 54), s1, 0x6000, 7);
                return L.INSTANCE;
            }
        }
    }
}

