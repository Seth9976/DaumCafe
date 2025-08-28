package S1;

import android.content.Intent;

public final class j implements Runnable {
    public final m b;
    public final Intent c;
    public final int d;

    public j(int v, m m0, Intent intent0) {
        super();
        this.b = m0;
        this.c = intent0;
        this.d = v;
    }

    @Override
    public void run() {
        this.b.add(this.c, this.d);
    }
}

