package b0;

import android.graphics.Canvas;
import android.graphics.Path;
import android.graphics.RectF;
import androidx.core.view.N1;

public final class i {
    public static final i INSTANCE;

    static {
        i.INSTANCE = new i();  // 初始化器: Ljava/lang/Object;-><init>()V
    }

    public final boolean quickReject(Canvas canvas0, float f, float f1, float f2, float f3) {
        return N1.t(canvas0, f, f1, f2, f3);
    }

    public final boolean quickReject(Canvas canvas0, Path path0) {
        return N1.u(canvas0, path0);
    }

    public final boolean quickReject(Canvas canvas0, RectF rectF0) {
        return N1.v(canvas0, rectF0);
    }
}

