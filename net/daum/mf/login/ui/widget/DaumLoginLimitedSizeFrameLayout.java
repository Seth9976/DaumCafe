package net.daum.mf.login.ui.widget;

import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Rect;
import android.util.AttributeSet;
import android.view.View.MeasureSpec;
import android.widget.FrameLayout;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.jvm.internal.A;
import kotlin.jvm.internal.s;
import kotlin.t;
import net.daum.mf.login.g;

@Metadata(d1 = {"\u0000\u001C\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0005\b\u0000\u0018\u00002\u00020\u0001B1\b\u0007\u0012\u0006\u0010\u0003\u001A\u00020\u0002\u0012\n\b\u0002\u0010\u0005\u001A\u0004\u0018\u00010\u0004\u0012\b\b\u0003\u0010\u0007\u001A\u00020\u0006\u0012\b\b\u0003\u0010\b\u001A\u00020\u0006¢\u0006\u0004\b\t\u0010\n¨\u0006\u000B"}, d2 = {"Lnet/daum/mf/login/ui/widget/DaumLoginLimitedSizeFrameLayout;", "Landroid/widget/FrameLayout;", "Landroid/content/Context;", "context", "Landroid/util/AttributeSet;", "attrs", "", "defStyleAttr", "defStyleRes", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;II)V", "daum-login-sdk_release"}, k = 1, mv = {1, 9, 0}, xi = 0x30)
public final class DaumLoginLimitedSizeFrameLayout extends FrameLayout {
    public final int b;
    public final Rect c;

    public DaumLoginLimitedSizeFrameLayout(Context context0) {
        A.checkNotNullParameter(context0, "context");
        this(context0, null, 0, 0, 14, null);
    }

    public DaumLoginLimitedSizeFrameLayout(Context context0, AttributeSet attributeSet0) {
        A.checkNotNullParameter(context0, "context");
        this(context0, attributeSet0, 0, 0, 12, null);
    }

    public DaumLoginLimitedSizeFrameLayout(Context context0, AttributeSet attributeSet0, int v) {
        A.checkNotNullParameter(context0, "context");
        this(context0, attributeSet0, v, 0, 8, null);
    }

    public DaumLoginLimitedSizeFrameLayout(Context context0, AttributeSet attributeSet0, int v, int v1) {
        A.checkNotNullParameter(context0, "context");
        super(context0, attributeSet0, v, v1);
        Rect rect0 = new Rect();
        this.c = rect0;
        TypedArray typedArray0 = context0.obtainStyledAttributes(attributeSet0, g.LimitedSizeFrameLayout, v, v1);
        A.checkNotNullExpressionValue(typedArray0, "obtainStyledAttributes(...)");
        this.b = typedArray0.getDimensionPixelSize(g.LimitedSizeFrameLayout_lsl_max_width, 0);
        typedArray0.recycle();
        rect0.set(this.getPaddingLeft(), this.getPaddingTop(), this.getPaddingRight(), this.getPaddingBottom());
    }

    public DaumLoginLimitedSizeFrameLayout(Context context0, AttributeSet attributeSet0, int v, int v1, int v2, s s0) {
        if((v2 & 2) != 0) {
            attributeSet0 = null;
        }
        if((v2 & 4) != 0) {
            v = 0;
        }
        if((v2 & 8) != 0) {
            v1 = 0;
        }
        this(context0, attributeSet0, v, v1);
    }

    @Override  // android.widget.FrameLayout
    public final void onMeasure(int v, int v1) {
        Pair pair0;
        int v2 = View.MeasureSpec.getSize(v);
        Rect rect0 = this.c;
        int v3 = rect0.left;
        int v4 = v2 - v3 - rect0.right;
        int v5 = this.b;
        if(1 > v5 || v5 >= v4) {
            pair0 = t.to(v3, rect0.right);
        }
        else {
            int v6 = (v4 - v5) / 2;
            pair0 = t.to(((int)(v3 + v6)), ((int)(rect0.right + v6)));
        }
        this.setPadding(((Number)pair0.component1()).intValue(), rect0.top, ((Number)pair0.component2()).intValue(), rect0.bottom);
        super.onMeasure(v, v1);
    }
}

