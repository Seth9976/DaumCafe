package u5;

import O4.l;
import android.content.Context;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import android.view.View;
import r.T1;

public final class b extends View {
    public final int customLayout;
    public final Drawable icon;
    public final CharSequence text;

    public b(Context context0) {
        this(context0, null);
    }

    public b(Context context0, AttributeSet attributeSet0) {
        super(context0, attributeSet0);
        T1 t10 = T1.obtainStyledAttributes(context0, attributeSet0, l.TabItem);
        this.text = t10.getText(l.TabItem_android_text);
        this.icon = t10.getDrawable(l.TabItem_android_icon);
        this.customLayout = t10.getResourceId(l.TabItem_android_layout, 0);
        t10.recycle();
    }
}

