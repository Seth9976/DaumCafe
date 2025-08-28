package net.daum.android.cafe.activity.cafe.view;

import android.view.View.OnClickListener;
import android.view.View;
import net.daum.android.cafe.T0;

public final class i implements View.OnClickListener {
    public final j b;

    public i(j j0) {
        super();
        this.b = j0;
    }

    @Override  // android.view.View$OnClickListener
    public void onClick(View view0) {
        if(view0.getId() == T0.error_layout_button_back) {
            this.b.b.finish();
        }
    }
}

