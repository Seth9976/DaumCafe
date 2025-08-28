package kotlinx.coroutines.android;

import kotlinx.coroutines.r;

public final class f implements Runnable {
    public final r b;

    public f(r r0) {
        this.b = r0;
        super();
    }

    @Override
    public final void run() {
        g.access$updateChoreographerAndPostFrameCallback(this.b);
    }
}

