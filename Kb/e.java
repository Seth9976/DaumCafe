package kb;

import android.view.View.OnClickListener;
import android.view.View;

public final class e implements View.OnClickListener {
    public final g b;

    public e(g g0) {
        super();
        this.b = g0;
    }

    @Override  // android.view.View$OnClickListener
    public void onClick(View view0) {
        ((ib.e)this.b.b).onRequestDeleteInterestArticle(this.b.a);
    }
}

