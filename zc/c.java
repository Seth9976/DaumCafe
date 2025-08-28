package Zc;

import U7.a;
import U7.l;
import U7.p;
import U7.q;
import androidx.compose.foundation.BackgroundKt;
import androidx.compose.foundation.layout.Arrangement;
import androidx.compose.foundation.layout.BoxKt;
import androidx.compose.foundation.layout.G;
import androidx.compose.foundation.layout.PaddingKt;
import androidx.compose.foundation.layout.SizeKt;
import androidx.compose.foundation.layout.W0;
import androidx.compose.material3.TextKt;
import androidx.compose.runtime.D0;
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
import androidx.compose.ui.text.style.x;
import androidx.compose.ui.w;
import com.google.common.base.z;
import kotlin.L;
import kotlin.jvm.internal.A;
import net.daum.android.cafe.Z0;
import net.daum.android.cafe.v5.presentation.model.CertifiedTableYearOfBirth;
import net.daum.android.cafe.v5.presentation.screen.composable.common.D;
import net.daum.android.cafe.v5.presentation.screen.composable.common.p0;

public final class c implements q {
    public final l b;
    public final int c;
    public final int d;
    public final CertifiedTableYearOfBirth e;
    public final D0 f;
    public final D0 g;
    public final D0 h;

    public c(l l0, int v, int v1, CertifiedTableYearOfBirth certifiedTableYearOfBirth0, D0 d00, D0 d01, D0 d02) {
        super();
        this.b = l0;
        this.c = v;
        this.d = v1;
        this.e = certifiedTableYearOfBirth0;
        this.f = d00;
        this.g = d01;
        this.h = d02;
    }

    @Override  // U7.q
    public final Object invoke(Object object0, Object object1, Object object2) {
        D0 d03;
        A.checkNotNullParameter(((G)object0), "$this$CafeBottomSheetColumn");
        if((((int)(((Integer)object2))) & 17) == 16 && ((s)(((o)object1))).getSkipping()) {
            ((s)(((o)object1))).skipToGroupEnd();
            return L.INSTANCE;
        }
        t t0 = w.Companion;
        w w0 = PaddingKt.padding-qDBjuR0$default(t0, 0.0f, 16.0f, 0.0f, 0.0f, 13, null);
        d d0 = g.Companion;
        n0 n00 = BoxKt.maybeCachedBoxMeasurePolicy(d0.getCenter(), false);
        int v = k.getCurrentCompositeKeyHash(((o)object1), 0);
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
        if(s0.getInserting() || !A.areEqual(s0.rememberedValue(), v)) {
            z.w(v, s0, v, p0);
        }
        Updater.set-impl(s0, w1, f1.getSetModifier());
        n0 n01 = W0.rowMeasurePolicy(Arrangement.INSTANCE.getCenter(), d0.getCenterVertically(), s0, 54);
        int v1 = k.getCurrentCompositeKeyHash(s0, 0);
        F f2 = s0.getCurrentCompositionLocalMap();
        w w2 = n.materializeModifier(s0, t0);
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
        if(s0.getInserting() || !A.areEqual(s0.rememberedValue(), v1)) {
            z.w(v1, s0, v1, p1);
        }
        Updater.set-impl(s0, w2, f1.getSetModifier());
        w w3 = SizeKt.width-3ABfNKs(t0, 150.0f);
        String s1 = Z.k.stringResource(Z0.acc_otable_year_of_birth_start, s0, 0);
        CertifiedTableYearOfBirth certifiedTableYearOfBirth0 = this.e;
        boolean z = s0.changedInstance(certifiedTableYearOfBirth0);
        int v2 = this.c;
        boolean z1 = s0.changed(v2);
        int v3 = this.d;
        boolean z2 = s0.changed(v3);
        Object object3 = s0.rememberedValue();
        D0 d00 = this.f;
        D0 d01 = this.g;
        D0 d02 = this.h;
        if((z | z1 | z2) != 0 || object3 == o.Companion.getEmpty()) {
            d03 = d02;
            object3 = new Zc.d(certifiedTableYearOfBirth0, v2, v3, d00, d01, d03, 0);
            s0.updateRememberedValue(object3);
        }
        else {
            d03 = d02;
        }
        p0.CafeNumberPicker(w3, s1, ((l)object3), s0, 6, 0);
        ud.c c0 = ud.c.INSTANCE;
        long v4 = c0.getColors(s0, 6).getType1(s0, 0);
        long v5 = ud.f.nonScaledSp(23, s0, 6);
        androidx.compose.ui.text.style.w w4 = x.Companion;
        TextKt.Text--4IGK_g("~", null, v4, v5, null, null, null, 0L, null, x.box-impl(w4.getCenter-e0LSkKk()), 0L, 0, false, 0, 0, null, null, s0, 6, 0, 0x1FDF2);
        w w5 = SizeKt.width-3ABfNKs(t0, 150.0f);
        String s2 = Z.k.stringResource(Z0.acc_otable_year_of_birth_end, s0, 0);
        boolean z3 = s0.changedInstance(certifiedTableYearOfBirth0);
        boolean z4 = s0.changed(v2);
        boolean z5 = s0.changed(v3);
        Object object4 = s0.rememberedValue();
        if((z3 | z4 | z5) != 0 || object4 == o.Companion.getEmpty()) {
            object4 = new Zc.d(certifiedTableYearOfBirth0, v2, v3, d01, d00, d03, 1);
            s0.updateRememberedValue(object4);
        }
        p0.CafeNumberPicker(w5, s2, ((l)object4), s0, 6, 0);
        s0.endNode();
        BoxKt.Box(BackgroundKt.background-bw27NRU$default(androidx.compose.ui.draw.f.clip(SizeKt.size-VpY3zN4(t0, 300.0f, 34.0f), B.k.RoundedCornerShape-0680j_4(7.0f)), c0.getColors(s0, 6).getShadow1(s0, 0), null, 2, null), s0, 0);
        s0.endNode();
        TextKt.Text--4IGK_g(Z.k.stringResource(Z0.CertifiedTableYearOfBirthFragment_description, s0, 0), PaddingKt.padding-qDBjuR0$default(SizeKt.fillMaxWidth$default(t0, 0.0f, 1, null), 0.0f, 16.0f, 0.0f, 0.0f, 13, null), c0.getColors(s0, 6).getType3(s0, 0), g0.F.getSp(12), null, null, null, 0L, null, x.box-impl(w4.getCenter-e0LSkKk()), 0L, 0, false, 0, 0, null, null, s0, 0xC30, 0, 0x1FDF0);
        w w6 = SizeKt.sizeIn-qDBjuR0$default(PaddingKt.padding-qDBjuR0$default(t0, 0.0f, 16.0f, 0.0f, 24.0f, 5, null), 165.0f, 50.0f, 0.0f, 0.0f, 12, null);
        String s3 = Z.k.stringResource(Z0.CertifiedTableEnterConditionFragment_confirm, s0, 0);
        boolean z6 = ((Boolean)d03.getValue()).booleanValue();
        l l0 = this.b;
        boolean z7 = s0.changed(l0);
        boolean z8 = s0.changed(v2);
        boolean z9 = s0.changed(v3);
        Object object5 = s0.rememberedValue();
        if((z7 | z8 | z9) != 0 || object5 == o.Companion.getEmpty()) {
            object5 = new e(l0, d00, v2, d01, v3);
            s0.updateRememberedValue(object5);
        }
        D.CafeConfirmButton(w6, s3, z6, ((a)object5), s0, 6, 0);
        return L.INSTANCE;
    }
}

