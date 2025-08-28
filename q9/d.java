package Q9;

import android.view.View.OnClickListener;
import android.view.View;

public final class d implements View.OnClickListener {
    public final int b;
    public final k c;

    public d(k k0, int v) {
        this.b = v;
        this.c = k0;
        super();
    }

    @Override  // android.view.View$OnClickListener
    public final void onClick(View view0) {
        switch(this.b) {
            case 0: {
                this.c.c.foldKeyboard();
                return;
            }
            case 1: {
                this.c.c.foldKeyboard();
                return;
            }
            default: {
                this.c.c.foldKeyboard();
            }
        }
    }
}

