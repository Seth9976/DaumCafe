package net.daum.android.cafe.widget;

import android.animation.ObjectAnimator;
import android.content.Context;
import android.util.AttributeSet;
import android.view.animation.DecelerateInterpolator;
import androidx.core.widget.ContentLoadingProgressBar;
import gb.m;
import net.daum.android.cafe.S0;
import u0.h;

public class SmoothProgressBar extends ContentLoadingProgressBar {
    public m h;
    public static final int i;

    public SmoothProgressBar(Context context0) {
        super(context0);
    }

    public SmoothProgressBar(Context context0, AttributeSet attributeSet0) {
        super(context0, attributeSet0);
        this.setIndeterminate(false);
        this.setHorizontalScrollBarEnabled(true);
        this.setMax(10000);
        this.setProgressDrawable(h.getDrawable(context0, S0.progressbar_webview));
    }

    public void setLoading(boolean z) {
        if(z) {
            this.setProgress(0);
            this.setProgressAnimate(30);
            return;
        }
        this.setProgressAnimate(100);
        m m0 = new m(this, 26);
        this.h = m0;
        this.postDelayed(m0, 1000L);
    }

    private void setProgressAnimate(int v) {
        if(v > 0) {
            this.setVisibility(0);
        }
        m m0 = this.h;
        if(m0 != null) {
            this.removeCallbacks(m0);
        }
        ObjectAnimator objectAnimator0 = ObjectAnimator.ofInt(this, "progress", new int[]{this.getProgress(), v * 100});
        objectAnimator0.setDuration(500L);
        objectAnimator0.setInterpolator(new DecelerateInterpolator());
        objectAnimator0.start();
    }
}

