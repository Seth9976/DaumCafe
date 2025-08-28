package androidx.compose.ui.graphics;

import androidx.compose.runtime.o;
import androidx.compose.runtime.s;
import androidx.compose.ui.graphics.layer.GraphicsLayer;
import androidx.compose.ui.platform.CompositionLocalsKt;

public abstract class y0 {
    public static final float DefaultCameraDistance = 8.0f;
    public static final long a;

    static {
        y0.a = b0.Companion.getBlack-0d7_KjU();
    }

    public static final x0 GraphicsLayerScope() {
        return new q1();
    }

    public static final long getDefaultShadowColor() {
        return y0.a;
    }

    public static final GraphicsLayer rememberGraphicsLayer(o o0, int v) {
        u0 u00 = (u0)((s)o0).consume(CompositionLocalsKt.getLocalGraphicsContext());
        Object object0 = ((s)o0).rememberedValue();
        if(object0 == o.Companion.getEmpty()) {
            object0 = new v0(u00);
            ((s)o0).updateRememberedValue(object0);
        }
        return ((v0)object0).getGraphicsLayer();
    }
}

