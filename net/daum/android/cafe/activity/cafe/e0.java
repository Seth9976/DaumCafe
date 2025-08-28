package net.daum.android.cafe.activity.cafe;

import android.view.View.OnClickListener;
import android.view.View;
import net.daum.android.cafe.T0;

public final class e0 implements View.OnClickListener {
    public final InaccessibleCafeFragment b;

    public e0(InaccessibleCafeFragment inaccessibleCafeFragment0) {
        super();
        this.b = inaccessibleCafeFragment0;
    }

    @Override  // android.view.View$OnClickListener
    public void onClick(View view0) {
        int v = view0.getId();
        InaccessibleCafeFragment inaccessibleCafeFragment0 = this.b;
        if(v == T0.error_layout_button_back) {
            inaccessibleCafeFragment0.j();
            ((CafeActivity)inaccessibleCafeFragment0.getActivity()).loadCafeInfoAndBoardList();
            return;
        }
        if(v == T0.error_layout_button_retry) {
            ((CafeActivity)inaccessibleCafeFragment0.getActivity()).loadCafeInfoAndBoardList();
        }
    }
}

