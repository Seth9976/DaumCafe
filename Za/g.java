package za;

import android.view.View.OnClickListener;
import android.view.View;
import net.daum.android.cafe.T0;

public final class g implements View.OnClickListener {
    public final i b;

    public g(i i0) {
        super();
        this.b = i0;
    }

    @Override  // android.view.View$OnClickListener
    public void onClick(View view0) {
        int v = view0.getId();
        i i0 = this.b;
        if(v == T0.error_layout_button_retry) {
            i0.b.load();
            return;
        }
        if(v == T0.error_layout_button_back) {
            i0.b.getOnBackPressedDispatcher().onBackPressed();
        }
    }
}

