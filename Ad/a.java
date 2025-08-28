package ad;

import U7.l;
import U7.p;
import U7.q;
import Vc.i;
import Vc.l0;
import Z.g;
import Z.k;
import androidx.compose.foundation.layout.BoxKt;
import androidx.compose.foundation.layout.X0;
import androidx.compose.material3.TextKt;
import androidx.compose.material3.n;
import androidx.compose.runtime.D0;
import androidx.compose.runtime.Updater;
import androidx.compose.runtime.o;
import androidx.compose.runtime.s;
import androidx.compose.ui.graphics.painter.Painter;
import androidx.compose.ui.layout.n0;
import androidx.compose.ui.text.font.T;
import androidx.compose.ui.text.k0;
import androidx.compose.ui.text.style.Q;
import com.google.common.base.z;
import g0.F;
import kotlin.L;
import kotlin.jvm.internal.A;
import net.daum.android.cafe.S0;
import net.daum.android.cafe.Z0;
import net.daum.android.cafe.v5.domain.model.CategoryTypeModel;
import net.daum.android.cafe.v5.presentation.screen.composable.common.E0;
import net.daum.android.cafe.v5.presentation.screen.composable.common.o0;
import net.daum.android.cafe.v5.presentation.screen.composable.common.w;
import net.daum.android.cafe.v5.presentation.screen.composable.common.x;
import net.daum.android.cafe.v5.presentation.screen.ocafe.main.composable.OcafeMainNavigationBarKt;
import ud.f;

public final class a implements q {
    public final int b;
    public final boolean c;
    public final Object d;
    public final Object e;

    public a(U7.a a0, U7.a a1, boolean z) {
        this.b = 1;
        super();
        this.c = z;
        this.d = a0;
        this.e = a1;
    }

    public a(Object object0, boolean z, Object object1, int v) {
        this.b = v;
        this.d = object0;
        this.c = z;
        this.e = object1;
        super();
    }

    public a(String s, boolean z, l l0) {
        this.b = 3;
        super();
        this.e = s;
        this.d = l0;
        this.c = z;
    }

    @Override  // U7.q
    public final Object invoke(Object object0, Object object1, Object object2) {
        switch(this.b) {
            case 0: {
                A.checkNotNullParameter(((X0)object0), "$this$CafeSelectableChip");
                if((((int)(((Integer)object2))) & 17) == 16 && ((s)(((o)object1))).getSkipping()) {
                    ((s)(((o)object1))).skipToGroupEnd();
                    return L.INSTANCE;
                }
                int v1 = -1;
                CategoryTypeModel categoryTypeModel0 = (CategoryTypeModel)this.d;
                if(categoryTypeModel0 != null) {
                    v1 = b.$EnumSwitchMapping$0[categoryTypeModel0.ordinal()];
                }
                boolean z3 = this.c;
                if(v1 == 1) {
                    ((s)(((o)object1))).startReplaceGroup(0x9DF766B5);
                    c.a((z3 ? S0.ic_badge_certified_18_18_selected : S0.ic_badge_certified_18_18), ((s)(((o)object1))), 0);
                }
                else {
                    ((s)(((o)object1))).startReplaceGroup(0x9DFB8C18);
                }
                ((s)(((o)object1))).endReplaceGroup();
                int v2 = Q.Companion.getEllipsis-gIe3tQ8();
                T t0 = z3 ? T.Companion.getBold() : T.Companion.getNormal();
                TextKt.Text--4IGK_g(((String)this.e), null, 0L, F.getSp(13), null, t0, null, 0L, null, null, 0L, v2, false, 1, 0, null, null, ((o)object1), 0xC00, 0xC30, 120790);
                return L.INSTANCE;
            }
            case 1: {
                int v3 = (int)(((Integer)object2));
                A.checkNotNullParameter(((X0)object0), "$this$CafeBottomBar");
                if((v3 & 6) == 0) {
                    v3 |= (((s)(((o)object1))).changed(((X0)object0)) ? 4 : 2);
                }
                if((v3 & 19) == 18 && ((s)(((o)object1))).getSkipping()) {
                    ((s)(((o)object1))).skipToGroupEnd();
                    return L.INSTANCE;
                }
                String s1 = k.stringResource(Z0.bookmark_cleaning, ((o)object1), 0);
                long v4 = ud.c.INSTANCE.getColors(((o)object1), 6).getBgSwipeMenu1(((o)object1), 0);
                long v5 = ud.c.INSTANCE.getColors(((o)object1), 6).getTypeOnlyWhite(((o)object1), 0);
                long v6 = ud.c.INSTANCE.getColors(((o)object1), 6).getBgSwipeMenu1(((o)object1), 0);
                long v7 = ud.c.INSTANCE.getColors(((o)object1), 6).getTypeWhiteDisable30(((o)object1), 0);
                n n0 = x.INSTANCE.buttonColors-ro_MJ88(v4, v5, v6, v7, ((o)object1), 0x6000, 0);
                k0 k00 = k0.copy-p1EtxEg$default(((k0)((s)(((o)object1))).consume(TextKt.getLocalTextStyle())), 0L, f.nonScaledSp(16, ((s)(((o)object1))), 6), null, null, null, null, null, 0L, null, null, null, 0L, null, null, null, 0, 0, 0L, null, null, null, 0, 0, null, 0xFFFFFD, null);
                w.CafeBottomTextButton(((X0)object0), null, s1, this.c, n0, null, k00, ((U7.a)this.d), ((s)(((o)object1))), v3 & 14, 17);
                String s2 = k.stringResource(Z0.bookmark_remove_selected, ((s)(((o)object1))), 0);
                long v8 = ud.c.INSTANCE.getColors(((s)(((o)object1))), 6).getBtnRed(((s)(((o)object1))), 0);
                long v9 = ud.c.INSTANCE.getColors(((s)(((o)object1))), 6).getTypeOnlyWhite(((s)(((o)object1))), 0);
                long v10 = ud.c.INSTANCE.getColors(((s)(((o)object1))), 6).getBtnRed(((s)(((o)object1))), 0);
                long v11 = ud.c.INSTANCE.getColors(((s)(((o)object1))), 6).getTypeWhiteDisable30(((s)(((o)object1))), 0);
                n n1 = x.INSTANCE.buttonColors-ro_MJ88(v8, v9, v10, v11, ((s)(((o)object1))), 0x6000, 0);
                k0 k01 = k0.copy-p1EtxEg$default(((k0)((s)(((o)object1))).consume(TextKt.getLocalTextStyle())), 0L, f.nonScaledSp(16, ((s)(((o)object1))), 6), null, null, null, null, null, 0L, null, null, null, 0L, null, null, null, 0, 0, 0L, null, null, null, 0, 0, null, 0xFFFFFD, null);
                w.CafeBottomTextButton(((X0)object0), null, s2, !this.c, n1, null, k01, ((U7.a)this.e), ((s)(((o)object1))), v3 & 14, 17);
                return L.INSTANCE;
            }
            case 2: {
                A.checkNotNullParameter(((X0)object0), "$this$CafeNavigationBar");
                if((((int)(((Integer)object2))) & 17) == 16 && ((s)(((o)object1))).getSkipping()) {
                    ((s)(((o)object1))).skipToGroupEnd();
                    return L.INSTANCE;
                }
                Painter painter2 = g.painterResource(S0.ic_nav_44_create_table, ((o)object1), 0);
                String s3 = k.stringResource(Z0.NavigationBar_string_button_ocafe_create_otable, ((o)object1), 0);
                ud.c c0 = ud.c.INSTANCE;
                long v12 = c0.getColors(((o)object1), 6).getIcOnlyWhite(((o)object1), 0);
                s s4 = (s)(((o)object1));
                l l1 = (l)this.d;
                boolean z4 = s4.changed(l1);
                Object object6 = s4.rememberedValue();
                if(z4 || object6 == o.Companion.getEmpty()) {
                    object6 = new i(l1, 26);
                    s4.updateRememberedValue(object6);
                }
                o0.CafeNavigationIconButton-sTxsimY(null, painter2, s3, false, v12, 0L, 0L, false, ((U7.a)object6), s4, 0, 0xE9);
                if(this.c) {
                    s4.startReplaceGroup(0x5FCBF773);
                    n0 n00 = BoxKt.maybeCachedBoxMeasurePolicy(androidx.compose.ui.g.Companion.getTopStart(), false);
                    int v13 = androidx.compose.runtime.k.getCurrentCompositeKeyHash(s4, 0);
                    androidx.compose.runtime.F f0 = s4.getCurrentCompositionLocalMap();
                    androidx.compose.ui.w w0 = androidx.compose.ui.n.materializeModifier(s4, androidx.compose.ui.w.Companion);
                    androidx.compose.ui.node.f f1 = androidx.compose.ui.node.g.Companion;
                    U7.a a0 = f1.getConstructor();
                    if(s4.getApplier() == null) {
                        androidx.compose.runtime.k.invalidApplier();
                    }
                    s4.startReusableNode();
                    if(s4.getInserting()) {
                        s4.createNode(a0);
                    }
                    else {
                        s4.useNode();
                    }
                    p p0 = z.e(f1, s4, n00, s4, f0);
                    if(s4.getInserting() || !A.areEqual(s4.rememberedValue(), v13)) {
                        z.w(v13, s4, v13, p0);
                    }
                    Updater.set-impl(s4, w0, f1.getSetModifier());
                    Painter painter3 = g.painterResource(S0.ic_nav_44_hamburger, s4, 0);
                    String s5 = k.stringResource(Z0.NavigationBar_string_button_menu, s4, 0);
                    long v14 = c0.getColors(s4, 6).getIcOnlyWhite(s4, 0);
                    Object object7 = s4.rememberedValue();
                    androidx.compose.runtime.n n2 = o.Companion;
                    D0 d00 = (D0)this.e;
                    if(object7 == n2.getEmpty()) {
                        object7 = new l0(d00, 6);
                        s4.updateRememberedValue(object7);
                    }
                    o0.CafeNavigationIconButton-sTxsimY(null, painter3, s5, false, v14, 0L, 0L, false, ((U7.a)object7), s4, 0x6000000, 0xE9);
                    boolean z5 = ((Boolean)d00.getValue()).booleanValue();
                    Object object8 = s4.rememberedValue();
                    if(object8 == n2.getEmpty()) {
                        object8 = new l0(d00, 7);
                        s4.updateRememberedValue(object8);
                    }
                    OcafeMainNavigationBarKt.OcafeMainDropdownMenu(z5, ((U7.a)object8), l1, s4, 0x30);
                    s4.endNode();
                }
                else {
                    s4.startReplaceGroup(0x5FA616BF);
                }
                s4.endReplaceGroup();
                return L.INSTANCE;
            }
            default: {
                int v = (int)(((Integer)object2));
                A.checkNotNullParameter(((X0)object0), "$this$CafeBottomTabBar");
                if((v & 6) == 0) {
                    v |= (((s)(((o)object1))).changed(((X0)object0)) ? 4 : 2);
                }
                if((v & 19) == 18 && ((s)(((o)object1))).getSkipping()) {
                    ((s)(((o)object1))).skipToGroupEnd();
                    return L.INSTANCE;
                }
                Painter painter0 = g.painterResource(S0.ic_nav_24_landing, ((o)object1), 0);
                l l0 = (l)this.d;
                boolean z = ((s)(((o)object1))).changed(l0);
                Object object3 = ((s)(((o)object1))).rememberedValue();
                if(z || object3 == o.Companion.getEmpty()) {
                    object3 = new net.daum.android.cafe.v5.presentation.screen.otable.search.composable.z(l0, 4);
                    ((s)(((o)object1))).updateRememberedValue(object3);
                }
                w.CafeBottomIconTextButton(((X0)object0), null, painter0, ((String)this.e), false, ((U7.a)object3), ((s)(((o)object1))), v & 14, 9);
                Painter painter1 = g.painterResource(S0.ic_nav_24_share, ((s)(((o)object1))), 0);
                String s = k.stringResource(Z0.TabBar_button_share_long, ((s)(((o)object1))), 0);
                boolean z1 = ((s)(((o)object1))).changed(l0);
                Object object4 = ((s)(((o)object1))).rememberedValue();
                if(z1 || object4 == o.Companion.getEmpty()) {
                    object4 = new net.daum.android.cafe.v5.presentation.screen.otable.search.composable.z(l0, 5);
                    ((s)(((o)object1))).updateRememberedValue(object4);
                }
                w.CafeBottomIconTextButton(((X0)object0), null, painter1, s, false, ((U7.a)object4), ((s)(((o)object1))), v & 14, 9);
                boolean z2 = ((s)(((o)object1))).changed(l0);
                Object object5 = ((s)(((o)object1))).rememberedValue();
                if(z2 || object5 == o.Companion.getEmpty()) {
                    object5 = new net.daum.android.cafe.v5.presentation.screen.otable.search.composable.z(l0, 6);
                    ((s)(((o)object1))).updateRememberedValue(object5);
                }
                E0.CafeSubTabBarMoreButton(this.c, ((U7.a)object5), ((s)(((o)object1))), 0, 0);
                return L.INSTANCE;
            }
        }
    }
}

