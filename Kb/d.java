package kb;

import android.view.View.OnClickListener;
import android.view.View;
import ib.e;

public final class d implements View.OnClickListener {
    public final g b;

    public d(g g0) {
        super();
        this.b = g0;
    }

    @Override  // android.view.View$OnClickListener
    public void onClick(View view0) {
        ((e)this.b.b).onRequestGoInterestArticle(this.b.a);
    }
}

