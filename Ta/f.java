package ta;

import android.view.View.OnClickListener;
import android.view.View;
import pa.t;

public final class f implements View.OnClickListener {
    public final int b;
    public final i c;

    public f(i i0, int v) {
        this.b = v;
        this.c = i0;
        super();
    }

    @Override  // android.view.View$OnClickListener
    public final void onClick(View view0) {
        switch(this.b) {
            case 0: {
                i i1 = this.c;
                h h1 = i1.b;
                if(h1 != null) {
                    ((t)h1).onClickDeleteFromMyFeed();
                }
                i1.dismiss();
                return;
            }
            case 1: {
                i i2 = this.c;
                h h2 = i2.b;
                if(h2 != null) {
                    ((t)h2).onClickUnsubscribeFromBoard();
                }
                i2.dismiss();
                return;
            }
            default: {
                i i0 = this.c;
                h h0 = i0.b;
                if(h0 != null) {
                    ((t)h0).onClickUnsubscribeFromAllBoard();
                }
                i0.dismiss();
            }
        }
    }
}

