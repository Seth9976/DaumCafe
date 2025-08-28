package androidx.appcompat.widget;

import android.content.Context;
import android.util.AttributeSet;
import android.widget.LinearLayout;
import r.T1;

public class ActivityChooserView.InnerLayout extends LinearLayout {
    public static final int[] b;

    static {
        ActivityChooserView.InnerLayout.b = new int[]{0x10100D4};
    }

    public ActivityChooserView.InnerLayout(Context context0, AttributeSet attributeSet0) {
        super(context0, attributeSet0);
        T1 t10 = T1.obtainStyledAttributes(context0, attributeSet0, ActivityChooserView.InnerLayout.b);
        this.setBackgroundDrawable(t10.getDrawable(0));
        t10.recycle();
    }
}

