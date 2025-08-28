package ud;

import androidx.compose.runtime.o;
import androidx.compose.runtime.s;
import androidx.compose.ui.platform.CompositionLocalsKt;
import g0.E;
import g0.F;
import g0.e;

public abstract class f {
    public static final long nonScaledSp(int v, o o0, int v1) {
        return F.getSp(((float)v) / ((e)((s)o0).consume(CompositionLocalsKt.getLocalDensity())).getFontScale());
    }

    public static final long nonScaledSp-o2QH7mI(long v, o o0, int v1) {
        return F.getSp(E.getValue-impl(v) / ((e)((s)o0).consume(CompositionLocalsKt.getLocalDensity())).getFontScale());
    }
}

