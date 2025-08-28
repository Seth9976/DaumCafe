package e9;

import android.view.View.OnClickListener;
import android.view.View;
import net.daum.android.cafe.T0;

public final class d implements View.OnClickListener {
    public final g b;

    public d(g g0) {
        super();
        this.b = g0;
    }

    @Override  // android.view.View$OnClickListener
    public void onClick(View view0) {
        int v = view0.getId();
        g g0 = this.b;
        if(v == T0.error_layout_button_retry) {
            g0.m.loadArticle();
            return;
        }
        if(v == T0.error_layout_button_back) {
            g0.b.getOnBackPressedDispatcher().onBackPressed();
        }
    }
}

