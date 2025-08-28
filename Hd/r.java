package hd;

import U7.a;
import U7.l;
import U7.p;
import Vc.Z;
import android.content.Context;
import androidx.compose.foundation.ClickableKt;
import androidx.compose.foundation.layout.Arrangement;
import androidx.compose.foundation.layout.F;
import androidx.compose.foundation.layout.PaddingKt;
import androidx.compose.foundation.layout.SizeKt;
import androidx.compose.runtime.RecomposeScopeImpl;
import androidx.compose.runtime.Updater;
import androidx.compose.runtime.internal.b;
import androidx.compose.runtime.k;
import androidx.compose.runtime.o;
import androidx.compose.runtime.s;
import androidx.compose.runtime.u1;
import androidx.compose.ui.layout.n0;
import androidx.compose.ui.platform.AndroidCompositionLocals_androidKt;
import androidx.compose.ui.t;
import androidx.compose.ui.w;
import com.google.common.base.z;
import java.util.List;
import kotlin.collections.h0;
import kotlin.jvm.internal.A;
import net.daum.android.cafe.Z0;
import net.daum.android.cafe.extension.I;
import net.daum.android.cafe.extension.U;
import net.daum.android.cafe.extension.d;
import net.daum.android.cafe.extension.e;
import net.daum.android.cafe.extension.f;
import net.daum.android.cafe.extension.g;
import net.daum.android.cafe.extension.h;
import net.daum.android.cafe.v5.presentation.model.OcafePostThumbnail;
import net.daum.android.cafe.v5.presentation.model.OcafeShotSearchPost;
import net.daum.android.cafe.v5.presentation.model.TableType;
import net.daum.android.cafe.v5.presentation.screen.composable.common.K;
import net.daum.android.cafe.v5.presentation.screen.composable.common.lazy.CafeLazyRowKt;
import net.daum.android.cafe.v5.presentation.screen.composable.ocafe.j;
import ud.c;

public abstract class r {
    public static final void SearchShotResultListItem(w w0, String s, OcafeShotSearchPost ocafeShotSearchPost0, l l0, l l1, l l2, l l3, l l4, o o0, int v, int v1) {
        w w1;
        Context context0;
        List list1;
        w w4;
        s s1;
        int v5;
        int v4;
        c c1;
        int v2;
        A.checkNotNullParameter(s, "query");
        A.checkNotNullParameter(ocafeShotSearchPost0, "item");
        A.checkNotNullParameter(l0, "onItemClick");
        A.checkNotNullParameter(l1, "onItemTitleClick");
        A.checkNotNullParameter(l2, "onItemCommentCountClick");
        A.checkNotNullParameter(l3, "onItemRecommendClick");
        A.checkNotNullParameter(l4, "onItemShotClick");
        o o1 = ((s)o0).startRestartGroup(0xC92C2A17);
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
            v2 |= (((s)o1).changedInstance(ocafeShotSearchPost0) ? 0x100 : 0x80);
        }
        if((v & 0xC00) == 0) {
            v2 |= (((s)o1).changedInstance(l0) ? 0x800 : 0x400);
        }
        if((v & 0x6000) == 0) {
            v2 |= (((s)o1).changedInstance(l1) ? 0x4000 : 0x2000);
        }
        if((0x30000 & v) == 0) {
            v2 |= (((s)o1).changedInstance(l2) ? 0x20000 : 0x10000);
        }
        if((0x180000 & v) == 0) {
            v2 |= (((s)o1).changedInstance(l3) ? 0x100000 : 0x80000);
        }
        if((0xC00000 & v) == 0) {
            v2 |= (((s)o1).changedInstance(l4) ? 0x800000 : 0x400000);
        }
        if((0x492493 & v2) != 4793490 || !((s)o1).getSkipping()) {
            w w2 = (v1 & 1) == 0 ? w0 : w.Companion;
            Object object0 = ((s)o1).consume(AndroidCompositionLocals_androidKt.getLocalContext());
            c c0 = c.INSTANCE;
            long v3 = c0.getColors(((s)o1), 6).getPress(((s)o1), 0);
            boolean z = ((s)o1).changedInstance(ocafeShotSearchPost0);
            Object object1 = ((s)o1).rememberedValue();
            if(((v2 & 0x1C00) == 0x800 | z) != 0 || object1 == o.Companion.getEmpty()) {
                object1 = new n(l0, ocafeShotSearchPost0, 0);
                ((s)o1).updateRememberedValue(object1);
            }
            w w3 = PaddingKt.padding-qDBjuR0$default(I.rippleClickable-j4qTybM$default(w2, v3, null, null, ((a)object1), 6, null), 0.0f, 16.0f, 0.0f, 14.0f, 5, null);
            List list0 = h0.listOf(new h[]{new e(ocafeShotSearchPost0.getTitle(), ocafeShotSearchPost0.getContent(), null, 4, null), new g(ocafeShotSearchPost0.getTableName(), ocafeShotSearchPost0.getNickname(), ocafeShotSearchPost0.getCreatedAt(), Z0.acc_otable_shortcut_to_otable), new d(ocafeShotSearchPost0.getCommentCount()), new f(ocafeShotSearchPost0.getRecommendCount(), ocafeShotSearchPost0.getDidIRecommend())});
            boolean z1 = ((s)o1).changedInstance(ocafeShotSearchPost0);
            Object object2 = ((s)o1).rememberedValue();
            if(((v2 & 0xE000) == 0x4000 | z1 | ((v2 & 0x1C00) == 0x800 ? 1 : 0) | ((0x70000 & v2) == 0x20000 ? 1 : 0) | ((v2 & 0x380000) == 0x100000 ? 1 : 0)) != 0 || object2 == o.Companion.getEmpty()) {
                v4 = 0x70000 & v2;
                c1 = c0;
                v5 = v2 & 0xE000;
                context0 = (Context)object0;
                list1 = list0;
                w4 = w3;
                hd.o o2 = new hd.o(l1, ocafeShotSearchPost0, l0, l2, l3, 0);
                s1 = (s)o1;
                s1.updateRememberedValue(o2);
                object2 = o2;
            }
            else {
                c1 = c0;
                v4 = 0x70000 & v2;
                v5 = v2 & 0xE000;
                s1 = (s)o1;
                w4 = w3;
                list1 = list0;
                context0 = (Context)object0;
            }
            w w5 = net.daum.android.cafe.extension.a.cafeSemantics(w4, context0, list1, ((l)object2));
            Arrangement arrangement0 = Arrangement.INSTANCE;
            n0 n00 = F.columnMeasurePolicy(arrangement0.getTop(), androidx.compose.ui.g.Companion.getStart(), s1, 0);
            int v6 = k.getCurrentCompositeKeyHash(s1, 0);
            androidx.compose.runtime.F f0 = s1.getCurrentCompositionLocalMap();
            w w6 = androidx.compose.ui.n.materializeModifier(s1, w5);
            androidx.compose.ui.node.f f1 = androidx.compose.ui.node.g.Companion;
            a a0 = f1.getConstructor();
            if(s1.getApplier() == null) {
                k.invalidApplier();
            }
            s1.startReusableNode();
            if(s1.getInserting()) {
                s1.createNode(a0);
            }
            else {
                s1.useNode();
            }
            p p0 = z.e(f1, s1, n00, s1, f0);
            if(s1.getInserting() || !A.areEqual(s1.rememberedValue(), v6)) {
                z.w(v6, s1, v6, p0);
            }
            Updater.set-impl(s1, w6, f1.getSetModifier());
            t t0 = w.Companion;
            w w7 = SizeKt.fillMaxWidth$default(PaddingKt.padding-VpY3zN4$default(t0, 18.0f, 0.0f, 2, null), 0.0f, 1, null);
            boolean z2 = s1.changedInstance(ocafeShotSearchPost0);
            Object object3 = s1.rememberedValue();
            if((z2 | v5 == 0x4000) != 0 || object3 == o.Companion.getEmpty()) {
                object3 = new n(l1, ocafeShotSearchPost0, 1);
                s1.updateRememberedValue(object3);
            }
            net.daum.android.cafe.v5.presentation.screen.composable.ocafe.t.OcafePostTitle-gF0flNs(ClickableKt.clickable-XHw0xAI$default(w7, false, null, null, ((a)object3), 7, null), null, ocafeShotSearchPost0.getTableName(), 0L, ocafeShotSearchPost0.getTableImage().getSmall(), ocafeShotSearchPost0.getNickname(), ocafeShotSearchPost0.getCreatedAt(), TableType.Public, false, s1, 0xC00000, 0x10A);
            j.OcafePostContent(SizeKt.fillMaxWidth$default(PaddingKt.padding-qDBjuR0$default(t0, 18.0f, 12.0f, 18.0f, 0.0f, 8, null), 0.0f, 1, null), U.toAnnotatedString(U.fromHtml$default(ocafeShotSearchPost0.getTitle(), null, 1, null)), U.toAnnotatedString(U.rawContentToHtml(ocafeShotSearchPost0.getContent())), ocafeShotSearchPost0.getHasMoreContent(), (ocafeShotSearchPost0.getPostThumbnail() == null ? 4 : 2), s1, 6, 0);
            OcafePostThumbnail ocafePostThumbnail0 = ocafeShotSearchPost0.getPostThumbnail();
            if(ocafePostThumbnail0 == null) {
                s1.startReplaceGroup(-323069751);
            }
            else {
                s1.startReplaceGroup(-323069750);
                net.daum.android.cafe.v5.presentation.screen.composable.ocafe.p.OcafePostThumbnailItem(SizeKt.fillMaxWidth$default(PaddingKt.padding-qDBjuR0$default(t0, 0.0f, 12.0f, 0.0f, 0.0f, 13, null), 0.0f, 1, null), ocafePostThumbnail0, s1, 6, 0);
            }
            s1.endReplaceGroup();
            w w8 = SizeKt.fillMaxWidth$default(PaddingKt.padding-qDBjuR0$default(t0, 18.0f, 16.0f, 0.0f, 6.0f, 4, null), 0.0f, 1, null);
            int v7 = ocafeShotSearchPost0.getCommentCount();
            int v8 = ocafeShotSearchPost0.getRecommendCount();
            boolean z3 = ocafeShotSearchPost0.getDidIRecommend();
            boolean z4 = s1.changedInstance(ocafeShotSearchPost0);
            Object object4 = s1.rememberedValue();
            if((z4 | v4 == 0x20000) != 0 || object4 == o.Companion.getEmpty()) {
                object4 = new n(l2, ocafeShotSearchPost0, 2);
                s1.updateRememberedValue(object4);
            }
            boolean z5 = s1.changedInstance(ocafeShotSearchPost0);
            Object object5 = s1.rememberedValue();
            if((z5 | (v2 & 0x380000) == 0x100000) != 0 || object5 == o.Companion.getEmpty()) {
                object5 = new n(l3, ocafeShotSearchPost0, 3);
                s1.updateRememberedValue(object5);
            }
            net.daum.android.cafe.v5.presentation.screen.composable.ocafe.c.OcafeCommentLikeCount-eHTjO5g(w8, v7, false, v8, z3, 10.0f, ((a)object4), ((a)object5), s1, 0x30006, 4);
            K.CafeSimpleLineDivider-aM-cp0Q(PaddingKt.padding-VpY3zN4$default(t0, 18.0f, 0.0f, 2, null), c1.getColors(s1, 6).getLine2(s1, 0), 0.0f, s1, 6, 4);
            CafeLazyRowKt.CafeLazyRow(SizeKt.fillMaxWidth$default(PaddingKt.padding-qDBjuR0$default(t0, 18.0f, 14.0f, 18.0f, 0.0f, 8, null), 0.0f, 1, null), null, null, arrangement0.spacedBy-0680j_4(8.0f), null, null, null, ocafeShotSearchPost0.getShots(), null, b.rememberComposableLambda(-69790086, true, new Z(1, l4, s), s1, 54), s1, 0x30000C06, 374);
            s1.endNode();
            w1 = w2;
        }
        else {
            ((s)o1).skipToGroupEnd();
            w1 = w0;
        }
        u1 u10 = ((s)o1).endRestartGroup();
        if(u10 != null) {
            ((RecomposeScopeImpl)u10).updateScope(new hd.p(w1, s, ocafeShotSearchPost0, l0, l1, l2, l3, l4, v, v1));
        }
    }
}

