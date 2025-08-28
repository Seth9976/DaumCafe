package com.google.android.material.internal;

import O4.l;
import android.annotation.TargetApi;
import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import android.view.Gravity;
import androidx.appcompat.widget.LinearLayoutCompat;

public class r extends LinearLayoutCompat {
    public Drawable q;
    public final Rect r;
    public final Rect s;
    public int t;
    public final boolean u;
    public boolean v;

    public r(Context context0) {
        this(context0, null);
    }

    public r(Context context0, AttributeSet attributeSet0) {
        this(context0, attributeSet0, 0);
    }

    public r(Context context0, AttributeSet attributeSet0, int v) {
        super(context0, attributeSet0, v);
        this.r = new Rect();
        this.s = new Rect();
        this.t = 0x77;
        this.u = true;
        this.v = false;
        TypedArray typedArray0 = K.obtainStyledAttributes(context0, attributeSet0, l.ForegroundLinearLayout, v, 0, new int[0]);
        this.t = typedArray0.getInt(l.ForegroundLinearLayout_android_foregroundGravity, this.t);
        Drawable drawable0 = typedArray0.getDrawable(l.ForegroundLinearLayout_android_foreground);
        if(drawable0 != null) {
            this.setForeground(drawable0);
        }
        this.u = typedArray0.getBoolean(l.ForegroundLinearLayout_foregroundInsidePadding, true);
        typedArray0.recycle();
    }

    @Override  // android.view.View
    public void draw(Canvas canvas0) {
        super.draw(canvas0);
        Drawable drawable0 = this.q;
        if(drawable0 != null) {
            if(this.v) {
                this.v = false;
                int v = this.getRight() - this.getLeft();
                int v1 = this.getBottom() - this.getTop();
                Rect rect0 = this.r;
                if(this.u) {
                    rect0.set(0, 0, v, v1);
                }
                else {
                    rect0.set(this.getPaddingLeft(), this.getPaddingTop(), v - this.getPaddingRight(), v1 - this.getPaddingBottom());
                }
                Gravity.apply(this.t, drawable0.getIntrinsicWidth(), drawable0.getIntrinsicHeight(), rect0, this.s);
                drawable0.setBounds(this.s);
            }
            drawable0.draw(canvas0);
        }
    }

    @Override  // android.view.View
    @TargetApi(21)
    public void drawableHotspotChanged(float f, float f1) {
        super.drawableHotspotChanged(f, f1);
        Drawable drawable0 = this.q;
        if(drawable0 != null) {
            drawable0.setHotspot(f, f1);
        }
    }

    @Override  // android.view.ViewGroup
    public final void drawableStateChanged() {
        super.drawableStateChanged();
        if(this.q != null && this.q.isStateful()) {
            this.q.setState(this.getDrawableState());
        }
    }

    @Override  // android.view.View
    public Drawable getForeground() {
        return this.q;
    }

    @Override  // android.view.View
    public int getForegroundGravity() {
        return this.t;
    }

    @Override  // android.view.ViewGroup
    public void jumpDrawablesToCurrentState() {
        super.jumpDrawablesToCurrentState();
        Drawable drawable0 = this.q;
        if(drawable0 != null) {
            drawable0.jumpToCurrentState();
        }
    }

    @Override  // androidx.appcompat.widget.LinearLayoutCompat
    public final void onLayout(boolean z, int v, int v1, int v2, int v3) {
        super.onLayout(z, v, v1, v2, v3);
        this.v |= z;
    }

    @Override  // android.view.View
    public final void onSizeChanged(int v, int v1, int v2, int v3) {
        super.onSizeChanged(v, v1, v2, v3);
        this.v = true;
    }

    @Override  // android.view.View
    public void setForeground(Drawable drawable0) {
        Drawable drawable1 = this.q;
        if(drawable1 != drawable0) {
            if(drawable1 != null) {
                drawable1.setCallback(null);
                this.unscheduleDrawable(this.q);
            }
            this.q = drawable0;
            this.v = true;
            if(drawable0 == null) {
                this.setWillNotDraw(true);
            }
            else {
                this.setWillNotDraw(false);
                drawable0.setCallback(this);
                if(drawable0.isStateful()) {
                    drawable0.setState(this.getDrawableState());
                }
                if(this.t == 0x77) {
                    drawable0.getPadding(new Rect());
                }
            }
            this.requestLayout();
            this.invalidate();
        }
    }

    @Override  // android.view.View
    public void setForegroundGravity(int v) {
        if(this.t != v) {
            if((0x800007 & v) == 0) {
                v |= 0x800003;
            }
            if((v & 0x70) == 0) {
                v |= 0x30;
            }
            this.t = v;
            if(v == 0x77 && this.q != null) {
                Rect rect0 = new Rect();
                this.q.getPadding(rect0);
            }
            this.requestLayout();
        }
    }

    @Override  // android.view.View
    public final boolean verifyDrawable(Drawable drawable0) {
        return super.verifyDrawable(drawable0) || drawable0 == this.q;
    }
}

