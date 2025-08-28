package Wc;

import Fa.F;
import Fa.Y;
import U7.a;
import U7.p;
import U7.q;
import Z.g;
import android.content.Context;
import android.net.Uri;
import androidx.compose.foundation.BackgroundKt;
import androidx.compose.foundation.ImageKt;
import androidx.compose.foundation.layout.BoxKt;
import androidx.compose.foundation.layout.O0;
import androidx.compose.foundation.layout.PaddingKt;
import androidx.compose.foundation.layout.SizeKt;
import androidx.compose.material3.TextKt;
import androidx.compose.material3.Z;
import androidx.compose.runtime.CompositionLocalKt;
import androidx.compose.runtime.RecomposeScopeImpl;
import androidx.compose.runtime.Updater;
import androidx.compose.runtime.a1;
import androidx.compose.runtime.internal.b;
import androidx.compose.runtime.k;
import androidx.compose.runtime.o;
import androidx.compose.runtime.s;
import androidx.compose.runtime.u1;
import androidx.compose.ui.graphics.b0;
import androidx.compose.ui.layout.n0;
import androidx.compose.ui.n;
import androidx.compose.ui.node.f;
import androidx.compose.ui.platform.AndroidCompositionLocals_androidKt;
import androidx.compose.ui.text.k0;
import androidx.compose.ui.text.style.Q;
import androidx.compose.ui.w;
import com.google.common.base.z;
import kotlin.jvm.internal.A;
import net.daum.android.cafe.extension.I;
import net.daum.android.cafe.v5.presentation.screen.composable.common.e;
import ud.c;

public abstract class t {
    public static final O0 a;

    static {
        t.a = PaddingKt.PaddingValues-a9UjIt4(18.0f, 24.0f, 18.0f, 16.0f);
    }

    public static final void HomeTitle(a a0, p p0, q q0, q q1, o o0, int v, int v1) {
        q q3;
        p p2;
        a a1;
        w w0;
        p p1;
        int v2;
        A.checkNotNullParameter(q1, "content");
        o o1 = ((s)o0).startRestartGroup(0x28D8F175);
        if((v1 & 1) == 0) {
            v2 = (v & 6) == 0 ? (((s)o1).changedInstance(a0) ? 4 : 2) | v : v;
        }
        else {
            v2 = v | 6;
        }
        if((v1 & 2) != 0) {
            v2 |= 0x30;
            p1 = p0;
        }
        else if((v & 0x30) == 0) {
            p1 = p0;
            v2 |= (((s)o1).changedInstance(p1) ? 0x20 : 16);
        }
        else {
            p1 = p0;
        }
        if((v1 & 4) != 0) {
            v2 |= 0x180;
        }
        else if((v & 0x180) == 0) {
            v2 |= (((s)o1).changedInstance(q0) ? 0x100 : 0x80);
        }
        if((v & 0xC00) == 0) {
            v2 |= (((s)o1).changedInstance(q1) ? 0x800 : 0x400);
        }
        q q2 = null;
        if((v2 & 0x493) != 1170 || !((s)o1).getSkipping()) {
            a a2 = (v1 & 1) == 0 ? a0 : null;
            if((v1 & 2) != 0) {
                p1 = null;
            }
            if((v1 & 4) == 0) {
                q2 = q0;
            }
            if(a2 == null) {
                ((s)o1).startReplaceGroup(0x75EF060D);
                ((s)o1).endReplaceGroup();
                w0 = w.Companion;
            }
            else {
                ((s)o1).startReplaceGroup(0x75EF9D6B);
                androidx.compose.ui.t t0 = w.Companion;
                Object object0 = ((s)o1).rememberedValue();
                if((v2 & 14) == 4 || object0 == o.Companion.getEmpty()) {
                    object0 = new F(a2, 7);
                    ((s)o1).updateRememberedValue(object0);
                }
                w w1 = I.buttonClickable-Vn3bF5k$default(t0, null, null, ((a)object0), 3, null);
                ((s)o1).endReplaceGroup();
                w0 = w1;
            }
            CompositionLocalKt.CompositionLocalProvider(Z.getLocalContentColor().provides(b0.box-impl(c.INSTANCE.getColors(o1, 6).getType1(o1, 0))), b.rememberComposableLambda(-751024587, true, new Y(w0, q2, p1, a2, q1, 1), o1, 54), o1, a1.$stable | 0x30);
            p2 = p1;
            q3 = q2;
            a1 = a2;
        }
        else {
            ((s)o1).skipToGroupEnd();
            a1 = a0;
            p2 = p1;
            q3 = q0;
        }
        u1 u10 = ((s)o1).endRestartGroup();
        if(u10 != null) {
            ((RecomposeScopeImpl)u10).updateScope(new Wc.q(a1, p2, q3, q1, v, v1, 0));
        }
    }

    public static final void HomeTitleEmoji(int v, o o0, int v1) {
        o o1 = ((s)o0).startRestartGroup(0xE625B83D);
        int v2 = (v1 & 6) == 0 ? (((s)o1).changed(v) ? 4 : 2) | v1 : v1;
        if((v2 & 3) != 2 || !((s)o1).getSkipping()) {
            w w0 = SizeKt.size-3ABfNKs(w.Companion, 32.0f);
            ImageKt.Image(g.painterResource(v, o1, v2 & 14), "", w0, null, null, 0.0f, null, o1, 0x1B0, 120);
        }
        else {
            ((s)o1).skipToGroupEnd();
        }
        u1 u10 = ((s)o1).endRestartGroup();
        if(u10 != null) {
            ((RecomposeScopeImpl)u10).updateScope(new Wc.s(v, v1, 0));
        }
    }

    public static final void HomeTitleEmoji(w w0, int v, o o0, int v1, int v2) {
        w w1;
        int v3;
        o o1 = ((s)o0).startRestartGroup(0x3009D302);
        if((v2 & 1) == 0) {
            v3 = (v1 & 6) == 0 ? v1 | (((s)o1).changed(w0) ? 4 : 2) : v1;
        }
        else {
            v3 = v1 | 6;
        }
        if((v1 & 0x30) == 0) {
            v3 |= (((s)o1).changed(v) ? 0x20 : 16);
        }
        if((v3 & 19) != 18 || !((s)o1).getSkipping()) {
            w w2 = (v2 & 1) == 0 ? w0 : w.Companion;
            e.CafeAsyncImage(w2, Uri.parse(("android.resource://" + ((Context)((s)o1).consume(AndroidCompositionLocals_androidKt.getLocalContext())).getPackageName() + "/" + v)), null, "", false, null, null, null, null, ((s)o1), v3 & 14 | 0xD80, 0x1F0);
            w1 = w2;
        }
        else {
            ((s)o1).skipToGroupEnd();
            w1 = w0;
        }
        u1 u10 = ((s)o1).endRestartGroup();
        if(u10 != null) {
            ((RecomposeScopeImpl)u10).updateScope(new r(w1, v, v1, v2, 0));
        }
    }

    public static final void HomeTitlePlaceholder(o o0, int v) {
        o o1 = ((s)o0).startRestartGroup(0x464590DB);
        if(v != 0 || !((s)o1).getSkipping()) {
            androidx.compose.ui.t t0 = w.Companion;
            w w0 = PaddingKt.padding(SizeKt.fillMaxWidth$default(t0, 0.0f, 1, null), t.a);
            n0 n00 = BoxKt.maybeCachedBoxMeasurePolicy(androidx.compose.ui.g.Companion.getTopStart(), false);
            int v1 = k.getCurrentCompositeKeyHash(o1, 0);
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
            if(((s)o2).getInserting() || !A.areEqual(((s)o2).rememberedValue(), v1)) {
                z.w(v1, ((s)o2), v1, p0);
            }
            Updater.set-impl(((s)o2), w1, f1.getSetModifier());
            BoxKt.Box(BackgroundKt.background-bw27NRU$default(SizeKt.size-VpY3zN4(t0, 198.0f, 32.0f), c.INSTANCE.getColors(((s)o1), 6).getSkeleton(((s)o1), 0), null, 2, null), ((s)o1), 0);
            ((s)o1).endNode();
        }
        else {
            ((s)o1).skipToGroupEnd();
        }
        u1 u10 = ((s)o1).endRestartGroup();
        if(u10 != null) {
            ((RecomposeScopeImpl)u10).updateScope(new Fa.f(v, 4));
        }
    }

    public static final void HomeTitleText-cf5BqRc(w w0, String s, long v, k0 k00, o o0, int v1, int v2) {
        k0 k01;
        long v4;
        w w1;
        k0 k02;
        long v5;
        w w2;
        long v6;
        int v3;
        A.checkNotNullParameter(s, "text");
        o o1 = ((s)o0).startRestartGroup(-1918016096);
        if((v2 & 1) == 0) {
            v3 = (v1 & 6) == 0 ? (((s)o1).changed(w0) ? 4 : 2) | v1 : v1;
        }
        else {
            v3 = v1 | 6;
        }
        if((v1 & 0x30) == 0) {
            v3 |= (((s)o1).changed(s) ? 0x20 : 16);
        }
        if((v1 & 0x180) == 0) {
            v3 |= ((v2 & 4) != 0 || !((s)o1).changed(v) ? 0x80 : 0x100);
        }
        if((v1 & 0xC00) == 0) {
            v3 |= ((v2 & 8) != 0 || !((s)o1).changed(k00) ? 0x400 : 0x800);
        }
        if((v3 & 0x493) != 1170 || !((s)o1).getSkipping()) {
            ((s)o1).startDefaults();
            if((v1 & 1) == 0 || ((s)o1).getDefaultsInvalid()) {
                w w3 = (v2 & 1) == 0 ? w0 : w.Companion;
                if((v2 & 4) == 0) {
                    v6 = v;
                }
                else {
                    v6 = ((b0)((s)o1).consume(Z.getLocalContentColor())).unbox-impl();
                    v3 &= -897;
                }
                if((v2 & 8) == 0) {
                    w2 = w3;
                    v5 = v6;
                    k02 = k00;
                }
                else {
                    v3 &= 0xFFFFE3FF;
                    w2 = w3;
                    v5 = v6;
                    k02 = (k0)((s)o1).consume(TextKt.getLocalTextStyle());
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
                w2 = w0;
                v5 = v;
                k02 = k00;
            }
            ((s)o1).endDefaults();
            TextKt.Text--4IGK_g(s, w2, v5, 0L, null, null, null, 0L, null, null, 0L, Q.Companion.getEllipsis-gIe3tQ8(), false, 1, 0, null, k02, ((s)o1), v3 >> 3 & 14 | v3 << 3 & 0x70 | v3 & 0x380, v3 << 9 & 0x380000 | 0xC30, 0xD7F8);
            w1 = w2;
            v4 = v5;
            k01 = k02;
        }
        else {
            ((s)o1).skipToGroupEnd();
            w1 = w0;
            v4 = v;
            k01 = k00;
        }
        u1 u10 = ((s)o1).endRestartGroup();
        if(u10 != null) {
            ((RecomposeScopeImpl)u10).updateScope(new Wc.p(w1, s, v4, k01, v1, v2));
        }
    }
}

