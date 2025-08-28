package c7;

import android.content.Context;
import android.content.res.Resources;
import android.graphics.Canvas;
import android.graphics.ColorFilter;
import android.graphics.Rect;
import android.graphics.drawable.Animatable;
import android.graphics.drawable.Drawable;
import android.view.View;
import android.view.animation.AccelerateDecelerateInterpolator;
import android.view.animation.LinearInterpolator;
import java.util.ArrayList;

public final class g extends Drawable implements Animatable {
    public static final int DEFAULT = 1;
    public static final int LARGE;
    public final e b;
    public boolean c;
    public float d;
    public final Resources e;
    public final View f;
    public final b g;
    public float h;
    public double i;
    public double j;
    public boolean k;
    public static final LinearInterpolator l;
    public static final d m;
    public static final f n;

    static {
        g.l = new LinearInterpolator();
        g.m = new d();  // 初始化器: Landroid/view/animation/AccelerateDecelerateInterpolator;-><init>()V
        g.n = new f();  // 初始化器: Landroid/view/animation/AccelerateDecelerateInterpolator;-><init>()V
        new AccelerateDecelerateInterpolator();
    }

    public g(Context context0, View view0) {
        super();
        new ArrayList();
        a a0 = new a(this);
        this.k = false;
        this.f = view0;
        this.e = context0.getResources();
        e e0 = new e(a0);
        this.b = e0;
        e0.setColors(new int[]{0xFF000000});
        this.updateSizes(1);
        b b0 = new b(this, e0);
        b0.setRepeatCount(-1);
        b0.setRepeatMode(1);
        b0.setInterpolator(g.l);
        b0.setAnimationListener(new c(this, e0));
        this.g = b0;
    }

    @Override  // android.graphics.drawable.Drawable
    public void draw(Canvas canvas0) {
        Rect rect0 = this.getBounds();
        int v = canvas0.save();
        canvas0.rotate(this.d, rect0.exactCenterX(), rect0.exactCenterY());
        this.b.draw(canvas0, rect0);
        canvas0.restoreToCount(v);
    }

    @Override  // android.graphics.drawable.Drawable
    public int getAlpha() {
        return this.b.getAlpha();
    }

    @Override  // android.graphics.drawable.Drawable
    public int getIntrinsicHeight() {
        return (int)this.j;
    }

    @Override  // android.graphics.drawable.Drawable
    public int getIntrinsicWidth() {
        return (int)this.i;
    }

    @Override  // android.graphics.drawable.Drawable
    public int getOpacity() {
        return -3;
    }

    // 去混淆评级： 低(20)
    @Override  // android.graphics.drawable.Animatable
    public boolean isRunning() {
        return this.g.hasStarted() && !this.g.hasEnded();
    }

    @Override  // android.graphics.drawable.Drawable
    public void setAlpha(int v) {
        this.b.setAlpha(v);
    }

    public void setArrowScale(float f) {
        this.b.setArrowScale(f);
    }

    public void setBackgroundColor(int v) {
        this.b.setBackgroundColor(v);
    }

    @Override  // android.graphics.drawable.Drawable
    public void setColorFilter(ColorFilter colorFilter0) {
        this.b.setColorFilter(colorFilter0);
    }

    public void setColorSchemeColors(int[] arr_v) {
        this.b.setColors(arr_v);
        this.b.setColorIndex(0);
    }

    public void setProgressRotation(float f) {
        this.b.setRotation(f);
    }

    public void setSizeParameters(double f, double f1, double f2, double f3, float f4, float f5) {
        this.i = f;
        this.j = f1;
        this.b.setStrokeWidth(((float)f3));
        this.b.setCenterRadius(f2);
        this.b.setColorIndex(0);
        this.b.setArrowDimensions(f4, f5);
        this.b.setInsets(((int)this.i), ((int)this.j));
    }

    public void setStartEndTrim(float f, float f1) {
        this.b.setStartTrim(f);
        this.b.setEndTrim(f1);
    }

    public void showArrow(boolean z) {
        this.b.setShowArrow(z);
    }

    public void showArrowOnFirstStart(boolean z) {
        this.k = z;
    }

    @Override  // android.graphics.drawable.Animatable
    public void start() {
        this.g.reset();
        e e0 = this.b;
        e0.storeOriginals();
        e0.setShowArrow(this.k);
        View view0 = this.f;
        if(Float.compare(e0.getEndTrim(), e0.getStartTrim()) != 0) {
            this.c = true;
            this.g.setDuration(666L);
            view0.startAnimation(this.g);
            return;
        }
        e0.setColorIndex(0);
        e0.resetOriginals();
        this.g.setDuration(0x535L);
        view0.startAnimation(this.g);
    }

    @Override  // android.graphics.drawable.Animatable
    public void stop() {
        this.f.clearAnimation();
        this.d = 0.0f;
        this.invalidateSelf();
        this.b.setShowArrow(false);
        this.b.setColorIndex(0);
        this.b.resetOriginals();
    }

    public void updateSizes(int v) {
        float f = this.e.getDisplayMetrics().density;
        if(v == 0) {
            this.setSizeParameters(((double)(56.0f * f)), ((double)(56.0f * f)), ((double)(12.5f * f)), ((double)(3.0f * f)), f * 12.0f, f * 6.0f);
            return;
        }
        this.setSizeParameters(((double)(40.0f * f)), ((double)(40.0f * f)), ((double)(8.75f * f)), ((double)(2.5f * f)), f * 10.0f, f * 5.0f);
    }
}

