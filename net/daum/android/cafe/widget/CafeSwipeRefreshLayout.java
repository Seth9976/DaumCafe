package net.daum.android.cafe.widget;

import G1.p;
import android.content.Context;
import android.util.AttributeSet;
import kotlin.Metadata;
import kotlin.jvm.internal.A;
import kotlin.jvm.internal.s;
import net.daum.android.cafe.Q0;

@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000B\n\u0002\b\u0002\b\u0007\u0018\u00002\u00020\u0001B\u001D\b\u0007\u0012\u0006\u0010\u0002\u001A\u00020\u0003\u0012\n\b\u0002\u0010\u0004\u001A\u0004\u0018\u00010\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\u000E\u0010\b\u001A\u00020\t2\u0006\u0010\n\u001A\u00020\u000BJ\b\u0010\f\u001A\u00020\tH\u0014¨\u0006\r"}, d2 = {"Lnet/daum/android/cafe/widget/CafeSwipeRefreshLayout;", "Landroidx/swiperefreshlayout/widget/SwipeRefreshLayout;", "context", "Landroid/content/Context;", "attrs", "Landroid/util/AttributeSet;", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;)V", "setProgressBackgroundColorBy", "", "isNightMode", "", "onDetachedFromWindow", "app_prodRelease"}, k = 1, mv = {2, 2, 0}, xi = 0x30)
public final class CafeSwipeRefreshLayout extends p {
    public static final int $stable = 8;

    public CafeSwipeRefreshLayout(Context context0) {
        A.checkNotNullParameter(context0, "context");
        this(context0, null, 2, null);
    }

    public CafeSwipeRefreshLayout(Context context0, AttributeSet attributeSet0) {
        A.checkNotNullParameter(context0, "context");
        super(context0, attributeSet0);
        this.setColorSchemeResources(new int[]{Q0.line_red});
        this.setProgressBackgroundColorSchemeResource(Q0.bg_1_white);
    }

    public CafeSwipeRefreshLayout(Context context0, AttributeSet attributeSet0, int v, s s0) {
        if((v & 2) != 0) {
            attributeSet0 = null;
        }
        this(context0, attributeSet0);
    }

    @Override  // G1.p
    public final void onDetachedFromWindow() {
        try {
            super.onDetachedFromWindow();
        }
        catch(Exception unused_ex) {
        }
    }

    public final void setProgressBackgroundColorBy(boolean z) {
        this.setProgressBackgroundColorSchemeResource((z ? Q0.bg_only_black : Q0.bg_only_white));
    }
}

