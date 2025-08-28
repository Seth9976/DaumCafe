package cd;

import U7.a;
import U7.l;
import U7.p;
import Vc.i;
import androidx.compose.foundation.ImageKt;
import androidx.compose.foundation.layout.Arrangement;
import androidx.compose.foundation.layout.BoxKt;
import androidx.compose.foundation.layout.OffsetKt;
import androidx.compose.foundation.layout.PaddingKt;
import androidx.compose.foundation.layout.SizeKt;
import androidx.compose.foundation.layout.W0;
import androidx.compose.material3.TextKt;
import androidx.compose.runtime.F;
import androidx.compose.runtime.Updater;
import androidx.compose.runtime.k;
import androidx.compose.runtime.o;
import androidx.compose.runtime.s;
import androidx.compose.ui.d;
import androidx.compose.ui.g;
import androidx.compose.ui.graphics.w0;
import androidx.compose.ui.layout.n0;
import androidx.compose.ui.n;
import androidx.compose.ui.node.f;
import androidx.compose.ui.t;
import androidx.compose.ui.w;
import com.google.common.base.z;
import kotlin.L;
import kotlin.jvm.internal.A;
import net.daum.android.cafe.S0;
import net.daum.android.cafe.Z0;
import net.daum.android.cafe.extension.I;
import net.daum.android.cafe.v5.presentation.screen.view.CafePagerIndicatorComposeView;
import ud.c;

public final class q implements p {
    public final int b;
    public final float c;
    public final float d;
    public final Object e;

    public q(float f, float f1, l l0) {
        this.b = 0;
        super();
        this.c = f;
        this.d = f1;
        this.e = l0;
    }

    public q(CafePagerIndicatorComposeView cafePagerIndicatorComposeView0, float f, float f1) {
        this.b = 1;
        super();
        this.e = cafePagerIndicatorComposeView0;
        this.c = f;
        this.d = f1;
    }

    @Override  // U7.p
    public final Object invoke(Object object0, Object object1) {
        if(this.b != 0) {
            return CafePagerIndicatorComposeView.c(((CafePagerIndicatorComposeView)this.e), this.c, this.d, ((o)object0), ((int)(((Integer)object1))));
        }
        if((((int)(((Integer)object1))) & 3) == 2 && ((s)(((o)object0))).getSkipping()) {
            ((s)(((o)object0))).skipToGroupEnd();
            return L.INSTANCE;
        }
        t t0 = w.Companion;
        w w0 = SizeKt.height-3ABfNKs(SizeKt.fillMaxWidth$default(t0, 0.0f, 1, null), 265.0f);
        d d0 = g.Companion;
        n0 n00 = BoxKt.maybeCachedBoxMeasurePolicy(d0.getCenter(), false);
        int v = k.getCurrentCompositeKeyHash(((o)object0), 0);
        s s0 = (s)(((o)object0));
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
        if(s0.getInserting() || !A.areEqual(s0.rememberedValue(), v)) {
            z.w(v, s0, v, p0);
        }
        Updater.set-impl(s0, w1, f1.getSetModifier());
        w w2 = PaddingKt.padding-qDBjuR0$default(t0, 0.0f, 10.0f, 0.0f, 0.0f, 13, null);
        float f2 = this.c;
        boolean z = s0.changed(f2);
        float f3 = this.d;
        boolean z1 = s0.changed(f3);
        Object object2 = s0.rememberedValue();
        if((z | z1) != 0 || object2 == o.Companion.getEmpty()) {
            object2 = new cd.s(f2, f3);
            s0.updateRememberedValue(object2);
        }
        w w3 = PaddingKt.padding-qDBjuR0$default(SizeKt.fillMaxWidth$default(OffsetKt.offset(w2, ((l)object2)), 0.0f, 1, null), 0.0f, Qc.a.INSTANCE.getStatusBarHeight-DwT6o7Y(false, s0, 0x30, 1), 0.0f, 0.0f, 13, null);
        boolean z2 = s0.changed(f2);
        Object object3 = s0.rememberedValue();
        if(z2 || object3 == o.Companion.getEmpty()) {
            object3 = new cd.t(f2, 0);
            s0.updateRememberedValue(object3);
        }
        w w4 = w0.graphicsLayer(w3, ((l)object3));
        Arrangement arrangement0 = Arrangement.INSTANCE;
        n0 n01 = androidx.compose.foundation.layout.F.columnMeasurePolicy(arrangement0.spacedBy-0680j_4(32.0f), d0.getCenterHorizontally(), s0, 54);
        int v1 = k.getCurrentCompositeKeyHash(s0, 0);
        F f4 = s0.getCurrentCompositionLocalMap();
        w w5 = n.materializeModifier(s0, w4);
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
        p p1 = z.e(f1, s0, n01, s0, f4);
        if(s0.getInserting() || !A.areEqual(s0.rememberedValue(), v1)) {
            z.w(v1, s0, v1, p1);
        }
        Updater.set-impl(s0, w5, f1.getSetModifier());
        ImageKt.Image(Z.g.painterResource(S0.ocafe_home_title_and_desc, s0, 0), Z.k.stringResource(Z0.acc_ocafe_home_title_description, s0, 0), null, null, null, 0.0f, null, s0, 0, 0x7C);
        w w6 = SizeKt.wrapContentSize$default(t0, null, false, 3, null);
        c c0 = c.INSTANCE;
        w w7 = androidx.compose.foundation.p.border-xT4_qwU(w6, 0.6f, c0.getColors(s0, 6).getTypeOnlyWhite(s0, 0), B.k.RoundedCornerShape(50));
        l l0 = (l)this.e;
        boolean z3 = s0.changed(l0);
        Object object4 = s0.rememberedValue();
        if(z3 || object4 == o.Companion.getEmpty()) {
            object4 = new i(l0, 6);
            s0.updateRememberedValue(object4);
        }
        w w8 = PaddingKt.padding-VpY3zN4(I.noRippleClickable-XHw0xAI$default(w7, null, null, null, ((a)object4), 7, null), 20.0f, 10.0f);
        n0 n02 = W0.rowMeasurePolicy(arrangement0.spacedBy-0680j_4(5.0f), d0.getCenterVertically(), s0, 54);
        int v2 = k.getCurrentCompositeKeyHash(s0, 0);
        F f5 = s0.getCurrentCompositionLocalMap();
        w w9 = n.materializeModifier(s0, w8);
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
        p p2 = z.e(f1, s0, n02, s0, f5);
        if(s0.getInserting() || !A.areEqual(s0.rememberedValue(), v2)) {
            z.w(v2, s0, v2, p2);
        }
        Updater.set-impl(s0, w9, f1.getSetModifier());
        ImageKt.Image(Z.g.painterResource(S0.ic_18_table_shape, s0, 0), "", null, null, null, 0.0f, null, s0, 0x30, 0x7C);
        TextKt.Text--4IGK_g(Z.k.stringResource(Z0.cafe_label_table_explore, s0, 0), null, c0.getColors(s0, 6).getTypeOnlyWhite(s0, 0), 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, ud.k.bold$default(c0.getTypography(s0, 6).getBody4(), false, 1, null), s0, 0, 0, 0xFFFA);
        s0.endNode();
        s0.endNode();
        s0.endNode();
        return L.INSTANCE;
    }
}

