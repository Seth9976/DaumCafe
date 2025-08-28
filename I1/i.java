package I1;

import android.animation.Animator;
import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.Resources.Theme;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.graphics.ColorFilter;
import android.graphics.PorterDuff.Mode;
import android.graphics.Rect;
import android.graphics.Region;
import android.graphics.drawable.Animatable;
import android.graphics.drawable.AnimatedVectorDrawable;
import android.graphics.drawable.Drawable.ConstantState;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import java.util.ArrayList;
import org.xmlpull.v1.XmlPullParser;
import w0.t;
import w0.w;
import y0.c;

public final class i extends n implements d {
    public final g c;
    public final Context d;
    public f e;
    public ArrayList f;
    public final e g;

    public i(Context context0) {
        super();
        this.e = null;
        this.f = null;
        e e0 = new e(this);
        this.g = e0;
        this.d = context0;
        this.c = new g(context0, null, e0, null);
    }

    @Override  // I1.n
    public void applyTheme(Resources.Theme resources$Theme0) {
        Drawable drawable0 = this.b;
        if(drawable0 != null) {
            c.applyTheme(drawable0, resources$Theme0);
        }
    }

    @Override  // android.graphics.drawable.Drawable
    public boolean canApplyTheme() {
        return this.b == null ? false : c.canApplyTheme(this.b);
    }

    public static void clearAnimationCallbacks(Drawable drawable0) {
        if(!(drawable0 instanceof Animatable)) {
            return;
        }
        ((AnimatedVectorDrawable)drawable0).clearAnimationCallbacks();
    }

    @Override  // I1.d
    public void clearAnimationCallbacks() {
        Drawable drawable0 = this.b;
        if(drawable0 != null) {
            ((AnimatedVectorDrawable)drawable0).clearAnimationCallbacks();
            return;
        }
        f f0 = this.e;
        if(f0 != null) {
            this.c.b.removeListener(f0);
            this.e = null;
        }
        ArrayList arrayList0 = this.f;
        if(arrayList0 == null) {
            return;
        }
        arrayList0.clear();
    }

    @Override  // I1.n
    public void clearColorFilter() {
        super.clearColorFilter();
    }

    public static i create(Context context0, int v) {
        i i0 = new i(context0);
        Drawable drawable0 = t.getDrawable(context0.getResources(), v, context0.getTheme());
        i0.b = drawable0;
        drawable0.setCallback(i0.g);
        new h(i0.b.getConstantState());
        return i0;
    }

    public static i createFromXmlInner(Context context0, Resources resources0, XmlPullParser xmlPullParser0, AttributeSet attributeSet0, Resources.Theme resources$Theme0) {
        i i0 = new i(context0);
        i0.inflate(resources0, xmlPullParser0, attributeSet0, resources$Theme0);
        return i0;
    }

    @Override  // android.graphics.drawable.Drawable
    public void draw(Canvas canvas0) {
        Drawable drawable0 = this.b;
        if(drawable0 != null) {
            drawable0.draw(canvas0);
            return;
        }
        this.c.a.draw(canvas0);
        if(this.c.b.isStarted()) {
            this.invalidateSelf();
        }
    }

    @Override  // android.graphics.drawable.Drawable
    public int getAlpha() {
        Drawable drawable0 = this.b;
        return drawable0 == null ? this.c.a.getAlpha() : c.getAlpha(drawable0);
    }

    @Override  // android.graphics.drawable.Drawable
    public int getChangingConfigurations() {
        Drawable drawable0 = this.b;
        if(drawable0 != null) {
            return drawable0.getChangingConfigurations();
        }
        int v = super.getChangingConfigurations();
        this.c.getClass();
        return v;
    }

    @Override  // android.graphics.drawable.Drawable
    public ColorFilter getColorFilter() {
        Drawable drawable0 = this.b;
        return drawable0 == null ? this.c.a.getColorFilter() : c.getColorFilter(drawable0);
    }

    @Override  // android.graphics.drawable.Drawable
    public Drawable.ConstantState getConstantState() {
        return this.b != null ? new h(this.b.getConstantState()) : null;
    }

    @Override  // I1.n
    public Drawable getCurrent() {
        return super.getCurrent();
    }

    @Override  // android.graphics.drawable.Drawable
    public int getIntrinsicHeight() {
        Drawable drawable0 = this.b;
        return drawable0 == null ? this.c.a.getIntrinsicHeight() : drawable0.getIntrinsicHeight();
    }

    @Override  // android.graphics.drawable.Drawable
    public int getIntrinsicWidth() {
        Drawable drawable0 = this.b;
        return drawable0 == null ? this.c.a.getIntrinsicWidth() : drawable0.getIntrinsicWidth();
    }

    @Override  // I1.n
    public int getMinimumHeight() {
        return super.getMinimumHeight();
    }

    @Override  // I1.n
    public int getMinimumWidth() {
        return super.getMinimumWidth();
    }

    @Override  // android.graphics.drawable.Drawable
    public int getOpacity() {
        Drawable drawable0 = this.b;
        return drawable0 == null ? this.c.a.getOpacity() : drawable0.getOpacity();
    }

    @Override  // I1.n
    public boolean getPadding(Rect rect0) {
        return super.getPadding(rect0);
    }

    @Override  // I1.n
    public int[] getState() {
        return super.getState();
    }

    @Override  // I1.n
    public Region getTransparentRegion() {
        return super.getTransparentRegion();
    }

    @Override  // android.graphics.drawable.Drawable
    public void inflate(Resources resources0, XmlPullParser xmlPullParser0, AttributeSet attributeSet0) {
        this.inflate(resources0, xmlPullParser0, attributeSet0, null);
    }

    @Override  // android.graphics.drawable.Drawable
    public void inflate(Resources resources0, XmlPullParser xmlPullParser0, AttributeSet attributeSet0, Resources.Theme resources$Theme0) {
        g g0;
        Drawable drawable0 = this.b;
        if(drawable0 != null) {
            c.inflate(drawable0, resources0, xmlPullParser0, attributeSet0, resources$Theme0);
            return;
        }
        int v = xmlPullParser0.getEventType();
        int v1 = xmlPullParser0.getDepth();
        while(true) {
            g0 = this.c;
            if(v == 1 || xmlPullParser0.getDepth() < v1 + 1 && v == 3) {
                break;
            }
            if(v == 2) {
                String s = xmlPullParser0.getName();
                if("animated-vector".equals(s)) {
                    TypedArray typedArray0 = w.obtainAttributes(resources0, resources$Theme0, attributeSet0, a.e);
                    int v2 = typedArray0.getResourceId(0, 0);
                    if(v2 != 0) {
                        I1.w w0 = I1.w.create(resources0, v2, resources$Theme0);
                        w0.g = false;
                        w0.setCallback(this.g);
                        I1.w w1 = g0.a;
                        if(w1 != null) {
                            w1.setCallback(null);
                        }
                        g0.a = w0;
                    }
                    typedArray0.recycle();
                }
                else if("target".equals(s)) {
                    TypedArray typedArray1 = resources0.obtainAttributes(attributeSet0, a.f);
                    String s1 = typedArray1.getString(0);
                    int v3 = typedArray1.getResourceId(1, 0);
                    if(v3 != 0) {
                        Context context0 = this.d;
                        if(context0 != null) {
                            Animator animator0 = l.loadAnimator(context0, v3);
                            animator0.setTarget(g0.a.c.b.o.get(s1));
                            if(g0.c == null) {
                                g0.c = new ArrayList();
                                g0.d = new androidx.collection.f();
                            }
                            g0.c.add(animator0);
                            g0.d.put(animator0, s1);
                            goto label_40;
                        }
                        typedArray1.recycle();
                        throw new IllegalStateException("Context can\'t be null when inflating animators");
                    }
                label_40:
                    typedArray1.recycle();
                }
            }
            v = xmlPullParser0.next();
        }
        g0.setupAnimatorSet();
    }

    @Override  // android.graphics.drawable.Drawable
    public boolean isAutoMirrored() {
        Drawable drawable0 = this.b;
        return drawable0 == null ? this.c.a.isAutoMirrored() : c.isAutoMirrored(drawable0);
    }

    @Override  // android.graphics.drawable.Animatable
    public boolean isRunning() {
        Drawable drawable0 = this.b;
        return drawable0 == null ? this.c.b.isRunning() : ((AnimatedVectorDrawable)drawable0).isRunning();
    }

    @Override  // android.graphics.drawable.Drawable
    public boolean isStateful() {
        Drawable drawable0 = this.b;
        return drawable0 == null ? this.c.a.isStateful() : drawable0.isStateful();
    }

    @Override  // I1.n
    public void jumpToCurrentState() {
        super.jumpToCurrentState();
    }

    @Override  // android.graphics.drawable.Drawable
    public Drawable mutate() {
        Drawable drawable0 = this.b;
        if(drawable0 != null) {
            drawable0.mutate();
        }
        return this;
    }

    @Override  // android.graphics.drawable.Drawable
    public final void onBoundsChange(Rect rect0) {
        Drawable drawable0 = this.b;
        if(drawable0 != null) {
            drawable0.setBounds(rect0);
            return;
        }
        this.c.a.setBounds(rect0);
    }

    @Override  // I1.n
    public final boolean onLevelChange(int v) {
        Drawable drawable0 = this.b;
        return drawable0 == null ? this.c.a.setLevel(v) : drawable0.setLevel(v);
    }

    @Override  // android.graphics.drawable.Drawable
    public final boolean onStateChange(int[] arr_v) {
        Drawable drawable0 = this.b;
        return drawable0 == null ? this.c.a.setState(arr_v) : drawable0.setState(arr_v);
    }

    public static void registerAnimationCallback(Drawable drawable0, I1.c c0) {
        if(drawable0 == null || c0 == null || !(drawable0 instanceof Animatable)) {
            return;
        }
        ((AnimatedVectorDrawable)drawable0).registerAnimationCallback(c0.a());
    }

    @Override  // I1.d
    public void registerAnimationCallback(I1.c c0) {
        Drawable drawable0 = this.b;
        if(drawable0 != null) {
            ((AnimatedVectorDrawable)drawable0).registerAnimationCallback(c0.a());
            return;
        }
        if(c0 == null) {
            return;
        }
        if(this.f == null) {
            this.f = new ArrayList();
        }
        if(this.f.contains(c0)) {
            return;
        }
        this.f.add(c0);
        if(this.e == null) {
            this.e = new f(this);
        }
        this.c.b.addListener(this.e);
    }

    @Override  // android.graphics.drawable.Drawable
    public void setAlpha(int v) {
        Drawable drawable0 = this.b;
        if(drawable0 != null) {
            drawable0.setAlpha(v);
            return;
        }
        this.c.a.setAlpha(v);
    }

    @Override  // android.graphics.drawable.Drawable
    public void setAutoMirrored(boolean z) {
        Drawable drawable0 = this.b;
        if(drawable0 != null) {
            c.setAutoMirrored(drawable0, z);
            return;
        }
        this.c.a.setAutoMirrored(z);
    }

    @Override  // I1.n
    public void setChangingConfigurations(int v) {
        super.setChangingConfigurations(v);
    }

    @Override  // I1.n
    public void setColorFilter(int v, PorterDuff.Mode porterDuff$Mode0) {
        super.setColorFilter(v, porterDuff$Mode0);
    }

    @Override  // android.graphics.drawable.Drawable
    public void setColorFilter(ColorFilter colorFilter0) {
        Drawable drawable0 = this.b;
        if(drawable0 != null) {
            drawable0.setColorFilter(colorFilter0);
            return;
        }
        this.c.a.setColorFilter(colorFilter0);
    }

    @Override  // I1.n
    public void setFilterBitmap(boolean z) {
        super.setFilterBitmap(z);
    }

    @Override  // I1.n
    public void setHotspot(float f, float f1) {
        super.setHotspot(f, f1);
    }

    @Override  // I1.n
    public void setHotspotBounds(int v, int v1, int v2, int v3) {
        super.setHotspotBounds(v, v1, v2, v3);
    }

    @Override  // I1.n
    public boolean setState(int[] arr_v) {
        return super.setState(arr_v);
    }

    @Override  // android.graphics.drawable.Drawable, y0.l
    public void setTint(int v) {
        Drawable drawable0 = this.b;
        if(drawable0 != null) {
            c.setTint(drawable0, v);
            return;
        }
        this.c.a.setTint(v);
    }

    @Override  // android.graphics.drawable.Drawable, y0.l
    public void setTintList(ColorStateList colorStateList0) {
        Drawable drawable0 = this.b;
        if(drawable0 != null) {
            c.setTintList(drawable0, colorStateList0);
            return;
        }
        this.c.a.setTintList(colorStateList0);
    }

    @Override  // android.graphics.drawable.Drawable, y0.l
    public void setTintMode(PorterDuff.Mode porterDuff$Mode0) {
        Drawable drawable0 = this.b;
        if(drawable0 != null) {
            c.setTintMode(drawable0, porterDuff$Mode0);
            return;
        }
        this.c.a.setTintMode(porterDuff$Mode0);
    }

    @Override  // android.graphics.drawable.Drawable
    public boolean setVisible(boolean z, boolean z1) {
        Drawable drawable0 = this.b;
        if(drawable0 != null) {
            return drawable0.setVisible(z, z1);
        }
        this.c.a.setVisible(z, z1);
        return super.setVisible(z, z1);
    }

    @Override  // android.graphics.drawable.Animatable
    public void start() {
        Drawable drawable0 = this.b;
        if(drawable0 != null) {
            ((AnimatedVectorDrawable)drawable0).start();
            return;
        }
        g g0 = this.c;
        if(g0.b.isStarted()) {
            return;
        }
        g0.b.start();
        this.invalidateSelf();
    }

    @Override  // android.graphics.drawable.Animatable
    public void stop() {
        Drawable drawable0 = this.b;
        if(drawable0 != null) {
            ((AnimatedVectorDrawable)drawable0).stop();
            return;
        }
        this.c.b.end();
    }

    // 去混淆评级： 低(20)
    public static boolean unregisterAnimationCallback(Drawable drawable0, I1.c c0) {
        return drawable0 != null && c0 != null && drawable0 instanceof Animatable ? ((AnimatedVectorDrawable)drawable0).unregisterAnimationCallback(c0.a()) : false;
    }

    @Override  // I1.d
    public boolean unregisterAnimationCallback(I1.c c0) {
        Drawable drawable0 = this.b;
        if(drawable0 != null) {
            ((AnimatedVectorDrawable)drawable0).unregisterAnimationCallback(c0.a());
        }
        ArrayList arrayList0 = this.f;
        if(arrayList0 != null && c0 != null) {
            boolean z = arrayList0.remove(c0);
            if(this.f.size() == 0) {
                f f0 = this.e;
                if(f0 != null) {
                    this.c.b.removeListener(f0);
                    this.e = null;
                }
            }
            return z;
        }
        return false;
    }
}

