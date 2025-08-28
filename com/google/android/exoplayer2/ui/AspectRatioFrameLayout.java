package com.google.android.exoplayer2.ui;

import android.content.Context;
import android.content.res.TypedArray;
import android.util.AttributeSet;
import android.view.View.MeasureSpec;
import android.widget.FrameLayout;
import f4.a;
import f4.b;
import f4.q;

public final class AspectRatioFrameLayout extends FrameLayout {
    public static final int RESIZE_MODE_FILL = 3;
    public static final int RESIZE_MODE_FIT = 0;
    public static final int RESIZE_MODE_FIXED_HEIGHT = 2;
    public static final int RESIZE_MODE_FIXED_WIDTH = 1;
    public static final int RESIZE_MODE_ZOOM = 4;
    public final b b;
    public float c;
    public int d;

    public AspectRatioFrameLayout(Context context0) {
        this(context0, null);
    }

    public AspectRatioFrameLayout(Context context0, AttributeSet attributeSet0) {
        super(context0, attributeSet0);
        this.d = 0;
        if(attributeSet0 != null) {
            TypedArray typedArray0 = context0.getTheme().obtainStyledAttributes(attributeSet0, q.AspectRatioFrameLayout, 0, 0);
            try {
                this.d = typedArray0.getInt(q.AspectRatioFrameLayout_resize_mode, 0);
            }
            catch(Throwable throwable0) {
                typedArray0.recycle();
                throw throwable0;
            }
            typedArray0.recycle();
        }
        this.b = new b(this);
    }

    public int getResizeMode() {
        return this.d;
    }

    @Override  // android.widget.FrameLayout
    public final void onMeasure(int v, int v1) {
        super.onMeasure(v, v1);
        if(this.c <= 0.0f) {
            return;
        }
        int v2 = this.getMeasuredWidth();
        int v3 = this.getMeasuredHeight();
        float f = ((float)v2) / ((float)v3);
        float f1 = this.c / f - 1.0f;
        b b0 = this.b;
        if(Float.compare(Math.abs(f1), 0.01f) <= 0) {
            b0.scheduleUpdate(this.c, f, false);
            return;
        }
        switch(this.d) {
            case 0: {
                if(f1 > 0.0f) {
                    v3 = (int)(((float)v2) / this.c);
                }
                else {
                    v2 = (int)(((float)v3) * this.c);
                }
                break;
            }
            case 1: {
                v3 = (int)(((float)v2) / this.c);
                break;
            }
            case 2: {
                v2 = (int)(((float)v3) * this.c);
                break;
            }
            case 4: {
                if(f1 > 0.0f) {
                    v2 = (int)(((float)v3) * this.c);
                }
                else {
                    v3 = (int)(((float)v2) / this.c);
                }
            }
        }
        b0.scheduleUpdate(this.c, f, true);
        super.onMeasure(View.MeasureSpec.makeMeasureSpec(v2, 0x40000000), View.MeasureSpec.makeMeasureSpec(v3, 0x40000000));
    }

    public void setAspectRatio(float f) {
        if(this.c != f) {
            this.c = f;
            this.requestLayout();
        }
    }

    public void setAspectRatioListener(a a0) {
    }

    public void setResizeMode(int v) {
        if(this.d != v) {
            this.d = v;
            this.requestLayout();
        }
    }
}

