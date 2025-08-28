package net.daum.android.cafe.v5.presentation.screen.composable.ocafe;

import U7.a;
import U7.p;
import U7.q;
import androidx.compose.foundation.BackgroundKt;
import androidx.compose.foundation.ImageKt;
import androidx.compose.foundation.layout.Arrangement;
import androidx.compose.foundation.layout.BoxKt;
import androidx.compose.foundation.layout.BoxScopeInstance;
import androidx.compose.foundation.layout.D;
import androidx.compose.foundation.layout.E;
import androidx.compose.foundation.layout.G;
import androidx.compose.foundation.layout.H;
import androidx.compose.foundation.layout.PaddingKt;
import androidx.compose.foundation.layout.SizeKt;
import androidx.compose.foundation.layout.W0;
import androidx.compose.foundation.layout.X0;
import androidx.compose.foundation.layout.Y0;
import androidx.compose.material3.TextKt;
import androidx.compose.runtime.F;
import androidx.compose.runtime.Updater;
import androidx.compose.runtime.k;
import androidx.compose.runtime.o;
import androidx.compose.runtime.s;
import androidx.compose.ui.d;
import androidx.compose.ui.g;
import androidx.compose.ui.layout.n0;
import androidx.compose.ui.n;
import androidx.compose.ui.node.f;
import androidx.compose.ui.t;
import androidx.compose.ui.w;
import com.google.common.base.z;
import g0.j;
import java.util.List;
import kotlin.L;
import kotlin.collections.s0;
import kotlin.jvm.internal.A;
import net.daum.android.cafe.S0;
import net.daum.android.cafe.v5.presentation.model.OcafeImage;
import ud.c;

public final class m implements q {
    public final int b;
    public final boolean c;
    public final float d;
    public final List e;

    public m(int v, boolean z, float f, List list0) {
        super();
        this.b = v;
        this.c = z;
        this.d = f;
        this.e = list0;
    }

    @Override  // U7.q
    public final Object invoke(Object object0, Object object1, Object object2) {
        int v = (int)(((Integer)object2));
        A.checkNotNullParameter(((D)object0), "$this$BoxWithConstraints");
        if((v & 6) == 0) {
            v |= (((s)(((o)object1))).changed(((D)object0)) ? 4 : 2);
        }
        if((v & 19) == 18 && ((s)(((o)object1))).getSkipping()) {
            ((s)(((o)object1))).skipToGroupEnd();
            return L.INSTANCE;
        }
        t t0 = w.Companion;
        w w0 = SizeKt.size-VpY3zN4(t0, ((E)(((D)object0))).getMaxWidth-D9Ej5fM(), j.constructor-impl(Math.min(j.constructor-impl(((E)(((D)object0))).getMaxWidth-D9Ej5fM() / 2.0f), ((E)(((D)object0))).getMaxHeight-D9Ej5fM())));
        d d0 = g.Companion;
        n0 n00 = BoxKt.maybeCachedBoxMeasurePolicy(d0.getTopStart(), false);
        int v1 = k.getCurrentCompositeKeyHash(((o)object1), 0);
        s s0 = (s)(((o)object1));
        F f0 = s0.getCurrentCompositionLocalMap();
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
        BoxScopeInstance boxScopeInstance0 = BoxScopeInstance.INSTANCE;
        w w2 = SizeKt.fillMaxWidth$default(t0, 0.0f, 1, null);
        Arrangement arrangement0 = Arrangement.INSTANCE;
        n0 n01 = W0.rowMeasurePolicy(arrangement0.spacedBy-0680j_4(4.0f), d0.getTop(), s0, 6);
        int v2 = k.getCurrentCompositeKeyHash(s0, 0);
        F f2 = s0.getCurrentCompositionLocalMap();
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
        Y0 y00 = Y0.INSTANCE;
        w w4 = X0.weight$default(y00, t0, this.d, false, 2, null);
        List list0 = this.e;
        OcafeImage ocafeImage0 = (OcafeImage)s0.first(list0);
        float f3 = this.d;
        net.daum.android.cafe.v5.presentation.screen.composable.ocafe.p.d(w4, ocafeImage0, 0, null, null, s0, 0, 28);
        if(list0.size() > 1) {
            s0.startReplaceGroup(0x297F0F09);
            w w5 = X0.weight$default(y00, t0, 1.0f - f3, false, 2, null);
            n0 n02 = androidx.compose.foundation.layout.F.columnMeasurePolicy(arrangement0.spacedBy-0680j_4(4.0f), d0.getStart(), s0, 6);
            int v3 = k.getCurrentCompositeKeyHash(s0, 0);
            F f4 = s0.getCurrentCompositionLocalMap();
            w w6 = n.materializeModifier(s0, w5);
            a a2 = f1.getConstructor();
            if(s0.getApplier() == null) {
                k.invalidApplier();
            }
            s0.startReusableNode();
            if(s0.getInserting()) {
                s0.createNode(a2);
            }
            else {
                s0.useNode();
            }
            p p2 = z.e(f1, s0, n02, s0, f4);
            if(s0.getInserting() || !A.areEqual(s0.rememberedValue(), v3)) {
                z.w(v3, s0, v3, p2);
            }
            Updater.set-impl(s0, w6, f1.getSetModifier());
            H h0 = H.INSTANCE;
            s0.startReplaceGroup(0x4D78CAB9);
            List list1 = s0.drop(list0, 1);
            s0.startReplaceGroup(0x4D78CEBD);
            for(Object object3: list1) {
                net.daum.android.cafe.v5.presentation.screen.composable.ocafe.p.d(G.weight$default(h0, SizeKt.fillMaxWidth$default(w.Companion, 0.0f, 1, null), 1.0f / ((float)list1.size()), false, 2, null), ((OcafeImage)object3), 0, null, null, s0, 0, 28);
            }
            s0.endReplaceGroup();
            s0.endReplaceGroup();
            s0.endNode();
        }
        else {
            s0.startReplaceGroup(692509512);
        }
        s0.endReplaceGroup();
        s0.endNode();
        int v4 = this.b;
        if(v4 > 1) {
            s0.startReplaceGroup(0x45E25788);
            w w7 = boxScopeInstance0.align(SizeKt.sizeIn-qDBjuR0$default(w.Companion, 24.0f, 24.0f, 0.0f, 0.0f, 12, null), g.Companion.getBottomEnd());
            c c0 = c.INSTANCE;
            w w8 = BackgroundKt.background-bw27NRU$default(w7, c0.getColors(s0, 6).getDim30(s0, 0), null, 2, null);
            n0 n03 = BoxKt.maybeCachedBoxMeasurePolicy(g.Companion.getCenter(), false);
            int v5 = k.getCurrentCompositeKeyHash(s0, 0);
            F f5 = s0.getCurrentCompositionLocalMap();
            w w9 = n.materializeModifier(s0, w8);
            f f6 = androidx.compose.ui.node.g.Companion;
            a a3 = f6.getConstructor();
            if(s0.getApplier() == null) {
                k.invalidApplier();
            }
            s0.startReusableNode();
            if(s0.getInserting()) {
                s0.createNode(a3);
            }
            else {
                s0.useNode();
            }
            p p3 = z.e(f6, s0, n03, s0, f5);
            if(s0.getInserting() || !A.areEqual(s0.rememberedValue(), v5)) {
                z.w(v5, s0, v5, p3);
            }
            Updater.set-impl(s0, w9, f6.getSetModifier());
            TextKt.Text--4IGK_g(String.valueOf(v4), null, c0.getColors(s0, 6).getTypeOnlyWhite(s0, 0), 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, c0.getTypography(s0, 6).getBody5(), s0, 0, 0, 0xFFFA);
            s0.endNode();
        }
        else {
            s0.startReplaceGroup(0x459F64E4);
        }
        s0.endReplaceGroup();
        if(this.c) {
            s0.startReplaceGroup(1173047317);
            w w10 = boxScopeInstance0.align(PaddingKt.padding-qDBjuR0$default(w.Companion, 13.5f, 0.0f, 0.0f, 9.5f, 6, null), g.Companion.getBottomStart());
            ImageKt.Image(Z.g.painterResource(S0.ic_28_video, s0, 0), null, w10, null, null, 0.0f, null, s0, 0x30, 120);
        }
        else {
            s0.startReplaceGroup(0x459F64E4);
        }
        s0.endReplaceGroup();
        s0.endNode();
        return L.INSTANCE;
    }
}

