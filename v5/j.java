package v5;

import android.widget.AutoCompleteTextView.OnDismissListener;

public final class j implements AutoCompleteTextView.OnDismissListener {
    public final l a;

    public j(l l0) {
        super();
        this.a = l0;
    }

    @Override  // android.widget.AutoCompleteTextView$OnDismissListener
    public final void onDismiss() {
        this.a.m = true;
        this.a.o = System.currentTimeMillis();
        this.a.o(false);
    }
}

