package r;

import android.view.View.OnClickListener;
import android.view.View;
import p.c;

public final class g implements View.OnClickListener {
    public final c b;

    public g(c c0) {
        super();
        this.b = c0;
    }

    @Override  // android.view.View$OnClickListener
    public void onClick(View view0) {
        this.b.finish();
    }
}

