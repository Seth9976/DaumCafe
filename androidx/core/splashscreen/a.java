package androidx.core.splashscreen;

import android.graphics.Canvas;
import android.graphics.ColorFilter;
import android.graphics.Path.Direction;
import android.graphics.Path;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import kotlin.jvm.internal.A;

public final class a extends Drawable {
    public final Drawable a;
    public final Path b;

    public a(Drawable drawable0, float f) {
        A.checkNotNullParameter(drawable0, "drawable");
        super();
        this.a = drawable0;
        Path path0 = new Path();
        path0.addCircle(0.0f, 0.0f, f / 2.0f, Path.Direction.CW);
        this.b = path0;
    }

    @Override  // android.graphics.drawable.Drawable
    public void draw(Canvas canvas0) {
        A.checkNotNullParameter(canvas0, "canvas");
        canvas0.clipPath(this.b);
        this.a.draw(canvas0);
    }

    @Override  // android.graphics.drawable.Drawable
    public int getOpacity() {
        return this.a.getOpacity();
    }

    @Override  // android.graphics.drawable.Drawable
    public final void onBoundsChange(Rect rect0) {
        A.checkNotNullParameter(rect0, "bounds");
        super.onBoundsChange(rect0);
        this.a.setBounds(rect0);
        float f = rect0.exactCenterX();
        float f1 = rect0.exactCenterY();
        this.b.offset(f, f1);
    }

    @Override  // android.graphics.drawable.Drawable
    public void setAlpha(int v) {
        this.a.setAlpha(v);
    }

    @Override  // android.graphics.drawable.Drawable
    public void setColorFilter(ColorFilter colorFilter0) {
        this.a.setColorFilter(colorFilter0);
    }
}

