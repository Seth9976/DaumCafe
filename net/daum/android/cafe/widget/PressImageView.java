package net.daum.android.cafe.widget;

import android.content.Context;
import android.graphics.Color;
import android.util.AttributeSet;
import androidx.appcompat.widget.AppCompatImageView;

public class PressImageView extends AppCompatImageView {
    public PressImageView(Context context0) {
        super(context0);
    }

    public PressImageView(Context context0, AttributeSet attributeSet0) {
        super(context0, attributeSet0);
    }

    public PressImageView(Context context0, AttributeSet attributeSet0, int v) {
        super(context0, attributeSet0, v);
    }

    @Override  // android.view.View
    public final void dispatchSetPressed(boolean z) {
        super.dispatchSetPressed(z);
        if(z) {
            this.setColorFilter(Color.argb(0x80, 0, 0, 0));
            return;
        }
        this.clearColorFilter();
    }
}

