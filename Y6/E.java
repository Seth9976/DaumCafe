package y6;

import A7.g;
import android.view.View;

public final class e implements g {
    public final int b;
    public final View c;

    public e(View view0, int v) {
        this.b = v;
        this.c = view0;
        super();
    }

    @Override  // A7.g
    public final void accept(Object object0) {
        boolean z = ((Boolean)object0).booleanValue();
        switch(this.b) {
            case 0: {
                this.c.setClickable(z);
                return;
            }
            case 1: {
                this.c.setPressed(z);
                return;
            }
            case 2: {
                this.c.setActivated(z);
                return;
            }
            case 3: {
                this.c.setEnabled(z);
                return;
            }
            default: {
                this.c.setSelected(z);
            }
        }
    }
}

