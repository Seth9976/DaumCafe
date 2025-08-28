package androidx.compose.ui.graphics;

import O.l;
import android.graphics.Rect;
import android.graphics.RectF;
import g0.x;
import kotlin.f;

public abstract class k1 {
    @f
    public static final Rect toAndroidRect(l l0) {
        return new Rect(((int)l0.getLeft()), ((int)l0.getTop()), ((int)l0.getRight()), ((int)l0.getBottom()));
    }

    public static final Rect toAndroidRect(x x0) {
        return new Rect(x0.getLeft(), x0.getTop(), x0.getRight(), x0.getBottom());
    }

    public static final RectF toAndroidRectF(l l0) {
        return new RectF(l0.getLeft(), l0.getTop(), l0.getRight(), l0.getBottom());
    }

    public static final x toComposeIntRect(Rect rect0) {
        return new x(rect0.left, rect0.top, rect0.right, rect0.bottom);
    }

    public static final l toComposeRect(Rect rect0) {
        return new l(((float)rect0.left), ((float)rect0.top), ((float)rect0.right), ((float)rect0.bottom));
    }

    public static final l toComposeRect(RectF rectF0) {
        return new l(rectF0.left, rectF0.top, rectF0.right, rectF0.bottom);
    }
}

