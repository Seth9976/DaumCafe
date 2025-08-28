package androidx.compose.ui.graphics;

import android.graphics.ColorSpace.Rgb;
import android.graphics.ColorSpace;
import androidx.compose.ui.graphics.colorspace.q;

public final class k0 implements q {
    public final int b;
    public final ColorSpace c;

    public k0(ColorSpace colorSpace0, int v) {
        this.b = v;
        this.c = colorSpace0;
        super();
    }

    @Override  // androidx.compose.ui.graphics.colorspace.q
    public final double invoke(double f) {
        return this.b == 0 ? ((ColorSpace.Rgb)this.c).getOetf().applyAsDouble(f) : ((ColorSpace.Rgb)this.c).getEotf().applyAsDouble(f);
    }
}

