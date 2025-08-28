package net.daum.android.cafe.v5.presentation.screen.otable.post;

import B.j;
import U7.a;
import U7.p;
import Wc.q;
import androidx.compose.animation.j0;
import androidx.compose.foundation.layout.Arrangement;
import androidx.compose.foundation.layout.F;
import androidx.compose.foundation.layout.PaddingKt;
import androidx.compose.foundation.layout.SizeKt;
import androidx.compose.foundation.layout.W0;
import androidx.compose.foundation.layout.X0;
import androidx.compose.foundation.layout.Y0;
import androidx.compose.foundation.r;
import androidx.compose.material3.TextKt;
import androidx.compose.runtime.RecomposeScopeImpl;
import androidx.compose.runtime.Updater;
import androidx.compose.runtime.k;
import androidx.compose.runtime.o;
import androidx.compose.runtime.s;
import androidx.compose.runtime.u1;
import androidx.compose.ui.d;
import androidx.compose.ui.g;
import androidx.compose.ui.layout.n0;
import androidx.compose.ui.n;
import androidx.compose.ui.node.f;
import androidx.compose.ui.t;
import androidx.compose.ui.text.S;
import androidx.compose.ui.text.e;
import androidx.compose.ui.text.font.T;
import androidx.compose.ui.text.i;
import androidx.compose.ui.text.k0;
import androidx.compose.ui.text.style.x;
import com.google.common.base.z;
import kotlin.jvm.internal.A;
import net.daum.android.cafe.Z0;
import net.daum.android.cafe.v5.presentation.screen.composable.common.D;
import ud.c;

public abstract class w {
    public static final void OcafePostFavoriteGuidePopupScreen(androidx.compose.ui.w w0, String s, a a0, a a1, o o0, int v, int v1) {
        androidx.compose.ui.w w1;
        int v2;
        A.checkNotNullParameter(s, "tableName");
        A.checkNotNullParameter(a0, "onClickPostpone");
        A.checkNotNullParameter(a1, "onClickFavorite");
        o o1 = ((s)o0).startRestartGroup(-1697408621);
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
            v2 |= (((s)o1).changedInstance(a0) ? 0x100 : 0x80);
        }
        if((v & 0xC00) == 0) {
            v2 |= (((s)o1).changedInstance(a1) ? 0x800 : 0x400);
        }
        if((v2 & 0x493) != 1170 || !((s)o1).getSkipping()) {
            androidx.compose.ui.w w2 = (v1 & 1) == 0 ? w0 : androidx.compose.ui.w.Companion;
            androidx.compose.ui.w w3 = PaddingKt.padding-3ABfNKs(w2, 18.0f);
            d d0 = g.Companion;
            Arrangement arrangement0 = Arrangement.INSTANCE;
            n0 n00 = F.columnMeasurePolicy(arrangement0.getTop(), d0.getCenterHorizontally(), o1, 0x30);
            int v3 = k.getCurrentCompositeKeyHash(o1, 0);
            s s1 = (s)o1;
            androidx.compose.runtime.F f0 = s1.getCurrentCompositionLocalMap();
            androidx.compose.ui.w w4 = n.materializeModifier(s1, w3);
            f f1 = androidx.compose.ui.node.g.Companion;
            a a2 = f1.getConstructor();
            if(s1.getApplier() == null) {
                k.invalidApplier();
            }
            s1.startReusableNode();
            if(s1.getInserting()) {
                s1.createNode(a2);
            }
            else {
                s1.useNode();
            }
            p p0 = z.e(f1, s1, n00, s1, f0);
            if(s1.getInserting() || !A.areEqual(s1.rememberedValue(), v3)) {
                z.w(v3, s1, v3, p0);
            }
            Updater.set-impl(s1, w4, f1.getSetModifier());
            int v4 = x.Companion.getCenter-e0LSkKk();
            s1.startReplaceGroup(0x278F036A);
            e e0 = new e(0, 1, null);
            int v5 = e0.pushStyle(new S(0L, 0L, T.Companion.getBold(), null, null, null, null, 0L, null, null, null, 0L, null, null, null, null, 0xFFFB, null));
            try {
                e0.append(s);
            }
            catch(Throwable throwable0) {
                e0.pop(v5);
                throw throwable0;
            }
            e0.pop(v5);
            e0.append(Z.k.stringResource(Z0.OtablePostFragment_favorite_guide_popup_desc, s1, 0));
            i i0 = e0.toAnnotatedString();
            s1.endReplaceGroup();
            c c0 = c.INSTANCE;
            long v6 = c0.getColors(s1, 6).getType1(s1, 0);
            k0 k00 = ud.k.nonScaledSp(c0.getTypography(s1, 6).getBody2(), false, s1, 0, 1);
            TextKt.Text-IbK3jfQ(i0, null, v6, 0L, null, null, null, 0L, null, x.box-impl(v4), 0L, 0, false, 0, 0, null, null, k00, s1, 0, 0, 0x1FDFA);
            t t0 = androidx.compose.ui.w.Companion;
            androidx.compose.ui.w w5 = PaddingKt.padding-qDBjuR0$default(t0, 0.0f, 18.0f, 0.0f, 0.0f, 13, null);
            n0 n01 = W0.rowMeasurePolicy(arrangement0.spacedBy-0680j_4(8.0f), d0.getCenterVertically(), s1, 54);
            int v7 = k.getCurrentCompositeKeyHash(s1, 0);
            androidx.compose.runtime.F f2 = s1.getCurrentCompositionLocalMap();
            androidx.compose.ui.w w6 = n.materializeModifier(s1, w5);
            a a3 = f1.getConstructor();
            if(s1.getApplier() == null) {
                k.invalidApplier();
            }
            s1.startReusableNode();
            if(s1.getInserting()) {
                s1.createNode(a3);
            }
            else {
                s1.useNode();
            }
            p p1 = z.e(f1, s1, n01, s1, f2);
            if(s1.getInserting() || !A.areEqual(s1.rememberedValue(), v7)) {
                z.w(v7, s1, v7, p1);
            }
            Updater.set-impl(s1, w6, f1.getSetModifier());
            androidx.compose.ui.w w7 = SizeKt.size-VpY3zN4(X0.weight$default(Y0.INSTANCE, t0, 1.0f, false, 2, null), 138.0f, 42.0f);
            j j0 = B.k.RoundedCornerShape-0680j_4(12.0f);
            r r0 = androidx.compose.foundation.s.BorderStroke-cXLIe8U(1.0f, c0.getColors(s1, 6).getBtnLineGrey(s1, 0));
            long v8 = c0.getColors(s1, 6).getBg1White(s1, 0);
            long v9 = c0.getColors(s1, 6).getType1(s1, 0);
            D.CafeButton-Fsagccs(w7, false, j0, r0, 0.0f, net.daum.android.cafe.v5.presentation.screen.composable.common.x.INSTANCE.buttonColors-ro_MJ88(v8, v9, 0L, 0L, s1, 0x6000, 12), PaddingKt.PaddingValues-YgX7TsA$default(22.0f, 0.0f, 2, null), null, a0, net.daum.android.cafe.v5.presentation.screen.otable.post.d.INSTANCE.getLambda$785402668$app_prodRelease(), s1, v2 << 18 & 0xE000000 | 0x30180000, 0x92);
            androidx.compose.ui.w w8 = SizeKt.size-VpY3zN4(X0.weight$default(Y0.INSTANCE, t0, 1.0f, false, 2, null), 138.0f, 42.0f);
            j j1 = B.k.RoundedCornerShape-0680j_4(12.0f);
            long v10 = c0.getColors(s1, 6).getBtnRed(s1, 0);
            long v11 = c0.getColors(s1, 6).getType1(s1, 0);
            D.CafeButton-Fsagccs(w8, false, j1, null, 0.0f, net.daum.android.cafe.v5.presentation.screen.composable.common.x.INSTANCE.buttonColors-ro_MJ88(v10, v11, 0L, 0L, s1, 0x6000, 12), PaddingKt.PaddingValues-YgX7TsA$default(20.0f, 0.0f, 2, null), null, a1, net.daum.android.cafe.v5.presentation.screen.otable.post.d.INSTANCE.getLambda$1373630165$app_prodRelease(), s1, v2 << 15 & 0xE000000 | 0x30180000, 0x9A);
            boolean z = !j0.B(s1);
            w1 = w2;
        }
        else {
            ((s)o1).skipToGroupEnd();
            w1 = w0;
        }
        u1 u10 = ((s)o1).endRestartGroup();
        if(u10 != null) {
            ((RecomposeScopeImpl)u10).updateScope(new q(w1, s, a0, a1, v, v1, 14));
        }
    }
}

