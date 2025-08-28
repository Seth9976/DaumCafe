package ta;

import android.view.View.OnClickListener;
import android.view.View;
import pa.s;

public final class a implements View.OnClickListener {
    public final int b;
    public final e c;

    public a(e e0, int v) {
        this.b = v;
        this.c = e0;
        super();
    }

    @Override  // android.view.View$OnClickListener
    public final void onClick(View view0) {
        if(this.b != 0) {
            e e0 = this.c;
            d d0 = e0.b;
            if(d0 != null) {
                ((s)d0).onClickUnsubscribe();
            }
            e0.dismiss();
            return;
        }
        e e1 = this.c;
        d d1 = e1.b;
        if(d1 != null) {
            ((s)d1).onClickDeleteFromMyFeed();
        }
        e1.dismiss();
    }
}

