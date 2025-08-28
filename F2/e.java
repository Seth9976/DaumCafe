package f2;

import W7.d;
import android.content.res.ColorStateList;
import android.graphics.BlendMode;
import android.graphics.Canvas;
import android.graphics.ColorFilter;
import android.graphics.PorterDuff.Mode;
import android.graphics.Rect;
import android.graphics.drawable.Animatable;
import android.graphics.drawable.Drawable.Callback;
import android.graphics.drawable.Drawable;
import coil.decode.h;
import coil.size.Scale;
import com.kakao.adfit.n.A;
import kotlin.f;
import kotlin.jvm.internal.s;

public final class e extends Drawable implements Animatable, Drawable.Callback {
    public final Drawable b;
    public final Scale c;
    public float d;
    public float e;
    public float f;

    public e(Drawable drawable0) {
        this(drawable0, null, 2, null);
    }

    public e(Drawable drawable0, Scale scale0) {
        super();
        this.b = drawable0;
        this.c = scale0;
        this.f = 1.0f;
        drawable0.setCallback(this);
    }

    public e(Drawable drawable0, Scale scale0, int v, s s0) {
        if((v & 2) != 0) {
            scale0 = Scale.FIT;
        }
        this(drawable0, scale0);
    }

    @Override  // android.graphics.drawable.Drawable
    public void draw(Canvas canvas0) {
        int v = canvas0.save();
        try {
            canvas0.translate(this.d, this.e);
            canvas0.scale(this.f, this.f);
            this.b.draw(canvas0);
        }
        catch(Throwable throwable0) {
            canvas0.restoreToCount(v);
            throw throwable0;
        }
        canvas0.restoreToCount(v);
    }

    @Override  // android.graphics.drawable.Drawable
    public int getAlpha() {
        return this.b.getAlpha();
    }

    public final Drawable getChild() {
        return this.b;
    }

    @Override  // android.graphics.drawable.Drawable
    public ColorFilter getColorFilter() {
        return this.b.getColorFilter();
    }

    @Override  // android.graphics.drawable.Drawable
    public int getIntrinsicHeight() {
        return this.b.getIntrinsicHeight();
    }

    @Override  // android.graphics.drawable.Drawable
    public int getIntrinsicWidth() {
        return this.b.getIntrinsicWidth();
    }

    @Override  // android.graphics.drawable.Drawable
    @f
    public int getOpacity() {
        return this.b.getOpacity();
    }

    public final Scale getScale() {
        return this.c;
    }

    @Override  // android.graphics.drawable.Drawable$Callback
    public void invalidateDrawable(Drawable drawable0) {
        this.invalidateSelf();
    }

    // 去混淆评级： 低(20)
    @Override  // android.graphics.drawable.Animatable
    public boolean isRunning() {
        return this.b instanceof Animatable && ((Animatable)this.b).isRunning();
    }

    @Override  // android.graphics.drawable.Drawable
    public final void onBoundsChange(Rect rect0) {
        Drawable drawable0 = this.b;
        int v = drawable0.getIntrinsicWidth();
        int v1 = drawable0.getIntrinsicHeight();
        if(v > 0 && v1 > 0) {
            int v2 = rect0.width();
            int v3 = rect0.height();
            double f = h.computeSizeMultiplier(v, v1, v2, v3, this.c);
            int v4 = d.roundToInt((((double)v2) - ((double)v) * f) / 2.0);
            int v5 = d.roundToInt((((double)v3) - ((double)v1) * f) / 2.0);
            drawable0.setBounds(v4, v5, v + v4, v1 + v5);
            this.d = (float)rect0.left;
            this.e = (float)rect0.top;
            this.f = (float)f;
            return;
        }
        drawable0.setBounds(rect0);
        this.d = 0.0f;
        this.e = 0.0f;
        this.f = 1.0f;
    }

    @Override  // android.graphics.drawable.Drawable
    public final boolean onLevelChange(int v) {
        return this.b.setLevel(v);
    }

    @Override  // android.graphics.drawable.Drawable
    public final boolean onStateChange(int[] arr_v) {
        return this.b.setState(arr_v);
    }

    @Override  // android.graphics.drawable.Drawable$Callback
    public void scheduleDrawable(Drawable drawable0, Runnable runnable0, long v) {
        this.scheduleSelf(runnable0, v);
    }

    @Override  // android.graphics.drawable.Drawable
    public void setAlpha(int v) {
        this.b.setAlpha(v);
    }

    @Override  // android.graphics.drawable.Drawable
    public void setColorFilter(ColorFilter colorFilter0) {
        this.b.setColorFilter(colorFilter0);
    }

    @Override  // android.graphics.drawable.Drawable
    public void setTint(int v) {
        this.b.setTint(v);
    }

    @Override  // android.graphics.drawable.Drawable
    public void setTintBlendMode(BlendMode blendMode0) {
        A.q(this.b, blendMode0);
    }

    @Override  // android.graphics.drawable.Drawable
    public void setTintList(ColorStateList colorStateList0) {
        this.b.setTintList(colorStateList0);
    }

    @Override  // android.graphics.drawable.Drawable
    public void setTintMode(PorterDuff.Mode porterDuff$Mode0) {
        this.b.setTintMode(porterDuff$Mode0);
    }

    @Override  // android.graphics.drawable.Animatable
    public void start() {
        Drawable drawable0 = this.b;
        if(drawable0 instanceof Animatable) {
            ((Animatable)drawable0).start();
        }
    }

    @Override  // android.graphics.drawable.Animatable
    public void stop() {
        Drawable drawable0 = this.b;
        if(drawable0 instanceof Animatable) {
            ((Animatable)drawable0).stop();
        }
    }

    @Override  // android.graphics.drawable.Drawable$Callback
    public void unscheduleDrawable(Drawable drawable0, Runnable runnable0) {
        this.unscheduleSelf(runnable0);
    }
}

