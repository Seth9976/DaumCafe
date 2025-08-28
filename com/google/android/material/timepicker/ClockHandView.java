package com.google.android.material.timepicker;

import O4.b;
import O4.d;
import O4.k;
import O4.l;
import P4.a;
import android.animation.TimeInterpolator;
import android.animation.ValueAnimator;
import android.annotation.SuppressLint;
import android.content.Context;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.RectF;
import android.util.AttributeSet;
import android.util.Pair;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewConfiguration;
import androidx.core.view.G0;
import com.google.android.material.internal.V;
import java.util.ArrayList;
import k5.o;

class ClockHandView extends View {
    public final int b;
    public final TimeInterpolator c;
    public final ValueAnimator d;
    public boolean e;
    public boolean f;
    public final ArrayList g;
    public final int h;
    public final float i;
    public final Paint j;
    public final RectF k;
    public final int l;
    public float m;
    public boolean n;
    public double o;
    public int p;
    public int q;
    public static final int r;

    public ClockHandView(Context context0) {
        this(context0, null);
    }

    public ClockHandView(Context context0, AttributeSet attributeSet0) {
        this(context0, attributeSet0, b.materialClockStyle);
    }

    public ClockHandView(Context context0, AttributeSet attributeSet0, int v) {
        super(context0, attributeSet0, v);
        this.d = new ValueAnimator();
        this.g = new ArrayList();
        Paint paint0 = new Paint();
        this.j = paint0;
        this.k = new RectF();
        this.q = 1;
        TypedArray typedArray0 = context0.obtainStyledAttributes(attributeSet0, l.ClockHandView, v, k.Widget_MaterialComponents_TimePicker_Clock);
        this.b = o.resolveThemeDuration(context0, b.motionDurationLong2, 200);
        this.c = o.resolveThemeInterpolator(context0, b.motionEasingEmphasizedInterpolator, a.FAST_OUT_SLOW_IN_INTERPOLATOR);
        this.p = typedArray0.getDimensionPixelSize(l.ClockHandView_materialCircleRadius, 0);
        this.h = typedArray0.getDimensionPixelSize(l.ClockHandView_selectorSize, 0);
        Resources resources0 = this.getResources();
        this.l = resources0.getDimensionPixelSize(d.material_clock_hand_stroke_width);
        this.i = (float)resources0.getDimensionPixelSize(d.material_clock_hand_center_dot_radius);
        int v1 = typedArray0.getColor(l.ClockHandView_clockHandColor, 0);
        paint0.setAntiAlias(true);
        paint0.setColor(v1);
        this.setHandRotation(0.0f);
        ViewConfiguration.get(context0).getScaledTouchSlop();
        G0.setImportantForAccessibility(this, 2);
        typedArray0.recycle();
    }

    public final int a(int v) {
        return v == 2 ? Math.round(((float)this.p) * 0.66f) : this.p;
    }

    public void addOnRotateListener(g g0) {
        this.g.add(g0);
    }

    public final void b(float f, boolean z) {
        this.m = f % 360.0f;
        this.o = Math.toRadians(f % 360.0f - 90.0f);
        int v = this.getHeight();
        int v1 = this.getWidth();
        float f1 = (float)this.a(this.q);
        float f2 = ((float)Math.cos(this.o)) * f1 + ((float)(v1 / 2));
        float f3 = f1 * ((float)Math.sin(this.o)) + ((float)(v / 2));
        this.k.set(f2 - ((float)this.h), f3 - ((float)this.h), f2 + ((float)this.h), f3 + ((float)this.h));
        for(Object object0: this.g) {
            ((g)object0).onRotate(f % 360.0f, z);
        }
        this.invalidate();
    }

    public RectF getCurrentSelectorBox() {
        return this.k;
    }

    public float getHandRotation() {
        return this.m;
    }

    public int getSelectorRadius() {
        return this.h;
    }

    @Override  // android.view.View
    public final void onDraw(Canvas canvas0) {
        super.onDraw(canvas0);
        int v = this.getHeight();
        int v1 = this.getWidth();
        int v2 = this.a(this.q);
        float f = ((float)Math.cos(this.o)) * ((float)v2) + ((float)(v1 / 2));
        float f1 = ((float)v2) * ((float)Math.sin(this.o)) + ((float)(v / 2));
        this.j.setStrokeWidth(0.0f);
        canvas0.drawCircle(f, f1, ((float)this.h), this.j);
        double f2 = Math.sin(this.o);
        double f3 = Math.cos(this.o);
        double f4 = (double)(((float)(v2 - this.h)));
        this.j.setStrokeWidth(((float)this.l));
        canvas0.drawLine(((float)(v1 / 2)), ((float)(v / 2)), ((float)(v1 / 2 + ((int)(f3 * f4)))), ((float)(v / 2 + ((int)(f4 * f2)))), this.j);
        canvas0.drawCircle(((float)(v1 / 2)), ((float)(v / 2)), this.i, this.j);
    }

    @Override  // android.view.View
    public final void onLayout(boolean z, int v, int v1, int v2, int v3) {
        super.onLayout(z, v, v1, v2, v3);
        if(!this.d.isRunning()) {
            this.setHandRotation(this.getHandRotation());
        }
    }

    @Override  // android.view.View
    @SuppressLint({"ClickableViewAccessibility"})
    public boolean onTouchEvent(MotionEvent motionEvent0) {
        boolean z3;
        boolean z2;
        boolean z1;
        int v = motionEvent0.getActionMasked();
        float f = motionEvent0.getX();
        float f1 = motionEvent0.getY();
        boolean z = false;
        switch(v) {
            case 0: {
                this.n = false;
                z3 = true;
                z1 = false;
                z2 = false;
                break;
            }
            case 1: 
            case 2: {
                z2 = this.n;
                z1 = v == 1;
                if(this.f) {
                    this.q = j5.a.dist(this.getWidth() / 2, this.getHeight() / 2, f, f1) <= ((float)this.a(2)) + V.dpToPx(this.getContext(), 12) ? 2 : 1;
                }
                z3 = false;
                break;
            }
            default: {
                z1 = false;
                z2 = false;
                z3 = false;
            }
        }
        boolean z4 = this.n;
        int v1 = this.getWidth();
        int v2 = (int)Math.toDegrees(Math.atan2(f1 - ((float)(this.getHeight() / 2)), f - ((float)(v1 / 2))));
        int v3 = v2 + 90 >= 0 ? v2 + 90 : v2 + 450;
        boolean z5 = this.getHandRotation() != ((float)v3);
        if(z3 && z5) {
            z = true;
        }
        else if(z5 || z2) {
            if(z1 && this.e) {
                z = true;
            }
            this.setHandRotation(((float)v3), z);
            z = true;
        }
        this.n = z4 | z;
        return true;
    }

    public void setAnimateOnTouchUp(boolean z) {
        this.e = z;
    }

    public void setCircleRadius(int v) {
        this.p = v;
        this.invalidate();
    }

    public void setHandRotation(float f) {
        this.setHandRotation(f, false);
    }

    public void setHandRotation(float f, boolean z) {
        ValueAnimator valueAnimator0 = this.d;
        if(valueAnimator0 != null) {
            valueAnimator0.cancel();
        }
        if(!z) {
            this.b(f, false);
            return;
        }
        float f1 = this.getHandRotation();
        if(Math.abs(f1 - f) > 180.0f) {
            if(Float.compare(f1, 180.0f) > 0 && f < 180.0f) {
                f += 360.0f;
            }
            if(f1 < 180.0f && f > 180.0f) {
                f1 += 360.0f;
            }
        }
        Pair pair0 = new Pair(f1, f);
        valueAnimator0.setFloatValues(new float[]{((float)(((Float)pair0.first))), ((float)(((Float)pair0.second)))});
        valueAnimator0.setDuration(((long)this.b));
        valueAnimator0.setInterpolator(this.c);
        valueAnimator0.addUpdateListener(new com.google.android.material.timepicker.d(this));
        valueAnimator0.addListener(new e());  // 初始化器: Landroid/animation/AnimatorListenerAdapter;-><init>()V
        valueAnimator0.start();
    }

    public void setOnActionUpListener(f f0) {
    }
}

