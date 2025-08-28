package com.google.android.material.timepicker;

import G0.q;
import G0.u;
import O4.b;
import O4.f;
import O4.h;
import O4.k;
import O4.l;
import android.annotation.SuppressLint;
import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.graphics.RadialGradient;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.Shader.TileMode;
import android.util.AttributeSet;
import android.util.DisplayMetrics;
import android.util.SparseArray;
import android.view.LayoutInflater;
import android.view.View.MeasureSpec;
import android.view.accessibility.AccessibilityNodeInfo;
import android.widget.TextView;
import androidx.core.view.G0;
import java.util.Arrays;
import m.a;
import m5.d;

class ClockFaceView extends j implements g {
    public final ClockHandView e;
    public final Rect f;
    public final RectF g;
    public final Rect h;
    public final SparseArray i;
    public final c j;
    public final int[] k;
    public final float[] l;
    public final int m;
    public final int n;
    public final int o;
    public final int p;
    public String[] q;
    public float r;
    public final ColorStateList s;

    public ClockFaceView(Context context0) {
        this(context0, null);
    }

    public ClockFaceView(Context context0, AttributeSet attributeSet0) {
        this(context0, attributeSet0, b.materialClockStyle);
    }

    @SuppressLint({"ClickableViewAccessibility"})
    public ClockFaceView(Context context0, AttributeSet attributeSet0, int v) {
        super(context0, attributeSet0, v);
        this.f = new Rect();
        this.g = new RectF();
        this.h = new Rect();
        this.i = new SparseArray();
        this.l = new float[]{0.0f, 0.9f, 1.0f};
        TypedArray typedArray0 = context0.obtainStyledAttributes(attributeSet0, l.ClockFaceView, v, k.Widget_MaterialComponents_TimePicker_Clock);
        Resources resources0 = this.getResources();
        ColorStateList colorStateList0 = d.getColorStateList(context0, typedArray0, l.ClockFaceView_clockNumberTextColor);
        this.s = colorStateList0;
        LayoutInflater.from(context0).inflate(h.material_clockface_view, this, true);
        ClockHandView clockHandView0 = (ClockHandView)this.findViewById(f.material_clock_hand);
        this.e = clockHandView0;
        this.m = resources0.getDimensionPixelSize(O4.d.material_clock_hand_padding);
        int v1 = colorStateList0.getDefaultColor();
        int v2 = colorStateList0.getColorForState(new int[]{0x10100A1}, v1);
        this.k = new int[]{v2, v2, colorStateList0.getDefaultColor()};
        clockHandView0.addOnRotateListener(this);
        int v3 = a.getColorStateList(context0, O4.c.material_timepicker_clockface).getDefaultColor();
        ColorStateList colorStateList1 = d.getColorStateList(context0, typedArray0, l.ClockFaceView_clockFaceBackgroundColor);
        if(colorStateList1 != null) {
            v3 = colorStateList1.getDefaultColor();
        }
        this.setBackgroundColor(v3);
        this.getViewTreeObserver().addOnPreDrawListener(new com.google.android.material.timepicker.b(this));
        this.setFocusable(true);
        typedArray0.recycle();
        this.j = new c(this);
        String[] arr_s = new String[12];
        Arrays.fill(arr_s, "");
        this.setValues(arr_s, 0);
        this.n = resources0.getDimensionPixelSize(O4.d.material_time_picker_minimum_screen_height);
        this.o = resources0.getDimensionPixelSize(O4.d.material_time_picker_minimum_screen_width);
        this.p = resources0.getDimensionPixelSize(O4.d.material_clock_size);
    }

    @Override  // com.google.android.material.timepicker.j
    public final void c() {
        super.c();
        for(int v = 0; true; ++v) {
            SparseArray sparseArray0 = this.i;
            if(v >= sparseArray0.size()) {
                break;
            }
            ((TextView)sparseArray0.get(v)).setVisibility(0);
        }
    }

    public final void d() {
        Rect rect0;
        RectF rectF1;
        SparseArray sparseArray0;
        RectF rectF0 = this.e.getCurrentSelectorBox();
        float f = 3.402823E+38f;
        TextView textView0 = null;
        for(int v = 0; true; ++v) {
            sparseArray0 = this.i;
            rectF1 = this.g;
            rect0 = this.f;
            if(v >= sparseArray0.size()) {
                break;
            }
            TextView textView1 = (TextView)sparseArray0.get(v);
            if(textView1 != null) {
                textView1.getHitRect(rect0);
                rectF1.set(rect0);
                rectF1.union(rectF0);
                float f1 = rectF1.width();
                float f2 = rectF1.height() * f1;
                if(f2 < f) {
                    textView0 = textView1;
                    f = f2;
                }
            }
        }
        for(int v1 = 0; v1 < sparseArray0.size(); ++v1) {
            TextView textView2 = (TextView)sparseArray0.get(v1);
            if(textView2 != null) {
                textView2.setSelected(textView2 == textView0);
                textView2.getHitRect(rect0);
                rectF1.set(rect0);
                textView2.getLineBounds(0, this.h);
                rectF1.inset(((float)this.h.left), ((float)this.h.top));
                RadialGradient radialGradient0 = RectF.intersects(rectF0, rectF1) ? new RadialGradient(rectF0.centerX() - rectF1.left, rectF0.centerY() - rectF1.top, 0.5f * rectF0.width(), this.k, this.l, Shader.TileMode.CLAMP) : null;
                textView2.getPaint().setShader(radialGradient0);
                textView2.invalidate();
            }
        }
    }

    @Override  // android.view.View
    public void onInitializeAccessibilityNodeInfo(AccessibilityNodeInfo accessibilityNodeInfo0) {
        super.onInitializeAccessibilityNodeInfo(accessibilityNodeInfo0);
        u.wrap(accessibilityNodeInfo0).setCollectionInfo(q.obtain(1, this.q.length, false, 1));
    }

    @Override  // androidx.constraintlayout.widget.ConstraintLayout
    public final void onLayout(boolean z, int v, int v1, int v2, int v3) {
        super.onLayout(z, v, v1, v2, v3);
        this.d();
    }

    @Override  // androidx.constraintlayout.widget.ConstraintLayout
    public final void onMeasure(int v, int v1) {
        DisplayMetrics displayMetrics0 = this.getResources().getDisplayMetrics();
        int v2 = (int)(((float)this.p) / Math.max(Math.max(((float)this.n) / ((float)displayMetrics0.heightPixels), ((float)this.o) / ((float)displayMetrics0.widthPixels)), 1.0f));
        int v3 = View.MeasureSpec.makeMeasureSpec(v2, 0x40000000);
        this.setMeasuredDimension(v2, v2);
        super.onMeasure(v3, v3);
    }

    @Override  // com.google.android.material.timepicker.g
    public void onRotate(float f, boolean z) {
        if(Math.abs(this.r - f) > 0.001f) {
            this.r = f;
            this.d();
        }
    }

    public void setHandRotation(float f) {
        this.e.setHandRotation(f);
        this.d();
    }

    @Override  // com.google.android.material.timepicker.j
    public void setRadius(int v) {
        if(v != this.getRadius()) {
            super.setRadius(v);
            this.e.setCircleRadius(this.getRadius());
        }
    }

    public void setValues(String[] arr_s, int v) {
        this.q = arr_s;
        LayoutInflater layoutInflater0 = LayoutInflater.from(this.getContext());
        SparseArray sparseArray0 = this.i;
        int v1 = sparseArray0.size();
        boolean z = false;
        for(int v2 = 0; v2 < Math.max(this.q.length, v1); ++v2) {
            TextView textView0 = (TextView)sparseArray0.get(v2);
            if(v2 >= this.q.length) {
                this.removeView(textView0);
                sparseArray0.remove(v2);
            }
            else {
                if(textView0 == null) {
                    textView0 = (TextView)layoutInflater0.inflate(h.material_clockface_textview, this, false);
                    sparseArray0.put(v2, textView0);
                    this.addView(textView0);
                }
                textView0.setText(this.q[v2]);
                textView0.setTag(f.material_value_index, v2);
                int v3 = v2 / 12 + 1;
                textView0.setTag(f.material_clock_level, v3);
                if(v3 > 1) {
                    z = true;
                }
                G0.setAccessibilityDelegate(textView0, this.j);
                textView0.setTextColor(this.s);
                if(v != 0) {
                    textView0.setContentDescription(this.getResources().getString(v, new Object[]{this.q[v2]}));
                }
            }
        }
        ClockHandView clockHandView0 = this.e;
        if(clockHandView0.f && !z) {
            clockHandView0.q = 1;
        }
        clockHandView0.f = z;
        clockHandView0.invalidate();
    }
}

