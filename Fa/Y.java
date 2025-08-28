package Fa;

import U7.a;
import U7.q;
import androidx.compose.foundation.layout.Arrangement;
import androidx.compose.foundation.layout.O0;
import androidx.compose.foundation.layout.PaddingKt;
import androidx.compose.foundation.layout.SizeKt;
import androidx.compose.foundation.layout.W0;
import androidx.compose.foundation.r;
import androidx.compose.material3.BadgeKt;
import androidx.compose.material3.TextKt;
import androidx.compose.runtime.CompositionLocalKt;
import androidx.compose.runtime.RecomposeScopeImpl;
import androidx.compose.runtime.Updater;
import androidx.compose.runtime.a1;
import androidx.compose.runtime.internal.b;
import androidx.compose.runtime.o;
import androidx.compose.runtime.s;
import androidx.compose.runtime.u1;
import androidx.compose.ui.g;
import androidx.compose.ui.layout.n0;
import androidx.compose.ui.n;
import androidx.compose.ui.node.f;
import androidx.compose.ui.platform.CompositionLocalsKt;
import androidx.compose.ui.text.font.T;
import androidx.compose.ui.text.style.Q;
import androidx.compose.ui.w;
import com.google.common.base.z;
import g0.F;
import kotlin.jvm.internal.A;
import net.daum.android.cafe.S0;
import net.daum.android.cafe.v5.presentation.model.OcafeImage;
import net.daum.android.cafe.v5.presentation.model.OcafeImageRequest;
import net.daum.android.cafe.v5.presentation.screen.composable.common.e;
import net.daum.android.cafe.v5.presentation.screen.ocafe.main.composable.k;
import ud.c;

public abstract class y {
    public static final void PopularCard(w w0, q q0, o o0, int v, int v1) {
        w w1;
        int v2;
        A.checkNotNullParameter(q0, "content");
        o o1 = ((s)o0).startRestartGroup(-807007718);
        if((v1 & 1) == 0) {
            v2 = (v & 6) == 0 ? v | (((s)o1).changed(w0) ? 4 : 2) : v;
        }
        else {
            v2 = v | 6;
        }
        if((v & 0x30) == 0) {
            v2 |= (((s)o1).changedInstance(q0) ? 0x20 : 16);
        }
        if((v2 & 19) != 18 || !((s)o1).getSkipping()) {
            w w2 = (v1 & 1) == 0 ? w0 : w.Companion;
            k.OcafeMainCard-vywBR7E(SizeKt.fillMaxWidth$default(w2, 0.0f, 1, null), p.INSTANCE.getPopularCardTypeCardPadding(), B.k.RoundedCornerShape-0680j_4(16.0f), 0L, 0L, 0.0f, q0, o1, v2 << 15 & 0x380000 | 0x30, 56);
            w1 = w2;
        }
        else {
            ((s)o1).skipToGroupEnd();
            w1 = w0;
        }
        u1 u10 = ((s)o1).endRestartGroup();
        if(u10 != null) {
            ((RecomposeScopeImpl)u10).updateScope(new Fa.q(w1, q0, v, v1, 0));
        }
    }

    public static final void PopularCardGrpName-mhOCef0(w w0, String s, long v, long v1, o o0, int v2, int v3) {
        w w1;
        w w2;
        long v7;
        int v6;
        long v5;
        int v4;
        o o1 = ((s)o0).startRestartGroup(459394091);
        if((v3 & 1) == 0) {
            v4 = (v2 & 6) == 0 ? (((s)o1).changed(w0) ? 4 : 2) | v2 : v2;
        }
        else {
            v4 = v2 | 6;
        }
        if((v2 & 0x30) == 0) {
            v4 |= (((s)o1).changed(s) ? 0x20 : 16);
        }
        if((v2 & 0x180) == 0) {
            if((v3 & 4) == 0) {
                v5 = v;
                v6 = ((s)o1).changed(v5) ? 0x100 : 0x80;
            }
            else {
                v5 = v;
                v6 = 0x80;
            }
            v4 |= v6;
        }
        else {
            v5 = v;
        }
        if((v3 & 8) != 0) {
            v4 |= 0xC00;
            v7 = v1;
        }
        else if((v2 & 0xC00) == 0) {
            v7 = v1;
            v4 |= (((s)o1).changed(v7) ? 0x800 : 0x400);
        }
        else {
            v7 = v1;
        }
        if((v4 & 0x493) != 1170 || !((s)o1).getSkipping()) {
            ((s)o1).startDefaults();
            if((v2 & 1) == 0 || ((s)o1).getDefaultsInvalid()) {
                w2 = (v3 & 1) == 0 ? w0 : w.Companion;
                if((v3 & 4) != 0) {
                    v5 = c.INSTANCE.getColors(((s)o1), 6).getType3(((s)o1), 0);
                    v4 &= -897;
                }
                if((v3 & 8) != 0) {
                    v7 = F.getSp(13);
                }
            }
            else {
                ((s)o1).skipToGroupEnd();
                if((v3 & 4) != 0) {
                    v4 &= -897;
                }
                w2 = w0;
            }
            ((s)o1).endDefaults();
            TextKt.Text--4IGK_g((s == null ? "" : s), w2, v5, v7, null, null, null, 0L, null, null, 0L, Q.Companion.getEllipsis-gIe3tQ8(), false, 1, 0, null, null, ((s)o1), v4 << 3 & 0x70 | v4 & 0x380 | v4 & 0x1C00, 0xC30, 0x1D7F0);
            w1 = w2;
        }
        else {
            ((s)o1).skipToGroupEnd();
            w1 = w0;
        }
        u1 u10 = ((s)o1).endRestartGroup();
        if(u10 != null) {
            ((RecomposeScopeImpl)u10).updateScope(new Fa.s(w1, s, v5, v7, v2, v3));
        }
    }

    public static final void PopularCardImage-uFdPcIQ(w w0, float f, String s, o o0, int v, int v1) {
        float f1;
        w w1;
        int v2;
        A.checkNotNullParameter(s, "imageUrl");
        o o1 = ((s)o0).startRestartGroup(-880189030);
        if((v1 & 1) == 0) {
            v2 = (v & 6) == 0 ? (((s)o1).changed(w0) ? 4 : 2) | v : v;
        }
        else {
            v2 = v | 6;
        }
        if((v1 & 2) != 0) {
            v2 |= 0x30;
        }
        else if((v & 0x30) == 0) {
            v2 |= (((s)o1).changed(f) ? 0x20 : 16);
        }
        if((v & 0x180) == 0) {
            v2 |= (((s)o1).changed(s) ? 0x100 : 0x80);
        }
        if((v2 & 0x93) != 0x92 || !((s)o1).getSkipping()) {
            w w2 = (v1 & 1) == 0 ? w0 : w.Companion;
            float f2 = (v1 & 2) == 0 ? f : 81.0f;
            w w3 = SizeKt.size-3ABfNKs(w2, f2);
            r r0 = e.getDefaultImageBorder(o1, 0);
            e.CafeAsyncImage(w3, new OcafeImageRequest(s, new net.daum.android.cafe.image.k(220, 220, null, 4, null), OcafeImage.Companion.getMEDIUM()), S0.popular_image_loading, "", false, null, r0, p.INSTANCE.getPopularImageShape(), null, o1, 0xC00C00, 304);
            w1 = w2;
            f1 = f2;
        }
        else {
            ((s)o1).skipToGroupEnd();
            w1 = w0;
            f1 = f;
        }
        u1 u10 = ((s)o1).endRestartGroup();
        if(u10 != null) {
            ((RecomposeScopeImpl)u10).updateScope(new x(w1, f1, s, v, v1));
        }
    }

    public static final void PopularCardRow(w w0, O0 o00, q q0, o o0, int v, int v1) {
        int v2;
        A.checkNotNullParameter(q0, "content");
        o o1 = ((s)o0).startRestartGroup(0x2EAEACD7);
        if((v1 & 1) == 0) {
            v2 = (v & 6) == 0 ? (((s)o1).changed(w0) ? 4 : 2) | v : v;
        }
        else {
            v2 = v | 6;
        }
        if((v1 & 2) != 0) {
            v2 |= 0x30;
        }
        else if((v & 0x30) == 0) {
            v2 |= (((s)o1).changed(o00) ? 0x20 : 16);
        }
        if((v & 0x180) == 0) {
            v2 |= (((s)o1).changedInstance(q0) ? 0x100 : 0x80);
        }
        if((v2 & 0x93) != 0x92 || !((s)o1).getSkipping()) {
            if((v1 & 1) != 0) {
                w0 = w.Companion;
            }
            if((v1 & 2) != 0) {
                o00 = p.INSTANCE.getPopularCardTypeDefaultPadding();
            }
            y.PopularCard(null, b.rememberComposableLambda(0x7BF4C6CA, true, new v(w0, 0, o00, q0), o1, 54), o1, 0x30, 1);
        }
        else {
            ((s)o1).skipToGroupEnd();
        }
        u1 u10 = ((s)o1).endRestartGroup();
        if(u10 != null) {
            ((RecomposeScopeImpl)u10).updateScope(new Fa.w(w0, o00, q0, v, v1, 0));
        }
    }

    public static final void PopularCardRowNumber(w w0, String s, boolean z, androidx.compose.foundation.layout.s s1, o o0, int v, int v1) {
        androidx.compose.foundation.layout.s s2;
        w w1;
        int v2;
        A.checkNotNullParameter(s, "rnum");
        o o1 = ((s)o0).startRestartGroup(0xD1EEC830);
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
            v2 |= (((s)o1).changed(s) ? 0x20 : 16);
        }
        if((v & 0x180) == 0) {
            v2 |= (((s)o1).changed(z) ? 0x100 : 0x80);
        }
        if((v1 & 8) != 0) {
            v2 |= 0xC00;
            s2 = s1;
        }
        else if((v & 0xC00) == 0) {
            s2 = s1;
            v2 |= (((s)o1).changed(s2) ? 0x800 : 0x400);
        }
        else {
            s2 = s1;
        }
        if((v2 & 0x493) != 1170 || !((s)o1).getSkipping()) {
            if((v1 & 1) != 0) {
                w1 = w.Companion;
            }
            if((v1 & 8) != 0) {
                s2 = Arrangement.INSTANCE.getStart();
            }
            n0 n00 = W0.rowMeasurePolicy(s2, g.Companion.getTop(), o1, (v2 & 14 | v2 >> 6 & 0x70) >> 3 & 14);
            int v3 = androidx.compose.runtime.k.getCurrentCompositeKeyHash(o1, 0);
            androidx.compose.runtime.F f0 = ((s)o1).getCurrentCompositionLocalMap();
            w w2 = n.materializeModifier(((s)o1), w1);
            f f1 = androidx.compose.ui.node.g.Companion;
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
            if(((s)o2).getInserting() || !A.areEqual(((s)o2).rememberedValue(), v3)) {
                z.w(v3, ((s)o2), v3, p0);
            }
            Updater.set-impl(((s)o2), w2, f1.getSetModifier());
            CompositionLocalKt.CompositionLocalProvider(CompositionLocalsKt.getLocalDensity().provides(g0.g.Density(((g0.e)((s)o1).consume(CompositionLocalsKt.getLocalDensity())).getDensity(), 1.0f)), b.rememberComposableLambda(1716789900, true, new t(s, 0), ((s)o1), 54), ((s)o1), a1.$stable | 0x30);
            if(z) {
                ((s)o1).startReplaceGroup(0xA617396);
            }
            else {
                ((s)o1).startReplaceGroup(0xA9D846F);
                BadgeKt.Badge-eopBjH0(SizeKt.size-3ABfNKs(androidx.compose.ui.draw.f.clip(PaddingKt.padding-qDBjuR0$default(w.Companion, 2.0f, 2.0f, 0.0f, 0.0f, 12, null), B.k.getCircleShape()), 4.0f), c.INSTANCE.getColors(((s)o1), 6).getIcRed(((s)o1), 0), 0L, null, ((s)o1), 0, 12);
            }
            ((s)o1).endReplaceGroup();
            ((s)o1).endNode();
        }
        else {
            ((s)o1).skipToGroupEnd();
        }
        u1 u10 = ((s)o1).endRestartGroup();
        if(u10 != null) {
            ((RecomposeScopeImpl)u10).updateScope(new u(w1, s, z, s2, v, v1, 0));
        }
    }

    public static final void PopularCardTitle-6n_KYRE(w w0, String s, int v, long v1, int v2, long v3, T t0, o o0, int v4, int v5) {
        long v15;
        T t1;
        int v14;
        long v13;
        int v12;
        w w2;
        T t2;
        w w3;
        long v16;
        int v11;
        int v10;
        long v9;
        int v8;
        int v7;
        w w1;
        int v6;
        A.checkNotNullParameter(s, "title");
        o o1 = ((s)o0).startRestartGroup(0x9B59A87);
        if((v5 & 1) != 0) {
            v6 = v4 | 6;
            w1 = w0;
        }
        else if((v4 & 6) == 0) {
            w1 = w0;
            v6 = (((s)o1).changed(w1) ? 4 : 2) | v4;
        }
        else {
            w1 = w0;
            v6 = v4;
        }
        if((v4 & 0x30) == 0) {
            v6 |= (((s)o1).changed(s) ? 0x20 : 16);
        }
        if((v4 & 0x180) == 0) {
            if((v5 & 4) == 0) {
                v7 = v;
                v8 = ((s)o1).changed(v7) ? 0x100 : 0x80;
            }
            else {
                v7 = v;
                v8 = 0x80;
            }
            v6 |= v8;
        }
        else {
            v7 = v;
        }
        if((v4 & 0xC00) == 0) {
            if((v5 & 8) == 0) {
                v9 = v1;
                v10 = ((s)o1).changed(v9) ? 0x800 : 0x400;
            }
            else {
                v9 = v1;
                v10 = 0x400;
            }
            v6 |= v10;
        }
        else {
            v9 = v1;
        }
        if((v5 & 16) != 0) {
            v6 |= 0x6000;
            v11 = v2;
        }
        else if((v4 & 0x6000) == 0) {
            v11 = v2;
            v6 |= (((s)o1).changed(v11) ? 0x4000 : 0x2000);
        }
        else {
            v11 = v2;
        }
        if((v5 & 0x20) != 0) {
            v6 |= 0x30000;
        }
        else if((0x30000 & v4) == 0) {
            v6 |= (((s)o1).changed(v3) ? 0x20000 : 0x10000);
        }
        if((v5 & 0x40) != 0) {
            v6 |= 0x180000;
        }
        else if((v4 & 0x180000) == 0) {
            v6 |= (((s)o1).changed(t0) ? 0x100000 : 0x80000);
        }
        if((0x92493 & v6) != 0x92492 || !((s)o1).getSkipping()) {
            ((s)o1).startDefaults();
            if((v4 & 1) == 0 || ((s)o1).getDefaultsInvalid()) {
                if((v5 & 1) != 0) {
                    w1 = w.Companion;
                }
                if((v5 & 4) != 0) {
                    v6 &= -897;
                    v7 = androidx.compose.ui.text.style.x.Companion.getLeft-e0LSkKk();
                }
                if((v5 & 8) != 0) {
                    v6 &= 0xFFFFE3FF;
                    v9 = c.INSTANCE.getColors(((s)o1), 6).getType1(((s)o1), 0);
                }
                if((v5 & 16) != 0) {
                    v11 = 2;
                }
                long v17 = (v5 & 0x20) == 0 ? v3 : F.getSp(16);
                if((v5 & 0x40) == 0) {
                    v16 = v17;
                    w3 = w1;
                    t2 = t0;
                }
                else {
                    v16 = v17;
                    w3 = w1;
                    t2 = null;
                }
            }
            else {
                ((s)o1).skipToGroupEnd();
                if((v5 & 4) != 0) {
                    v6 &= -897;
                }
                if((v5 & 8) != 0) {
                    v6 &= 0xFFFFE3FF;
                }
                v16 = v3;
                w3 = w1;
                t2 = t0;
            }
            ((s)o1).endDefaults();
            int v18 = Q.Companion.getEllipsis-gIe3tQ8();
            TextKt.Text--4IGK_g(s, w3, v9, v16, null, t2, null, 0L, null, androidx.compose.ui.text.style.x.box-impl(v7), 0L, v18, false, v11, 0, null, null, ((s)o1), v6 >> 3 & 14 | v6 << 3 & 0x70 | v6 >> 3 & 0x380 | v6 >> 6 & 0x1C00 | 0x70000 & v6 >> 3 | v6 << 21 & 0x70000000, v6 >> 3 & 0x1C00 | 0x30, 0x1D5D0);
            w2 = w3;
            v12 = v7;
            v13 = v9;
            v14 = v11;
            v15 = v16;
            t1 = t2;
        }
        else {
            ((s)o1).skipToGroupEnd();
            w2 = w1;
            v12 = v7;
            v13 = v9;
            v14 = v11;
            t1 = t0;
            v15 = v3;
        }
        u1 u10 = ((s)o1).endRestartGroup();
        if(u10 != null) {
            ((RecomposeScopeImpl)u10).updateScope(new Fa.r(w2, s, v12, v13, v14, v15, t1, v4, v5));
        }
    }
}

