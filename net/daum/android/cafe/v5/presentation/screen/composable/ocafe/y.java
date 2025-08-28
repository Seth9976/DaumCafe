package net.daum.android.cafe.v5.presentation.screen.composable.ocafe;

import B.e;
import U7.a;
import U7.l;
import U7.p;
import androidx.compose.foundation.ClickableKt;
import androidx.compose.foundation.layout.Arrangement;
import androidx.compose.foundation.layout.F;
import androidx.compose.foundation.layout.PaddingKt;
import androidx.compose.foundation.layout.SizeKt;
import androidx.compose.foundation.layout.W0;
import androidx.compose.material3.TextKt;
import androidx.compose.runtime.RecomposeScopeImpl;
import androidx.compose.runtime.Updater;
import androidx.compose.runtime.k;
import androidx.compose.runtime.o;
import androidx.compose.runtime.s;
import androidx.compose.runtime.u1;
import androidx.compose.ui.g;
import androidx.compose.ui.layout.n0;
import androidx.compose.ui.n;
import androidx.compose.ui.node.f;
import androidx.compose.ui.text.style.Q;
import androidx.compose.ui.w;
import bd.j;
import com.google.common.base.z;
import java.util.List;
import kotlin.jvm.internal.A;
import net.daum.android.cafe.v5.presentation.model.CommentShort;
import ud.c;

public abstract class y {
    public static final void OcafeShortComments(w w0, List list0, l l0, o o0, int v, int v1) {
        w w1;
        int v2;
        A.checkNotNullParameter(list0, "comments");
        A.checkNotNullParameter(l0, "onClickComment");
        o o1 = ((s)o0).startRestartGroup(-1401000576);
        if((v1 & 1) == 0) {
            v2 = (v & 6) == 0 ? (((s)o1).changed(w0) ? 4 : 2) | v : v;
        }
        else {
            v2 = v | 6;
        }
        if((v & 0x30) == 0) {
            v2 |= (((s)o1).changedInstance(list0) ? 0x20 : 16);
        }
        if((v & 0x180) == 0) {
            v2 |= (((s)o1).changedInstance(l0) ? 0x100 : 0x80);
        }
        if((v2 & 0x93) != 0x92 || !((s)o1).getSkipping()) {
            w w2 = (v1 & 1) == 0 ? w0 : w.Companion;
            n0 n00 = F.columnMeasurePolicy(Arrangement.INSTANCE.getTop(), g.Companion.getStart(), o1, 0);
            int v3 = k.getCurrentCompositeKeyHash(o1, 0);
            androidx.compose.runtime.F f0 = ((s)o1).getCurrentCompositionLocalMap();
            w w3 = n.materializeModifier(((s)o1), w2);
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
            if(((s)o2).getInserting() || !A.areEqual(((s)o2).rememberedValue(), v3)) {
                z.w(v3, ((s)o2), v3, p0);
            }
            e.B(f1, ((s)o2), w3, ((s)o1), 0x3EF45073);
            for(Object object0: list0) {
                CommentShort commentShort0 = (CommentShort)object0;
                boolean z = true;
                w w4 = PaddingKt.padding-VpY3zN4(SizeKt.fillMaxWidth$default(w.Companion, 0.0f, 1, null), 17.0f, 2.0f);
                String s = commentShort0.getAuthor();
                String s1 = commentShort0.getComment();
                if((v2 & 0x380) != 0x100) {
                    z = false;
                }
                boolean z1 = ((s)o1).changed(commentShort0);
                Object object1 = ((s)o1).rememberedValue();
                if((z | z1) != 0 || object1 == o.Companion.getEmpty()) {
                    object1 = new net.daum.android.cafe.activity.select.fragment.adapter.type.a(5, l0, commentShort0);
                    ((s)o1).updateRememberedValue(object1);
                }
                y.a(w4, s, s1, ((a)object1), ((s)o1), 6);
            }
            boolean z2 = !z.B(((s)o1));
            w1 = w2;
        }
        else {
            ((s)o1).skipToGroupEnd();
            w1 = w0;
        }
        u1 u10 = ((s)o1).endRestartGroup();
        if(u10 != null) {
            ((RecomposeScopeImpl)u10).updateScope(new j(w1, list0, l0, v, v1));
        }
    }

    public static final void a(w w0, String s, String s1, a a0, o o0, int v) {
        o o1 = ((s)o0).startRestartGroup(0x64134F9F);
        int v1 = (v & 6) == 0 ? (((s)o1).changed(w0) ? 4 : 2) | v : v;
        if((v & 0x30) == 0) {
            v1 |= (((s)o1).changed(s) ? 0x20 : 16);
        }
        if((v & 0x180) == 0) {
            v1 |= (((s)o1).changed(s1) ? 0x100 : 0x80);
        }
        if((v & 0xC00) == 0) {
            v1 |= (((s)o1).changedInstance(a0) ? 0x800 : 0x400);
        }
        if((v1 & 0x493) != 1170 || !((s)o1).getSkipping()) {
            Object object0 = ((s)o1).rememberedValue();
            if((v1 & 0x1C00) == 0x800 || object0 == o.Companion.getEmpty()) {
                object0 = new Fa.F(a0, 15);
                ((s)o1).updateRememberedValue(object0);
            }
            w w1 = ClickableKt.clickable-XHw0xAI$default(w0, false, null, null, ((a)object0), 7, null);
            n0 n00 = W0.rowMeasurePolicy(Arrangement.INSTANCE.spacedBy-0680j_4(6.0f), g.Companion.getTop(), ((s)o1), 6);
            int v2 = k.getCurrentCompositeKeyHash(((s)o1), 0);
            androidx.compose.runtime.F f0 = ((s)o1).getCurrentCompositionLocalMap();
            w w2 = n.materializeModifier(((s)o1), w1);
            f f1 = androidx.compose.ui.node.g.Companion;
            a a1 = f1.getConstructor();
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
            Updater.set-impl(((s)o2), w2, f1.getSetModifier());
            TextKt.Text--4IGK_g(s, SizeKt.sizeIn-qDBjuR0$default(SizeKt.wrapContentSize$default(w.Companion, null, false, 3, null), 0.0f, 0.0f, 75.0f, 0.0f, 11, null), c.INSTANCE.getColors(((s)o1), 6).getType1(((s)o1), 0), g0.F.getSp(14), null, null, null, 0L, null, null, 0L, Q.Companion.getEllipsis-gIe3tQ8(), false, 1, 0, null, null, ((s)o1), v1 >> 3 & 14 | 0xC30, 0xC30, 0x1D7F0);
            w w3 = SizeKt.fillMaxWidth$default(w.Companion, 0.0f, 1, null);
            int v3 = Q.Companion.getEllipsis-gIe3tQ8();
            TextKt.Text--4IGK_g(s1, w3, c.INSTANCE.getColors(((s)o1), 6).getType3(((s)o1), 0), g0.F.getSp(14), null, null, null, 0L, null, null, 0L, v3, false, 1, 0, null, null, ((s)o1), v1 >> 6 & 14 | 0xC30, 0xC30, 0x1D7F0);
            ((s)o1).endNode();
        }
        else {
            ((s)o1).skipToGroupEnd();
        }
        u1 u10 = ((s)o1).endRestartGroup();
        if(u10 != null) {
            ((RecomposeScopeImpl)u10).updateScope(new x(w0, s, s1, a0, v, 0));
        }
    }
}

