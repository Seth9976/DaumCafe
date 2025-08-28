package net.daum.android.cafe.v5.presentation.screen.composable.common;

import O.i;
import O.r;
import O.s;
import U7.l;
import androidx.compose.ui.graphics.drawscope.DrawScope;
import androidx.compose.ui.graphics.drawscope.f;
import androidx.compose.ui.node.Y;
import kotlin.L;
import kotlin.jvm.internal.A;

public final class i0 implements l {
    public final long b;
    public final long c;
    public final float d;

    public i0(long v, long v1, float f) {
        super();
        this.b = v;
        this.c = v1;
        this.d = f;
    }

    @Override  // U7.l
    public final Object invoke(Object object0) {
        A.checkNotNullParameter(((f)object0), "$this$drawWithContent");
        float f = r.getWidth-impl(((Y)(((f)object0))).getSize-NH-jbRc());
        ((Y)(((f)object0))).drawContent();
        DrawScope.drawOval-n-J9OG0$default(((Y)(((f)object0))), this.b, i.copy-dBAh8RU$default(this.c, f - (i.getX-impl(this.c) + this.d), 0.0f, 2, null), s.Size(this.d, this.d), 0.0f, null, null, 0, 120, null);
        return L.INSTANCE;
    }
}

