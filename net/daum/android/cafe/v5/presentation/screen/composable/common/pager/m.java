package net.daum.android.cafe.v5.presentation.screen.composable.common.pager;

import O.j;
import O.r;
import U7.a;
import U7.l;
import Z7.B;
import androidx.compose.ui.graphics.drawscope.DrawScope;
import java.util.Iterator;
import kotlin.L;
import kotlin.collections.A0;
import kotlin.collections.h0;
import kotlin.jvm.internal.A;

public final class m implements l {
    public final a b;
    public final float c;
    public final float d;
    public final float e;
    public final int f;
    public final long g;

    public m(a a0, float f, float f1, float f2, int v, long v1) {
        super();
        this.b = a0;
        this.c = f;
        this.d = f1;
        this.e = f2;
        this.f = v;
        this.g = v1;
    }

    @Override  // U7.l
    public final Object invoke(Object object0) {
        A.checkNotNullParameter(((DrawScope)object0), "$this$drawBehind");
        int v = (int)((Number)this.b.invoke()).floatValue();
        float f = ((DrawScope)object0).toPx-0680j_4(this.c);
        float f1 = ((DrawScope)object0).toPx-0680j_4(this.d);
        float f2 = ((DrawScope)object0).toPx-0680j_4(this.e);
        float f3 = f1 / 2.0f;
        Iterator iterator0 = B.until(0, this.f).iterator();
        for(int v1 = 0; iterator0.hasNext(); ++v1) {
            ((A0)iterator0).nextInt();
            if(v1 < 0) {
                h0.throwIndexOverflow();
            }
            long v2 = j.Offset(f3, r.getHeight-impl(((DrawScope)object0).getSize-NH-jbRc()) / 2.0f);
            DrawScope.drawCircle-VaOC9Bg$default(((DrawScope)object0), this.g, f1 / 2.0f, v2, 0.0f, null, null, 0, 120, null);
            f3 = f3 + (v == v1 ? f : f1) + f2;
        }
        return L.INSTANCE;
    }
}

