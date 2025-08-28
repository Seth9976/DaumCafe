package net.daum.android.cafe.v5.presentation.screen.composable.ocafe;

import Fa.M;
import U7.a;
import U7.l;
import U7.p;
import U7.q;
import Vc.u0;
import androidx.compose.foundation.ScrollKt;
import androidx.compose.foundation.ScrollState;
import androidx.compose.foundation.gestures.ForEachGestureKt;
import androidx.compose.foundation.gestures.TapGestureDetectorKt;
import androidx.compose.foundation.layout.Arrangement;
import androidx.compose.foundation.layout.BoxKt;
import androidx.compose.foundation.layout.F;
import androidx.compose.foundation.layout.PaddingKt;
import androidx.compose.foundation.layout.SizeKt;
import androidx.compose.foundation.layout.W0;
import androidx.compose.foundation.layout.X0;
import androidx.compose.foundation.layout.Y0;
import androidx.compose.foundation.layout.i1;
import androidx.compose.foundation.text.B;
import androidx.compose.foundation.text.D;
import androidx.compose.foundation.text.selection.W;
import androidx.compose.foundation.text.selection.X;
import androidx.compose.material3.TextKt;
import androidx.compose.runtime.CompositionLocalKt;
import androidx.compose.runtime.D0;
import androidx.compose.runtime.N1;
import androidx.compose.runtime.RecomposeScopeImpl;
import androidx.compose.runtime.S1;
import androidx.compose.runtime.Updater;
import androidx.compose.runtime.a1;
import androidx.compose.runtime.a2;
import androidx.compose.runtime.k;
import androidx.compose.runtime.n;
import androidx.compose.runtime.o;
import androidx.compose.runtime.s;
import androidx.compose.runtime.u1;
import androidx.compose.ui.d;
import androidx.compose.ui.focus.FocusRequester;
import androidx.compose.ui.focus.b;
import androidx.compose.ui.g;
import androidx.compose.ui.graphics.b0;
import androidx.compose.ui.input.pointer.PointerEventPass;
import androidx.compose.ui.input.pointer.Q;
import androidx.compose.ui.input.pointer.y;
import androidx.compose.ui.layout.n0;
import androidx.compose.ui.node.f;
import androidx.compose.ui.platform.CompositionLocalsKt;
import androidx.compose.ui.platform.l0;
import androidx.compose.ui.t;
import androidx.compose.ui.text.S;
import androidx.compose.ui.text.a0;
import androidx.compose.ui.text.e;
import androidx.compose.ui.text.font.H;
import androidx.compose.ui.text.i;
import androidx.compose.ui.text.input.Y;
import androidx.compose.ui.text.k0;
import androidx.compose.ui.w;
import com.google.common.base.z;
import java.util.Collection;
import java.util.List;
import kotlin.L;
import kotlin.collections.h0;
import kotlin.collections.s0;
import kotlin.jvm.internal.A;
import kotlin.r;
import net.daum.android.cafe.Z0;
import net.daum.android.cafe.extension.I;
import net.daum.android.cafe.v5.presentation.screen.composable.common.K;
import net.daum.android.cafe.v5.presentation.screen.composable.common.P;
import net.daum.android.cafe.v5.presentation.screen.composable.util.u;
import ud.c;

public abstract class OcafeInputTextLayoutKt {
    public static final void OcafeInputTextLayout(w w0, Y y0, l l0, k0 k00, FocusRequester focusRequester0, D d0, int v, int v1, List list0, boolean z, boolean z1, boolean z2, p p0, q q0, q q1, p p1, o o0, int v2, int v3, int v4) {
        p p3;
        q q3;
        q q2;
        p p2;
        boolean z5;
        boolean z4;
        boolean z3;
        List list1;
        int v15;
        int v14;
        D d1;
        k0 k01;
        w w1;
        long v21;
        Y0 y01;
        t t1;
        s s1;
        Arrangement arrangement1;
        D0 d00;
        w w4;
        p p7;
        p p5;
        q q5;
        q q4;
        p p4;
        boolean z8;
        boolean z7;
        boolean z6;
        List list2;
        int v17;
        int v16;
        D d2;
        k0 k02;
        w w2;
        k0 k03;
        int v13;
        int v12;
        int v10;
        int v5;
        A.checkNotNullParameter(y0, "value");
        A.checkNotNullParameter(l0, "onValueChange");
        A.checkNotNullParameter(focusRequester0, "focusRequester");
        o o1 = ((s)o0).startRestartGroup(0x7F5E1A39);
        if((v4 & 1) == 0) {
            v5 = (v2 & 6) == 0 ? (((s)o1).changed(w0) ? 4 : 2) | v2 : v2;
        }
        else {
            v5 = v2 | 6;
        }
        if((v2 & 0x30) == 0) {
            v5 |= (((s)o1).changed(y0) ? 0x20 : 16);
        }
        int v6 = 0x80;
        if((v2 & 0x180) == 0) {
            v5 |= (((s)o1).changedInstance(l0) ? 0x100 : 0x80);
        }
        int v7 = 0x800;
        if((v2 & 0xC00) == 0) {
            v5 |= ((v4 & 8) != 0 || !((s)o1).changed(k00) ? 0x400 : 0x800);
        }
        int v8 = 0x4000;
        if((v2 & 0x6000) == 0) {
            v5 |= (((s)o1).changed(focusRequester0) ? 0x4000 : 0x2000);
        }
        int v9 = 0x10000;
        if((v4 & 0x20) != 0) {
            v5 |= 0x30000;
        }
        else if((v2 & 0x30000) == 0) {
            v5 |= (((s)o1).changed(d0) ? 0x20000 : 0x10000);
        }
        if((v4 & 0x40) != 0) {
            v5 |= 0x180000;
        }
        else if((v2 & 0x180000) == 0) {
            v5 |= (((s)o1).changed(v) ? 0x100000 : 0x80000);
        }
        if((v4 & 0x80) != 0) {
            v5 |= 0xC00000;
        }
        else if((v2 & 0xC00000) == 0) {
            v5 |= (((s)o1).changed(v1) ? 0x800000 : 0x400000);
        }
        if((v4 & 0x100) != 0) {
            v5 |= 0x6000000;
        }
        else if((v2 & 0x6000000) == 0) {
            v5 |= (((s)o1).changedInstance(list0) ? 0x4000000 : 0x2000000);
        }
        if((v4 & 0x200) != 0) {
            v5 |= 0x30000000;
        }
        else if((v2 & 0x30000000) == 0) {
            v5 |= (((s)o1).changed(z) ? 0x20000000 : 0x10000000);
        }
        if((v4 & 0x400) == 0) {
            v10 = (v3 & 6) == 0 ? v3 | (((s)o1).changed(z1) ? 4 : 2) : v3;
        }
        else {
            v10 = v3 | 6;
        }
        if((v4 & 0x800) != 0) {
            v10 |= 0x30;
        }
        else if((v3 & 0x30) == 0) {
            v10 |= (((s)o1).changed(z2) ? 0x20 : 16);
        }
        int v11 = v10;
        if((v4 & 0x1000) != 0) {
            v11 |= 0x180;
        }
        else if((v3 & 0x180) == 0) {
            if(((s)o1).changedInstance(p0)) {
                v6 = 0x100;
            }
            v11 |= v6;
        }
        if((v4 & 0x2000) != 0) {
            v11 |= 0xC00;
            v12 = v4 & 0x2000;
        }
        else if((v3 & 0xC00) == 0) {
            v12 = v4 & 0x2000;
            if(!((s)o1).changedInstance(q0)) {
                v7 = 0x400;
            }
            v11 |= v7;
        }
        else {
            v12 = v4 & 0x2000;
        }
        if((v4 & 0x4000) != 0) {
            v11 |= 0x6000;
            v13 = v4 & 0x4000;
        }
        else if((v3 & 0x6000) == 0) {
            v13 = v4 & 0x4000;
            if(!((s)o1).changedInstance(q1)) {
                v8 = 0x2000;
            }
            v11 |= v8;
        }
        else {
            v13 = v4 & 0x4000;
        }
        if((0x8000 & v4) != 0) {
            v11 |= 0x30000;
        }
        else if((v3 & 0x30000) == 0) {
            if(((s)o1).changedInstance(p1)) {
                v9 = 0x20000;
            }
            v11 |= v9;
        }
        if((306783379 & v5) != 306783378 || (74899 & v11) != 74898 || !((s)o1).getSkipping()) {
            s s0 = (s)o1;
            s0.startDefaults();
            if((v2 & 1) == 0 || s0.getDefaultsInvalid()) {
                w w3 = (v4 & 1) == 0 ? w0 : w.Companion;
                if((v4 & 8) == 0) {
                    k03 = k00;
                }
                else {
                    k03 = (k0)s0.consume(TextKt.getLocalTextStyle());
                    v5 &= 0xFFFFE3FF;
                }
                int v18 = (v4 & 0x40) == 0 ? v : 0;
                p p6 = (v4 & 0x1000) == 0 ? p0 : null;
                q q6 = v13 == 0 ? q1 : null;
                z6 = (v4 & 0x200) == 0 ? z : true;
                w2 = w3;
                list2 = (v4 & 0x100) == 0 ? list0 : h0.emptyList();
                z8 = (v4 & 0x800) == 0 ? z2 : false;
                d2 = (v4 & 0x20) == 0 ? d0 : D.Companion.getDefault();
                if((0x8000 & v4) == 0) {
                    v16 = v18;
                    p4 = p6;
                    q5 = q6;
                    p5 = p1;
                }
                else {
                    v16 = v18;
                    p4 = p6;
                    q5 = q6;
                    p5 = null;
                }
                z7 = (v4 & 0x400) == 0 ? z1 : false;
                v17 = (v4 & 0x80) == 0 ? v1 : 1;
                k02 = k03;
                q4 = v12 == 0 ? q0 : null;
            }
            else {
                s0.skipToGroupEnd();
                if((v4 & 8) != 0) {
                    v5 &= 0xFFFFE3FF;
                }
                w2 = w0;
                k02 = k00;
                d2 = d0;
                v16 = v;
                v17 = v1;
                list2 = list0;
                z6 = z;
                z7 = z1;
                z8 = z2;
                p4 = p0;
                q4 = q0;
                q5 = q1;
                p5 = p1;
            }
            s0.endDefaults();
            ScrollState scrollState0 = ScrollKt.rememberScrollState(0, s0, 0, 1);
            Object object0 = s0.rememberedValue();
            n n0 = o.Companion;
            if(object0 == n0.getEmpty()) {
                object0 = S1.mutableStateOf$default(0, null, 2, null);
                s0.updateRememberedValue(object0);
            }
            Object object1 = s0.rememberedValue();
            if(object1 == n0.getEmpty()) {
                object1 = S1.mutableStateOf$default(Boolean.FALSE, null, 2, null);
                s0.updateRememberedValue(object1);
            }
            if(z7) {
                s0.startReplaceGroup(-405028685);
                boolean z9 = ((Number)((D0)object0).getValue()).intValue() > 0;
                p7 = p5;
                w4 = I.conditional(ScrollKt.verticalScroll$default(w.Companion, scrollState0, z9, null, false, 12, null), ((Number)((D0)object0).getValue()).intValue() > 0, new u0(((D0)object0), 8), s0, 0);
                s0.endReplaceGroup();
            }
            else {
                p7 = p5;
                s0.startReplaceGroup(0x2040FFE1);
                s0.endReplaceGroup();
                w4 = w.Companion;
            }
            Arrangement arrangement0 = Arrangement.INSTANCE;
            d d3 = g.Companion;
            n0 n00 = F.columnMeasurePolicy(arrangement0.getTop(), d3.getStart(), s0, 0);
            int v19 = k.getCurrentCompositeKeyHash(s0, 0);
            androidx.compose.runtime.F f0 = s0.getCurrentCompositionLocalMap();
            w w5 = androidx.compose.ui.n.materializeModifier(s0, w2);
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
            p p8 = z.e(f1, s0, n00, s0, f0);
            if(s0.getInserting()) {
                d00 = (D0)object0;
                z.w(v19, s0, v19, p8);
            }
            else {
                Object object2 = s0.rememberedValue();
                d00 = (D0)object0;
                if(!A.areEqual(object2, v19)) {
                    z.w(v19, s0, v19, p8);
                }
            }
            Updater.set-impl(s0, w5, f1.getSetModifier());
            t t0 = w.Companion;
            w w6 = SizeKt.fillMaxWidth$default(t0, 0.0f, 1, null);
            n0 n01 = W0.rowMeasurePolicy(arrangement0.getStart(), d3.getCenterVertically(), s0, 0x30);
            int v20 = k.getCurrentCompositeKeyHash(s0, 0);
            androidx.compose.runtime.F f2 = s0.getCurrentCompositionLocalMap();
            w w7 = androidx.compose.ui.n.materializeModifier(s0, w6);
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
            p p9 = z.e(f1, s0, n01, s0, f2);
            if(s0.getInserting()) {
                arrangement1 = arrangement0;
                z.w(v20, s0, v20, p9);
            }
            else {
                arrangement1 = arrangement0;
                if(!A.areEqual(s0.rememberedValue(), v20)) {
                    z.w(v20, s0, v20, p9);
                }
            }
            Updater.set-impl(s0, w7, f1.getSetModifier());
            Y0 y00 = Y0.INSTANCE;
            if(q4 == null) {
                s0.startReplaceGroup(0xDFD23763);
            }
            else {
                s0.startReplaceGroup(0xE00CEEE0);
                q4.invoke(y00, s0, ((int)(v11 >> 6 & 0x70 | 6)));
                i1.Spacer(SizeKt.width-3ABfNKs(t0, 4.0f), s0, 6);
            }
            s0.endReplaceGroup();
            w w8 = androidx.compose.ui.focus.A.focusRequester(X0.weight$default(y00, w4, 1.0f, false, 2, null), focusRequester0);
            Object object3 = s0.rememberedValue();
            if(object3 == n0.getEmpty()) {
                object3 = new P(((D0)object1), 2);
                s0.updateRememberedValue(object3);
            }
            w w9 = b.onFocusChanged(w8, ((l)object3));
            Object object4 = s0.rememberedValue();
            if((((v11 & 14) == 4 ? 1 : 0) | ((0x1C00000 & v5) == 0x800000 ? 1 : 0)) != 0 || object4 == n0.getEmpty()) {
                object4 = new net.daum.android.cafe.v5.presentation.screen.composable.ocafe.f(z7, v17, d00);
                s0.updateRememberedValue(object4);
            }
            p3 = p7;
            OcafeInputTextLayoutKt.OcafeTextField(w9, y0, l0, k02, d2, null, v16, (z7 ? 0x7FFFFFFF : v17), list2, z8, ((l)object4), p4, s0, v5 & 0x1FF0 | v5 >> 3 & 0xE000 | 0x380000 & v5 | 0xE000000 & v5 | v11 << 24 & 0x70000000, v11 >> 3 & 0x70, 0x20);
            if(q5 == null) {
                y01 = y00;
                s1 = s0;
                t1 = t0;
                s1.startReplaceGroup(0xDFD23763);
            }
            else {
                s1 = s0;
                s1.startReplaceGroup(0xE01F9100);
                t1 = t0;
                i1.Spacer(SizeKt.width-3ABfNKs(t1, 11.0f), s1, 6);
                y01 = y00;
                q5.invoke(y01, s1, ((int)(v11 >> 9 & 0x70 | 6)));
            }
            s1.endReplaceGroup();
            s1.endNode();
            if(z6) {
                s1.startReplaceGroup(2018360677);
                w w10 = SizeKt.fillMaxWidth$default(PaddingKt.padding-qDBjuR0$default(t1, 0.0f, 11.0f, 0.0f, 0.0f, 13, null), 0.0f, 1, null);
                if(((Boolean)((D0)object1).getValue()).booleanValue()) {
                    s1.startReplaceGroup(0x78507B7F);
                    v21 = c.INSTANCE.getColors(s1, 6).getLineRed(s1, 0);
                }
                else {
                    s1.startReplaceGroup(2018609793);
                    v21 = c.INSTANCE.getColors(s1, 6).getLine2(s1, 0);
                }
                s1.endReplaceGroup();
                K.CafeSimpleLineDivider-aM-cp0Q(w10, v21, 0.0f, s1, 6, 4);
            }
            else {
                s1.startReplaceGroup(0x77FE237F);
            }
            s1.endReplaceGroup();
            if(p3 != null || v16 > 0) {
                s1.startReplaceGroup(2018796258);
                w w11 = PaddingKt.padding-qDBjuR0$default(SizeKt.fillMaxWidth$default(t1, 0.0f, 1, null), 0.0f, 6.0f, 0.0f, 0.0f, 13, null);
                n0 n02 = W0.rowMeasurePolicy(arrangement1.spacedBy-0680j_4(24.0f), d3.getTop(), s1, 54);
                int v22 = k.getCurrentCompositeKeyHash(s1, 0);
                androidx.compose.runtime.F f3 = s1.getCurrentCompositionLocalMap();
                w w12 = androidx.compose.ui.n.materializeModifier(s1, w11);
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
                p p10 = z.e(f1, s1, n02, s1, f3);
                if(s1.getInserting() || !A.areEqual(s1.rememberedValue(), v22)) {
                    z.w(v22, s1, v22, p10);
                }
                Updater.set-impl(s1, w12, f1.getSetModifier());
                w w13 = X0.weight$default(y01, t1, 1.0f, false, 2, null);
                n0 n03 = BoxKt.maybeCachedBoxMeasurePolicy(d3.getTopStart(), false);
                int v23 = k.getCurrentCompositeKeyHash(s1, 0);
                androidx.compose.runtime.F f4 = s1.getCurrentCompositionLocalMap();
                w w14 = androidx.compose.ui.n.materializeModifier(s1, w13);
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
                p p11 = z.e(f1, s1, n03, s1, f4);
                if(s1.getInserting() || !A.areEqual(s1.rememberedValue(), v23)) {
                    z.w(v23, s1, v23, p11);
                }
                Updater.set-impl(s1, w14, f1.getSetModifier());
                if(p3 == null) {
                    s1.startReplaceGroup(0xFA612C9B);
                }
                else {
                    s1.startReplaceGroup(0xFABCE35A);
                    p3.invoke(s1, ((int)(v11 >> 15 & 14)));
                }
                s1.endReplaceGroup();
                s1.endNode();
                if(v16 > 0) {
                    s1.startReplaceGroup(0xED2CB9DF);
                    s1.startReplaceGroup(-980018682);
                    e e0 = new e(0, 1, null);
                    c c0 = c.INSTANCE;
                    int v24 = e0.pushStyle(new S(c0.getColors(s1, 6).getTypeRed(s1, 0), 0L, null, null, null, null, null, 0L, null, null, null, 0L, null, null, null, null, 0xFFFE, null));
                    try {
                        e0.append(String.valueOf(y0.getText().length()));
                    }
                    catch(Throwable throwable0) {
                        e0.pop(v24);
                        throw throwable0;
                    }
                    e0.pop(v24);
                    e0.append("/" + v16);
                    i i0 = e0.toAnnotatedString();
                    s1.endReplaceGroup();
                    String s2 = Z.k.stringResource(Z0.acc_input_text_max_count_info, new Object[]{i0.toString()}, s1, 0);
                    boolean z10 = s1.changed(s2);
                    Object object5 = s1.rememberedValue();
                    if(z10 || object5 == n0.getEmpty()) {
                        object5 = new M(s2, 14);
                        s1.updateRememberedValue(object5);
                    }
                    w w15 = androidx.compose.ui.semantics.q.semantics$default(t1, false, ((l)object5), 1, null);
                    int v25 = H.Companion.getNormal-_-LCdwA();
                    TextKt.Text-IbK3jfQ(i0, w15, c0.getColors(s1, 6).getType3(s1, 0), g0.F.getSp(12), H.box-impl(v25), null, null, 0L, null, null, 0L, 0, false, 0, 0, null, null, null, s1, 0xC00, 0, 0x3FFE0);
                }
                else {
                    s1.startReplaceGroup(0xECCEC315);
                }
                s1.endReplaceGroup();
                s1.endNode();
            }
            else {
                s1.startReplaceGroup(0x77FE237F);
            }
            s1.endReplaceGroup();
            s1.endNode();
            q3 = q5;
            v14 = v16;
            k01 = k02;
            d1 = d2;
            list1 = list2;
            z3 = z6;
            z5 = z8;
            p2 = p4;
            w1 = w2;
            z4 = z7;
            q2 = q4;
            v15 = v17;
        }
        else {
            ((s)o1).skipToGroupEnd();
            w1 = w0;
            k01 = k00;
            d1 = d0;
            v14 = v;
            v15 = v1;
            list1 = list0;
            z3 = z;
            z4 = z1;
            z5 = z2;
            p2 = p0;
            q2 = q0;
            q3 = q1;
            p3 = p1;
        }
        u1 u10 = ((s)o1).endRestartGroup();
        if(u10 != null) {
            ((RecomposeScopeImpl)u10).updateScope(new net.daum.android.cafe.v5.presentation.screen.composable.ocafe.g(w1, y0, l0, k01, focusRequester0, d1, v14, v15, list1, z3, z4, z5, p2, q2, q3, p3, v2, v3, v4));
        }
    }

    public static final void OcafeTextField(w w0, Y y0, l l0, k0 k00, D d0, B b0, int v, int v1, List list0, boolean z, l l1, p p0, o o0, int v2, int v3, int v4) {
        p p1;
        l l2;
        boolean z1;
        List list1;
        int v8;
        int v7;
        B b1;
        D d1;
        k0 k01;
        w w1;
        List list4;
        a2 a21;
        p p2;
        l l3;
        boolean z2;
        List list2;
        int v10;
        int v9;
        B b2;
        D d2;
        k0 k02;
        l l4;
        k0 k03;
        int v6;
        A.checkNotNullParameter(w0, "modifier");
        A.checkNotNullParameter(y0, "value");
        A.checkNotNullParameter(l0, "onValueChange");
        o o1 = ((s)o0).startRestartGroup(1180066967);
        int v5 = (v2 & 6) == 0 ? (((s)o1).changed(w0) ? 4 : 2) | v2 : v2;
        if((v2 & 0x30) == 0) {
            v5 |= (((s)o1).changed(y0) ? 0x20 : 16);
        }
        if((v2 & 0x180) == 0) {
            v5 |= (((s)o1).changedInstance(l0) ? 0x100 : 0x80);
        }
        if((v2 & 0xC00) == 0) {
            v5 |= ((v4 & 8) != 0 || !((s)o1).changed(k00) ? 0x400 : 0x800);
        }
        if((v4 & 16) != 0) {
            v5 |= 0x6000;
        }
        else if((v2 & 0x6000) == 0) {
            v5 |= (((s)o1).changed(d0) ? 0x4000 : 0x2000);
        }
        if((v4 & 0x20) != 0) {
            v5 |= 0x30000;
        }
        else if((v2 & 0x30000) == 0) {
            v5 |= (((s)o1).changed(b0) ? 0x20000 : 0x10000);
        }
        if((v4 & 0x40) != 0) {
            v5 |= 0x180000;
        }
        else if((v2 & 0x180000) == 0) {
            v5 |= (((s)o1).changed(v) ? 0x100000 : 0x80000);
        }
        if((v4 & 0x80) != 0) {
            v5 |= 0xC00000;
        }
        else if((v2 & 0xC00000) == 0) {
            v5 |= (((s)o1).changed(v1) ? 0x800000 : 0x400000);
        }
        if((v4 & 0x100) != 0) {
            v5 |= 0x6000000;
        }
        else if((v2 & 0x6000000) == 0) {
            v5 |= (((s)o1).changedInstance(list0) ? 0x4000000 : 0x2000000);
        }
        if((v4 & 0x200) != 0) {
            v5 |= 0x30000000;
        }
        else if((v2 & 0x30000000) == 0) {
            v5 |= (((s)o1).changed(z) ? 0x20000000 : 0x10000000);
        }
        if((v4 & 0x400) == 0) {
            v6 = (v3 & 6) == 0 ? v3 | (((s)o1).changedInstance(l1) ? 4 : 2) : v3;
        }
        else {
            v6 = v3 | 6;
        }
        if((v4 & 0x800) != 0) {
            v6 |= 0x30;
        }
        else if((v3 & 0x30) == 0) {
            v6 |= (((s)o1).changedInstance(p0) ? 0x20 : 16);
        }
        if((v5 & 306783379) != 306783378 || (v6 & 19) != 18 || !((s)o1).getSkipping()) {
            s s0 = (s)o1;
            s0.startDefaults();
            if((v2 & 1) == 0 || s0.getDefaultsInvalid()) {
                if((v4 & 8) == 0) {
                    k03 = k00;
                }
                else {
                    k03 = (k0)s0.consume(TextKt.getLocalTextStyle());
                    v5 &= 0xFFFFE3FF;
                }
                D d3 = (v4 & 16) == 0 ? d0 : D.Companion.getDefault();
                B b3 = (v4 & 0x20) == 0 ? b0 : B.Companion.getDefault();
                int v11 = (v4 & 0x40) == 0 ? v : 0;
                List list3 = (v4 & 0x100) == 0 ? list0 : h0.emptyList();
                boolean z3 = (v4 & 0x200) == 0 ? z : false;
                if((v4 & 0x400) == 0) {
                    l4 = l1;
                }
                else {
                    Object object0 = s0.rememberedValue();
                    if(object0 == o.Companion.getEmpty()) {
                        object0 = new net.daum.android.cafe.v5.presentation.screen.composable.common.I(9);
                        s0.updateRememberedValue(object0);
                    }
                    l4 = (l)object0;
                }
                if((v4 & 0x800) == 0) {
                    p2 = p0;
                    z2 = z3;
                    v9 = v11;
                    d2 = d3;
                    l3 = l4;
                    b2 = b3;
                    k02 = k03;
                }
                else {
                    z2 = z3;
                    v9 = v11;
                    d2 = d3;
                    l3 = l4;
                    b2 = b3;
                    k02 = k03;
                    p2 = null;
                }
                v10 = (v4 & 0x80) == 0 ? v1 : 1;
                list2 = list3;
            }
            else {
                s0.skipToGroupEnd();
                if((v4 & 8) != 0) {
                    v5 &= 0xFFFFE3FF;
                }
                k02 = k00;
                d2 = d0;
                b2 = b0;
                v9 = v;
                v10 = v1;
                list2 = list0;
                z2 = z;
                l3 = l1;
                p2 = p0;
            }
            s0.endDefaults();
            androidx.compose.ui.platform.u1 u10 = (androidx.compose.ui.platform.u1)s0.consume(CompositionLocalsKt.getLocalUriHandler());
            a2 a20 = N1.rememberUpdatedState(y0, s0, v5 >> 3 & 14);
            int v12 = v5 >> 15 & 0x380 | (v5 >> 24 & 14 | v5 >> 15 & 0x70);
            boolean z4 = s0.changed(list2);
            boolean z5 = (v12 & 0x70 ^ 0x30) > 0x20 && s0.changed(v9) || (v12 & 0x30) == 0x20;
            int v13 = ((v12 & 0x380 ^ 0x180) <= 0x100 || !s0.changed(v10)) && (v12 & 0x180) != 0x100 ? 0 : 1;
            Object object1 = s0.rememberedValue();
            if((v13 | (z4 | z5)) != 0 || object1 == o.Companion.getEmpty()) {
                object1 = s0.toMutableList(list2);
                if(v9 > 0) {
                    ((Collection)object1).removeIf(new com.kakao.kandinsky.core.filter.gl.a(new net.daum.android.cafe.v5.presentation.screen.composable.common.I(10), 2));
                    ((List)object1).add(new net.daum.android.cafe.v5.presentation.screen.composable.util.t(v9));
                }
                if(v10 > 1) {
                    ((Collection)object1).removeIf(new com.kakao.kandinsky.core.filter.gl.a(new net.daum.android.cafe.v5.presentation.screen.composable.common.I(8), 1));
                    ((List)object1).add(new u(v10));
                }
                s0.updateRememberedValue(object1);
            }
            long v14 = c.INSTANCE.getColors(s0, 6).getIcBlue(s0, 0);
            boolean z6 = s0.changed(v14);
            Object object2 = s0.rememberedValue();
            if(z6 || object2 == o.Companion.getEmpty()) {
                object2 = new W(v14, b0.copy-wmQWz5c$default(v14, 0.4f, 0.0f, 0.0f, 0.0f, 14, null), null);
                s0.updateRememberedValue(object2);
            }
            Object object3 = s0.rememberedValue();
            n n0 = o.Companion;
            if(object3 == n0.getEmpty()) {
                object3 = S1.mutableStateOf$default(null, null, 2, null);
                s0.updateRememberedValue(object3);
            }
            if(z2) {
                s0.startReplaceGroup(0xA501A23);
                t t0 = w.Companion;
                L l5 = L.INSTANCE;
                a21 = a20;
                boolean z7 = s0.changed(a21);
                boolean z8 = s0.changedInstance(u10);
                list4 = list2;
                Object object4 = s0.rememberedValue();
                if((z7 | z8) != 0 || object4 == n0.getEmpty()) {
                    object4 = new p(((D0)object3), a21, u10, null) {
                        final D0 $layoutResult$delegate;
                        final a2 $newValue$delegate;
                        final androidx.compose.ui.platform.u1 $uriHandler;
                        private Object L$0;
                        int label;

                        {
                            this.$layoutResult$delegate = d00;
                            this.$newValue$delegate = a20;
                            this.$uriHandler = u10;
                            super(2, d0);
                        }

                        @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                        public final kotlin.coroutines.d create(Object object0, kotlin.coroutines.d d0) {
                            kotlin.coroutines.d d1 = new net.daum.android.cafe.v5.presentation.screen.composable.ocafe.OcafeInputTextLayoutKt.OcafeTextField.pressIndicator.1.1(this.$layoutResult$delegate, this.$newValue$delegate, this.$uriHandler, d0);
                            d1.L$0 = object0;
                            return d1;
                        }

                        public final Object invoke(androidx.compose.ui.input.pointer.H h0, kotlin.coroutines.d d0) {
                            return ((net.daum.android.cafe.v5.presentation.screen.composable.ocafe.OcafeInputTextLayoutKt.OcafeTextField.pressIndicator.1.1)this.create(h0, d0)).invokeSuspend(L.INSTANCE);
                        }

                        @Override  // U7.p
                        public Object invoke(Object object0, Object object1) {
                            return this.invoke(((androidx.compose.ui.input.pointer.H)object0), ((kotlin.coroutines.d)object1));
                        }

                        @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                        public final Object invokeSuspend(Object object0) {
                            androidx.compose.ui.input.pointer.H h0 = (androidx.compose.ui.input.pointer.H)this.L$0;
                            Object object1 = kotlin.coroutines.intrinsics.a.getCOROUTINE_SUSPENDED();
                            switch(this.label) {
                                case 0: {
                                    r.throwOnFailure(object0);
                                    net.daum.android.cafe.v5.presentation.screen.composable.ocafe.OcafeInputTextLayoutKt.OcafeTextField.pressIndicator.1.1.1 ocafeInputTextLayoutKt$OcafeTextField$pressIndicator$1$1$10 = new p(this.$newValue$delegate, this.$uriHandler, null) {
                                        final D0 $layoutResult$delegate;
                                        final a2 $newValue$delegate;
                                        final androidx.compose.ui.platform.u1 $uriHandler;
                                        private Object L$0;
                                        int label;

                                        {
                                            this.$layoutResult$delegate = d00;
                                            this.$newValue$delegate = a20;
                                            this.$uriHandler = u10;
                                            super(2, d0);
                                        }

                                        @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                                        public final kotlin.coroutines.d create(Object object0, kotlin.coroutines.d d0) {
                                            kotlin.coroutines.d d1 = new net.daum.android.cafe.v5.presentation.screen.composable.ocafe.OcafeInputTextLayoutKt.OcafeTextField.pressIndicator.1.1.1(this.$layoutResult$delegate, this.$newValue$delegate, this.$uriHandler, d0);
                                            d1.L$0 = object0;
                                            return d1;
                                        }

                                        public final Object invoke(androidx.compose.ui.input.pointer.c c0, kotlin.coroutines.d d0) {
                                            return ((net.daum.android.cafe.v5.presentation.screen.composable.ocafe.OcafeInputTextLayoutKt.OcafeTextField.pressIndicator.1.1.1)this.create(c0, d0)).invokeSuspend(L.INSTANCE);
                                        }

                                        @Override  // U7.p
                                        public Object invoke(Object object0, Object object1) {
                                            return this.invoke(((androidx.compose.ui.input.pointer.c)object0), ((kotlin.coroutines.d)object1));
                                        }

                                        @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                                        public final Object invokeSuspend(Object object0) {
                                            androidx.compose.ui.input.pointer.c c0 = (androidx.compose.ui.input.pointer.c)this.L$0;
                                            Object object1 = kotlin.coroutines.intrinsics.a.getCOROUTINE_SUSPENDED();
                                            switch(this.label) {
                                                case 0: {
                                                    r.throwOnFailure(object0);
                                                    this.L$0 = c0;
                                                    this.label = 1;
                                                    if(TapGestureDetectorKt.awaitFirstDown$default(c0, false, PointerEventPass.Initial, this, 1, null) == object1) {
                                                        return object1;
                                                    }
                                                    goto label_10;
                                                }
                                                case 1: {
                                                    r.throwOnFailure(object0);
                                                label_10:
                                                    this.L$0 = null;
                                                    this.label = 2;
                                                    object0 = TapGestureDetectorKt.waitForUpOrCancellation(c0, PointerEventPass.Initial, this);
                                                    if(object0 == object1) {
                                                        return object1;
                                                    }
                                                    break;
                                                }
                                                case 2: {
                                                    r.throwOnFailure(object0);
                                                    break;
                                                }
                                                default: {
                                                    throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
                                                }
                                            }
                                            if(((y)object0) != null) {
                                                a0 a00 = OcafeInputTextLayoutKt.access$OcafeTextField$lambda$25(this.$layoutResult$delegate);
                                                if(a00 != null) {
                                                    androidx.compose.ui.platform.u1 u10 = this.$uriHandler;
                                                    int v = a00.getOffsetForPosition-k-4lQ0M(((y)object0).getPosition-F1C5BW0());
                                                    androidx.compose.ui.text.g g0 = (androidx.compose.ui.text.g)s0.firstOrNull(OcafeInputTextLayoutKt.access$OcafeTextField$lambda$23(this.$newValue$delegate).getAnnotatedString().getStringAnnotations(v, v));
                                                    if(g0 != null && A.areEqual(g0.getTag(), "WEB_LINK")) {
                                                        ((l0)u10).openUri(((String)g0.getItem()));
                                                    }
                                                }
                                            }
                                            return L.INSTANCE;
                                        }
                                    };
                                    this.L$0 = null;
                                    this.label = 1;
                                    return ForEachGestureKt.awaitEachGesture(h0, ocafeInputTextLayoutKt$OcafeTextField$pressIndicator$1$1$10, this) == object1 ? object1 : L.INSTANCE;
                                }
                                case 1: {
                                    r.throwOnFailure(object0);
                                    return L.INSTANCE;
                                }
                                default: {
                                    throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
                                }
                            }
                        }
                    };
                    s0.updateRememberedValue(object4);
                }
                w1 = Q.pointerInput(t0, l5, ((p)object4));
                s0.endReplaceGroup();
            }
            else {
                a21 = a20;
                list4 = list2;
                s0.startReplaceGroup(0xA50795F);
                s0.endReplaceGroup();
                w1 = w.Companion;
            }
            CompositionLocalKt.CompositionLocalProvider(X.getLocalTextSelectionColors().provides(((W)object2)), androidx.compose.runtime.internal.b.rememberComposableLambda(2075375959, true, new h(w0, w1, v10, ((W)object2), ((List)object1), l0, z2, k02, d2, b2, l3, a21, ((D0)object3), p2, y0), s0, 54), s0, a1.$stable | 0x30);
            v7 = v9;
            list1 = list4;
            v8 = v10;
            k01 = k02;
            d1 = d2;
            b1 = b2;
            z1 = z2;
            l2 = l3;
            p1 = p2;
        }
        else {
            ((s)o1).skipToGroupEnd();
            k01 = k00;
            d1 = d0;
            b1 = b0;
            v7 = v;
            v8 = v1;
            list1 = list0;
            z1 = z;
            l2 = l1;
            p1 = p0;
        }
        u1 u11 = ((s)o1).endRestartGroup();
        if(u11 != null) {
            ((RecomposeScopeImpl)u11).updateScope(new net.daum.android.cafe.v5.presentation.screen.composable.ocafe.i(w0, y0, l0, k01, d1, b1, v7, v8, list1, z1, l2, p1, v2, v3, v4));
        }
    }

    public static final Y access$OcafeTextField$lambda$23(a2 a20) {
        return (Y)a20.getValue();
    }

    public static final a0 access$OcafeTextField$lambda$25(D0 d00) {
        return (a0)d00.getValue();
    }
}

