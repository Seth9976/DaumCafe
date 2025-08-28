package md;

import U7.l;
import U7.p;
import Vc.r0;
import android.content.Context;
import androidx.compose.foundation.layout.Arrangement;
import androidx.compose.foundation.layout.PaddingKt;
import androidx.compose.foundation.layout.SizeKt;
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
import androidx.compose.ui.layout.n0;
import androidx.compose.ui.n;
import androidx.compose.ui.platform.AndroidCompositionLocals_androidKt;
import androidx.compose.ui.t;
import androidx.compose.ui.text.style.Q;
import androidx.compose.ui.w;
import com.google.common.base.z;
import java.util.List;
import kotlin.collections.h0;
import kotlin.jvm.internal.A;
import ld.e;
import net.daum.android.cafe.S0;
import net.daum.android.cafe.Z0;
import net.daum.android.cafe.extension.I;
import net.daum.android.cafe.extension.d;
import net.daum.android.cafe.extension.f;
import net.daum.android.cafe.extension.g;
import net.daum.android.cafe.extension.h;
import net.daum.android.cafe.v5.presentation.model.OcafeImageKt;
import net.daum.android.cafe.v5.presentation.model.OtablePopularPost;
import ud.c;

public abstract class b {
    public static final void OtablePopularPostListItem(w w0, OtablePopularPost otablePopularPost0, l l0, l l1, l l2, o o0, int v, int v1) {
        w w1;
        int v4;
        s s0;
        Context context0;
        int v3;
        int v2;
        A.checkNotNullParameter(otablePopularPost0, "item");
        A.checkNotNullParameter(l0, "onItemClick");
        A.checkNotNullParameter(l1, "onItemCommentCountClick");
        A.checkNotNullParameter(l2, "onItemRecommendClick");
        o o1 = ((s)o0).startRestartGroup(0xF95110E9);
        if((v1 & 1) == 0) {
            v2 = (v & 6) == 0 ? (((s)o1).changed(w0) ? 4 : 2) | v : v;
        }
        else {
            v2 = v | 6;
        }
        if((v & 0x30) == 0) {
            v2 |= (((s)o1).changedInstance(otablePopularPost0) ? 0x20 : 16);
        }
        if((v & 0x180) == 0) {
            v2 |= (((s)o1).changedInstance(l0) ? 0x100 : 0x80);
        }
        if((v & 0xC00) == 0) {
            v2 |= (((s)o1).changedInstance(l1) ? 0x800 : 0x400);
        }
        if((v & 0x6000) == 0) {
            v2 |= (((s)o1).changedInstance(l2) ? 0x4000 : 0x2000);
        }
        if((v2 & 9363) != 9362 || !((s)o1).getSkipping()) {
            w w2 = (v1 & 1) == 0 ? w0 : w.Companion;
            Object object0 = ((s)o1).consume(AndroidCompositionLocals_androidKt.getLocalContext());
            boolean z = ((s)o1).changedInstance(otablePopularPost0);
            Object object1 = ((s)o1).rememberedValue();
            if(((v2 & 0x380) == 0x100 | z) != 0 || object1 == o.Companion.getEmpty()) {
                object1 = new a(l0, otablePopularPost0, 0);
                ((s)o1).updateRememberedValue(object1);
            }
            w w3 = PaddingKt.padding-qDBjuR0(I.buttonClickable-Vn3bF5k$default(w2, null, null, ((U7.a)object1), 3, null), 17.5f, 13.0f, 18.0f, 5.0f);
            List list0 = h0.listOf(new h[]{new g(otablePopularPost0.getTitle(), otablePopularPost0.getAuthor(), otablePopularPost0.getDate(), Z0.acc_see_post_details), new d(otablePopularPost0.getCommentCount()), new f(otablePopularPost0.getRecommendCount(), otablePopularPost0.getDidIRecommend())});
            boolean z1 = ((s)o1).changedInstance(otablePopularPost0);
            Object object2 = ((s)o1).rememberedValue();
            if(((v2 & 0x380) == 0x100 | z1 | ((v2 & 0x1C00) == 0x800 ? 1 : 0) | ((v2 & 0xE000) == 0x4000 ? 1 : 0)) != 0 || object2 == o.Companion.getEmpty()) {
                v3 = v2 & 0xE000;
                context0 = (Context)object0;
                s0 = (s)o1;
                v4 = v2 & 0x1C00;
                e e0 = new e(l0, otablePopularPost0, l1, l2, 1);
                s0.updateRememberedValue(e0);
                object2 = e0;
            }
            else {
                v3 = v2 & 0xE000;
                context0 = (Context)object0;
                s0 = (s)o1;
                v4 = v2 & 0x1C00;
            }
            w w4 = net.daum.android.cafe.extension.a.cafeSemantics(w3, context0, list0, ((l)object2));
            Arrangement arrangement0 = Arrangement.INSTANCE;
            androidx.compose.ui.d d0 = androidx.compose.ui.g.Companion;
            n0 n00 = W0.rowMeasurePolicy(arrangement0.getStart(), d0.getTop(), s0, 0);
            int v5 = k.getCurrentCompositeKeyHash(s0, 0);
            F f0 = s0.getCurrentCompositionLocalMap();
            w w5 = n.materializeModifier(s0, w4);
            androidx.compose.ui.node.f f1 = androidx.compose.ui.node.g.Companion;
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
            if(s0.getInserting() || !A.areEqual(s0.rememberedValue(), v5)) {
                z.w(v5, s0, v5, p0);
            }
            Updater.set-impl(s0, w5, f1.getSetModifier());
            t t0 = w.Companion;
            w w6 = X0.weight$default(Y0.INSTANCE, t0, 1.0f, false, 2, null);
            n0 n01 = androidx.compose.foundation.layout.F.columnMeasurePolicy(arrangement0.getTop(), d0.getStart(), s0, 0);
            int v6 = k.getCurrentCompositeKeyHash(s0, 0);
            F f2 = s0.getCurrentCompositionLocalMap();
            w w7 = n.materializeModifier(s0, w6);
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
            if(s0.getInserting() || !A.areEqual(s0.rememberedValue(), v6)) {
                z.w(v6, s0, v6, p1);
            }
            Updater.set-impl(s0, w7, f1.getSetModifier());
            c c0 = c.INSTANCE;
            TextKt.Text--4IGK_g(otablePopularPost0.getTitle(), null, c0.getColors(s0, 6).getType1(s0, 0), g0.F.getSp(16), null, null, null, 0L, null, null, 0L, Q.Companion.getEllipsis-gIe3tQ8(), false, 2, 0, null, null, s0, 0xC00, 0xC30, 0x1D7F2);
            net.daum.android.cafe.v5.presentation.screen.composable.ocafe.t.OcafePostAuthorAndDate-8V94_ZQ(null, 0L, otablePopularPost0.getAuthor(), otablePopularPost0.getDate(), otablePopularPost0.isNew(), s0, 0, 3);
            w w8 = PaddingKt.padding-qDBjuR0$default(t0, 0.0f, 6.5f, 0.0f, 0.0f, 13, null);
            int v7 = otablePopularPost0.getCommentCount();
            int v8 = otablePopularPost0.getRecommendCount();
            boolean z2 = otablePopularPost0.getDidIRecommend();
            boolean z3 = s0.changedInstance(otablePopularPost0);
            Object object3 = s0.rememberedValue();
            if((z3 | v4 == 0x800) != 0 || object3 == o.Companion.getEmpty()) {
                object3 = new a(l1, otablePopularPost0, 1);
                s0.updateRememberedValue(object3);
            }
            boolean z4 = s0.changedInstance(otablePopularPost0);
            Object object4 = s0.rememberedValue();
            if((z4 | v3 == 0x4000) != 0 || object4 == o.Companion.getEmpty()) {
                object4 = new a(l2, otablePopularPost0, 2);
                s0.updateRememberedValue(object4);
            }
            net.daum.android.cafe.v5.presentation.screen.composable.ocafe.c.OcafeCommentLikeCount-eHTjO5g(w8, v7, false, v8, z2, 8.0f, ((U7.a)object3), ((U7.a)object4), s0, 0x30006, 4);
            s0.endNode();
            if(OcafeImageKt.isNotEmpty(otablePopularPost0.getRepresentationImage())) {
                s0.startReplaceGroup(0x9ABC1B18);
                net.daum.android.cafe.v5.presentation.screen.composable.common.e.CafeAsyncImage(SizeKt.size-3ABfNKs(PaddingKt.padding-qDBjuR0$default(t0, 0.0f, 3.0f, 0.0f, 0.0f, 13, null), 52.0f), otablePopularPost0.getRepresentationImage().getSmall(), S0.img_placeholder_table_rectangle_52_52, "", false, null, androidx.compose.foundation.s.BorderStroke-cXLIe8U(0.5f, c0.getColors(s0, 6).getLineThum(s0, 0)), null, null, s0, 0xC06, 0x1B0);
            }
            else {
                s0.startReplaceGroup(0x9A83BCF5);
            }
            s0.endReplaceGroup();
            s0.endNode();
            w1 = w2;
        }
        else {
            ((s)o1).skipToGroupEnd();
            w1 = w0;
        }
        u1 u10 = ((s)o1).endRestartGroup();
        if(u10 != null) {
            ((RecomposeScopeImpl)u10).updateScope(new r0(w1, otablePopularPost0, l0, l1, l2, v, v1, 2));
        }
    }
}

