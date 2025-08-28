package u5;

import android.view.View.OnLayoutChangeListener;
import android.view.View;

public final class l implements View.OnLayoutChangeListener {
    public final View b;
    public final m c;

    public l(m m0, View view0) {
        super();
        this.c = m0;
        this.b = view0;
    }

    @Override  // android.view.View$OnLayoutChangeListener
    public void onLayoutChange(View view0, int v, int v1, int v2, int v3, int v4, int v5, int v6, int v7) {
        View view1 = this.b;
        if(view1.getVisibility() == 0) {
            this.c.f(view1);
        }
    }
}

