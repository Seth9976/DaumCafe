package hd;

import U7.a;
import U7.l;
import U7.p;
import Wc.q;
import android.content.Context;
import androidx.compose.foundation.layout.Arrangement;
import androidx.compose.foundation.layout.BoxKt;
import androidx.compose.foundation.layout.PaddingKt;
import androidx.compose.foundation.layout.W0;
import androidx.compose.foundation.layout.X0;
import androidx.compose.foundation.layout.Y0;
import androidx.compose.material3.TextKt;
import androidx.compose.runtime.F;
import androidx.compose.runtime.RecomposeScopeImpl;
import androidx.compose.runtime.Updater;
import androidx.compose.runtime.k;
import androidx.compose.runtime.o;
import androidx.compose.runtime.s;
import androidx.compose.runtime.u1;
import androidx.compose.ui.g;
import androidx.compose.ui.graphics.painter.Painter;
import androidx.compose.ui.layout.n0;
import androidx.compose.ui.n;
import androidx.compose.ui.platform.AndroidCompositionLocals_androidKt;
import androidx.compose.ui.text.style.Q;
import androidx.compose.ui.w;
import com.google.common.base.z;
import kotlin.jvm.internal.A;
import net.daum.android.cafe.Q0;
import net.daum.android.cafe.S0;
import net.daum.android.cafe.extension.I;
import net.daum.android.cafe.extension.U;
import net.daum.android.cafe.util.K;
import net.daum.android.cafe.v5.domain.model.RecentShotQueryModel;
import net.daum.android.cafe.v5.presentation.screen.composable.common.D;
import ud.c;

public abstract class h {
    public static final void SearchShotQueryListItem(w w0, String s, String s1, l l0, o o0, int v, int v1) {
        w w1;
        int v2;
        A.checkNotNullParameter(s, "query");
        A.checkNotNullParameter(s1, "item");
        A.checkNotNullParameter(l0, "onItemClick");
        o o1 = ((s)o0).startRestartGroup(-1301504436);
        if((v1 & 1) == 0) {
            v2 = (v & 6) == 0 ? (((s)o1).changed(w0) ? 4 : 2) | v : v;
        }
        else {
            v2 = v | 6;
        }
        if((v & 0x30) == 0) {
            v2 |= (((s)o1).changed(s) ? 0x20 : 16);
        }
        if((v & 0x180) == 0) {
            v2 |= (((s)o1).changed(s1) ? 0x100 : 0x80);
        }
        if((v & 0xC00) == 0) {
            v2 |= (((s)o1).changedInstance(l0) ? 0x800 : 0x400);
        }
        if((v2 & 0x493) != 1170 || !((s)o1).getSkipping()) {
            w w2 = (v1 & 1) == 0 ? w0 : w.Companion;
            Context context0 = (Context)((s)o1).consume(AndroidCompositionLocals_androidKt.getLocalContext());
            c c0 = c.INSTANCE;
            long v3 = c0.getColors(((s)o1), 6).getPress(((s)o1), 0);
            Object object0 = ((s)o1).rememberedValue();
            if((((v2 & 0x380) == 0x100 ? 1 : 0) | ((v2 & 0x1C00) == 0x800 ? 1 : 0)) != 0 || object0 == o.Companion.getEmpty()) {
                object0 = new f(0, s1, l0);
                ((s)o1).updateRememberedValue(object0);
            }
            w w3 = PaddingKt.padding-VpY3zN4(I.rippleClickable-j4qTybM$default(w2, v3, null, null, ((a)object0), 6, null), 18.0f, 16.0f);
            n0 n00 = BoxKt.maybeCachedBoxMeasurePolicy(g.Companion.getTopStart(), false);
            int v4 = k.getCurrentCompositeKeyHash(((s)o1), 0);
            F f0 = ((s)o1).getCurrentCompositionLocalMap();
            w w4 = n.materializeModifier(((s)o1), w3);
            androidx.compose.ui.node.f f1 = androidx.compose.ui.node.g.Companion;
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
            if(((s)o2).getInserting() || !A.areEqual(((s)o2).rememberedValue(), v4)) {
                z.w(v4, ((s)o2), v4, p0);
            }
            Updater.set-impl(((s)o2), w4, f1.getSetModifier());
            long v5 = c0.getColors(((s)o1), 6).getType1(((s)o1), 0);
            TextKt.Text-IbK3jfQ(U.toAnnotatedString(U.fromHtml$default(U.setFontColor(s1, s, u0.h.getColor(context0, Q0.type_red)), null, 1, null)), null, v5, g0.F.getSp(14), null, null, null, 0L, null, null, 0L, Q.Companion.getEllipsis-gIe3tQ8(), false, 1, 0, null, null, null, ((s)o1), 0xC00, 0xC30, 0x3D7F2);
            ((s)o1).endNode();
            w1 = w2;
        }
        else {
            ((s)o1).skipToGroupEnd();
            w1 = w0;
        }
        u1 u10 = ((s)o1).endRestartGroup();
        if(u10 != null) {
            ((RecomposeScopeImpl)u10).updateScope(new q(w1, s, s1, l0, v, v1, 2));
        }
    }

    public static final void SearchShotQueryListItem(w w0, RecentShotQueryModel recentShotQueryModel0, l l0, l l1, o o0, int v, int v1) {
        w w1;
        int v2;
        A.checkNotNullParameter(recentShotQueryModel0, "item");
        A.checkNotNullParameter(l0, "onItemClick");
        A.checkNotNullParameter(l1, "onItemClearClick");
        o o1 = ((s)o0).startRestartGroup(0xF0980089);
        if((v1 & 1) == 0) {
            v2 = (v & 6) == 0 ? (((s)o1).changed(w0) ? 4 : 2) | v : v;
        }
        else {
            v2 = v | 6;
        }
        if((v & 0x30) == 0) {
            v2 |= (((s)o1).changedInstance(recentShotQueryModel0) ? 0x20 : 16);
        }
        if((v & 0x180) == 0) {
            v2 |= (((s)o1).changedInstance(l0) ? 0x100 : 0x80);
        }
        if((v & 0xC00) == 0) {
            v2 |= (((s)o1).changedInstance(l1) ? 0x800 : 0x400);
        }
        if((v2 & 0x493) != 1170 || !((s)o1).getSkipping()) {
            w w2 = (v1 & 1) == 0 ? w0 : w.Companion;
            c c0 = c.INSTANCE;
            long v3 = c0.getColors(o1, 6).getPress(o1, 0);
            s s0 = (s)o1;
            boolean z = s0.changedInstance(recentShotQueryModel0);
            Object object0 = s0.rememberedValue();
            if(((v2 & 0x380) == 0x100 | z) != 0 || object0 == o.Companion.getEmpty()) {
                object0 = new hd.g(l0, recentShotQueryModel0, 0);
                s0.updateRememberedValue(object0);
            }
            w w3 = PaddingKt.padding-VpY3zN4(I.rippleClickable-j4qTybM$default(w2, v3, null, null, ((a)object0), 6, null), 18.0f, 16.0f);
            n0 n00 = W0.rowMeasurePolicy(Arrangement.INSTANCE.getStart(), g.Companion.getCenterVertically(), s0, 0x30);
            int v4 = k.getCurrentCompositeKeyHash(s0, 0);
            F f0 = s0.getCurrentCompositionLocalMap();
            w w4 = n.materializeModifier(s0, w3);
            androidx.compose.ui.node.f f1 = androidx.compose.ui.node.g.Companion;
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
            if(s0.getInserting() || !A.areEqual(s0.rememberedValue(), v4)) {
                z.w(v4, s0, v4, p0);
            }
            Updater.set-impl(s0, w4, f1.getSetModifier());
            TextKt.Text--4IGK_g(recentShotQueryModel0.getQuery(), X0.weight$default(Y0.INSTANCE, w.Companion, 1.0f, false, 2, null), c0.getColors(s0, 6).getType1(s0, 0), g0.F.getSp(14), null, null, null, 0L, null, null, 0L, Q.Companion.getEllipsis-gIe3tQ8(), false, 1, 0, null, null, s0, 0xC00, 0xC30, 0x1D7F0);
            w w5 = PaddingKt.padding-qDBjuR0$default(w.Companion, 16.0f, 0.0f, 0.0f, 0.0f, 14, null);
            long v5 = c0.getColors(s0, 6).getType3(s0, 0);
            String s1 = K.convertToDateFormatForSimple(Tb.l.toDate(recentShotQueryModel0.getDate()));
            A.checkNotNullExpressionValue(s1, "convertToDateFormatForSimple(...)");
            TextKt.Text--4IGK_g(s1, w5, v5, g0.F.getSp(13), null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, null, s0, 0xC30, 0, 0x1FFF0);
            w w6 = PaddingKt.padding-qDBjuR0$default(w.Companion, 10.0f, 0.0f, 0.0f, 0.0f, 14, null);
            Painter painter0 = Z.g.painterResource(S0.ico_24_close, s0, 0);
            boolean z1 = s0.changedInstance(recentShotQueryModel0);
            Object object1 = s0.rememberedValue();
            if((z1 | (v2 & 0x1C00) == 0x800) != 0 || object1 == o.Companion.getEmpty()) {
                object1 = new hd.g(l1, recentShotQueryModel0, 1);
                s0.updateRememberedValue(object1);
            }
            D.CafeImageButton(w6, painter0, false, null, null, null, ((a)object1), s0, 0xC06, 52);
            s0.endNode();
            w1 = w2;
        }
        else {
            ((s)o1).skipToGroupEnd();
            w1 = w0;
        }
        u1 u10 = ((s)o1).endRestartGroup();
        if(u10 != null) {
            ((RecomposeScopeImpl)u10).updateScope(new q(w1, recentShotQueryModel0, l0, l1, v, v1, 3));
        }
    }
}

