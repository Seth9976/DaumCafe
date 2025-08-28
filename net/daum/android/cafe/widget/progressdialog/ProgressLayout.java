package net.daum.android.cafe.widget.progressdialog;

import Kd.e;
import Kd.f;
import android.content.Context;
import android.content.res.TypedArray;
import android.util.AttributeSet;
import android.view.animation.Animation;
import android.view.animation.AnimationUtils;
import android.widget.FrameLayout.LayoutParams;
import android.widget.FrameLayout;
import android.widget.ProgressBar;
import kotlin.Metadata;
import kotlin.jvm.internal.A;
import kotlin.jvm.internal.s;
import net.daum.android.cafe.N0;
import net.daum.android.cafe.Q0;
import net.daum.android.cafe.b1;
import net.daum.android.cafe.util.z0;

@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0004\b\u0007\u0018\u00002\u00020\u0001B\'\b\u0007\u0012\u0006\u0010\u0002\u001A\u00020\u0003\u0012\n\b\u0002\u0010\u0004\u001A\u0004\u0018\u00010\u0005\u0012\b\b\u0002\u0010\u0006\u001A\u00020\u0007¢\u0006\u0004\b\b\u0010\tJ\u0006\u0010\u000E\u001A\u00020\u000FJ\u0018\u0010\u0010\u001A\u00020\u000F2\u0006\u0010\u0002\u001A\u00020\u00032\u0006\u0010\u000B\u001A\u00020\u0007H\u0002J\u0006\u0010\u0011\u001A\u00020\u000FJ\u0006\u0010\u0012\u001A\u00020\u000FR\u000E\u0010\n\u001A\u00020\u0007X\u0082\u0004¢\u0006\u0002\n\u0000R\u000E\u0010\u000B\u001A\u00020\u0007X\u0082\u000E¢\u0006\u0002\n\u0000R\u0010\u0010\f\u001A\u0004\u0018\u00010\rX\u0082\u000E¢\u0006\u0002\n\u0000¨\u0006\u0013"}, d2 = {"Lnet/daum/android/cafe/widget/progressdialog/ProgressLayout;", "Landroid/widget/FrameLayout;", "context", "Landroid/content/Context;", "attrs", "Landroid/util/AttributeSet;", "defStyleAttr", "", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "backgroundColor", "indicatorBackgroundResId", "progressBar", "Landroid/widget/ProgressBar;", "setBackgroundTransparent", "", "addProgressCircle", "hide", "show", "app_prodRelease"}, k = 1, mv = {2, 2, 0}, xi = 0x30)
public final class ProgressLayout extends FrameLayout {
    public static final int $stable = 8;
    public final ProgressBar b;

    public ProgressLayout(Context context0) {
        A.checkNotNullParameter(context0, "context");
        this(context0, null, 0, 6, null);
    }

    public ProgressLayout(Context context0, AttributeSet attributeSet0) {
        A.checkNotNullParameter(context0, "context");
        this(context0, attributeSet0, 0, 4, null);
    }

    public ProgressLayout(Context context0, AttributeSet attributeSet0, int v) {
        A.checkNotNullParameter(context0, "context");
        super(context0, attributeSet0, v);
        TypedArray typedArray0 = this.getContext().obtainStyledAttributes(attributeSet0, b1.ProgressLayout);
        A.checkNotNullExpressionValue(typedArray0, "obtainStyledAttributes(...)");
        int v1 = typedArray0.getResourceId(b1.ProgressLayout_progress_background, Q0.bg_1_white);
        int v2 = typedArray0.getResourceId(b1.ProgressLayout_indicator_backgournd, 0);
        this.setBackgroundColor(context0.getColor(v1));
        int v3 = z0.dp2px(50);
        int v4 = z0.dp2px(11);
        this.b = new ProgressBar(context0);
        FrameLayout.LayoutParams frameLayout$LayoutParams0 = new FrameLayout.LayoutParams(v3, v3);
        frameLayout$LayoutParams0.gravity = 17;
        ProgressBar progressBar0 = this.b;
        if(progressBar0 != null) {
            progressBar0.setLayoutParams(frameLayout$LayoutParams0);
        }
        ProgressBar progressBar1 = this.b;
        if(progressBar1 != null) {
            progressBar1.setPadding(v4, v4, v4, v4);
        }
        ProgressBar progressBar2 = this.b;
        if(progressBar2 != null) {
            progressBar2.setIndeterminate(true);
        }
        ProgressBar progressBar3 = this.b;
        if(progressBar3 != null) {
            progressBar3.setBackgroundResource(v2);
        }
        z0.changeProgressColor(this.b, Q0.line_red);
        this.addView(this.b);
        ProgressBar progressBar4 = this.b;
        if(progressBar4 != null) {
            progressBar4.requestLayout();
        }
        typedArray0.recycle();
    }

    public ProgressLayout(Context context0, AttributeSet attributeSet0, int v, int v1, s s0) {
        if((v1 & 2) != 0) {
            attributeSet0 = null;
        }
        if((v1 & 4) != 0) {
            v = 0;
        }
        this(context0, attributeSet0, v);
    }

    public final void hide() {
        Animation animation0 = AnimationUtils.loadAnimation(this.getContext(), N0.fadeout_to_invisiable);
        animation0.setAnimationListener(new e(this));
        this.setClickable(false);
        this.clearAnimation();
        this.startAnimation(animation0);
    }

    public final void setBackgroundTransparent() {
        this.setBackgroundColor(0);
    }

    public final void show() {
        Animation animation0 = AnimationUtils.loadAnimation(this.getContext(), N0.fadein_from_half);
        animation0.setAnimationListener(new f(this));
        this.setClickable(true);
        this.clearAnimation();
        this.startAnimation(animation0);
    }
}

