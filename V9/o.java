package v9;

import android.view.View.OnClickListener;
import android.view.View;
import net.daum.android.cafe.activity.cafe.home.y;

public final class o implements View.OnClickListener {
    public final int b;
    public final s c;

    public o(s s0, int v) {
        this.b = v;
        this.c = s0;
        super();
    }

    @Override  // android.view.View$OnClickListener
    public final void onClick(View view0) {
        if(this.b != 0) {
            ((y)this.c).collapse();
            return;
        }
        ((y)this.c).expand();
    }
}

