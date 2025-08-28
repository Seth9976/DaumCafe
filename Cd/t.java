package cd;

import U7.l;
import androidx.compose.ui.graphics.q1;
import androidx.compose.ui.graphics.x0;
import kotlin.L;
import kotlin.jvm.internal.A;
import net.daum.android.cafe.v5.presentation.screen.composable.util.a;

public final class t implements l {
    public final int b;
    public final float c;

    public t(float f, int v) {
        this.b = v;
        this.c = f;
        super();
    }

    @Override  // U7.l
    public final Object invoke(Object object0) {
        if(this.b != 0) {
            A.checkNotNullParameter(((x0)object0), "$this$graphicsLayer");
            ((q1)(((x0)object0))).setAlpha(a.animateFadeIn$default(this.c, 0.0f, 0.5f, 0.0f, 5, null));
            return L.INSTANCE;
        }
        A.checkNotNullParameter(((x0)object0), "$this$graphicsLayer");
        ((q1)(((x0)object0))).setAlpha(a.animateFadeOut$default(this.c, 0.0f, 0.5f, 1, null));
        return L.INSTANCE;
    }
}

