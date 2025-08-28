package o5;

import android.widget.EditText;
import com.google.android.material.internal.V;
import com.google.android.material.search.b;
import com.google.android.material.search.d;

public final class l implements Runnable {
    public final int b;
    public final d c;

    public l(d d0, int v) {
        this.b = v;
        this.c = d0;
        super();
    }

    @Override
    public final void run() {
        switch(this.b) {
            case 0: {
                d d1 = this.c;
                EditText editText0 = d1.k;
                editText0.clearFocus();
                b b0 = d1.u;
                if(b0 != null) {
                    b0.requestFocus();
                }
                V.hideKeyboard(editText0, d1.A);
                return;
            }
            case 1: {
                d d2 = this.c;
                EditText editText1 = d2.k;
                if(editText1.requestFocus()) {
                    editText1.sendAccessibilityEvent(8);
                }
                V.showKeyboard(editText1, d2.A);
                return;
            }
            case 2: {
                this.c.show();
                return;
            }
            default: {
                d d0 = this.c;
                if(d0.y) {
                    d0.requestFocusAndShowKeyboard();
                }
            }
        }
    }
}

