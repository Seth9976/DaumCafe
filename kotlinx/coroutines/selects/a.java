package kotlinx.coroutines.selects;

import kotlin.L;

public final class a implements Runnable {
    public final n b;
    public final OnTimeout c;

    public a(n n0, OnTimeout onTimeout0) {
        this.b = n0;
        this.c = onTimeout0;
        super();
    }

    @Override
    public final void run() {
        this.b.trySelect(this.c, L.INSTANCE);
    }
}

