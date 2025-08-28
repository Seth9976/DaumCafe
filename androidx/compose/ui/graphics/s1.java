package androidx.compose.ui.graphics;

import android.graphics.Shader;
import java.util.List;

public abstract class s1 {
    public static final Shader ImageShader-F49vj9s(A0 a00, int v, int v1) {
        return C.ActualImageShader-F49vj9s(a00, v, v1);
    }

    public static Shader ImageShader-F49vj9s$default(A0 a00, int v, int v1, int v2, Object object0) {
        if((v2 & 2) != 0) {
            v = G1.Companion.getClamp-3opZhB0();
        }
        if((v2 & 4) != 0) {
            v1 = G1.Companion.getClamp-3opZhB0();
        }
        return s1.ImageShader-F49vj9s(a00, v, v1);
    }

    public static final Shader LinearGradientShader-VjE6UOU(long v, long v1, List list0, List list1, int v2) {
        return C.ActualLinearGradientShader-VjE6UOU(v, v1, list0, list1, v2);
    }

    public static Shader LinearGradientShader-VjE6UOU$default(long v, long v1, List list0, List list1, int v2, int v3, Object object0) {
        if((v3 & 8) != 0) {
            list1 = null;
        }
        if((v3 & 16) != 0) {
            v2 = G1.Companion.getClamp-3opZhB0();
        }
        return s1.LinearGradientShader-VjE6UOU(v, v1, list0, list1, v2);
    }

    public static final Shader RadialGradientShader-8uybcMk(long v, float f, List list0, List list1, int v1) {
        return C.ActualRadialGradientShader-8uybcMk(v, f, list0, list1, v1);
    }

    public static Shader RadialGradientShader-8uybcMk$default(long v, float f, List list0, List list1, int v1, int v2, Object object0) {
        if((v2 & 8) != 0) {
            list1 = null;
        }
        if((v2 & 16) != 0) {
            v1 = G1.Companion.getClamp-3opZhB0();
        }
        return s1.RadialGradientShader-8uybcMk(v, f, list0, list1, v1);
    }

    public static final Shader SweepGradientShader-9KIMszo(long v, List list0, List list1) {
        return C.ActualSweepGradientShader-9KIMszo(v, list0, list1);
    }

    public static Shader SweepGradientShader-9KIMszo$default(long v, List list0, List list1, int v1, Object object0) {
        if((v1 & 4) != 0) {
            list1 = null;
        }
        return s1.SweepGradientShader-9KIMszo(v, list0, list1);
    }
}

