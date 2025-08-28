package com.kakao.adfit.e;

import android.content.Context;
import android.util.AttributeSet;
import android.view.View.MeasureSpec;
import android.widget.ImageView;
import kotlin.jvm.internal.A;

public final class b extends ImageView {
    public b(Context context0, AttributeSet attributeSet0, int v) {
        A.checkNotNullParameter(context0, "context");
        super(context0, attributeSet0, v);
    }

    @Override  // android.widget.ImageView
    public void onMeasure(int v, int v1) {
        if(View.MeasureSpec.getMode(v1) == 0x80000000) {
            v1 = View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(v1), 0x40000000);
        }
        super.onMeasure(v, v1);
    }
}

