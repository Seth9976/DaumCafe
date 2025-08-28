package Wc;

import B.k;
import U7.a;
import U7.p;
import U7.q;
import U7.r;
import android.content.res.Configuration;
import androidx.compose.foundation.layout.BoxKt;
import androidx.compose.foundation.layout.O0;
import androidx.compose.material3.CardKt;
import androidx.compose.material3.u;
import androidx.compose.runtime.F;
import androidx.compose.runtime.RecomposeScopeImpl;
import androidx.compose.runtime.Updater;
import androidx.compose.runtime.internal.b;
import androidx.compose.runtime.s;
import androidx.compose.runtime.u1;
import androidx.compose.ui.g;
import androidx.compose.ui.graphics.w1;
import androidx.compose.ui.layout.n0;
import androidx.compose.ui.node.f;
import androidx.compose.ui.platform.AndroidCompositionLocals_androidKt;
import androidx.compose.ui.w;
import com.google.common.base.z;
import kotlin.jvm.internal.A;
import ud.c;

public abstract class o {
    public static final void HomeLayout-X-z6DiA(w w0, O0 o00, w1 w10, long v, long v1, q q0, q q1, q q2, androidx.compose.runtime.o o0, int v2, int v3) {
        q q5;
        q q4;
        long v11;
        long v10;
        w1 w12;
        O0 o01;
        w w1;
        q q6;
        int v12;
        O0 o02;
        w w2;
        q q3;
        int v9;
        long v8;
        int v7;
        long v6;
        int v5;
        w1 w11;
        int v4;
        A.checkNotNullParameter(q2, "content");
        androidx.compose.runtime.o o1 = ((s)o0).startRestartGroup(0xB87F391F);
        if((v3 & 1) == 0) {
            v4 = (v2 & 6) == 0 ? (((s)o1).changed(w0) ? 4 : 2) | v2 : v2;
        }
        else {
            v4 = v2 | 6;
        }
        if((v2 & 0x30) == 0) {
            v4 |= ((v3 & 2) != 0 || !((s)o1).changed(o00) ? 16 : 0x20);
        }
        if((v2 & 0x180) == 0) {
            if((v3 & 4) == 0) {
                w11 = w10;
                v5 = ((s)o1).changed(w11) ? 0x100 : 0x80;
            }
            else {
                w11 = w10;
                v5 = 0x80;
            }
            v4 |= v5;
        }
        else {
            w11 = w10;
        }
        if((v2 & 0xC00) == 0) {
            if((v3 & 8) == 0) {
                v6 = v;
                v7 = ((s)o1).changed(v6) ? 0x800 : 0x400;
            }
            else {
                v6 = v;
                v7 = 0x400;
            }
            v4 |= v7;
        }
        else {
            v6 = v;
        }
        if((v2 & 0x6000) == 0) {
            if((v3 & 16) == 0) {
                v8 = v1;
                v9 = ((s)o1).changed(v8) ? 0x4000 : 0x2000;
            }
            else {
                v8 = v1;
                v9 = 0x2000;
            }
            v4 |= v9;
        }
        else {
            v8 = v1;
        }
        if((v3 & 0x20) != 0) {
            v4 |= 0x30000;
            q3 = q0;
        }
        else if((v2 & 0x30000) == 0) {
            q3 = q0;
            v4 |= (((s)o1).changedInstance(q3) ? 0x20000 : 0x10000);
        }
        else {
            q3 = q0;
        }
        if((v3 & 0x40) != 0) {
            v4 |= 0x180000;
        }
        else if((v2 & 0x180000) == 0) {
            v4 |= (((s)o1).changedInstance(q1) ? 0x100000 : 0x80000);
        }
        if((0xC00000 & v2) == 0) {
            v4 |= (((s)o1).changedInstance(q2) ? 0x800000 : 0x400000);
        }
        if((0x492493 & v4) != 4793490 || !((s)o1).getSkipping()) {
            ((s)o1).startDefaults();
            if((v2 & 1) == 0 || ((s)o1).getDefaultsInvalid()) {
                w2 = (v3 & 1) == 0 ? w0 : w.Companion;
                if((v3 & 2) == 0) {
                    o02 = o00;
                }
                else {
                    o02 = l.INSTANCE.contentPadding-ixp7dh8(0.0f, 0.0f, ((s)o1), 0x180, 3);
                    v4 &= 0xFFFFFF8F;
                }
                if((v3 & 4) != 0) {
                    w11 = k.RoundedCornerShape-0680j_4(25.0f);
                    v4 &= -897;
                }
                if((v3 & 8) != 0) {
                    v4 &= 0xFFFFE3FF;
                    v6 = c.INSTANCE.getColors(((s)o1), 6).getBg1White(((s)o1), 0);
                }
                if((v3 & 16) != 0) {
                    v4 &= 0xFFFF1FFF;
                    v8 = c.INSTANCE.getColors(((s)o1), 6).getType1(((s)o1), 0);
                }
                if((v3 & 0x20) != 0) {
                    q3 = null;
                }
                v12 = v4;
                q6 = (v3 & 0x40) == 0 ? q1 : null;
            }
            else {
                ((s)o1).skipToGroupEnd();
                if((v3 & 2) != 0) {
                    v4 &= 0xFFFFFF8F;
                }
                if((v3 & 4) != 0) {
                    v4 &= -897;
                }
                if((v3 & 8) != 0) {
                    v4 &= 0xFFFFE3FF;
                }
                if((v3 & 16) != 0) {
                    v4 &= 0xFFFF1FFF;
                }
                w2 = w0;
                o02 = o00;
                v12 = v4;
                q6 = q1;
            }
            ((s)o1).endDefaults();
            CardKt.Card(w2, w11, u.INSTANCE.cardColors-ro_MJ88(v6, v8, 0L, 0L, ((s)o1), v12 >> 9 & 0x7E | u.$stable << 12, 12), u.INSTANCE.cardElevation-aqJV_2Y(0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, ((s)o1), u.$stable << 18 | 6, 62), null, b.rememberComposableLambda(0x4F940AED, true, new m(q3, o02, q2, q6), ((s)o1), 54), ((s)o1), v12 >> 3 & 0x70 | (v12 & 14 | 0x30000), 16);
            w1 = w2;
            o01 = o02;
            w12 = w11;
            v11 = v8;
            q4 = q3;
            q5 = q6;
            v10 = v6;
        }
        else {
            ((s)o1).skipToGroupEnd();
            w1 = w0;
            o01 = o00;
            w12 = w11;
            v10 = v6;
            v11 = v8;
            q4 = q3;
            q5 = q1;
        }
        u1 u10 = ((s)o1).endRestartGroup();
        if(u10 != null) {
            ((RecomposeScopeImpl)u10).updateScope(new n(w1, o01, w12, v10, v11, q4, q5, q2, v2, v3));
        }
    }

    public static final void HomeLayoutWithScreenSize(w w0, Configuration configuration0, r r0, androidx.compose.runtime.o o0, int v, int v1) {
        A.checkNotNullParameter(r0, "content");
        if((v1 & 1) != 0) {
            w0 = w.Companion;
        }
        if((v1 & 2) != 0) {
            configuration0 = (Configuration)((s)o0).consume(AndroidCompositionLocals_androidKt.getLocalConfiguration());
        }
        n0 n00 = BoxKt.maybeCachedBoxMeasurePolicy(g.Companion.getTopStart(), false);
        int v2 = androidx.compose.runtime.k.getCurrentCompositeKeyHash(o0, 0);
        F f0 = ((s)o0).getCurrentCompositionLocalMap();
        w w1 = androidx.compose.ui.n.materializeModifier(((s)o0), w0);
        f f1 = androidx.compose.ui.node.g.Companion;
        a a0 = f1.getConstructor();
        if(((s)o0).getApplier() == null) {
            androidx.compose.runtime.k.invalidApplier();
        }
        ((s)o0).startReusableNode();
        if(((s)o0).getInserting()) {
            ((s)o0).createNode(a0);
        }
        else {
            ((s)o0).useNode();
        }
        androidx.compose.runtime.o o1 = Updater.constructor-impl(((s)o0));
        p p0 = z.e(f1, o1, n00, o1, f0);
        if(((s)o1).getInserting() || !A.areEqual(((s)o1).rememberedValue(), v2)) {
            z.w(v2, ((s)o1), v2, p0);
        }
        Updater.set-impl(((s)o1), w1, f1.getSetModifier());
        float f2 = (float)configuration0.screenWidthDp;
        r0.invoke(g0.q.box-impl(g0.k.DpSize-YgX7TsA(f2, configuration0.screenHeightDp)), Boolean.valueOf(l.INSTANCE.isLargeScreen-0680j_4(f2)), ((s)o0), ((int)(v & 0x380)));
        ((s)o0).endNode();
    }
}

