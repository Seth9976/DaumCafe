package t2;

import android.graphics.Canvas;
import android.graphics.Matrix;
import android.graphics.RectF;

public final class h extends c {
    @Override  // t2.c
    public final void drawLayer(Canvas canvas0, Matrix matrix0, int v) {
    }

    @Override  // t2.c
    public void getBounds(RectF rectF0, Matrix matrix0, boolean z) {
        super.getBounds(rectF0, matrix0, z);
        rectF0.set(0.0f, 0.0f, 0.0f, 0.0f);
    }
}

