package r;

import L0.c;
import androidx.appcompat.widget.f;

public final class y1 implements Runnable {
    public final f b;

    public y1(f f0) {
        super();
        this.b = f0;
    }

    @Override
    public void run() {
        c c0 = this.b.P;
        if(c0 instanceof N1) {
            c0.changeCursor(null);
        }
    }
}

