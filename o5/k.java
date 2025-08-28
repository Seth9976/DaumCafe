package o5;

import android.view.View.OnClickListener;
import android.view.View;
import com.google.android.material.search.d;

public final class k implements View.OnClickListener {
    public final int b;
    public final d c;

    public k(d d0, int v) {
        this.b = v;
        this.c = d0;
        super();
    }

    @Override  // android.view.View$OnClickListener
    public final void onClick(View view0) {
        switch(this.b) {
            case 0: {
                this.c.hide();
                return;
            }
            case 1: {
                d d0 = this.c;
                d0.clearText();
                if(d0.y) {
                    d0.requestFocusAndShowKeyboard();
                }
                return;
            }
            default: {
                this.c.show();
            }
        }
    }
}

