package com.kakao.adfit.e;

import W7.d;
import android.content.Context;
import android.graphics.drawable.Animatable;
import android.graphics.drawable.AnimatedImageDrawable;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import android.view.View.MeasureSpec;
import android.view.ViewGroup.LayoutParams;
import android.widget.FrameLayout.LayoutParams;
import android.widget.FrameLayout;
import android.widget.ImageView.ScaleType;
import android.widget.ImageView;
import com.kakao.adfit.ads.R.string;
import kotlin.jvm.internal.A;
import kotlin.jvm.internal.s;

public final class c extends FrameLayout {
    public static final class a {
        private a() {
            super();
        }

        public a(s s0) {
            this();
        }
    }

    private int a;
    private int b;
    private final ImageView c;
    public static final a d;

    static {
        c.d = new a(null);
    }

    public c(Context context0, AttributeSet attributeSet0, int v) {
        A.checkNotNullParameter(context0, "context");
        super(context0, attributeSet0, v);
        this.b = -1;
        ImageView imageView0 = new ImageView(context0);
        imageView0.setScaleType(ImageView.ScaleType.FIT_CENTER);
        imageView0.setContentDescription(this.getResources().getText(string.adfit_talk_bizboard_expand_ad));
        this.c = imageView0;
        this.addView(imageView0, new FrameLayout.LayoutParams(0, 0, 0x800055));
    }

    private final void a() {
        int v = this.b;
        if(v == -1) {
            this.c.setImageDrawable(null);
            return;
        }
        this.c.setImageResource(v);
    }

    public static void a(c c0, int v, int v1, Object object0) {
        if((v1 & 1) != 0) {
            v = 0;
        }
        c0.a(v);
    }

    public final void a(int v) {
        Drawable drawable0 = this.c.getDrawable();
        AnimatedImageDrawable animatedImageDrawable0 = null;
        Animatable animatable0 = drawable0 instanceof Animatable ? ((Animatable)drawable0) : null;
        if(animatable0 == null) {
            return;
        }
        if(!animatable0.isRunning()) {
            Drawable drawable1 = this.c.getDrawable();
            if(drawable1 instanceof AnimatedImageDrawable) {
                animatedImageDrawable0 = (AnimatedImageDrawable)drawable1;
            }
            if(animatedImageDrawable0 != null) {
                animatedImageDrawable0.setRepeatCount(v);
            }
            animatable0.start();
        }
    }

    public final void b() {
        Drawable drawable0 = this.c.getDrawable();
        Animatable animatable0 = drawable0 instanceof Animatable ? ((Animatable)drawable0) : null;
        if(animatable0 == null) {
            return;
        }
        if(animatable0.isRunning()) {
            animatable0.stop();
            this.a();
        }
    }

    public final int getHintImageResId() {
        return this.b;
    }

    public final int getHintImageType() {
        return this.a;
    }

    @Override  // android.widget.FrameLayout
    public void onMeasure(int v, int v1) {
        if(View.MeasureSpec.getMode(v1) == 0x40000000) {
            int v2 = View.MeasureSpec.getSize(v1);
            if(v2 > 0) {
                ViewGroup.LayoutParams viewGroup$LayoutParams0 = this.c.getLayoutParams();
                viewGroup$LayoutParams0.width = d.roundToInt(88.5f * (((float)v2) / 82.0f));
                viewGroup$LayoutParams0.height = d.roundToInt(((float)v2) / 82.0f * 37.0f);
                this.c.setLayoutParams(viewGroup$LayoutParams0);
            }
        }
        super.onMeasure(v, v1);
    }

    public final void setHintImageResId(int v) {
        this.b = v;
        this.a();
        this.requestLayout();
    }

    public final void setHintImageType(int v) {
        this.a = v;
    }
}

