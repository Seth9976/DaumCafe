package r;

import android.view.View.OnClickListener;
import android.view.View;

public final class s1 implements View.OnClickListener {
    public final v1 b;

    public s1(v1 v10) {
        super();
        this.b = v10;
    }

    @Override  // android.view.View$OnClickListener
    public void onClick(View view0) {
        ((t1)view0).getTab().select();
        v1 v10 = this.b;
        int v = v10.d.getChildCount();
        for(int v1 = 0; v1 < v; ++v1) {
            View view1 = v10.d.getChildAt(v1);
            view1.setSelected(view1 == view0);
        }
    }
}

