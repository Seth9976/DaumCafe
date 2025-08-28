package a;

import U7.l;
import androidx.compose.animation.core.U;
import androidx.compose.animation.core.x;
import g0.j;
import kotlin.L;
import kotlin.jvm.internal.A;
import kotlin.jvm.internal.Lambda;

public final class r0 extends Lambda implements l {
    public static final r0 a;

    static {
        r0.a = new r0();
    }

    public r0() {
        super(1);
    }

    @Override  // U7.l
    public final Object invoke(Object object0) {
        A.checkNotNullParameter(((U)object0), "$this$keyframes");
        ((U)object0).setDurationMillis(1200);
        ((U)object0).with(((U)object0).at(j.box-impl(0.0f), 0), new x(0.1f, 0.1f, 0.2f, 1.0f));
        ((U)object0).with(((U)object0).at(j.box-impl(-8.0f), 600), new x(0.1f, 0.1f, 0.9f, 1.0f));
        ((U)object0).at(j.box-impl(0.0f), 1200);
        return L.INSTANCE;
    }
}

