package F;

import androidx.compose.ui.graphics.B1;
import androidx.compose.ui.graphics.D1;
import androidx.compose.ui.graphics.b0;
import androidx.compose.ui.graphics.vector.K;
import androidx.compose.ui.graphics.vector.d;
import androidx.compose.ui.graphics.vector.f;
import androidx.compose.ui.graphics.vector.h;
import androidx.compose.ui.graphics.x1;
import kotlin.jvm.internal.A;

public abstract class b {
    public static f a;

    public static final f getCheck(D.b b0) {
        f f0 = b.a;
        if(f0 != null) {
            A.checkNotNull(f0);
            return f0;
        }
        d d0 = new d("Filled.Check", 24.0f, 24.0f, 24.0f, 24.0f, 0L, 0, false, 0x60, null);
        x1 x10 = new x1(b0.Companion.getBlack-0d7_KjU(), null);
        int v = B1.Companion.getButt-KaPHkGw();
        int v1 = D1.Companion.getBevel-LxFBmk8();
        h h0 = new h();
        h0.moveTo(9.0f, 16.17f);
        h0.lineTo(4.83f, 12.0f);
        h0.lineToRelative(-1.42f, 1.41f);
        h0.lineTo(9.0f, 19.0f);
        h0.lineTo(21.0f, 7.0f);
        h0.lineToRelative(-1.41f, -1.41f);
        h0.close();
        f f1 = d.addPath-oIyEayM$default(d0, h0.getNodes(), K.getDefaultFillType(), "", x10, 1.0f, null, 1.0f, 1.0f, v, v1, 1.0f, 0.0f, 0.0f, 0.0f, 0x3800, null).build();
        b.a = f1;
        A.checkNotNull(f1);
        return f1;
    }
}

