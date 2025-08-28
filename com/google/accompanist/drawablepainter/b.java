package com.google.accompanist.drawablepainter;

import android.graphics.drawable.Drawable.Callback;
import android.graphics.drawable.Drawable;
import kotlin.jvm.internal.A;

public final class b implements Drawable.Callback {
    public final DrawablePainter b;

    public b(DrawablePainter drawablePainter0) {
        super();
        this.b = drawablePainter0;
    }

    @Override  // android.graphics.drawable.Drawable$Callback
    public void invalidateDrawable(Drawable drawable0) {
        A.checkNotNullParameter(drawable0, "d");
        int v = DrawablePainter.access$getDrawInvalidateTick(this.b);
        DrawablePainter.access$setDrawInvalidateTick(this.b, v + 1);
        long v1 = c.access$getIntrinsicSize(this.b.getDrawable());
        DrawablePainter.access$setDrawableIntrinsicSize-uvyYCjk(this.b, v1);
    }

    @Override  // android.graphics.drawable.Drawable$Callback
    public void scheduleDrawable(Drawable drawable0, Runnable runnable0, long v) {
        A.checkNotNullParameter(drawable0, "d");
        A.checkNotNullParameter(runnable0, "what");
        c.access$getMAIN_HANDLER().postAtTime(runnable0, v);
    }

    @Override  // android.graphics.drawable.Drawable$Callback
    public void unscheduleDrawable(Drawable drawable0, Runnable runnable0) {
        A.checkNotNullParameter(drawable0, "d");
        A.checkNotNullParameter(runnable0, "what");
        c.access$getMAIN_HANDLER().removeCallbacks(runnable0);
    }
}

