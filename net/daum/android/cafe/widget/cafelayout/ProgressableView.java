package net.daum.android.cafe.widget.cafelayout;

import android.content.Context;
import android.util.AttributeSet;
import android.view.View;
import android.widget.FrameLayout.LayoutParams;
import android.widget.FrameLayout;
import android.widget.ProgressBar;
import gb.m;
import kotlin.Metadata;
import kotlin.jvm.internal.A;
import kotlin.jvm.internal.s;
import net.daum.android.cafe.Q0;
import net.daum.android.cafe.util.z0;
import yd.d;

@Metadata(d1 = {"\u0000@\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\t\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\n\n\u0002\u0010\u000B\n\u0002\b\u0007\b\u0007\u0018\u0000 \"2\u00020\u0001:\u0001\"B\'\b\u0007\u0012\u0006\u0010\u0002\u001A\u00020\u0003\u0012\n\b\u0002\u0010\u0004\u001A\u0004\u0018\u00010\u0005\u0012\b\b\u0002\u0010\u0006\u001A\u00020\u0007¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u0010\u001A\u00020\u00112\u0006\u0010\u0012\u001A\u00020\rH\u0016J\b\u0010\u0013\u001A\u00020\u0011H\u0002J\u000E\u0010\u0014\u001A\u00020\u00112\u0006\u0010\u0015\u001A\u00020\u0007J\u000E\u0010\u0016\u001A\u00020\u00112\u0006\u0010\u0017\u001A\u00020\u000BJ\u000E\u0010\u0018\u001A\u00020\u00112\u0006\u0010\u0019\u001A\u00020\rJ\u0010\u0010\u001A\u001A\u00020\u00112\u0006\u0010\u001B\u001A\u00020\u001CH\u0016J\u0006\u0010\u001D\u001A\u00020\u0011R\u000E\u0010\n\u001A\u00020\u000BX\u0082\u000E¢\u0006\u0002\n\u0000R\u0010\u0010\f\u001A\u0004\u0018\u00010\rX\u0082\u000E¢\u0006\u0002\n\u0000R\u0010\u0010\u000E\u001A\u0004\u0018\u00010\u000FX\u0082\u000E¢\u0006\u0002\n\u0000R$\u0010\u001E\u001A\u00020\u001C2\u0006\u0010\u001E\u001A\u00020\u001C8F@FX\u0086\u000E¢\u0006\f\u001A\u0004\b\u001E\u0010\u001F\"\u0004\b \u0010!¨\u0006#"}, d2 = {"Lnet/daum/android/cafe/widget/cafelayout/ProgressableView;", "Landroid/widget/FrameLayout;", "context", "Landroid/content/Context;", "attrs", "Landroid/util/AttributeSet;", "defStyleAttr", "", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "changeDelayMillis", "", "childView", "Landroid/view/View;", "progressBar", "Landroid/widget/ProgressBar;", "onViewAdded", "", "child", "addProgressView", "setProgressColor", "color", "setDuration", "duration", "setView", "view", "setEnabled", "enabled", "", "showShortProgress", "isProgressing", "()Z", "setProgressing", "(Z)V", "Companion", "app_prodRelease"}, k = 1, mv = {2, 2, 0}, xi = 0x30)
public final class ProgressableView extends FrameLayout {
    public static final int $stable = 0;
    public static final long CHANGE_DELAY_MILLIS = 500L;
    public static final d Companion;
    public long b;
    public View c;
    public ProgressBar d;

    static {
        ProgressableView.Companion = new d(null);
        ProgressableView.$stable = 8;
    }

    public ProgressableView(Context context0) {
        A.checkNotNullParameter(context0, "context");
        this(context0, null, 0, 6, null);
    }

    public ProgressableView(Context context0, AttributeSet attributeSet0) {
        A.checkNotNullParameter(context0, "context");
        this(context0, attributeSet0, 0, 4, null);
    }

    public ProgressableView(Context context0, AttributeSet attributeSet0, int v) {
        A.checkNotNullParameter(context0, "context");
        super(context0, attributeSet0, v);
        this.b = 500L;
    }

    public ProgressableView(Context context0, AttributeSet attributeSet0, int v, int v1, s s0) {
        if((v1 & 2) != 0) {
            attributeSet0 = null;
        }
        if((v1 & 4) != 0) {
            v = 0;
        }
        this(context0, attributeSet0, v);
    }

    public final boolean isProgressing() {
        ProgressBar progressBar0 = this.d;
        A.checkNotNull(progressBar0);
        return progressBar0.getVisibility() == 0;
    }

    @Override  // android.view.ViewGroup
    public void onViewAdded(View view0) {
        A.checkNotNullParameter(view0, "child");
        super.onViewAdded(view0);
        if(this.isInEditMode()) {
            return;
        }
        if(this.c == null && this.getChildCount() == 1) {
            View view1 = this.getChildAt(0);
            A.checkNotNullExpressionValue(view1, "getChildAt(...)");
            this.setView(view1);
        }
    }

    public final void setDuration(long v) {
        this.b = v;
    }

    @Override  // android.view.View
    public void setEnabled(boolean z) {
        super.setEnabled(z);
        View view0 = this.c;
        if(view0 != null) {
            view0.setEnabled(z);
        }
    }

    public final void setProgressColor(int v) {
        ProgressBar progressBar0 = this.d;
        if(progressBar0 != null) {
            z0.changeProgressColor(progressBar0, v);
        }
    }

    public final void setProgressing(boolean z) {
        if(z) {
            View view0 = this.c;
            if(view0 != null) {
                view0.setVisibility(8);
            }
            ProgressBar progressBar0 = this.d;
            if(progressBar0 != null) {
                progressBar0.setVisibility(0);
            }
        }
        else {
            this.postDelayed(new m(this, 27), this.b);
        }
    }

    public final void setView(View view0) {
        A.checkNotNullParameter(view0, "view");
        if(view0.getParent() == null) {
            this.addView(view0);
        }
        this.c = view0;
        if(this.d == null) {
            ProgressBar progressBar0 = new ProgressBar(this.getContext());
            int v = z0.dp2px(20);
            FrameLayout.LayoutParams frameLayout$LayoutParams0 = new FrameLayout.LayoutParams(v, v);
            frameLayout$LayoutParams0.gravity = 17;
            progressBar0.setLayoutParams(frameLayout$LayoutParams0);
            progressBar0.setVisibility(8);
            this.d = progressBar0;
            z0.changeProgressColor(progressBar0, Q0.line_red);
            this.addView(this.d);
        }
    }

    public final void showShortProgress() {
        this.setProgressing(true);
        this.setProgressing(false);
    }
}

