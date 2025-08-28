package net.daum.android.cafe.v5.presentation.screen.composable.ocafe;

import Fa.v;
import U7.l;
import U7.p;
import androidx.compose.foundation.text.B;
import androidx.compose.foundation.text.BasicTextFieldKt;
import androidx.compose.foundation.text.D;
import androidx.compose.foundation.text.selection.W;
import androidx.compose.runtime.D0;
import androidx.compose.runtime.a2;
import androidx.compose.runtime.internal.a;
import androidx.compose.runtime.internal.b;
import androidx.compose.runtime.o;
import androidx.compose.runtime.s;
import androidx.compose.ui.graphics.x1;
import androidx.compose.ui.text.input.Y;
import androidx.compose.ui.text.k0;
import androidx.compose.ui.w;
import java.util.List;
import kotlin.L;

public final class h implements p {
    public final w b;
    public final w c;
    public final int d;
    public final W e;
    public final List f;
    public final l g;
    public final boolean h;
    public final k0 i;
    public final D j;
    public final B k;
    public final l l;
    public final a2 m;
    public final D0 n;
    public final p o;
    public final Y p;

    public h(w w0, w w1, int v, W w2, List list0, l l0, boolean z, k0 k00, D d0, B b0, l l1, a2 a20, D0 d00, p p0, Y y0) {
        super();
        this.b = w0;
        this.c = w1;
        this.d = v;
        this.e = w2;
        this.f = list0;
        this.g = l0;
        this.h = z;
        this.i = k00;
        this.j = d0;
        this.k = b0;
        this.l = l1;
        this.m = a20;
        this.n = d00;
        this.o = p0;
        this.p = y0;
    }

    @Override  // U7.p
    public final Object invoke(Object object0, Object object1) {
        if((((int)(((Integer)object1))) & 3) == 2 && ((s)(((o)object0))).getSkipping()) {
            ((s)(((o)object0))).skipToGroupEnd();
            return L.INSTANCE;
        }
        w w0 = this.b.then(this.c);
        Object object2 = this.m.getValue();
        int v = this.d;
        W w1 = this.e;
        x1 x10 = new x1(w1.getHandleColor-0d7_KjU(), null);
        List list0 = this.f;
        boolean z = ((s)(((o)object0))).changedInstance(list0);
        l l0 = this.g;
        boolean z1 = ((s)(((o)object0))).changed(l0);
        boolean z2 = this.h;
        boolean z3 = ((s)(((o)object0))).changed(z2);
        boolean z4 = ((s)(((o)object0))).changed(w1);
        Object object3 = ((s)(((o)object0))).rememberedValue();
        if((z | z1 | z3 | z4) != 0 || object3 == o.Companion.getEmpty()) {
            object3 = new d(list0, l0, z2, w1);
            ((s)(((o)object0))).updateRememberedValue(object3);
        }
        l l1 = this.l;
        boolean z5 = ((s)(((o)object0))).changed(l1);
        Object object4 = ((s)(((o)object0))).rememberedValue();
        if(z5 || object4 == o.Companion.getEmpty()) {
            object4 = new e(l1, this.n, 0);
            ((s)(((o)object0))).updateRememberedValue(object4);
        }
        a a0 = b.rememberComposableLambda(0x736F0714, true, new v(this.i, 6, this.o, this.p), ((s)(((o)object0))), 54);
        BasicTextFieldKt.BasicTextField(((Y)object2), ((l)object3), w0, false, false, this.i, this.j, this.k, v == 1, v, 0, null, ((l)object4), null, x10, a0, ((s)(((o)object0))), 0, 0x30000, 0x2C18);
        return L.INSTANCE;
    }
}

