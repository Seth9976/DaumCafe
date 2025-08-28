package ib;

import android.view.View.OnClickListener;
import android.view.View;

public final class d implements View.OnClickListener {
    public final e b;

    public d(e e0) {
        super();
        this.b = e0;
    }

    @Override  // android.view.View$OnClickListener
    public void onClick(View view0) {
        this.b.loadInterestArticleList();
    }
}

