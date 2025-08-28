package ld;

import U7.a;
import U7.l;
import U7.p;
import androidx.compose.foundation.BackgroundKt;
import androidx.compose.foundation.ImageKt;
import androidx.compose.foundation.layout.Arrangement;
import androidx.compose.foundation.layout.AspectRatioKt;
import androidx.compose.foundation.layout.BoxKt;
import androidx.compose.foundation.layout.F;
import androidx.compose.foundation.layout.PaddingKt;
import androidx.compose.foundation.layout.SizeKt;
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
import androidx.compose.ui.viewinterop.AndroidView_androidKt;
import androidx.compose.ui.w;
import com.google.common.base.z;
import kotlin.NoWhenBranchMatchedException;
import kotlin.jvm.internal.A;
import net.daum.android.cafe.S0;
import net.daum.android.cafe.v5.presentation.model.LatestPostItem.AdItem.Ad;
import net.daum.android.cafe.v5.presentation.model.LatestPostItem.AdItem.Placeholder;
import net.daum.android.cafe.v5.presentation.model.LatestPostItem.AdItem;

public abstract class c {
    public static final void OtableLatestAdListItem(w w0, AdItem latestPostItem$AdItem0, o o0, int v, int v1) {
        int v2;
        A.checkNotNullParameter(latestPostItem$AdItem0, "item");
        o o1 = ((s)o0).startRestartGroup(2002807244);
        if((v1 & 1) == 0) {
            v2 = (v & 6) == 0 ? (((s)o1).changed(w0) ? 4 : 2) | v : v;
        }
        else {
            v2 = v | 6;
        }
        if((v & 0x30) == 0) {
            v2 |= (((s)o1).changed(latestPostItem$AdItem0) ? 0x20 : 16);
        }
        if((v2 & 19) == 18 && ((s)o1).getSkipping()) {
            ((s)o1).skipToGroupEnd();
            goto label_41;
        }
        if((v1 & 1) != 0) {
            w0 = w.Companion;
        }
        n0 n00 = F.columnMeasurePolicy(Arrangement.INSTANCE.getTop(), g.Companion.getStart(), o1, 0);
        int v3 = k.getCurrentCompositeKeyHash(o1, 0);
        androidx.compose.runtime.F f0 = ((s)o1).getCurrentCompositionLocalMap();
        w w1 = n.materializeModifier(((s)o1), w0);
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
        Updater.set-impl(((s)o2), w1, f1.getSetModifier());
        boolean z = false;
        if(latestPostItem$AdItem0 instanceof Ad) {
            z = true;
            ((s)o1).startReplaceGroup(0xF32C982E);
            c.a(((Ad)latestPostItem$AdItem0), ((s)o1), 0);
            ((s)o1).endReplaceGroup();
        }
        else if(latestPostItem$AdItem0 instanceof Placeholder) {
            z = true;
            ((s)o1).startReplaceGroup(0xF32CA055);
            c.b(((s)o1), 0);
            ((s)o1).endReplaceGroup();
        }
        if(z) {
            ((s)o1).endNode();
        label_41:
            u1 u10 = ((s)o1).endRestartGroup();
            if(u10 != null) {
                ((RecomposeScopeImpl)u10).updateScope(new Fa.k(w0, latestPostItem$AdItem0, v, v1, 7));
            }
            return;
        }
        ((s)o1).startReplaceGroup(0xF32C9199);
        ((s)o1).endReplaceGroup();
        throw new NoWhenBranchMatchedException();
    }

    public static final void a(Ad latestPostItem$AdItem$Ad0, o o0, int v) {
        o o1 = ((s)o0).startRestartGroup(0x4820AF90);
        if((((v & 6) == 0 ? (((s)o1).changedInstance(latestPostItem$AdItem$Ad0) ? 4 : 2) | v : v) & 3) != 2 || !((s)o1).getSkipping()) {
            w w0 = SizeKt.fillMaxWidth$default(w.Companion, 0.0f, 1, null);
            boolean z = ((s)o1).changedInstance(latestPostItem$AdItem$Ad0);
            Object object0 = ((s)o1).rememberedValue();
            if(z || object0 == o.Companion.getEmpty()) {
                object0 = new ld.a(latestPostItem$AdItem$Ad0, 0);
                ((s)o1).updateRememberedValue(object0);
            }
            AndroidView_androidKt.AndroidView(((l)object0), w0, null, ((s)o1), 0x30, 4);
        }
        else {
            ((s)o1).skipToGroupEnd();
        }
        u1 u10 = ((s)o1).endRestartGroup();
        if(u10 != null) {
            ((RecomposeScopeImpl)u10).updateScope(new b(latestPostItem$AdItem$Ad0, v, 0));
        }
    }

    public static final void b(o o0, int v) {
        o o1 = ((s)o0).startRestartGroup(1403794116);
        if(v != 0 || !((s)o1).getSkipping()) {
            t t0 = w.Companion;
            w w0 = SizeKt.fillMaxWidth$default(t0, 0.0f, 1, null);
            Arrangement arrangement0 = Arrangement.INSTANCE;
            d d0 = g.Companion;
            n0 n00 = F.columnMeasurePolicy(arrangement0.getTop(), d0.getStart(), o1, 0);
            int v1 = k.getCurrentCompositeKeyHash(o1, 0);
            s s0 = (s)o1;
            androidx.compose.runtime.F f0 = s0.getCurrentCompositionLocalMap();
            w w1 = n.materializeModifier(s0, w0);
            f f1 = androidx.compose.ui.node.g.Companion;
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
            if(s0.getInserting() || !A.areEqual(s0.rememberedValue(), v1)) {
                z.w(v1, s0, v1, p0);
            }
            Updater.set-impl(s0, w1, f1.getSetModifier());
            w w2 = PaddingKt.padding-qDBjuR0(t0, 18.0f, 26.0f, 18.0f, 11.0f);
            n0 n01 = F.columnMeasurePolicy(arrangement0.spacedBy-0680j_4(3.0f), d0.getStart(), s0, 6);
            int v2 = k.getCurrentCompositeKeyHash(s0, 0);
            androidx.compose.runtime.F f2 = s0.getCurrentCompositionLocalMap();
            w w3 = n.materializeModifier(s0, w2);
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
            p p1 = z.e(f1, s0, n01, s0, f2);
            if(s0.getInserting() || !A.areEqual(s0.rememberedValue(), v2)) {
                z.w(v2, s0, v2, p1);
            }
            Updater.set-impl(s0, w3, f1.getSetModifier());
            BoxKt.Box(BackgroundKt.background-bw27NRU$default(SizeKt.height-3ABfNKs(SizeKt.fillMaxWidth$default(t0, 0.0f, 1, null), 10.0f), ud.c.INSTANCE.getColors(s0, 6).getSkeleton(s0, 0), null, 2, null), s0, 0);
            BoxKt.Box(BackgroundKt.background-bw27NRU$default(SizeKt.size-VpY3zN4(t0, 93.0f, 10.0f), ud.c.INSTANCE.getColors(s0, 6).getSkeleton(s0, 0), null, 2, null), s0, 0);
            s0.endNode();
            w w4 = androidx.compose.foundation.p.border-xT4_qwU$default(SizeKt.fillMaxWidth$default(AspectRatioKt.aspectRatio$default(t0, 2.0f, false, 2, null), 0.0f, 1, null), 0.5f, ud.c.INSTANCE.getColors(s0, 6).getLineThum(s0, 0), null, 4, null);
            ImageKt.Image(Z.g.painterResource(S0.img_placeholder_table_rectangle_375_187, s0, 0), "place holder", w4, null, null, 0.0f, null, s0, 0x30, 120);
            s0.endNode();
        }
        else {
            ((s)o1).skipToGroupEnd();
        }
        u1 u10 = ((s)o1).endRestartGroup();
        if(u10 != null) {
            ((RecomposeScopeImpl)u10).updateScope(new Fa.f(v, 5));
        }
    }
}

