package cd;

import U7.l;
import g0.e;
import g0.u;
import g0.v;
import kotlin.jvm.internal.A;
import net.daum.android.cafe.v5.presentation.screen.composable.util.a;

public final class s implements l {
    public final float b;
    public final float c;

    public s(float f, float f1) {
        super();
        this.b = f;
        this.c = f1;
    }

    @Override  // U7.l
    public final Object invoke(Object object0) {
        A.checkNotNullParameter(((e)object0), "$this$offset");
        return u.box-impl(v.IntOffset(0, -a.animateIntOffset(this.b, this.c)));
    }
}

