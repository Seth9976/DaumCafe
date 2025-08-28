package E;

import androidx.compose.ui.graphics.B1;
import androidx.compose.ui.graphics.D1;
import androidx.compose.ui.graphics.b0;
import androidx.compose.ui.graphics.vector.K;
import androidx.compose.ui.graphics.vector.d;
import androidx.compose.ui.graphics.vector.f;
import androidx.compose.ui.graphics.vector.h;
import androidx.compose.ui.graphics.x1;
import kotlin.jvm.internal.A;

public abstract class a {
    public static f a;

    public static final f getKeyboardArrowLeft(D.a a0) {
        f f0 = a.a;
        if(f0 != null) {
            A.checkNotNull(f0);
            return f0;
        }
        d d0 = new d("AutoMirrored.Filled.KeyboardArrowLeft", 24.0f, 24.0f, 24.0f, 24.0f, 0L, 0, true, 0x60, null);
        x1 x10 = new x1(b0.Companion.getBlack-0d7_KjU(), null);
        int v = B1.Companion.getButt-KaPHkGw();
        int v1 = D1.Companion.getBevel-LxFBmk8();
        h h0 = new h();
        h0.moveTo(15.41f, 16.59f);
        h0.lineTo(10.83f, 12.0f);
        h0.lineToRelative(4.58f, -4.59f);
        h0.lineTo(14.0f, 6.0f);
        h0.lineToRelative(-6.0f, 6.0f);
        h0.lineToRelative(6.0f, 6.0f);
        h0.lineToRelative(1.41f, -1.41f);
        h0.close();
        f f1 = d.addPath-oIyEayM$default(d0, h0.getNodes(), K.getDefaultFillType(), "", x10, 1.0f, null, 1.0f, 1.0f, v, v1, 1.0f, 0.0f, 0.0f, 0.0f, 0x3800, null).build();
        a.a = f1;
        A.checkNotNull(f1);
        return f1;
    }
}

