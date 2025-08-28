package c7;

import android.graphics.drawable.Drawable.Callback;
import android.graphics.drawable.Drawable;

public final class a implements Drawable.Callback {
    public final g b;

    public a(g g0) {
        super();
        this.b = g0;
    }

    @Override  // android.graphics.drawable.Drawable$Callback
    public void invalidateDrawable(Drawable drawable0) {
        this.b.invalidateSelf();
    }

    @Override  // android.graphics.drawable.Drawable$Callback
    public void scheduleDrawable(Drawable drawable0, Runnable runnable0, long v) {
        this.b.scheduleSelf(runnable0, v);
    }

    @Override  // android.graphics.drawable.Drawable$Callback
    public void unscheduleDrawable(Drawable drawable0, Runnable runnable0) {
        this.b.unscheduleSelf(runnable0);
    }
}

