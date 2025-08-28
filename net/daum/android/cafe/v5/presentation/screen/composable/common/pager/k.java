package net.daum.android.cafe.v5.presentation.screen.composable.common.pager;

import O.c;
import O.o;
import O.p;
import O.r;
import U7.a;
import U7.l;
import Z7.B;
import androidx.compose.ui.graphics.U0;
import androidx.compose.ui.graphics.drawscope.DrawScope;
import kotlin.L;
import kotlin.jvm.internal.A;

public final class k implements l {
    public final float b;
    public final float c;
    public final a d;
    public final long e;

    public k(float f, float f1, a a0, long v) {
        super();
        this.b = f;
        this.c = f1;
        this.d = a0;
        this.e = v;
    }

    @Override  // U7.l
    public final Object invoke(Object object0) {
        A.checkNotNullParameter(((DrawScope)object0), "$this$drawBehind");
        float f = ((DrawScope)object0).toPx-0680j_4(this.b + this.c);
        float f1 = ((Number)this.d.invoke()).floatValue();
        float f2 = f1 % 1.0f * 2.0f;
        float f3 = ((float)(((int)f1))) * f;
        o o0 = p.RoundRect-gG7oq9Y(B.coerceAtLeast(0.0f, f2 - 1.0f) * f + f3, 0.0f, B.coerceAtMost(1.0f, f2) * f + (r.getWidth-impl(((DrawScope)object0).getSize-NH-jbRc()) + f3), r.getHeight-impl(((DrawScope)object0).getSize-NH-jbRc()), c.CornerRadius$default(50.0f, 0.0f, 2, null));
        U0 u00 = androidx.compose.ui.graphics.B.Path();
        U0.addRoundRect$default(u00, o0, null, 2, null);
        DrawScope.drawPath-LG529CI$default(((DrawScope)object0), u00, this.e, 0.0f, null, null, 0, 60, null);
        return L.INSTANCE;
    }
}

