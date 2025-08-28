package androidx.compose.ui.draw;

import androidx.compose.ui.g;
import androidx.compose.ui.graphics.d0;
import androidx.compose.ui.graphics.painter.Painter;
import androidx.compose.ui.layout.B;
import androidx.compose.ui.w;

public abstract class m {
    public static final w paint(w w0, Painter painter0, boolean z, g g0, B b0, float f, d0 d00) {
        return w0.then(new PainterElement(painter0, z, g0, b0, f, d00));
    }

    public static w paint$default(w w0, Painter painter0, boolean z, g g0, B b0, float f, d0 d00, int v, Object object0) {
        if((v & 2) != 0) {
            z = true;
        }
        if((v & 4) != 0) {
            g0 = g.Companion.getCenter();
        }
        if((v & 8) != 0) {
            b0 = B.Companion.getInside();
        }
        if((v & 16) != 0) {
            f = 1.0f;
        }
        if((v & 0x20) != 0) {
            d00 = null;
        }
        return m.paint(w0, painter0, z, g0, b0, f, d00);
    }
}

