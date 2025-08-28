package f2;

import Z7.B;
import android.graphics.Bitmap.Config;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.ColorFilter;
import android.graphics.Movie;
import android.graphics.Paint;
import android.graphics.Picture;
import android.graphics.PorterDuff.Mode;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.os.SystemClock;
import coil.decode.h;
import coil.size.Scale;
import coil.transform.PixelOpacity;
import coil.util.j;
import java.util.ArrayList;
import k2.a;
import kotlin.f;
import kotlin.jvm.internal.A;
import kotlin.jvm.internal.s;

public final class d extends Drawable implements I1.d {
    public static final c Companion = null;
    public static final int REPEAT_INFINITE = -1;
    public final Movie b;
    public final Bitmap.Config c;
    public final Scale d;
    public final Paint e;
    public final ArrayList f;
    public final Rect g;
    public final Rect h;
    public Canvas i;
    public Bitmap j;
    public float k;
    public float l;
    public float m;
    public float n;
    public boolean o;
    public long p;
    public long q;
    public int r;
    public Picture s;
    public PixelOpacity t;
    public boolean u;

    static {
        d.Companion = new c(null);
    }

    public d(Movie movie0) {
        this(movie0, null, null, 6, null);
    }

    public d(Movie movie0, Bitmap.Config bitmap$Config0) {
        this(movie0, bitmap$Config0, null, 4, null);
    }

    public d(Movie movie0, Bitmap.Config bitmap$Config0, Scale scale0) {
        super();
        this.b = movie0;
        this.c = bitmap$Config0;
        this.d = scale0;
        this.e = new Paint(3);
        this.f = new ArrayList();
        this.g = new Rect();
        this.h = new Rect();
        this.k = 1.0f;
        this.l = 1.0f;
        this.r = -1;
        this.t = PixelOpacity.UNCHANGED;
        if(j.isHardware(bitmap$Config0)) {
            throw new IllegalArgumentException("Bitmap config must not be hardware.");
        }
    }

    public d(Movie movie0, Bitmap.Config bitmap$Config0, Scale scale0, int v, s s0) {
        if((v & 2) != 0) {
            bitmap$Config0 = Bitmap.Config.ARGB_8888;
        }
        if((v & 4) != 0) {
            scale0 = Scale.FIT;
        }
        this(movie0, bitmap$Config0, scale0);
    }

    public final void a(Canvas canvas0) {
        Paint paint0;
        Canvas canvas1 = this.i;
        Bitmap bitmap0 = this.j;
        if(canvas1 != null && bitmap0 != null) {
            canvas1.drawColor(0, PorterDuff.Mode.CLEAR);
            int v = canvas1.save();
            try {
                canvas1.scale(this.k, this.k);
                paint0 = this.e;
                this.b.draw(canvas1, 0.0f, 0.0f, paint0);
                Picture picture0 = this.s;
                if(picture0 != null) {
                    picture0.draw(canvas1);
                }
            }
            catch(Throwable throwable0) {
                canvas1.restoreToCount(v);
                throw throwable0;
            }
            canvas1.restoreToCount(v);
            int v1 = canvas0.save();
            try {
                canvas0.translate(this.m, this.n);
                canvas0.scale(this.l, this.l);
                canvas0.drawBitmap(bitmap0, 0.0f, 0.0f, paint0);
            }
            catch(Throwable throwable1) {
                canvas0.restoreToCount(v1);
                throw throwable1;
            }
            canvas0.restoreToCount(v1);
        }
    }

    public final void b(Rect rect0) {
        Rect rect1 = this.g;
        if(A.areEqual(rect1, rect0)) {
            return;
        }
        rect1.set(rect0);
        int v = rect0.width();
        int v1 = rect0.height();
        int v2 = this.b.width();
        int v3 = this.b.height();
        if(v2 > 0 && v3 > 0) {
            Scale scale0 = this.d;
            double f = h.computeSizeMultiplier(v2, v3, v, v1, scale0);
            if(!this.u) {
                f = B.coerceAtMost(f, 1.0);
            }
            this.k = (float)f;
            int v4 = (int)(((float)v2) * ((float)f));
            int v5 = (int)(((float)f) * ((float)v3));
            Bitmap bitmap0 = Bitmap.createBitmap(v4, v5, this.c);
            Bitmap bitmap1 = this.j;
            if(bitmap1 != null) {
                bitmap1.recycle();
            }
            this.j = bitmap0;
            this.i = new Canvas(bitmap0);
            if(this.u) {
                this.l = 1.0f;
                this.m = 0.0f;
                this.n = 0.0f;
                return;
            }
            float f1 = (float)h.computeSizeMultiplier(v4, v5, v, v1, scale0);
            this.l = f1;
            this.m = (((float)v) - ((float)v4) * f1) / 2.0f + ((float)rect0.left);
            this.n = (((float)v1) - f1 * ((float)v5)) / 2.0f + ((float)rect0.top);
        }
    }

    @Override  // I1.d
    public void clearAnimationCallbacks() {
        this.f.clear();
    }

    @Override  // android.graphics.drawable.Drawable
    public void draw(Canvas canvas0) {
        boolean z;
        Movie movie0 = this.b;
        int v = movie0.duration();
        if(v == 0) {
            v = 0;
            z = false;
        }
        else {
            if(this.o) {
                this.q = SystemClock.uptimeMillis();
            }
            int v1 = (int)(this.q - this.p);
            int v2 = v1 / v;
            z = this.r == -1 || v2 <= this.r;
            if(z) {
                v = v1 - v2 * v;
            }
        }
        movie0.setTime(v);
        if(this.u) {
            int v3 = canvas0.getWidth();
            int v4 = canvas0.getHeight();
            this.h.set(0, 0, v3, v4);
            this.b(this.h);
            int v5 = canvas0.save();
            try {
                float f = 1.0f / this.k;
                canvas0.scale(f, f);
                this.a(canvas0);
            }
            catch(Throwable throwable0) {
                canvas0.restoreToCount(v5);
                throw throwable0;
            }
            canvas0.restoreToCount(v5);
        }
        else {
            this.b(this.getBounds());
            this.a(canvas0);
        }
        if(this.o && z) {
            this.invalidateSelf();
            return;
        }
        this.stop();
    }

    public final a getAnimatedTransformation() {
        return null;
    }

    public final Bitmap.Config getConfig() {
        return this.c;
    }

    @Override  // android.graphics.drawable.Drawable
    public int getIntrinsicHeight() {
        return this.b.height();
    }

    @Override  // android.graphics.drawable.Drawable
    public int getIntrinsicWidth() {
        return this.b.width();
    }

    // 去混淆评级： 低(20)
    @Override  // android.graphics.drawable.Drawable
    @f
    public int getOpacity() {
        return this.e.getAlpha() != 0xFF || this.t != PixelOpacity.OPAQUE && (this.t != PixelOpacity.UNCHANGED || !this.b.isOpaque()) ? -3 : -1;
    }

    public final int getRepeatCount() {
        return this.r;
    }

    public final Scale getScale() {
        return this.d;
    }

    @Override  // android.graphics.drawable.Animatable
    public boolean isRunning() {
        return this.o;
    }

    @Override  // I1.d
    public void registerAnimationCallback(I1.c c0) {
        this.f.add(c0);
    }

    @Override  // android.graphics.drawable.Drawable
    public void setAlpha(int v) {
        if(v < 0 || v >= 0x100) {
            throw new IllegalArgumentException(("Invalid alpha: " + v).toString());
        }
        this.e.setAlpha(v);
    }

    public final void setAnimatedTransformation(a a0) {
        if(a0 == null) {
        label_10:
            this.s = null;
            this.t = PixelOpacity.UNCHANGED;
            this.u = false;
        }
        else {
            Movie movie0 = this.b;
            if(movie0.width() > 0 && movie0.height() > 0) {
                Picture picture0 = new Picture();
                picture0.beginRecording(movie0.width(), movie0.height());
                this.t = a0.a();
                picture0.endRecording();
                this.s = picture0;
                this.u = true;
                this.invalidateSelf();
                return;
            }
            goto label_10;
        }
        this.invalidateSelf();
    }

    @Override  // android.graphics.drawable.Drawable
    public void setColorFilter(ColorFilter colorFilter0) {
        this.e.setColorFilter(colorFilter0);
    }

    public final void setRepeatCount(int v) {
        if(v < -1) {
            throw new IllegalArgumentException(("Invalid repeatCount: " + v).toString());
        }
        this.r = v;
    }

    @Override  // android.graphics.drawable.Animatable
    public void start() {
        if(this.o) {
            return;
        }
        this.o = true;
        this.p = SystemClock.uptimeMillis();
        ArrayList arrayList0 = this.f;
        int v = arrayList0.size();
        for(int v1 = 0; v1 < v; ++v1) {
            ((I1.c)arrayList0.get(v1)).onAnimationStart(this);
        }
        this.invalidateSelf();
    }

    @Override  // android.graphics.drawable.Animatable
    public void stop() {
        if(!this.o) {
            return;
        }
        this.o = false;
        ArrayList arrayList0 = this.f;
        int v1 = arrayList0.size();
        for(int v = 0; v < v1; ++v) {
            ((I1.c)arrayList0.get(v)).onAnimationEnd(this);
        }
    }

    @Override  // I1.d
    public boolean unregisterAnimationCallback(I1.c c0) {
        return this.f.remove(c0);
    }
}

