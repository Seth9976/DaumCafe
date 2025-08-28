package Q2;

import D0.c;
import androidx.lifecycle.y;
import java.util.HashMap;

public final class p implements o {
    public final y b;
    public final c c;

    public p(c c0, y y0) {
        super();
        this.c = c0;
        this.b = y0;
    }

    @Override  // Q2.o
    public void onDestroy() {
        ((HashMap)this.c.a).remove(this.b);
    }

    @Override  // Q2.o
    public void onStart() {
    }

    @Override  // Q2.o
    public void onStop() {
    }
}

