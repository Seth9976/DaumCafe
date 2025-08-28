package D9;

import android.view.View.OnClickListener;
import android.view.View;

public final class i implements View.OnClickListener {
    public final int b;
    public final View.OnClickListener c;

    public i(int v, View.OnClickListener view$OnClickListener0) {
        this.b = v;
        this.c = view$OnClickListener0;
        super();
    }

    @Override  // android.view.View$OnClickListener
    public final void onClick(View view0) {
        if(this.b != 0) {
            View.OnClickListener view$OnClickListener0 = this.c;
            if(view$OnClickListener0 != null) {
                view$OnClickListener0.onClick(view0);
            }
            return;
        }
        View.OnClickListener view$OnClickListener1 = this.c;
        if(view$OnClickListener1 != null) {
            view$OnClickListener1.onClick(view0);
        }
    }
}

