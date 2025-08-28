package net.daum.android.cafe.v5.presentation.screen.composable.ocafe;

import Fa.X;
import Fa.k;
import U7.a;
import androidx.compose.animation.j0;
import androidx.compose.foundation.BackgroundKt;
import androidx.compose.foundation.ImageKt;
import androidx.compose.foundation.layout.Arrangement;
import androidx.compose.foundation.layout.BoxWithConstraintsKt;
import androidx.compose.foundation.layout.IntrinsicKt;
import androidx.compose.foundation.layout.IntrinsicSize;
import androidx.compose.foundation.layout.PaddingKt;
import androidx.compose.foundation.layout.SizeKt;
import androidx.compose.foundation.layout.W0;
import androidx.compose.foundation.layout.X0;
import androidx.compose.foundation.layout.Y0;
import androidx.compose.foundation.r;
import androidx.compose.material3.IconKt;
import androidx.compose.material3.TextKt;
import androidx.compose.runtime.F;
import androidx.compose.runtime.RecomposeScopeImpl;
import androidx.compose.runtime.Updater;
import androidx.compose.runtime.internal.b;
import androidx.compose.runtime.o;
import androidx.compose.runtime.s;
import androidx.compose.runtime.u1;
import androidx.compose.ui.d;
import androidx.compose.ui.draw.f;
import androidx.compose.ui.g;
import androidx.compose.ui.layout.B;
import androidx.compose.ui.layout.n0;
import androidx.compose.ui.t;
import androidx.compose.ui.text.k0;
import androidx.compose.ui.w;
import com.google.common.base.z;
import java.util.List;
import kotlin.NoWhenBranchMatchedException;
import kotlin.jvm.internal.A;
import net.daum.android.cafe.S0;
import net.daum.android.cafe.Z0;
import net.daum.android.cafe.image.l;
import net.daum.android.cafe.v5.presentation.model.OcafeImage;
import net.daum.android.cafe.v5.presentation.model.OcafeImageRequest;
import net.daum.android.cafe.v5.presentation.model.OcafePostThumbnail.Media;
import net.daum.android.cafe.v5.presentation.model.OcafePostThumbnail.OpenGraph;
import net.daum.android.cafe.v5.presentation.model.OcafePostThumbnail.Poll;
import net.daum.android.cafe.v5.presentation.model.OcafePostThumbnail.Unknown;
import net.daum.android.cafe.v5.presentation.model.OcafePostThumbnail;
import net.daum.android.cafe.v5.presentation.screen.composable.common.K;
import net.daum.android.cafe.v5.presentation.screen.composable.common.e;
import ud.c;

public abstract class p {
    public static final void OcafePostThumbnailItem(w w0, OcafePostThumbnail ocafePostThumbnail0, o o0, int v, int v1) {
        w w1;
        int v2;
        A.checkNotNullParameter(ocafePostThumbnail0, "postThumbnail");
        o o1 = ((s)o0).startRestartGroup(-903681035);
        if((v1 & 1) == 0) {
            v2 = (v & 6) == 0 ? v | (((s)o1).changed(w0) ? 4 : 2) : v;
        }
        else {
            v2 = v | 6;
        }
        if((v & 0x30) == 0) {
            v2 |= (((s)o1).changed(ocafePostThumbnail0) ? 0x20 : 16);
        }
        if((v2 & 19) == 18 && ((s)o1).getSkipping()) {
            ((s)o1).skipToGroupEnd();
            w1 = w0;
            goto label_36;
        }
        w w2 = (v1 & 1) == 0 ? w0 : w.Companion;
        if(ocafePostThumbnail0 instanceof Media) {
            ((s)o1).startReplaceGroup(-854074757);
            p.a(SizeKt.heightIn-VpY3zN4$default(w2, 0.0f, 330.0f, 1, null), ((Media)ocafePostThumbnail0).getImages(), ((Media)ocafePostThumbnail0).getCount(), ((Media)ocafePostThumbnail0).isVideo(), ((s)o1), 0);
            ((s)o1).endReplaceGroup();
            goto label_35;
        }
        if(ocafePostThumbnail0 instanceof OpenGraph) {
            ((s)o1).startReplaceGroup(0xCD17FD18);
            p.b(SizeKt.widthIn-VpY3zN4$default(PaddingKt.padding-VpY3zN4$default(w.Companion, 15.0f, 0.0f, 2, null), 0.0f, 400.0f, 1, null).then(w2), ((OpenGraph)ocafePostThumbnail0).getImage(), ((OpenGraph)ocafePostThumbnail0).getTitle(), ((OpenGraph)ocafePostThumbnail0).getUrl(), ((s)o1), 0);
            ((s)o1).endReplaceGroup();
            goto label_35;
        }
        boolean z = false;
        if(ocafePostThumbnail0 instanceof Poll) {
            z = true;
            ((s)o1).startReplaceGroup(-854055293);
            p.c(SizeKt.widthIn-VpY3zN4$default(PaddingKt.padding-VpY3zN4$default(w.Companion, 15.0f, 0.0f, 2, null), 0.0f, 600.0f, 1, null).then(w2), ((Poll)ocafePostThumbnail0).getTitle(), ((Poll)ocafePostThumbnail0).getStartDate(), ((Poll)ocafePostThumbnail0).getEndDate(), ((s)o1), 0);
            ((s)o1).endReplaceGroup();
        }
        else if(ocafePostThumbnail0 instanceof Unknown) {
            z = true;
            ((s)o1).startReplaceGroup(-854044396);
            p.e(SizeKt.widthIn-VpY3zN4$default(PaddingKt.padding-VpY3zN4$default(w.Companion, 15.0f, 0.0f, 2, null), 0.0f, 400.0f, 1, null).then(w2), ((s)o1), 0);
            ((s)o1).endReplaceGroup();
        }
        if(z) {
        label_35:
            w1 = w2;
        label_36:
            u1 u10 = ((s)o1).endRestartGroup();
            if(u10 != null) {
                ((RecomposeScopeImpl)u10).updateScope(new k(w1, ocafePostThumbnail0, v, v1, 9));
            }
            return;
        }
        ((s)o1).startReplaceGroup(-854075793);
        ((s)o1).endReplaceGroup();
        throw new NoWhenBranchMatchedException();
    }

    public static final void a(w w0, List list0, int v, boolean z, o o0, int v1) {
        o o1 = ((s)o0).startRestartGroup(-1005109446);
        int v2 = (v1 & 6) == 0 ? (((s)o1).changed(w0) ? 4 : 2) | v1 : v1;
        if((v1 & 0x30) == 0) {
            v2 |= (((s)o1).changedInstance(list0) ? 0x20 : 16);
        }
        if((v1 & 0x180) == 0) {
            v2 |= (((s)o1).changed(v) ? 0x100 : 0x80);
        }
        if((v1 & 0xC00) == 0) {
            v2 |= (((s)o1).changed(z) ? 0x800 : 0x400);
        }
        if((v2 & 0x493) != 1170 || !((s)o1).getSkipping()) {
            BoxWithConstraintsKt.BoxWithConstraints(w0, null, false, b.rememberComposableLambda(0xC668CFA4, true, new m(v, z, (list0.size() <= 1 ? 1.0f : ((float)(list0.size() - 1)) / ((float)list0.size())), list0), o1, 54), o1, v2 & 14 | 0xC00, 6);
        }
        else {
            ((s)o1).skipToGroupEnd();
        }
        u1 u10 = ((s)o1).endRestartGroup();
        if(u10 != null) {
            ((RecomposeScopeImpl)u10).updateScope(new n(w0, list0, v, z, v1));
        }
    }

    public static final void b(w w0, OcafeImage ocafeImage0, String s, String s1, o o0, int v) {
        o o1 = ((s)o0).startRestartGroup(786764940);
        int v1 = (v & 6) == 0 ? (((s)o1).changed(w0) ? 4 : 2) | v : v;
        if((v & 0x30) == 0) {
            v1 |= (((v & 0x40) == 0 ? ((s)o1).changed(ocafeImage0) : ((s)o1).changedInstance(ocafeImage0)) ? 0x20 : 16);
        }
        if((v & 0x180) == 0) {
            v1 |= (((s)o1).changed(s) ? 0x100 : 0x80);
        }
        if((v & 0xC00) == 0) {
            v1 |= (((s)o1).changed(s1) ? 0x800 : 0x400);
        }
        if((v1 & 0x493) != 1170 || !((s)o1).getSkipping()) {
            w w1 = androidx.compose.foundation.p.border(f.clip(IntrinsicKt.height(w0, IntrinsicSize.Min), B.k.RoundedCornerShape-0680j_4(4.0f)), p.f(o1), B.k.RoundedCornerShape-0680j_4(4.0f));
            d d0 = g.Companion;
            Arrangement arrangement0 = Arrangement.INSTANCE;
            n0 n00 = W0.rowMeasurePolicy(arrangement0.getStart(), d0.getCenterVertically(), o1, 0x30);
            int v2 = androidx.compose.runtime.k.getCurrentCompositeKeyHash(o1, 0);
            F f0 = ((s)o1).getCurrentCompositionLocalMap();
            w w2 = androidx.compose.ui.n.materializeModifier(((s)o1), w1);
            androidx.compose.ui.node.f f1 = androidx.compose.ui.node.g.Companion;
            a a0 = f1.getConstructor();
            if(((s)o1).getApplier() == null) {
                androidx.compose.runtime.k.invalidApplier();
            }
            ((s)o1).startReusableNode();
            if(((s)o1).getInserting()) {
                ((s)o1).createNode(a0);
            }
            else {
                ((s)o1).useNode();
            }
            o o2 = Updater.constructor-impl(((s)o1));
            U7.p p0 = z.e(f1, o2, n00, o2, f0);
            if(((s)o2).getInserting() || !A.areEqual(((s)o2).rememberedValue(), v2)) {
                z.w(v2, ((s)o2), v2, p0);
            }
            Updater.set-impl(((s)o2), w2, f1.getSetModifier());
            p.d(SizeKt.size-3ABfNKs(w.Companion, 90.0f), ocafeImage0, S0.img_80_placeholder, OcafeImage.Companion.getMEDIUM(), null, ((s)o1), v1 & 0x70 | 0x6006, 0);
            t t0 = w.Companion;
            K.CafeSimpleLineDivider-aM-cp0Q(SizeKt.width-3ABfNKs(SizeKt.fillMaxHeight$default(t0, 0.0f, 1, null), 1.0f), 0L, 0.0f, ((s)o1), 6, 6);
            w w3 = SizeKt.fillMaxWidth$default(PaddingKt.padding-VpY3zN4$default(t0, 14.0f, 0.0f, 2, null), 0.0f, 1, null);
            androidx.compose.foundation.layout.t t1 = arrangement0.spacedBy-0680j_4(6.0f);
            s s2 = (s)o1;
            n0 n01 = androidx.compose.foundation.layout.F.columnMeasurePolicy(t1, d0.getStart(), s2, 6);
            int v3 = androidx.compose.runtime.k.getCurrentCompositeKeyHash(s2, 0);
            F f2 = s2.getCurrentCompositionLocalMap();
            w w4 = androidx.compose.ui.n.materializeModifier(s2, w3);
            a a1 = f1.getConstructor();
            if(s2.getApplier() == null) {
                androidx.compose.runtime.k.invalidApplier();
            }
            s2.startReusableNode();
            if(s2.getInserting()) {
                s2.createNode(a1);
            }
            else {
                s2.useNode();
            }
            U7.p p1 = z.e(f1, s2, n01, s2, f2);
            if(s2.getInserting() || !A.areEqual(s2.rememberedValue(), v3)) {
                z.w(v3, s2, v3, p1);
            }
            Updater.set-impl(s2, w4, f1.getSetModifier());
            TextKt.Text--4IGK_g(s, SizeKt.sizeIn-qDBjuR0$default(SizeKt.fillMaxWidth$default(t0, 0.0f, 1, null), 0.0f, 0.0f, 0.0f, 36.0f, 7, null), c.INSTANCE.getColors(s2, 6).getType1(s2, 0), 0L, null, null, null, 0L, null, null, 0L, 0, false, 2, 0, null, ud.k.nonScaledSp(c.INSTANCE.getTypography(s2, 6).getBody5(), false, s2, 0, 1), s2, v1 >> 6 & 14 | 0x30, 0xC00, 0xDFF8);
            TextKt.Text--4IGK_g(s1, SizeKt.fillMaxWidth$default(t0, 0.0f, 1, null), c.INSTANCE.getColors(s2, 6).getType3(s2, 0), 0L, null, null, null, 0L, null, null, 0L, 0, false, 1, 0, null, ud.k.nonScaledSp(c.INSTANCE.getTypography(s2, 6).getCaption(), false, s2, 0, 1), s2, v1 >> 9 & 14 | 0x30, 0xC00, 0xDFF8);
            boolean z = !j0.B(s2);
        }
        else {
            ((s)o1).skipToGroupEnd();
        }
        u1 u10 = ((s)o1).endRestartGroup();
        if(u10 != null) {
            ((RecomposeScopeImpl)u10).updateScope(new X(w0, ocafeImage0, s, s1, v));
        }
    }

    public static final void c(w w0, String s, String s1, String s2, o o0, int v) {
        o o1 = ((s)o0).startRestartGroup(0xA9A9B6A5);
        int v1 = (v & 6) == 0 ? (((s)o1).changed(w0) ? 4 : 2) | v : v;
        if((v & 0x30) == 0) {
            v1 |= (((s)o1).changed(s) ? 0x20 : 16);
        }
        if((v & 0x180) == 0) {
            v1 |= (((s)o1).changed(s1) ? 0x100 : 0x80);
        }
        if((v & 0xC00) == 0) {
            v1 |= (((s)o1).changed(s2) ? 0x800 : 0x400);
        }
        if((v1 & 0x493) != 1170 || !((s)o1).getSkipping()) {
            w w1 = PaddingKt.padding-3ABfNKs(androidx.compose.foundation.p.border(w0, p.f(o1), B.k.RoundedCornerShape-0680j_4(10.0f)), 20.0f);
            Arrangement arrangement0 = Arrangement.INSTANCE;
            androidx.compose.foundation.layout.t t0 = arrangement0.spacedBy-0680j_4(13.0f);
            d d0 = g.Companion;
            n0 n00 = androidx.compose.foundation.layout.F.columnMeasurePolicy(t0, d0.getStart(), o1, 6);
            int v2 = androidx.compose.runtime.k.getCurrentCompositeKeyHash(o1, 0);
            s s3 = (s)o1;
            F f0 = s3.getCurrentCompositionLocalMap();
            w w2 = androidx.compose.ui.n.materializeModifier(s3, w1);
            androidx.compose.ui.node.f f1 = androidx.compose.ui.node.g.Companion;
            a a0 = f1.getConstructor();
            if(s3.getApplier() == null) {
                androidx.compose.runtime.k.invalidApplier();
            }
            s3.startReusableNode();
            if(s3.getInserting()) {
                s3.createNode(a0);
            }
            else {
                s3.useNode();
            }
            U7.p p0 = z.e(f1, s3, n00, s3, f0);
            if(s3.getInserting() || !A.areEqual(s3.rememberedValue(), v2)) {
                z.w(v2, s3, v2, p0);
            }
            Updater.set-impl(s3, w2, f1.getSetModifier());
            t t1 = w.Companion;
            w w3 = SizeKt.fillMaxWidth$default(t1, 0.0f, 1, null);
            n0 n01 = W0.rowMeasurePolicy(arrangement0.spacedBy-0680j_4(4.0f), d0.getCenterVertically(), s3, 54);
            int v3 = androidx.compose.runtime.k.getCurrentCompositeKeyHash(s3, 0);
            F f2 = s3.getCurrentCompositionLocalMap();
            w w4 = androidx.compose.ui.n.materializeModifier(s3, w3);
            a a1 = f1.getConstructor();
            if(s3.getApplier() == null) {
                androidx.compose.runtime.k.invalidApplier();
            }
            s3.startReusableNode();
            if(s3.getInserting()) {
                s3.createNode(a1);
            }
            else {
                s3.useNode();
            }
            U7.p p1 = z.e(f1, s3, n01, s3, f2);
            if(s3.getInserting() || !A.areEqual(s3.rememberedValue(), v3)) {
                z.w(v3, s3, v3, p1);
            }
            Updater.set-impl(s3, w4, f1.getSetModifier());
            ImageKt.Image(Z.g.painterResource(S0.ic_20_poll, s3, 0), "", null, null, null, 0.0f, null, s3, 0x30, 0x7C);
            w w5 = X0.weight$default(Y0.INSTANCE, t1, 1.0f, false, 2, null);
            TextKt.Text--4IGK_g(Z.k.stringResource(Z0.poll, s3, 0), w5, c.INSTANCE.getColors(s3, 6).getType1(s3, 0), 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, ud.k.nonScaledSp(c.INSTANCE.getTypography(s3, 6).getBody5(), false, s3, 0, 1), s3, 0, 0, 0xFFF8);
            TextKt.Text--4IGK_g(Z.k.stringResource(Z0.poll_date_format, new Object[]{s1, s2}, s3, 0), null, c.INSTANCE.getColors(s3, 6).getType3(s3, 0), 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, ud.k.nonScaledSp(c.INSTANCE.getTypography(s3, 6).getCaption(), false, s3, 0, 1), s3, 0, 0, 0xFFFA);
            s3.endNode();
            TextKt.Text--4IGK_g(s, SizeKt.fillMaxWidth$default(t1, 0.0f, 1, null), c.INSTANCE.getColors(s3, 6).getType1(s3, 0), 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, ud.k.bold$default(ud.k.nonScaledSp(c.INSTANCE.getTypography(s3, 6).getBody2(), false, s3, 0, 1), false, 1, null), s3, v1 >> 3 & 14 | 0x30, 0, 0xFFF8);
            s3.endNode();
        }
        else {
            ((s)o1).skipToGroupEnd();
        }
        u1 u10 = ((s)o1).endRestartGroup();
        if(u10 != null) {
            ((RecomposeScopeImpl)u10).updateScope(new X(w0, s, s1, s2, v, 2));
        }
    }

    public static final void d(w w0, OcafeImage ocafeImage0, int v, l l0, r r0, o o0, int v1, int v2) {
        r r2;
        int v8;
        int v7;
        r r1;
        int v6;
        l l1;
        int v5;
        int v4;
        o o1 = ((s)o0).startRestartGroup(-1936622042);
        int v3 = (v1 & 6) == 0 ? (((s)o1).changed(w0) ? 4 : 2) | v1 : v1;
        if((v1 & 0x30) == 0) {
            v3 |= (((v1 & 0x40) == 0 ? ((s)o1).changed(ocafeImage0) : ((s)o1).changedInstance(ocafeImage0)) ? 0x20 : 16);
        }
        if((v1 & 0x180) == 0) {
            if((v2 & 4) == 0) {
                v4 = v;
                v5 = ((s)o1).changed(v4) ? 0x100 : 0x80;
            }
            else {
                v4 = v;
                v5 = 0x80;
            }
            v3 |= v5;
        }
        else {
            v4 = v;
        }
        if((v1 & 0xC00) == 0) {
            if((v2 & 8) == 0) {
                l1 = l0;
                v6 = ((s)o1).changedInstance(l1) ? 0x800 : 0x400;
            }
            else {
                l1 = l0;
                v6 = 0x400;
            }
            v3 |= v6;
        }
        else {
            l1 = l0;
        }
        if((v1 & 0x6000) == 0) {
            if((v2 & 16) == 0) {
                r1 = r0;
                v7 = ((s)o1).changed(r1) ? 0x4000 : 0x2000;
            }
            else {
                r1 = r0;
                v7 = 0x2000;
            }
            v3 |= v7;
        }
        else {
            r1 = r0;
        }
        if((v3 & 9363) != 9362 || !((s)o1).getSkipping()) {
            ((s)o1).startDefaults();
            if((v1 & 1) == 0 || ((s)o1).getDefaultsInvalid()) {
                if((v2 & 4) != 0) {
                    v4 = S0.img_placeholder_table_rectangle_375_187;
                    v3 &= -897;
                }
                if((v2 & 8) != 0) {
                    l1 = OcafeImage.Companion.getLARGE_SMART_CROP();
                    v3 &= 0xFFFFE3FF;
                }
                if((v2 & 16) != 0) {
                    r1 = e.getDefaultImageBorder(((s)o1), 0);
                    v3 &= 0xFFFF1FFF;
                }
            }
            else {
                ((s)o1).skipToGroupEnd();
                if((v2 & 4) != 0) {
                    v3 &= -897;
                }
                if((v2 & 8) != 0) {
                    v3 &= 0xFFFFE3FF;
                }
                if((v2 & 16) != 0) {
                    v3 &= 0xFFFF1FFF;
                }
            }
            v8 = v4;
            ((s)o1).endDefaults();
            w w1 = BackgroundKt.background-bw27NRU$default(w0, c.INSTANCE.getColors(((s)o1), 6).getSkeleton(((s)o1), 0), null, 2, null);
            String s = ocafeImage0.getOrigin();
            if(s == null) {
                s = "";
            }
            e.CafeAsyncImage(w1, new OcafeImageRequest(s, l1, OcafeImage.Companion.getMEDIUM()), v8, "", false, B.Companion.getCrop(), r1, null, null, ((s)o1), v3 & 0x380 | 0x30C00 | 0x380000 & v3 << 6, 400);
        }
        else {
            ((s)o1).skipToGroupEnd();
            v8 = v4;
        }
        r2 = r1;
        u1 u10 = ((s)o1).endRestartGroup();
        if(u10 != null) {
            ((RecomposeScopeImpl)u10).updateScope(new net.daum.android.cafe.v5.presentation.screen.composable.ocafe.o(w0, ocafeImage0, v8, l1, r2, v1, v2));
        }
    }

    public static final void e(w w0, o o0, int v) {
        o o1 = ((s)o0).startRestartGroup(0x13EA55B7);
        if((((v & 6) == 0 ? (((s)o1).changed(w0) ? 4 : 2) | v : v) & 3) != 2 || !((s)o1).getSkipping()) {
            w w1 = PaddingKt.padding-VpY3zN4$default(androidx.compose.foundation.p.border(f.clip(SizeKt.height-3ABfNKs(w0, 58.0f), B.k.RoundedCornerShape-0680j_4(4.0f)), p.f(o1), B.k.RoundedCornerShape-0680j_4(4.0f)), 15.0f, 0.0f, 2, null);
            n0 n00 = W0.rowMeasurePolicy(Arrangement.INSTANCE.spacedBy-0680j_4(15.0f), g.Companion.getCenterVertically(), o1, 54);
            int v1 = androidx.compose.runtime.k.getCurrentCompositeKeyHash(o1, 0);
            F f0 = ((s)o1).getCurrentCompositionLocalMap();
            w w2 = androidx.compose.ui.n.materializeModifier(((s)o1), w1);
            androidx.compose.ui.node.f f1 = androidx.compose.ui.node.g.Companion;
            a a0 = f1.getConstructor();
            if(((s)o1).getApplier() == null) {
                androidx.compose.runtime.k.invalidApplier();
            }
            ((s)o1).startReusableNode();
            if(((s)o1).getInserting()) {
                ((s)o1).createNode(a0);
            }
            else {
                ((s)o1).useNode();
            }
            o o2 = Updater.constructor-impl(((s)o1));
            U7.p p0 = z.e(f1, o2, n00, o2, f0);
            if(((s)o2).getInserting() || !A.areEqual(((s)o2).rememberedValue(), v1)) {
                z.w(v1, ((s)o2), v1, p0);
            }
            Updater.set-impl(((s)o2), w2, f1.getSetModifier());
            w w3 = SizeKt.size-3ABfNKs(w.Companion, 20.0f);
            IconKt.Icon-ww6aTOc(Z.g.painterResource(S0.ico_32_info, ((s)o1), 0), "", w3, c.INSTANCE.getColors(((s)o1), 6).getIc2(((s)o1), 0), ((s)o1), 0x1B0, 0);
            w w4 = X0.weight$default(Y0.INSTANCE, w.Companion, 1.0f, false, 2, null);
            long v2 = c.INSTANCE.getColors(((s)o1), 6).getType4(((s)o1), 0);
            k0 k00 = ud.k.nonScaledSp(c.INSTANCE.getTypography(((s)o1), 6).getBody3(), false, ((s)o1), 0, 1);
            TextKt.Text--4IGK_g(Z.k.stringResource(Z0.OcafePostThumbnailItem_update_description, ((s)o1), 0), w4, v2, 0L, null, null, null, 0L, null, null, 0L, 0, false, 2, 0, null, k00, ((s)o1), 0, 0xC00, 0xDFF8);
            ((s)o1).endNode();
        }
        else {
            ((s)o1).skipToGroupEnd();
        }
        u1 u10 = ((s)o1).endRestartGroup();
        if(u10 != null) {
            ((RecomposeScopeImpl)u10).updateScope(new Ad.b(w0, v, 11));
        }
    }

    public static final r f(o o0) {
        return androidx.compose.foundation.s.BorderStroke-cXLIe8U(0.5f, c.INSTANCE.getColors(o0, 6).getLine3(o0, 0));
    }
}

