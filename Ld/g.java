package ld;

import U7.a;
import U7.l;
import U7.p;
import Vc.m0;
import android.content.Context;
import androidx.compose.foundation.layout.Arrangement;
import androidx.compose.foundation.layout.F;
import androidx.compose.foundation.layout.PaddingKt;
import androidx.compose.foundation.layout.SizeKt;
import androidx.compose.foundation.layout.i1;
import androidx.compose.material3.TextKt;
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
import androidx.compose.ui.w;
import com.google.common.base.z;
import java.time.OffsetDateTime;
import java.util.List;
import kotlin.collections.h0;
import kotlin.collections.s0;
import kotlin.jvm.internal.A;
import kotlin.text.T;
import net.daum.android.cafe.extension.I;
import net.daum.android.cafe.extension.e;
import net.daum.android.cafe.extension.f;
import net.daum.android.cafe.extension.h;
import net.daum.android.cafe.v5.presentation.model.LatestPost;
import net.daum.android.cafe.v5.presentation.model.OcafePostThumbnail;
import net.daum.android.cafe.v5.presentation.screen.composable.common.K;
import net.daum.android.cafe.v5.presentation.screen.composable.ocafe.c;
import net.daum.android.cafe.v5.presentation.screen.composable.ocafe.j;
import net.daum.android.cafe.v5.presentation.screen.composable.ocafe.y;

public abstract class g {
    public static final void OtableLatestPostListItem(w w0, LatestPost latestPost0, boolean z, l l0, l l1, l l2, l l3, o o0, int v, int v1) {
        w w2;
        Context context0;
        w w5;
        int v5;
        s s1;
        int v4;
        int v3;
        w w4;
        w w1;
        int v2;
        A.checkNotNullParameter(latestPost0, "item");
        A.checkNotNullParameter(l0, "onItemClick");
        A.checkNotNullParameter(l1, "onItemCommentCountClick");
        A.checkNotNullParameter(l2, "onItemRecommendClick");
        A.checkNotNullParameter(l3, "onItemCommentClick");
        o o1 = ((s)o0).startRestartGroup(1654534705);
        if((v1 & 1) != 0) {
            v2 = v | 6;
            w1 = w0;
        }
        else if((v & 6) == 0) {
            w1 = w0;
            v2 = (((s)o1).changed(w1) ? 4 : 2) | v;
        }
        else {
            w1 = w0;
            v2 = v;
        }
        if((v & 0x30) == 0) {
            v2 |= (((s)o1).changedInstance(latestPost0) ? 0x20 : 16);
        }
        if((v & 0x180) == 0) {
            v2 |= (((s)o1).changed(z) ? 0x100 : 0x80);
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
        if((0x92493 & v2) != 0x92492 || !((s)o1).getSkipping()) {
            if((v1 & 1) != 0) {
                w1 = w.Companion;
            }
            Object object0 = ((s)o1).consume(AndroidCompositionLocals_androidKt.getLocalContext());
            String s = latestPost0.content(((Context)object0));
            boolean z1 = ((s)o1).changedInstance(latestPost0);
            Object object1 = ((s)o1).rememberedValue();
            if(((v2 & 0x1C00) == 0x800 | z1) != 0 || object1 == o.Companion.getEmpty()) {
                object1 = new d(l0, latestPost0, 0);
                ((s)o1).updateRememberedValue(object1);
            }
            w w3 = PaddingKt.padding-qDBjuR0$default(I.buttonClickable-Vn3bF5k$default(w1, null, null, ((a)object1), 3, null), 0.0f, 0.0f, 0.0f, 10.0f, 7, null);
            List list0 = h0.listOf(new h[]{new net.daum.android.cafe.extension.g(latestPost0.getTitle(), latestPost0.getAuthor(), latestPost0.getDate(), null, 8, null), new e(null, s, latestPost0.getContentImageCount(), 1, null), new net.daum.android.cafe.extension.d(latestPost0.getCommentCount()), new f(latestPost0.getRecommendCount(), latestPost0.getDidIRecommend())});
            boolean z2 = ((s)o1).changedInstance(latestPost0);
            Object object2 = ((s)o1).rememberedValue();
            if(((v2 & 0x1C00) == 0x800 | z2 | ((v2 & 0xE000) == 0x4000 ? 1 : 0) | ((v2 & 0x70000) == 0x20000 ? 1 : 0)) != 0 || object2 == o.Companion.getEmpty()) {
                w4 = w3;
                v3 = v2 & 0xE000;
                context0 = (Context)object0;
                v4 = v2;
                s1 = (s)o1;
                v5 = v2 & 0x70000;
                w5 = w1;
                ld.e e0 = new ld.e(l0, latestPost0, l1, l2, 0);
                s1.updateRememberedValue(e0);
                object2 = e0;
            }
            else {
                w4 = w3;
                v3 = v2 & 0xE000;
                v4 = v2;
                s1 = (s)o1;
                v5 = v2 & 0x70000;
                w5 = w1;
                context0 = (Context)object0;
            }
            w w6 = net.daum.android.cafe.extension.a.cafeSemantics(w4, context0, list0, ((l)object2));
            n0 n00 = F.columnMeasurePolicy(Arrangement.INSTANCE.getTop(), androidx.compose.ui.g.Companion.getStart(), s1, 0);
            int v6 = k.getCurrentCompositeKeyHash(s1, 0);
            androidx.compose.runtime.F f0 = s1.getCurrentCompositionLocalMap();
            w w7 = n.materializeModifier(s1, w6);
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
            Updater.set-impl(s1, w7, f1.getSetModifier());
            t t0 = w.Companion;
            g.a(SizeKt.fillMaxWidth$default(PaddingKt.padding-qDBjuR0$default(t0, 18.0f, 0.0f, 18.0f, 0.0f, 10, null), 0.0f, 1, null), latestPost0.getTitle(), latestPost0.getAuthor(), latestPost0.getDate(), s, latestPost0.getHasMoreContent(), (latestPost0.getPostThumbnail() == null ? 4 : 2), latestPost0.isNew(), s1, 6);
            OcafePostThumbnail ocafePostThumbnail0 = latestPost0.getPostThumbnail();
            if(ocafePostThumbnail0 == null) {
                s1.startReplaceGroup(0x2353B0A3);
            }
            else {
                s1.startReplaceGroup(0x2353B0A4);
                net.daum.android.cafe.v5.presentation.screen.composable.ocafe.p.OcafePostThumbnailItem(SizeKt.fillMaxWidth$default(PaddingKt.padding-qDBjuR0$default(t0, 0.0f, 11.0f, 0.0f, 0.0f, 13, null), 0.0f, 1, null), ocafePostThumbnail0, s1, 6, 0);
            }
            s1.endReplaceGroup();
            w w8 = SizeKt.fillMaxWidth$default(PaddingKt.padding-qDBjuR0$default(t0, 18.0f, 12.0f, 0.0f, 0.0f, 12, null), 0.0f, 1, null);
            int v7 = latestPost0.getCommentCount();
            int v8 = latestPost0.getRecommendCount();
            boolean z3 = latestPost0.getDidIRecommend();
            boolean z4 = s1.changedInstance(latestPost0);
            Object object3 = s1.rememberedValue();
            if((z4 | v3 == 0x4000) != 0 || object3 == o.Companion.getEmpty()) {
                object3 = new d(l1, latestPost0, 1);
                s1.updateRememberedValue(object3);
            }
            boolean z5 = s1.changedInstance(latestPost0);
            Object object4 = s1.rememberedValue();
            if((z5 | v5 == 0x20000) != 0 || object4 == o.Companion.getEmpty()) {
                object4 = new d(l2, latestPost0, 2);
                s1.updateRememberedValue(object4);
            }
            c.OcafeCommentLikeCount-eHTjO5g(w8, v7, !z, v8, z3, 10.0f, ((a)object3), ((a)object4), s1, 0x30006, 0);
            if(latestPost0.getCommentShortList().isEmpty()) {
                s1.startReplaceGroup(0x2327123B);
            }
            else {
                s1.startReplaceGroup(0x235FB7EF);
                K.CafeSimpleLineDivider-aM-cp0Q(PaddingKt.padding-qDBjuR0$default(t0, 0.0f, 2.0f, 0.0f, 0.0f, 13, null), ud.c.INSTANCE.getColors(s1, 6).getLine3(s1, 0), 0.0f, s1, 6, 4);
                w w9 = SizeKt.fillMaxWidth$default(PaddingKt.padding-qDBjuR0$default(t0, 0.0f, 10.0f, 0.0f, 10.0f, 5, null), 0.0f, 1, null);
                List list1 = s0.take(latestPost0.getCommentShortList(), 2);
                Object object5 = s1.rememberedValue();
                if((v4 & 0x380000) == 0x100000 || object5 == o.Companion.getEmpty()) {
                    object5 = new m0(l3, 4);
                    s1.updateRememberedValue(object5);
                }
                y.OcafeShortComments(w9, list1, ((l)object5), s1, 6, 0);
            }
            s1.endReplaceGroup();
            s1.endNode();
            w2 = w5;
        }
        else {
            ((s)o1).skipToGroupEnd();
            w2 = w1;
        }
        u1 u10 = ((s)o1).endRestartGroup();
        if(u10 != null) {
            ((RecomposeScopeImpl)u10).updateScope(new Wc.c(w2, latestPost0, z, l0, l1, l2, l3, v, v1, 3));
        }
    }

    public static final void a(w w0, String s, String s1, OffsetDateTime offsetDateTime0, String s2, boolean z, int v, boolean z1, o o0, int v1) {
        s s3;
        o o1 = ((s)o0).startRestartGroup(300390337);
        int v2 = (v1 & 6) == 0 ? (((s)o1).changed(w0) ? 4 : 2) | v1 : v1;
        if((v1 & 0x30) == 0) {
            v2 |= (((s)o1).changed(s) ? 0x20 : 16);
        }
        if((v1 & 0x180) == 0) {
            v2 |= (((s)o1).changed(s1) ? 0x100 : 0x80);
        }
        if((v1 & 0xC00) == 0) {
            v2 |= (((s)o1).changedInstance(offsetDateTime0) ? 0x800 : 0x400);
        }
        if((v1 & 0x6000) == 0) {
            v2 |= (((s)o1).changed(s2) ? 0x4000 : 0x2000);
        }
        if((0x30000 & v1) == 0) {
            v2 |= (((s)o1).changed(z) ? 0x20000 : 0x10000);
        }
        if((0x180000 & v1) == 0) {
            v2 |= (((s)o1).changed(v) ? 0x100000 : 0x80000);
        }
        if((0xC00000 & v1) == 0) {
            v2 |= (((s)o1).changed(z1) ? 0x800000 : 0x400000);
        }
        if((0x492493 & v2) != 4793490 || !((s)o1).getSkipping()) {
            n0 n00 = F.columnMeasurePolicy(Arrangement.INSTANCE.getTop(), androidx.compose.ui.g.Companion.getStart(), o1, 0);
            int v3 = k.getCurrentCompositeKeyHash(o1, 0);
            androidx.compose.runtime.F f0 = ((s)o1).getCurrentCompositionLocalMap();
            w w1 = n.materializeModifier(((s)o1), w0);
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
            if(((s)o2).getInserting() || !A.areEqual(((s)o2).rememberedValue(), v3)) {
                z.w(v3, ((s)o2), v3, p0);
            }
            Updater.set-impl(((s)o2), w1, f1.getSetModifier());
            if(s.length() > 0) {
                ((s)o1).startReplaceGroup(0x34108D3E);
                w w2 = SizeKt.fillMaxWidth$default(PaddingKt.padding-qDBjuR0$default(w.Companion, 0.0f, 26.0f, 0.0f, 0.0f, 13, null), 0.0f, 1, null);
                s3 = (s)o1;
                TextKt.Text--4IGK_g(s, w2, ud.c.INSTANCE.getColors(s3, 6).getType1(s3, 0), g0.F.getSp(16), null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, null, s3, v2 >> 3 & 14 | 0xC30, 0, 0x1FFF0);
            }
            else {
                s3 = (s)o1;
                s3.startReplaceGroup(873766380);
                i1.Spacer(SizeKt.size-3ABfNKs(w.Companion, 33.0f), s3, 6);
            }
            s3.endReplaceGroup();
            t t0 = w.Companion;
            net.daum.android.cafe.v5.presentation.screen.composable.ocafe.t.OcafePostAuthorAndDate-8V94_ZQ(SizeKt.fillMaxWidth$default(PaddingKt.padding-qDBjuR0$default(t0, 0.0f, 3.0f, 0.0f, 0.0f, 13, null), 0.0f, 1, null), 0L, s1, offsetDateTime0, z1, s3, v2 & 0x380 | 6 | v2 & 0x1C00 | v2 >> 9 & 0xE000, 2);
            if(T.isBlank(s2)) {
                s3.startReplaceGroup(869014731);
            }
            else {
                s3.startReplaceGroup(874095724);
                j.OcafePostContent(SizeKt.fillMaxWidth$default(PaddingKt.padding-qDBjuR0$default(t0, 0.0f, 6.0f, 0.0f, 0.0f, 13, null), 0.0f, 1, null), null, s2, z, v, s3, v2 >> 6 & 0x380 | 54 | v2 >> 6 & 0x1C00 | v2 >> 6 & 0xE000, 0);
            }
            s3.endReplaceGroup();
            s3.endNode();
        }
        else {
            ((s)o1).skipToGroupEnd();
        }
        u1 u10 = ((s)o1).endRestartGroup();
        if(u10 != null) {
            ((RecomposeScopeImpl)u10).updateScope(new ld.f(w0, s, s1, offsetDateTime0, s2, z, v, z1, v1));
        }
    }
}

