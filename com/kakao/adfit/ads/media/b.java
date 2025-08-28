package com.kakao.adfit.ads.media;

import android.animation.ValueAnimator.AnimatorUpdateListener;
import android.animation.ValueAnimator;

public final class b implements ValueAnimator.AnimatorUpdateListener {
    public final int b;
    public final NativeAdTemplateLayout c;

    public b(NativeAdTemplateLayout nativeAdTemplateLayout0, int v) {
        this.b = v;
        this.c = nativeAdTemplateLayout0;
        super();
    }

    @Override  // android.animation.ValueAnimator$AnimatorUpdateListener
    public final void onAnimationUpdate(ValueAnimator valueAnimator0) {
        if(this.b != 0) {
            NativeAdTemplateLayout.a(this.c, valueAnimator0);
            return;
        }
        NativeAdTemplateLayout.b(this.c, valueAnimator0);
    }
}

