package androidx.browser.browseractions;

import android.content.Context;
import android.util.AttributeSet;
import android.view.View.MeasureSpec;
import android.widget.LinearLayout;
import w.a;

@Deprecated
public class BrowserActionsFallbackMenuView extends LinearLayout {
    public final int b;
    public final int c;

    public BrowserActionsFallbackMenuView(Context context0, AttributeSet attributeSet0) {
        super(context0, attributeSet0);
        this.b = this.getResources().getDimensionPixelOffset(a.browser_actions_context_menu_min_padding);
        this.c = this.getResources().getDimensionPixelOffset(a.browser_actions_context_menu_max_width);
    }

    @Override  // android.widget.LinearLayout
    public final void onMeasure(int v, int v1) {
        super.onMeasure(View.MeasureSpec.makeMeasureSpec(Math.min(this.getResources().getDisplayMetrics().widthPixels - this.b * 2, this.c), 0x40000000), v1);
    }
}

