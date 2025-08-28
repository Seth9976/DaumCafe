package net.daum.android.cafe.activity.write.memo.widget;

import Bb.v;
import Cb.j;
import android.content.Context;
import android.util.AttributeSet;
import android.widget.ScrollView;

public class WriteScrollView extends ScrollView {
    public j b;

    public WriteScrollView(Context context0) {
        super(context0);
    }

    public WriteScrollView(Context context0, AttributeSet attributeSet0) {
        super(context0, attributeSet0);
    }

    public WriteScrollView(Context context0, AttributeSet attributeSet0, int v) {
        super(context0, attributeSet0, v);
    }

    @Override  // android.view.View
    public final void onScrollChanged(int v, int v1, int v2, int v3) {
        super.onScrollChanged(v, v1, v2, v3);
        j j0 = this.b;
        if(j0 != null) {
            ((v)j0).onScrollChanged(v, v1, v2, v3);
        }
    }

    @Override  // android.widget.ScrollView
    public final void onSizeChanged(int v, int v1, int v2, int v3) {
        super.onSizeChanged(v, v1, v2, v3);
        j j0 = this.b;
        if(j0 != null) {
            ((v)j0).onScrollSizeChanged(v, v1, v2, v3);
        }
    }

    @Override  // android.view.View
    public boolean performClick() {
        return super.performClick();
    }

    public void setOnScrollViewListener(j j0) {
        this.b = j0;
    }
}

