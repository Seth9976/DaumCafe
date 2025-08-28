package be;

import androidx.compose.animation.j0;
import java.util.concurrent.CountDownLatch;

public final class c extends a {
    public final CountDownLatch e;

    public c() {
        super(j0.r(new StringBuilder(), Zd.c.okHttpName, " awaitIdle"), false);
        this.e = new CountDownLatch(1);
    }

    public final CountDownLatch getLatch() {
        return this.e;
    }

    @Override  // be.a
    public long runOnce() {
        this.e.countDown();
        return -1L;
    }
}

