package U6;

import android.view.View;
import android.widget.PopupWindow;

public final class m implements Runnable {
    public final int b;
    public final p c;

    public m(p p0, int v) {
        this.b = v;
        this.c = p0;
        super();
    }

    @Override
    public final void run() {
        switch(this.b) {
            case 0: {
                this.c.e.dismiss();
                return;
            }
            case 1: {
                View view0 = this.c.i.getContentView();
                this.c.g(view0);
                return;
            }
            case 2: {
                View view1 = this.c.i.getContentView();
                this.c.f(view1);
                return;
            }
            default: {
                p p0 = this.c;
                for(Object object0: p0.k.values()) {
                    PopupWindow popupWindow0 = (PopupWindow)object0;
                    if(popupWindow0 != p0.e) {
                        popupWindow0.dismiss();
                    }
                }
            }
        }
    }
}

