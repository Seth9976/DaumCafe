package net.daum.android.cafe.util;

import android.content.Context;
import android.util.AttributeSet;
import android.view.View.MeasureSpec;
import android.widget.ScrollView;
import net.daum.android.cafe.b1;

public class MaxHeightScrollView extends ScrollView {
    public final int b;

    public MaxHeightScrollView(Context context0) {
        super(context0);
        this.b = 0x7FFFFFFF;
    }

    public MaxHeightScrollView(Context context0, AttributeSet attributeSet0) {
        super(context0, attributeSet0);
        this.b = 0x7FFFFFFF;
        this.b = this.getContext().obtainStyledAttributes(attributeSet0, b1.MaxHeightScrollView).getDimensionPixelSize(b1.MaxHeightScrollView_maxHeight, 0x7FFFFFFF);
    }

    @Override  // android.widget.ScrollView
    public final void onMeasure(int v, int v1) {
        int v2 = View.MeasureSpec.getSize(v1);
        int v3 = this.b;
        if(v2 > v3) {
            v1 = View.MeasureSpec.makeMeasureSpec(v3, 0x80000000);
        }
        super.onMeasure(v, v1);
        this.fullScroll(33);
    }
}

