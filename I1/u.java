package I1;

import android.content.res.ColorStateList;
import android.content.res.Resources;
import android.graphics.Bitmap.Config;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.ColorFilter;
import android.graphics.Paint;
import android.graphics.PorterDuff.Mode;
import android.graphics.Rect;
import android.graphics.drawable.Drawable.ConstantState;
import android.graphics.drawable.Drawable;

public final class u extends Drawable.ConstantState {
    public int a;
    public t b;
    public ColorStateList c;
    public PorterDuff.Mode d;
    public boolean e;
    public Bitmap f;
    public ColorStateList g;
    public PorterDuff.Mode h;
    public int i;
    public boolean j;
    public boolean k;
    public Paint l;

    public u() {
        super();
        this.c = null;
        this.d = w.k;
        this.b = new t();
    }

    public u(u u0) {
        super();
        this.c = null;
        this.d = w.k;
        if(u0 != null) {
            this.a = u0.a;
            t t0 = new t(u0.b);
            this.b = t0;
            if(u0.b.e != null) {
                t0.e = new Paint(u0.b.e);
            }
            if(u0.b.d != null) {
                t t1 = this.b;
                t1.d = new Paint(u0.b.d);
            }
            this.c = u0.c;
            this.d = u0.d;
            this.e = u0.e;
        }
    }

    public boolean canReuseBitmap(int v, int v1) {
        return v == this.f.getWidth() && v1 == this.f.getHeight();
    }

    public boolean canReuseCache() {
        return !this.k && this.g == this.c && this.h == this.d && this.j == this.e && this.i == this.b.getRootAlpha();
    }

    public void createCachedBitmapIfNeeded(int v, int v1) {
        if(this.f == null || !this.canReuseBitmap(v, v1)) {
            this.f = Bitmap.createBitmap(v, v1, Bitmap.Config.ARGB_8888);
            this.k = true;
        }
    }

    public void drawCachedBitmapWithRootAlpha(Canvas canvas0, ColorFilter colorFilter0, Rect rect0) {
        Paint paint0 = this.getPaint(colorFilter0);
        canvas0.drawBitmap(this.f, null, rect0, paint0);
    }

    @Override  // android.graphics.drawable.Drawable$ConstantState
    public int getChangingConfigurations() {
        return this.a;
    }

    public Paint getPaint(ColorFilter colorFilter0) {
        if(!this.hasTranslucentRoot() && colorFilter0 == null) {
            return null;
        }
        if(this.l == null) {
            Paint paint0 = new Paint();
            this.l = paint0;
            paint0.setFilterBitmap(true);
        }
        this.l.setAlpha(this.b.getRootAlpha());
        this.l.setColorFilter(colorFilter0);
        return this.l;
    }

    public boolean hasTranslucentRoot() {
        return this.b.getRootAlpha() < 0xFF;
    }

    public boolean isStateful() {
        return this.b.isStateful();
    }

    @Override  // android.graphics.drawable.Drawable$ConstantState
    public Drawable newDrawable() {
        return new w(this);
    }

    @Override  // android.graphics.drawable.Drawable$ConstantState
    public Drawable newDrawable(Resources resources0) {
        return new w(this);
    }

    public boolean onStateChanged(int[] arr_v) {
        boolean z = this.b.onStateChanged(arr_v);
        this.k |= z;
        return z;
    }

    public void updateCacheStates() {
        this.g = this.c;
        this.h = this.d;
        this.i = this.b.getRootAlpha();
        this.j = this.e;
        this.k = false;
    }

    public void updateCachedBitmap(int v, int v1) {
        this.f.eraseColor(0);
        Canvas canvas0 = new Canvas(this.f);
        this.b.draw(canvas0, v, v1, null);
    }
}

