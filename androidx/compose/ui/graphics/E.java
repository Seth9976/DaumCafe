package androidx.compose.ui.graphics;

import android.graphics.Canvas;
import kotlin.jvm.internal.A;

public abstract class e {
    public static final Canvas a;

    static {
        e.a = new Canvas();
    }

    public static final T ActualCanvas(A0 a00) {
        T t0 = new d();
        ((d)t0).setInternalCanvas(new Canvas(m.asAndroidBitmap(a00)));
        return t0;
    }

    public static final T Canvas(Canvas canvas0) {
        T t0 = new d();
        ((d)t0).setInternalCanvas(canvas0);
        return t0;
    }

    public static final Canvas access$getEmptyCanvas$p() {
        return e.a;
    }

    public static final Canvas getNativeCanvas(T t0) {
        A.checkNotNull(t0, "null cannot be cast to non-null type androidx.compose.ui.graphics.AndroidCanvas");
        return ((d)t0).getInternalCanvas();
    }
}

