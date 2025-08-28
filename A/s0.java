package a;

import U7.l;
import androidx.compose.animation.core.U;
import androidx.compose.ui.graphics.b0;
import androidx.compose.ui.graphics.e0;
import kotlin.L;
import kotlin.jvm.internal.A;
import kotlin.jvm.internal.Lambda;

public final class s0 extends Lambda implements l {
    public static final s0 a;

    static {
        s0.a = new s0();
    }

    public s0() {
        super(1);
    }

    @Override  // U7.l
    public final Object invoke(Object object0) {
        A.checkNotNullParameter(((U)object0), "$this$keyframes");
        ((U)object0).setDurationMillis(1200);
        ((U)object0).at(b0.box-impl(b0.Companion.getBlack-0d7_KjU()), 0);
        ((U)object0).at(b0.box-impl(e0.Color(0xFF666666L)), 600);
        ((U)object0).at(b0.box-impl(b0.Companion.getBlack-0d7_KjU()), 1200);
        return L.INSTANCE;
    }
}

