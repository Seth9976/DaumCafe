package com.lsjwzh.widget.materialloadingprogressbar;

import android.content.Context;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.graphics.Paint.Style;
import android.graphics.Paint;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.ShapeDrawable;
import android.graphics.drawable.shapes.OvalShape;
import android.net.Uri;
import android.util.AttributeSet;
import android.view.animation.Animation.AnimationListener;
import android.widget.ImageView;
import androidx.core.view.G0;
import c7.g;
import c7.h;

public class CircleProgressBar extends ImageView {
    public static final int DEFAULT_TEXT_SIZE = 9;
    public Animation.AnimationListener b;
    public int c;
    public int d;
    public int e;
    public int f;
    public int g;
    public int h;
    public int i;
    public int j;
    public Paint k;
    public int l;
    public int m;
    public boolean n;
    public boolean o;
    public g p;
    public ShapeDrawable q;
    public boolean r;
    public int[] s;

    public CircleProgressBar(Context context0) {
        super(context0);
        this.s = new int[]{0xFF000000};
        this.a(context0, null, 0);
    }

    public CircleProgressBar(Context context0, AttributeSet attributeSet0) {
        super(context0, attributeSet0);
        this.s = new int[]{0xFF000000};
        this.a(context0, attributeSet0, 0);
    }

    public CircleProgressBar(Context context0, AttributeSet attributeSet0, int v) {
        super(context0, attributeSet0, v);
        this.s = new int[]{0xFF000000};
        this.a(context0, attributeSet0, v);
    }

    public final void a(Context context0, AttributeSet attributeSet0, int v) {
        TypedArray typedArray0 = context0.obtainStyledAttributes(attributeSet0, h.CircleProgressBar, v, 0);
        float f = this.getContext().getResources().getDisplayMetrics().density;
        this.c = typedArray0.getColor(h.CircleProgressBar_mlpb_background_color, 0xFFFAFAFA);
        this.s = new int[]{typedArray0.getColor(h.CircleProgressBar_mlpb_progress_color, 0xFFFAFAFA)};
        this.j = typedArray0.getDimensionPixelOffset(h.CircleProgressBar_mlpb_inner_radius, -1);
        this.d = typedArray0.getDimensionPixelOffset(h.CircleProgressBar_mlpb_progress_stoke_width, ((int)(3.0f * f)));
        this.e = typedArray0.getDimensionPixelOffset(h.CircleProgressBar_mlpb_arrow_width, -1);
        this.f = typedArray0.getDimensionPixelOffset(h.CircleProgressBar_mlpb_arrow_height, -1);
        this.m = typedArray0.getDimensionPixelOffset(h.CircleProgressBar_mlpb_progress_text_size, ((int)(f * 9.0f)));
        this.l = typedArray0.getColor(h.CircleProgressBar_mlpb_progress_text_color, 0xFF000000);
        this.o = typedArray0.getBoolean(h.CircleProgressBar_mlpb_show_arrow, false);
        this.r = typedArray0.getBoolean(h.CircleProgressBar_mlpb_enable_circle_background, true);
        this.g = typedArray0.getInt(h.CircleProgressBar_mlpb_progress, 0);
        this.h = typedArray0.getInt(h.CircleProgressBar_mlpb_max, 100);
        if(typedArray0.getInt(h.CircleProgressBar_mlpb_progress_text_visibility, 1) != 1) {
            this.n = true;
        }
        Paint paint0 = new Paint();
        this.k = paint0;
        paint0.setStyle(Paint.Style.FILL);
        this.k.setColor(this.l);
        this.k.setTextSize(((float)this.m));
        this.k.setAntiAlias(true);
        typedArray0.recycle();
        g g0 = new g(this.getContext(), this);
        this.p = g0;
        super.setImageDrawable(g0);
    }

    public boolean circleBackgroundEnabled() {
        return this.r;
    }

    public int getMax() {
        return this.h;
    }

    public int getProgress() {
        return this.g;
    }

    @Override  // android.view.View
    public int getVisibility() {
        return super.getVisibility();
    }

    public boolean isShowArrow() {
        return this.o;
    }

    public boolean isShowProgressText() {
        return this.n;
    }

    @Override  // android.view.View
    public void onAnimationEnd() {
        super.onAnimationEnd();
        Animation.AnimationListener animation$AnimationListener0 = this.b;
        if(animation$AnimationListener0 != null) {
            animation$AnimationListener0.onAnimationEnd(this.getAnimation());
        }
    }

    @Override  // android.view.View
    public void onAnimationStart() {
        super.onAnimationStart();
        Animation.AnimationListener animation$AnimationListener0 = this.b;
        if(animation$AnimationListener0 != null) {
            animation$AnimationListener0.onAnimationStart(this.getAnimation());
        }
    }

    @Override  // android.widget.ImageView
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        g g0 = this.p;
        if(g0 != null) {
            g0.stop();
            this.p.setVisible(this.getVisibility() == 0, false);
            this.requestLayout();
        }
    }

    @Override  // android.widget.ImageView
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        g g0 = this.p;
        if(g0 != null) {
            g0.stop();
            this.p.setVisible(false, false);
        }
    }

    @Override  // android.widget.ImageView
    public final void onDraw(Canvas canvas0) {
        super.onDraw(canvas0);
        if(this.n) {
            String s = this.g + "%";
            int v = this.getWidth() / 2 - s.length() * this.m / 4;
            int v1 = this.getHeight();
            canvas0.drawText(s, ((float)v), ((float)(this.m / 4 + v1 / 2)), this.k);
        }
    }

    @Override  // android.view.View
    public final void onLayout(boolean z, int v, int v1, int v2, int v3) {
        super.onLayout(z, v, v1, v2, v3);
        float f = this.getContext().getResources().getDisplayMetrics().density;
        int v4 = Math.min(this.getMeasuredWidth(), this.getMeasuredHeight());
        this.i = v4;
        if(v4 <= 0) {
            this.i = ((int)f) * 56;
        }
        if(this.getBackground() == null && this.r) {
            this.q = new ShapeDrawable(new OvalShape());
            G0.setElevation(this, f * 4.0f);
            this.q.getPaint().setColor(this.c);
            this.setBackgroundDrawable(this.q);
        }
        this.p.setBackgroundColor(this.c);
        this.p.setColorSchemeColors(this.s);
        this.p.setSizeParameters(((double)this.i), ((double)this.i), (this.j > 0 ? ((double)this.j) : ((double)((this.i - this.d * 2) / 4))), ((double)this.d), ((float)(this.e >= 0 ? this.e : this.d * 4)), (this.f >= 0 ? ((float)this.f) : ((float)(this.d * 2))));
        if(this.isShowArrow()) {
            this.p.showArrowOnFirstStart(true);
            this.p.setArrowScale(1.0f);
            this.p.showArrow(true);
        }
        super.setImageDrawable(null);
        super.setImageDrawable(this.p);
        this.p.setAlpha(0xFF);
        if(this.getVisibility() == 0) {
            this.p.start();
        }
    }

    @Override  // android.widget.ImageView
    public final void onMeasure(int v, int v1) {
        super.onMeasure(v, v1);
    }

    public void setAnimationListener(Animation.AnimationListener animation$AnimationListener0) {
        this.b = animation$AnimationListener0;
    }

    @Override  // android.view.View
    public void setBackgroundColor(int v) {
        if(this.getBackground() instanceof ShapeDrawable) {
            Resources resources0 = this.getResources();
            ((ShapeDrawable)this.getBackground()).getPaint().setColor(resources0.getColor(v));
        }
    }

    public void setCircleBackgroundEnabled(boolean z) {
        this.r = z;
    }

    public void setColorSchemeColors(int[] arr_v) {
        this.s = arr_v;
        g g0 = this.p;
        if(g0 != null) {
            g0.setColorSchemeColors(arr_v);
        }
    }

    public void setColorSchemeResources(int[] arr_v) {
        Resources resources0 = this.getResources();
        int[] arr_v1 = new int[arr_v.length];
        for(int v = 0; v < arr_v.length; ++v) {
            arr_v1[v] = resources0.getColor(arr_v[v]);
        }
        this.setColorSchemeColors(arr_v1);
    }

    @Override  // android.widget.ImageView
    public final void setImageDrawable(Drawable drawable0) {
    }

    @Override  // android.widget.ImageView
    public final void setImageResource(int v) {
    }

    @Override  // android.widget.ImageView
    public final void setImageURI(Uri uri0) {
        super.setImageURI(uri0);
    }

    public void setMax(int v) {
        this.h = v;
    }

    public void setProgress(int v) {
        if(this.getMax() > 0) {
            this.g = v;
        }
    }

    public void setShowArrow(boolean z) {
        this.o = z;
    }

    public void setShowProgressText(boolean z) {
        this.n = z;
    }

    @Override  // android.widget.ImageView
    public void setVisibility(int v) {
        super.setVisibility(v);
        g g0 = this.p;
        if(g0 != null) {
            g0.setVisible(v == 0, false);
            if(v != 0) {
                this.p.stop();
                return;
            }
            if(this.p.isRunning()) {
                this.p.stop();
            }
            this.p.start();
        }
    }
}

