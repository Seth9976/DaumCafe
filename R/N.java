package r;

import android.content.Context;
import android.view.View;
import androidx.appcompat.widget.b;
import k.a;
import q.B;
import q.L;
import q.t;

public final class n extends B {
    public final b m;

    public n(b b0, Context context0, L l0, View view0) {
        this.m = b0;
        super(context0, l0, view0, false, a.actionOverflowMenuStyle);
        if(!((t)l0.getItem()).isActionButton()) {
            View view1 = b0.k;
            if(view1 == null) {
                view1 = (View)b0.i;
            }
            this.setAnchorView(view1);
        }
        this.setPresenterCallback(b0.C);
    }

    @Override  // q.B
    public final void a() {
        this.m.z = null;
        this.m.D = 0;
        super.a();
    }
}

