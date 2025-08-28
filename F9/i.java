package F9;

import android.view.View.OnClickListener;
import android.view.View;
import wd.f;

public final class i implements View.OnClickListener {
    public final int b;
    public final l c;
    public final int d;

    public i(l l0, int v, int v1) {
        this.b = v1;
        this.c = l0;
        this.d = v;
        super();
    }

    @Override  // android.view.View$OnClickListener
    public final void onClick(View view0) {
        if(this.b != 0) {
            f f0 = this.c.c;
            if(f0 != null) {
                f0.onItemClick(view0, this.d);
            }
            return;
        }
        f f1 = this.c.b;
        if(f1 != null) {
            f1.onItemClick(view0, this.d);
        }
    }
}

