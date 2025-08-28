package net.daum.android.cafe.v5.presentation.screen.composable.util;

import O.j;
import U7.l;
import androidx.compose.animation.core.d;
import androidx.compose.foundation.r;
import androidx.compose.material3.W2;
import androidx.compose.ui.graphics.drawscope.DrawScope;
import kotlin.L;
import kotlin.jvm.internal.A;

public final class b implements l {
    public final int b;
    public final Object c;

    public b(Object object0, int v) {
        this.b = v;
        this.c = object0;
        super();
    }

    @Override  // U7.l
    public final Object invoke(Object object0) {
        switch(this.b) {
            case 0: {
                A.checkNotNullParameter(((DrawScope)object0), "$this$drawBehind");
                float f = ((DrawScope)object0).toPx-0680j_4(((r)this.c).getWidth-D9Ej5fM());
                float f1 = O.r.getHeight-impl(((DrawScope)object0).getSize-NH-jbRc()) - f / 2.0f;
                long v = j.Offset(O.r.getWidth-impl(((DrawScope)object0).getSize-NH-jbRc()), f1);
                DrawScope.drawLine-1RTmtNc$default(((DrawScope)object0), ((r)this.c).getBrush(), j.Offset(0.0f, f1), v, f, 0, null, 0.0f, null, 0, 0x1F0, null);
                return L.INSTANCE;
            }
            case 1: {
                A.checkNotNullParameter(((DrawScope)object0), "$this$drawBehind");
                float f2 = ((DrawScope)object0).toPx-0680j_4(((r)this.c).getWidth-D9Ej5fM());
                long v1 = j.Offset(O.r.getWidth-impl(((DrawScope)object0).getSize-NH-jbRc()), f2 / 2.0f);
                DrawScope.drawLine-1RTmtNc$default(((DrawScope)object0), ((r)this.c).getBrush(), j.Offset(0.0f, f2 / 2.0f), v1, f2, 0, null, 0.0f, null, 0, 0x1F0, null);
                return L.INSTANCE;
            }
            default: {
                return net.daum.android.cafe.v5.presentation.screen.composable.util.CafeScrollableState.scrollTop.1.invokeSuspend$lambda$1$lambda$0(((W2)this.c), ((d)object0));
            }
        }
    }
}

