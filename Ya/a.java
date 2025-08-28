package ya;

import android.view.KeyEvent;
import android.view.View.OnKeyListener;
import android.view.View;

public final class a implements View.OnKeyListener {
    public final d b;

    public a(d d0) {
        super();
        this.b = d0;
    }

    @Override  // android.view.View$OnKeyListener
    public boolean onKey(View view0, int v, KeyEvent keyEvent0) {
        if(v == 66 && keyEvent0.getAction() == 0) {
            this.b.h.addTag();
            return true;
        }
        return false;
    }
}

