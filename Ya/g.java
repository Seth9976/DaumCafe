package ya;

import android.view.View.OnFocusChangeListener;
import android.view.View;

public final class g implements View.OnFocusChangeListener {
    public final k b;

    public g(k k0) {
        super();
        this.b = k0;
    }

    @Override  // android.view.View$OnFocusChangeListener
    public void onFocusChange(View view0, boolean z) {
        k k0 = this.b;
        if(!k0.a.isEnabled()) {
            return;
        }
        k0.c(z);
    }
}

