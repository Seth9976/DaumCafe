package r;

import android.content.res.Resources;
import android.graphics.Rect;
import android.view.View.OnLayoutChangeListener;
import android.view.View;
import androidx.appcompat.widget.f;
import k.d;

public final class A1 implements View.OnLayoutChangeListener {
    public final f b;

    public A1(f f0) {
        super();
        this.b = f0;
    }

    @Override  // android.view.View$OnLayoutChangeListener
    public void onLayoutChange(View view0, int v, int v1, int v2, int v3, int v4, int v5, int v6, int v7) {
        int v10;
        f f0 = this.b;
        View view1 = f0.y;
        if(view1.getWidth() > 1) {
            Resources resources0 = f0.getContext().getResources();
            int v8 = f0.s.getPaddingLeft();
            Rect rect0 = new Rect();
            boolean z = l2.isLayoutRtl(f0);
            if(f0.N) {
                int v9 = resources0.getDimensionPixelSize(d.abc_dropdownitem_icon_width);
                v10 = resources0.getDimensionPixelSize(d.abc_dropdownitem_text_padding_left) + v9;
            }
            else {
                v10 = 0;
            }
            f0.q.getDropDownBackground().getPadding(rect0);
            f0.q.setDropDownHorizontalOffset((z ? -rect0.left : v8 - (rect0.left + v10)));
            f0.q.setDropDownWidth(view1.getWidth() + rect0.left + rect0.right + v10 - v8);
        }
    }
}

