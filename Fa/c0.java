package Fa;

import F9.d;
import U7.a;
import U7.l;
import androidx.compose.foundation.ClickableKt;
import androidx.compose.foundation.ImageKt;
import androidx.compose.foundation.layout.Arrangement;
import androidx.compose.foundation.layout.O0;
import androidx.compose.foundation.layout.PaddingKt;
import androidx.compose.foundation.layout.SizeKt;
import androidx.compose.foundation.layout.W0;
import androidx.compose.foundation.layout.i1;
import androidx.compose.material3.DividerKt;
import androidx.compose.material3.IconButtonKt;
import androidx.compose.material3.TextKt;
import androidx.compose.runtime.RecomposeScopeImpl;
import androidx.compose.runtime.Updater;
import androidx.compose.runtime.internal.b;
import androidx.compose.runtime.k;
import androidx.compose.runtime.o;
import androidx.compose.runtime.s;
import androidx.compose.runtime.u1;
import androidx.compose.ui.g;
import androidx.compose.ui.graphics.d0;
import androidx.compose.ui.graphics.painter.Painter;
import androidx.compose.ui.layout.B;
import androidx.compose.ui.layout.n0;
import androidx.compose.ui.n;
import androidx.compose.ui.node.f;
import androidx.compose.ui.semantics.q;
import androidx.compose.ui.t;
import androidx.compose.ui.text.S;
import androidx.compose.ui.text.e;
import androidx.compose.ui.text.font.T;
import androidx.compose.ui.text.i;
import androidx.compose.ui.text.k0;
import androidx.compose.ui.text.style.Q;
import androidx.compose.ui.w;
import com.google.common.base.z;
import java.util.List;
import kotlin.jvm.internal.A;
import net.daum.android.cafe.Z0;
import net.daum.android.cafe.activity.popular.adapter.vh.PopularListIcon;
import net.daum.android.cafe.extension.I;
import net.daum.android.cafe.external.tiara.Page;
import net.daum.android.cafe.external.tiara.Section;
import net.daum.android.cafe.external.tiara.TiaraSectionKt;
import net.daum.android.cafe.model.popular.PopularContent;
import ud.c;

public abstract class c0 {
    public static final void PopularListFooter(PopularListIcon popularListIcon0, a a0, o o0, int v) {
        A.checkNotNullParameter(popularListIcon0, "type");
        A.checkNotNullParameter(a0, "onClick");
        o o1 = ((s)o0).startRestartGroup(-1551799830);
        int v1 = (v & 6) == 0 ? (((s)o1).changed(popularListIcon0.ordinal()) ? 4 : 2) | v : v;
        if((v & 0x30) == 0) {
            v1 |= (((s)o1).changedInstance(a0) ? 0x20 : 16);
        }
        if((v1 & 19) != 18 || !((s)o1).getSkipping()) {
            t t0 = w.Companion;
            boolean z = true;
            w w0 = SizeKt.fillMaxWidth$default(t0, 0.0f, 1, null);
            if((v1 & 0x70) != 0x20) {
                z = false;
            }
            s s0 = (s)o1;
            Object object0 = s0.rememberedValue();
            if(z || object0 == o.Companion.getEmpty()) {
                object0 = new F(a0, 1);
                s0.updateRememberedValue(object0);
            }
            w w1 = SizeKt.heightIn-VpY3zN4$default(PaddingKt.padding(I.buttonClickable-Vn3bF5k$default(w0, null, null, ((a)object0), 3, null), p.INSTANCE.getPopularViewListDefaultPadding()), 52.0f, 0.0f, 2, null);
            n0 n00 = W0.rowMeasurePolicy(Arrangement.INSTANCE.getCenter(), g.Companion.getCenterVertically(), s0, 54);
            int v2 = k.getCurrentCompositeKeyHash(s0, 0);
            androidx.compose.runtime.F f0 = s0.getCurrentCompositionLocalMap();
            w w2 = n.materializeModifier(s0, w1);
            f f1 = androidx.compose.ui.node.g.Companion;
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
            U7.p p0 = z.e(f1, s0, n00, s0, f0);
            if(s0.getInserting() || !A.areEqual(s0.rememberedValue(), v2)) {
                z.w(v2, s0, v2, p0);
            }
            Updater.set-impl(s0, w2, f1.getSetModifier());
            Painter painter0 = Z.g.painterResource(popularListIcon0.getFooter(), s0, 0);
            long v3 = c.INSTANCE.getColors(s0, 6).getIc1(s0, 0);
            d0 d00 = androidx.compose.ui.graphics.c0.tint-xETnrds$default(d0.Companion, v3, 0, 2, null);
            ImageKt.Image(painter0, "", null, null, B.Companion.getFit(), 0.0f, d00, s0, 0x6030, 44);
            i1.Spacer(SizeKt.size-3ABfNKs(t0, 4.0f), s0, 6);
            w w3 = PaddingKt.padding-qDBjuR0$default(t0, 3.0f, 0.0f, 0.0f, 0.0f, 14, null);
            TextKt.Text--4IGK_g(Z.k.stringResource(popularListIcon0.getFooterText(), s0, 0), w3, c.INSTANCE.getColors(s0, 6).getType1(s0, 0), g0.F.getSp(15), null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, null, s0, 0xC30, 0, 0x1FFF0);
            s0.endNode();
        }
        else {
            ((s)o1).skipToGroupEnd();
        }
        u1 u10 = ((s)o1).endRestartGroup();
        if(u10 != null) {
            ((RecomposeScopeImpl)u10).updateScope(new U(popularListIcon0, a0, v, 0));
        }
    }

    public static final void PopularViewItem(O0 o00, String s, PopularListIcon popularListIcon0, String s1, a a0, o o0, int v) {
        A.checkNotNullParameter(o00, "padding");
        A.checkNotNullParameter(s, "num");
        A.checkNotNullParameter(popularListIcon0, "type");
        A.checkNotNullParameter(s1, "content");
        A.checkNotNullParameter(a0, "onClick");
        o o1 = ((s)o0).startRestartGroup(-649160116);
        int v1 = (v & 6) == 0 ? (((s)o1).changed(o00) ? 4 : 2) | v : v;
        if((v & 0x30) == 0) {
            v1 |= (((s)o1).changed(s) ? 0x20 : 16);
        }
        if((v & 0x180) == 0) {
            v1 |= (((s)o1).changed(popularListIcon0.ordinal()) ? 0x100 : 0x80);
        }
        if((v & 0xC00) == 0) {
            v1 |= (((s)o1).changed(s1) ? 0x800 : 0x400);
        }
        if((v & 0x6000) == 0) {
            v1 |= (((s)o1).changedInstance(a0) ? 0x4000 : 0x2000);
        }
        if((v1 & 9363) != 9362 || !((s)o1).getSkipping()) {
            TextKt.ProvideTextStyle(k0.copy-p1EtxEg$default(((k0)((s)o1).consume(TextKt.getLocalTextStyle())), c.INSTANCE.getColors(((s)o1), 6).getType1(((s)o1), 0), g0.F.getSp(16), null, null, null, null, null, 0L, null, null, null, 0L, null, null, null, 0, 0, 0L, null, null, null, 0, 0, null, 0xFFFFFC, null), b.rememberComposableLambda(0xEF7F18BB, true, new Y(a0, o00, popularListIcon0, s, s1, 0), ((s)o1), 54), ((s)o1), 0x30);
        }
        else {
            ((s)o1).skipToGroupEnd();
        }
        u1 u10 = ((s)o1).endRestartGroup();
        if(u10 != null) {
            ((RecomposeScopeImpl)u10).updateScope(new Z(o00, s, popularListIcon0, s1, a0, v));
        }
    }

    public static final void PopularViewListItem(O0 o00, PopularContent popularContent0, PopularListIcon popularListIcon0, int v, U7.p p0, l l0, l l1, o o0, int v1, int v2) {
        O0 o01;
        int v3;
        A.checkNotNullParameter(popularContent0, "popularContent");
        A.checkNotNullParameter(popularListIcon0, "type");
        A.checkNotNullParameter(p0, "onItemClick");
        A.checkNotNullParameter(l0, "onTitleClick");
        A.checkNotNullParameter(l1, "onFooterClick");
        o o1 = ((s)o0).startRestartGroup(0xA60C3773);
        if((v2 & 1) == 0) {
            v3 = (v1 & 6) == 0 ? (((s)o1).changed(o00) ? 4 : 2) | v1 : v1;
        }
        else {
            v3 = v1 | 6;
        }
        if((v1 & 0x30) == 0) {
            v3 |= (((s)o1).changedInstance(popularContent0) ? 0x20 : 16);
        }
        if((v1 & 0x180) == 0) {
            v3 |= (((s)o1).changed(popularListIcon0.ordinal()) ? 0x100 : 0x80);
        }
        if((v1 & 0xC00) == 0) {
            v3 |= (((s)o1).changed(v) ? 0x800 : 0x400);
        }
        if((v1 & 0x6000) == 0) {
            v3 |= (((s)o1).changedInstance(p0) ? 0x4000 : 0x2000);
        }
        if((0x30000 & v1) == 0) {
            v3 |= (((s)o1).changedInstance(l0) ? 0x20000 : 0x10000);
        }
        if((0x180000 & v1) == 0) {
            v3 |= (((s)o1).changedInstance(l1) ? 0x100000 : 0x80000);
        }
        if((0x92493 & v3) != 0x92492 || !((s)o1).getSkipping()) {
            O0 o02 = (v2 & 1) == 0 ? o00 : PaddingKt.PaddingValues-a9UjIt4$default(18.0f, 0.0f, 18.0f, 0.0f, 10, null);
            List list0 = popularContent0.getList();
            if(list0 == null) {
                u1 u10 = ((s)o1).endRestartGroup();
                if(u10 != null) {
                    ((RecomposeScopeImpl)u10).updateScope(new a0(o02, popularContent0, popularListIcon0, v, p0, l0, l1, v1, v2, 0));
                }
                return;
            }
            net.daum.android.cafe.external.tiara.n n0 = new net.daum.android.cafe.external.tiara.n(Section.top, Page.hot_article, Page.popular_list_view, false, false, 24, null);
            Object object0 = ((s)o1).rememberedValue();
            if((v3 & 0x380) == 0x100 || object0 == o.Companion.getEmpty()) {
                object0 = new Ac.c(popularListIcon0, 3);
                ((s)o1).updateRememberedValue(object0);
            }
            Object object1 = ((s)o1).rememberedValue();
            if(object1 == o.Companion.getEmpty()) {
                object1 = new Ca.b(3);
                ((s)o1).updateRememberedValue(object1);
            }
            TiaraSectionKt.viewImpUserAction(n0, list0, ((l)object0), ((U7.p)object1), ((s)o1), 0xC00, 0);
            y.PopularCard(null, b.rememberComposableLambda(0x25B883A0, true, new b0(o02, popularContent0, popularListIcon0, l0, v, list0, l1, p0, n0), ((s)o1), 54), ((s)o1), 0x30, 1);
            o01 = o02;
        }
        else {
            ((s)o1).skipToGroupEnd();
            o01 = o00;
        }
        u1 u11 = ((s)o1).endRestartGroup();
        if(u11 != null) {
            ((RecomposeScopeImpl)u11).updateScope(new a0(o01, popularContent0, popularListIcon0, v, p0, l0, l1, v1, v2, 1));
        }
    }

    public static final void PopularViewTitleItem(O0 o00, String s, PopularListIcon popularListIcon0, a a0, o o0, int v) {
        String s2;
        A.checkNotNullParameter(o00, "padding");
        A.checkNotNullParameter(s, "title");
        A.checkNotNullParameter(popularListIcon0, "type");
        A.checkNotNullParameter(a0, "onClick");
        o o1 = ((s)o0).startRestartGroup(0xE48341B);
        int v1 = (v & 6) == 0 ? (((s)o1).changed(o00) ? 4 : 2) | v : v;
        if((v & 0x30) == 0) {
            v1 |= (((s)o1).changed(s) ? 0x20 : 16);
        }
        if((v & 0x180) == 0) {
            v1 |= (((s)o1).changed(popularListIcon0.ordinal()) ? 0x100 : 0x80);
        }
        if((v & 0xC00) == 0) {
            v1 |= (((s)o1).changedInstance(a0) ? 0x800 : 0x400);
        }
        if((v1 & 0x493) != 1170 || !((s)o1).getSkipping()) {
            PopularListIcon popularListIcon1 = PopularListIcon.CAFE_TYPE;
            w w0 = ClickableKt.clickable-XHw0xAI$default(w.Companion, popularListIcon0 == popularListIcon1, null, null, a0, 6, null);
            Object object0 = ((s)o1).rememberedValue();
            if(object0 == o.Companion.getEmpty()) {
                object0 = new d(3);
                ((s)o1).updateRememberedValue(object0);
            }
            w w1 = SizeKt.height-3ABfNKs(PaddingKt.padding(SizeKt.fillMaxWidth$default(q.semantics$default(w0, false, ((l)object0), 1, null), 0.0f, 1, null), I.copy-DH4mp8Y(o00, null, 0.0f, 0.0f, 12.0f, 0.0f, ((s)o1), v1 & 14 | 0x6000, 23)), 56.0f);
            s s1 = (s)o1;
            n0 n00 = W0.rowMeasurePolicy(Arrangement.INSTANCE.getSpaceBetween(), g.Companion.getCenterVertically(), s1, 54);
            int v2 = k.getCurrentCompositeKeyHash(s1, 0);
            androidx.compose.runtime.F f0 = s1.getCurrentCompositionLocalMap();
            w w2 = n.materializeModifier(s1, w1);
            f f1 = androidx.compose.ui.node.g.Companion;
            a a1 = f1.getConstructor();
            if(s1.getApplier() == null) {
                k.invalidApplier();
            }
            s1.startReusableNode();
            if(s1.getInserting()) {
                s1.createNode(a1);
            }
            else {
                s1.useNode();
            }
            U7.p p0 = z.e(f1, s1, n00, s1, f0);
            if(s1.getInserting() || !A.areEqual(s1.rememberedValue(), v2)) {
                z.w(v2, s1, v2, p0);
            }
            Updater.set-impl(s1, w2, f1.getSetModifier());
            s1.startReplaceGroup(0xF473EE7);
            e e0 = new e(0, 1, null);
            s1.startReplaceGroup(0xF474323);
            c c0 = c.INSTANCE;
            int v3 = e0.pushStyle(new S(c0.getColors(s1, 6).getTypeViolet(s1, 0), 0L, null, null, null, null, null, 0L, null, null, null, 0L, null, null, null, null, 0xFFFE, null));
            try {
                if(popularListIcon0 == popularListIcon1) {
                    s1.startReplaceGroup(-1249078803);
                    s1.endReplaceGroup();
                    s2 = s;
                }
                else {
                    s1.startReplaceGroup(-1249011409);
                    s2 = Z.k.stringResource(Z0.table, s1, 0);
                    s1.endReplaceGroup();
                }
                e0.append(s2);
            }
            catch(Throwable throwable0) {
                e0.pop(v3);
                throw throwable0;
            }
            e0.pop(v3);
            s1.endReplaceGroup();
            e0.append(" ");
            e0.append(Z.k.stringResource(Z0.popular_posts, s1, 0));
            i i0 = e0.toAnnotatedString();
            s1.endReplaceGroup();
            TextKt.Text-IbK3jfQ(i0, null, c0.getColors(s1, 6).getType1(s1, 0), g0.F.getSp(16), null, T.Companion.getBold(), null, 0L, null, null, 0L, Q.Companion.getEllipsis-gIe3tQ8(), false, 1, 0, null, null, null, s1, 0x30C00, 0xC30, 0x3D7D2);
            IconButtonKt.IconButton(a0, null, false, null, null, b.rememberComposableLambda(0x76AAFDBA, true, new W(popularListIcon0, 0), s1, 54), s1, v1 >> 9 & 14 | 0x30000, 30);
            s1.endNode();
        }
        else {
            ((s)o1).skipToGroupEnd();
        }
        u1 u10 = ((s)o1).endRestartGroup();
        if(u10 != null) {
            ((RecomposeScopeImpl)u10).updateScope(new X(o00, s, popularListIcon0, a0, v, 0));
        }
    }

    public static final void a(O0 o00, o o0, int v) {
        o o1 = ((s)o0).startRestartGroup(0xD67B4DFD);
        if((((v & 6) == 0 ? (((s)o1).changed(o00) ? 4 : 2) | v : v) & 3) != 2 || !((s)o1).getSkipping()) {
            DividerKt.HorizontalDivider-9IZ8Weo(PaddingKt.padding(w.Companion, o00), 0.5f, c.INSTANCE.getColors(o1, 6).getLine3(o1, 0), o1, 0x30, 0);
        }
        else {
            ((s)o1).skipToGroupEnd();
        }
        u1 u10 = ((s)o1).endRestartGroup();
        if(u10 != null) {
            ((RecomposeScopeImpl)u10).updateScope(new Ad.b(o00, v, 2));
        }
    }

    public static final void b(o o0, int v) {
        o o1 = ((s)o0).startRestartGroup(0x578F1D34);
        if(v != 0 || !((s)o1).getSkipping()) {
            i1.Spacer(SizeKt.size-3ABfNKs(w.Companion, 8.0f), o1, 6);
        }
        else {
            ((s)o1).skipToGroupEnd();
        }
        u1 u10 = ((s)o1).endRestartGroup();
        if(u10 != null) {
            ((RecomposeScopeImpl)u10).updateScope(new Fa.f(v, 2));
        }
    }
}

