package Xc;

import A9.c;
import B.e;
import U7.a;
import U7.p;
import U7.q;
import androidx.compose.foundation.layout.Arrangement;
import androidx.compose.foundation.layout.F;
import androidx.compose.foundation.layout.H;
import androidx.compose.foundation.layout.PaddingKt;
import androidx.compose.foundation.layout.SizeKt;
import androidx.compose.material3.I0;
import androidx.compose.material3.IconButtonKt;
import androidx.compose.material3.TextKt;
import androidx.compose.runtime.Updater;
import androidx.compose.runtime.k;
import androidx.compose.runtime.o;
import androidx.compose.runtime.s;
import androidx.compose.ui.d;
import androidx.compose.ui.g;
import androidx.compose.ui.graphics.d0;
import androidx.compose.ui.graphics.painter.Painter;
import androidx.compose.ui.layout.n0;
import androidx.compose.ui.n;
import androidx.compose.ui.node.f;
import androidx.compose.ui.t;
import androidx.compose.ui.w;
import com.google.common.base.z;
import kotlin.L;
import kotlin.jvm.internal.A;
import net.daum.android.cafe.Z0;
import net.daum.android.cafe.v5.presentation.screen.composable.common.D;

public final class b implements p {
    public final int b;
    public final a c;
    public final w d;
    public final boolean e;
    public final String f;
    public final Object g;
    public final Object h;
    public final Object i;

    public b(a a0, w w0, boolean z, I0 i00, Painter painter0, String s, d0 d00) {
        this.b = 1;
        super();
        this.c = a0;
        this.d = w0;
        this.e = z;
        this.g = i00;
        this.h = painter0;
        this.f = s;
        this.i = d00;
    }

    public b(w w0, String s, String s1, String s2, boolean z, a a0, q q0) {
        this.b = 0;
        super();
        this.d = w0;
        this.f = s;
        this.g = s1;
        this.h = s2;
        this.e = z;
        this.c = a0;
        this.i = q0;
    }

    @Override  // U7.p
    public final Object invoke(Object object0, Object object1) {
        if(this.b != 0) {
            if((((int)(((Integer)object1))) & 3) == 2 && ((s)(((o)object0))).getSkipping()) {
                ((s)(((o)object0))).skipToGroupEnd();
                return L.INSTANCE;
            }
            androidx.compose.runtime.internal.a a0 = androidx.compose.runtime.internal.b.rememberComposableLambda(0x41F9C9CA, true, new c(((Painter)this.h), this.f, ((d0)this.i)), ((o)object0), 54);
            IconButtonKt.IconButton(this.c, this.d, this.e, ((I0)this.g), null, a0, ((o)object0), 0x30000, 16);
            return L.INSTANCE;
        }
        if((((int)(((Integer)object1))) & 3) == 2 && ((s)(((o)object0))).getSkipping()) {
            ((s)(((o)object0))).skipToGroupEnd();
            return L.INSTANCE;
        }
        w w0 = PaddingKt.padding-VpY3zN4(this.d, 20.0f, 24.0f);
        d d0 = g.Companion;
        Arrangement arrangement0 = Arrangement.INSTANCE;
        n0 n00 = F.columnMeasurePolicy(arrangement0.spacedBy-0680j_4(24.0f), d0.getCenterHorizontally(), ((o)object0), 54);
        int v = k.getCurrentCompositeKeyHash(((o)object0), 0);
        s s0 = (s)(((o)object0));
        androidx.compose.runtime.F f0 = s0.getCurrentCompositionLocalMap();
        w w1 = n.materializeModifier(s0, w0);
        f f1 = androidx.compose.ui.node.g.Companion;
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
        p p0 = z.e(f1, s0, n00, s0, f0);
        if(s0.getInserting() || !A.areEqual(s0.rememberedValue(), v)) {
            z.w(v, s0, v, p0);
        }
        Updater.set-impl(s0, w1, f1.getSetModifier());
        H h0 = H.INSTANCE;
        t t0 = w.Companion;
        Xc.c.a(PaddingKt.padding-VpY3zN4$default(SizeKt.fillMaxWidth$default(t0, 0.0f, 1, null), 18.0f, 0.0f, 2, null), this.f, ((String)this.g), s0, 6);
        w w2 = SizeKt.fillMaxWidth$default(t0, 0.0f, 1, null);
        n0 n01 = F.columnMeasurePolicy(arrangement0.spacedBy-0680j_4(12.0f), d0.getStart(), s0, 6);
        int v1 = k.getCurrentCompositeKeyHash(s0, 0);
        androidx.compose.runtime.F f2 = s0.getCurrentCompositionLocalMap();
        w w3 = n.materializeModifier(s0, w2);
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
        p p1 = z.e(f1, s0, n01, s0, f2);
        if(s0.getInserting() || !A.areEqual(s0.rememberedValue(), v1)) {
            z.w(v1, s0, v1, p1);
        }
        Integer integer0 = e.g(f1, s0, w3, 6);
        ((q)this.i).invoke(h0, s0, integer0);
        s0.endNode();
        D.CafeConfirmButton(SizeKt.size-VpY3zN4(t0, 165.0f, 50.0f), ((String)this.h), this.e, this.c, s0, 6, 0);
        w w4 = SizeKt.fillMaxWidth$default(t0, 0.0f, 1, null);
        String s1 = Z.k.stringResource(Z0.CertifiedTableEnterFragment_description, s0, 0);
        long v2 = ud.f.nonScaledSp(12, s0, 6);
        TextKt.Text--4IGK_g(s1, w4, ud.c.INSTANCE.getColors(s0, 6).getType3(s0, 0), v2, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, null, s0, 0x30, 0, 0x1FFF0);
        s0.endNode();
        return L.INSTANCE;
    }
}

