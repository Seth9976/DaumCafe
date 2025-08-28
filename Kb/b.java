package kb;

import android.view.View.OnClickListener;
import android.view.View;
import ib.e;
import xd.q;

public final class b implements View.OnClickListener {
    public final c b;

    public b(c c0) {
        super();
        this.b = c0;
    }

    @Override  // android.view.View$OnClickListener
    public void onClick(View view0) {
        c c0 = this.b;
        q q0 = c0.d;
        if(q0 == null) {
            ((e)c0.f).onRequestGetCafeList();
            return;
        }
        if(!q0.isShowing()) {
            c0.d.show();
        }
    }
}

