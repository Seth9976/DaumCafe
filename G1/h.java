package g1;

import android.graphics.PointF;
import androidx.graphics.path.PathSegment.Type;

public abstract class h {
    public static final g a;
    public static final g b;

    static {
        h.a = new g(PathSegment.Type.Done, new PointF[0], 0.0f);
        h.b = new g(PathSegment.Type.Close, new PointF[0], 0.0f);
    }

    public static final g getCloseSegment() {
        return h.b;
    }

    public static final g getDoneSegment() {
        return h.a;
    }
}

