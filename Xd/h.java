package xd;

import android.view.View.OnClickListener;
import android.view.View;

public final class h implements View.OnClickListener {
    public final int b;
    public final i c;

    public h(i i0, int v) {
        this.b = v;
        this.c = i0;
        super();
    }

    @Override  // android.view.View$OnClickListener
    public final void onClick(View view0) {
        i i0 = this.c;
        if(this.b != 0) {
            i0.onSubscribeClick();
            return;
        }
        i0.onFavoriteClick();
    }
}

