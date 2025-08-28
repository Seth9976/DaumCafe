package f2;

import I1.c;
import I1.d;
import Z7.B;
import android.content.res.ColorStateList;
import android.graphics.BlendMode;
import android.graphics.Canvas;
import android.graphics.ColorFilter;
import android.graphics.PorterDuff.Mode;
import android.graphics.Rect;
import android.graphics.drawable.Animatable;
import android.graphics.drawable.Drawable.Callback;
import android.graphics.drawable.Drawable;
import android.os.SystemClock;
import coil.decode.h;
import coil.size.Scale;
import com.kakao.adfit.n.A;
import java.util.ArrayList;
import kotlin.f;
import kotlin.jvm.internal.s;

public final class b extends Drawable implements d, Drawable.Callback {
    public static final a Companion = null;
    public static final int DEFAULT_DURATION = 100;
    public final Scale b;
    public final int c;
    public final boolean d;
    public final boolean e;
    public final ArrayList f;
    public final int g;
    public final int h;
    public long i;
    public int j;
    public int k;
    public Drawable l;
    public final Drawable m;

    static {
        b.Companion = new a(null);
    }

    public b(Drawable drawable0, Drawable drawable1) {
        this(drawable0, drawable1, null, 0, false, false, 60, null);
    }

    public b(Drawable drawable0, Drawable drawable1, Scale scale0) {
        this(drawable0, drawable1, scale0, 0, false, false, 56, null);
    }

    public b(Drawable drawable0, Drawable drawable1, Scale scale0, int v) {
        this(drawable0, drawable1, scale0, v, false, false, 0x30, null);
    }

    public b(Drawable drawable0, Drawable drawable1, Scale scale0, int v, boolean z) {
        this(drawable0, drawable1, scale0, v, z, false, 0x20, null);
    }

    public b(Drawable drawable0, Drawable drawable1, Scale scale0, int v, boolean z, boolean z1) {
        super();
        this.b = scale0;
        this.c = v;
        this.d = z;
        this.e = z1;
        this.f = new ArrayList();
        Drawable drawable2 = null;
        this.g = this.a((drawable0 == null ? null : drawable0.getIntrinsicWidth()), (drawable1 == null ? null : drawable1.getIntrinsicWidth()));
        this.h = this.a((drawable0 == null ? null : drawable0.getIntrinsicHeight()), (drawable1 == null ? null : drawable1.getIntrinsicHeight()));
        this.j = 0xFF;
        this.l = drawable0 == null ? null : drawable0.mutate();
        if(drawable1 != null) {
            drawable2 = drawable1.mutate();
        }
        this.m = drawable2;
        if(v <= 0) {
            throw new IllegalArgumentException("durationMillis must be > 0.");
        }
        Drawable drawable3 = this.l;
        if(drawable3 != null) {
            drawable3.setCallback(this);
        }
        if(drawable2 != null) {
            drawable2.setCallback(this);
        }
    }

    public b(Drawable drawable0, Drawable drawable1, Scale scale0, int v, boolean z, boolean z1, int v1, s s0) {
        if((v1 & 4) != 0) {
            scale0 = Scale.FIT;
        }
        if((v1 & 8) != 0) {
            v = 100;
        }
        if((v1 & 16) != 0) {
            z = true;
        }
        if((v1 & 0x20) != 0) {
            z1 = false;
        }
        this(drawable0, drawable1, scale0, v, z, z1);
    }

    public final int a(Integer integer0, Integer integer1) {
        int v = -1;
        if(!this.e && (integer0 != null && ((int)integer0) == -1 || integer1 != null && ((int)integer1) == -1)) {
            return -1;
        }
        int v1 = integer0 == null ? -1 : ((int)integer0);
        if(integer1 != null) {
            v = (int)integer1;
        }
        return Math.max(v1, v);
    }

    public final void b() {
        this.k = 2;
        this.l = null;
        ArrayList arrayList0 = this.f;
        int v = arrayList0.size();
        for(int v1 = 0; v1 < v; ++v1) {
            ((c)arrayList0.get(v1)).onAnimationEnd(this);
        }
    }

    @Override  // I1.d
    public void clearAnimationCallbacks() {
        this.f.clear();
    }

    @Override  // android.graphics.drawable.Drawable
    public void draw(Canvas canvas0) {
        int v = this.k;
        if(v == 0) {
            Drawable drawable0 = this.l;
            if(drawable0 != null) {
                drawable0.setAlpha(this.j);
                int v1 = canvas0.save();
                try {
                    drawable0.draw(canvas0);
                }
                catch(Throwable throwable0) {
                    canvas0.restoreToCount(v1);
                    throw throwable0;
                }
                canvas0.restoreToCount(v1);
                return;
            }
            return;
        }
        Drawable drawable1 = this.m;
        if(v == 2) {
            if(drawable1 != null) {
                drawable1.setAlpha(this.j);
                int v2 = canvas0.save();
                try {
                    drawable1.draw(canvas0);
                }
                catch(Throwable throwable1) {
                    canvas0.restoreToCount(v2);
                    throw throwable1;
                }
                canvas0.restoreToCount(v2);
                return;
            }
            return;
        }
        double f = ((double)(SystemClock.uptimeMillis() - this.i)) / ((double)this.c);
        double f1 = B.coerceIn(f, 0.0, 1.0);
        int v3 = this.j;
        int v4 = (int)(f1 * ((double)v3));
        if(this.d) {
            v3 -= v4;
        }
        if(f < 1.0) {
            Drawable drawable2 = this.l;
            if(drawable2 != null) {
                drawable2.setAlpha(v3);
                int v5 = canvas0.save();
                try {
                    drawable2.draw(canvas0);
                }
                catch(Throwable throwable2) {
                    canvas0.restoreToCount(v5);
                    throw throwable2;
                }
                canvas0.restoreToCount(v5);
            }
        }
        if(drawable1 != null) {
            drawable1.setAlpha(v4);
            int v6 = canvas0.save();
            try {
                drawable1.draw(canvas0);
            }
            catch(Throwable throwable3) {
                canvas0.restoreToCount(v6);
                throw throwable3;
            }
            canvas0.restoreToCount(v6);
        }
        if(f >= 1.0) {
            this.b();
            return;
        }
        this.invalidateSelf();
    }

    @Override  // android.graphics.drawable.Drawable
    public int getAlpha() {
        return this.j;
    }

    @Override  // android.graphics.drawable.Drawable
    public ColorFilter getColorFilter() {
        int v = this.k;
        if(v != 0) {
            Drawable drawable0 = this.m;
            switch(v) {
                case 1: {
                    if(drawable0 != null) {
                        ColorFilter colorFilter0 = drawable0.getColorFilter();
                        if(colorFilter0 != null) {
                            return colorFilter0;
                        }
                    }
                    return this.l == null ? null : this.l.getColorFilter();
                }
                case 2: {
                    return drawable0 == null ? null : drawable0.getColorFilter();
                }
                default: {
                    return null;
                }
            }
        }
        return this.l == null ? null : this.l.getColorFilter();
    }

    public final int getDurationMillis() {
        return this.c;
    }

    public final Drawable getEnd() {
        return this.m;
    }

    public final boolean getFadeStart() {
        return this.d;
    }

    @Override  // android.graphics.drawable.Drawable
    public int getIntrinsicHeight() {
        return this.h;
    }

    @Override  // android.graphics.drawable.Drawable
    public int getIntrinsicWidth() {
        return this.g;
    }

    @Override  // android.graphics.drawable.Drawable
    @f
    public int getOpacity() {
        Drawable drawable0 = this.l;
        int v = this.k;
        if(v == 0) {
            return drawable0 == null ? -2 : drawable0.getOpacity();
        }
        Drawable drawable1 = this.m;
        if(v == 2) {
            return drawable1 == null ? -2 : drawable1.getOpacity();
        }
        if(drawable0 != null && drawable1 != null) {
            return Drawable.resolveOpacity(drawable0.getOpacity(), drawable1.getOpacity());
        }
        if(drawable0 != null) {
            return drawable0.getOpacity();
        }
        return drawable1 == null ? -2 : drawable1.getOpacity();
    }

    public final boolean getPreferExactIntrinsicSize() {
        return this.e;
    }

    public final Scale getScale() {
        return this.b;
    }

    public final Drawable getStart() {
        return this.l;
    }

    @Override  // android.graphics.drawable.Drawable$Callback
    public void invalidateDrawable(Drawable drawable0) {
        this.invalidateSelf();
    }

    @Override  // android.graphics.drawable.Animatable
    public boolean isRunning() {
        return this.k == 1;
    }

    @Override  // android.graphics.drawable.Drawable
    public final void onBoundsChange(Rect rect0) {
        Drawable drawable0 = this.l;
        if(drawable0 != null) {
            this.updateBounds$coil_base_release(drawable0, rect0);
        }
        Drawable drawable1 = this.m;
        if(drawable1 != null) {
            this.updateBounds$coil_base_release(drawable1, rect0);
        }
    }

    // 去混淆评级： 低(20)
    @Override  // android.graphics.drawable.Drawable
    public final boolean onLevelChange(int v) {
        return (this.l == null ? false : this.l.setLevel(v)) || (this.m == null ? false : this.m.setLevel(v));
    }

    // 去混淆评级： 低(20)
    @Override  // android.graphics.drawable.Drawable
    public final boolean onStateChange(int[] arr_v) {
        return (this.l == null ? false : this.l.setState(arr_v)) || (this.m == null ? false : this.m.setState(arr_v));
    }

    @Override  // I1.d
    public void registerAnimationCallback(c c0) {
        this.f.add(c0);
    }

    @Override  // android.graphics.drawable.Drawable$Callback
    public void scheduleDrawable(Drawable drawable0, Runnable runnable0, long v) {
        this.scheduleSelf(runnable0, v);
    }

    @Override  // android.graphics.drawable.Drawable
    public void setAlpha(int v) {
        if(v < 0 || v >= 0x100) {
            throw new IllegalArgumentException(("Invalid alpha: " + v).toString());
        }
        this.j = v;
    }

    @Override  // android.graphics.drawable.Drawable
    public void setColorFilter(ColorFilter colorFilter0) {
        Drawable drawable0 = this.l;
        if(drawable0 != null) {
            drawable0.setColorFilter(colorFilter0);
        }
        Drawable drawable1 = this.m;
        if(drawable1 != null) {
            drawable1.setColorFilter(colorFilter0);
        }
    }

    @Override  // android.graphics.drawable.Drawable
    public void setTint(int v) {
        Drawable drawable0 = this.l;
        if(drawable0 != null) {
            drawable0.setTint(v);
        }
        Drawable drawable1 = this.m;
        if(drawable1 != null) {
            drawable1.setTint(v);
        }
    }

    @Override  // android.graphics.drawable.Drawable
    public void setTintBlendMode(BlendMode blendMode0) {
        Drawable drawable0 = this.l;
        if(drawable0 != null) {
            A.q(drawable0, blendMode0);
        }
        Drawable drawable1 = this.m;
        if(drawable1 != null) {
            A.q(drawable1, blendMode0);
        }
    }

    @Override  // android.graphics.drawable.Drawable
    public void setTintList(ColorStateList colorStateList0) {
        Drawable drawable0 = this.l;
        if(drawable0 != null) {
            drawable0.setTintList(colorStateList0);
        }
        Drawable drawable1 = this.m;
        if(drawable1 != null) {
            drawable1.setTintList(colorStateList0);
        }
    }

    @Override  // android.graphics.drawable.Drawable
    public void setTintMode(PorterDuff.Mode porterDuff$Mode0) {
        Drawable drawable0 = this.l;
        if(drawable0 != null) {
            drawable0.setTintMode(porterDuff$Mode0);
        }
        Drawable drawable1 = this.m;
        if(drawable1 != null) {
            drawable1.setTintMode(porterDuff$Mode0);
        }
    }

    @Override  // android.graphics.drawable.Animatable
    public void start() {
        Animatable animatable0 = null;
        Animatable animatable1 = this.l instanceof Animatable ? ((Animatable)this.l) : null;
        if(animatable1 != null) {
            animatable1.start();
        }
        Drawable drawable0 = this.m;
        if(drawable0 instanceof Animatable) {
            animatable0 = (Animatable)drawable0;
        }
        if(animatable0 != null) {
            animatable0.start();
        }
        if(this.k != 0) {
            return;
        }
        this.k = 1;
        this.i = SystemClock.uptimeMillis();
        ArrayList arrayList0 = this.f;
        int v = arrayList0.size();
        for(int v1 = 0; v1 < v; ++v1) {
            ((c)arrayList0.get(v1)).onAnimationStart(this);
        }
        this.invalidateSelf();
    }

    @Override  // android.graphics.drawable.Animatable
    public void stop() {
        Animatable animatable0 = null;
        Animatable animatable1 = this.l instanceof Animatable ? ((Animatable)this.l) : null;
        if(animatable1 != null) {
            animatable1.stop();
        }
        Drawable drawable0 = this.m;
        if(drawable0 instanceof Animatable) {
            animatable0 = (Animatable)drawable0;
        }
        if(animatable0 != null) {
            animatable0.stop();
        }
        if(this.k != 2) {
            this.b();
        }
    }

    @Override  // I1.d
    public boolean unregisterAnimationCallback(c c0) {
        return this.f.remove(c0);
    }

    @Override  // android.graphics.drawable.Drawable$Callback
    public void unscheduleDrawable(Drawable drawable0, Runnable runnable0) {
        this.unscheduleSelf(runnable0);
    }

    public final void updateBounds$coil_base_release(Drawable drawable0, Rect rect0) {
        int v = drawable0.getIntrinsicWidth();
        int v1 = drawable0.getIntrinsicHeight();
        if(v > 0 && v1 > 0) {
            int v2 = rect0.width();
            int v3 = rect0.height();
            double f = h.computeSizeMultiplier(v, v1, v2, v3, this.b);
            int v4 = W7.d.roundToInt((((double)v2) - ((double)v) * f) / 2.0);
            int v5 = W7.d.roundToInt((((double)v3) - f * ((double)v1)) / 2.0);
            drawable0.setBounds(rect0.left + v4, rect0.top + v5, rect0.right - v4, rect0.bottom - v5);
            return;
        }
        drawable0.setBounds(rect0);
    }
}

