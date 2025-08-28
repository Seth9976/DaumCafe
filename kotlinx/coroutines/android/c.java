package kotlinx.coroutines.android;

import kotlin.L;
import kotlinx.coroutines.r;

public final class c implements Runnable {
    public final r b;
    public final HandlerContext c;

    public c(r r0, HandlerContext handlerContext0) {
        this.b = r0;
        this.c = handlerContext0;
        super();
    }

    @Override
    public final void run() {
        this.b.resumeUndispatched(this.c, L.INSTANCE);
    }
}

