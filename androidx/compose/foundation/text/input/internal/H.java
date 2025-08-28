package androidx.compose.foundation.text.input.internal;

import java.util.function.IntConsumer;

public final class h implements Runnable {
    public final int b;
    public final IntConsumer c;
    public final int d;

    public h(IntConsumer intConsumer0, int v, int v1) {
        this.b = v1;
        this.c = intConsumer0;
        this.d = v;
        super();
    }

    @Override
    public final void run() {
        if(this.b != 0) {
            this.c.accept(this.d);
            return;
        }
        this.c.accept(this.d);
    }
}

