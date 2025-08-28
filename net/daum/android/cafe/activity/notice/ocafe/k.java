package net.daum.android.cafe.activity.notice.ocafe;

import G1.o;
import android.view.View.OnClickListener;
import android.view.View;
import kotlin.jvm.internal.A;
import net.daum.android.cafe.T0;

public final class k implements View.OnClickListener {
    public final n b;

    public k(n n0) {
        super();
        this.b = n0;
    }

    @Override  // android.view.View$OnClickListener
    public final void onClick(View view0) {
        if(view0.getId() == T0.error_layout_button_retry) {
            o o0 = this.b.e;
            if(o0 != null) {
                A.checkNotNull(o0);
                o0.onRefresh();
            }
        }
    }
}

