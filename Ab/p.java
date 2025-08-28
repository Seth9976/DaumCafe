package Ab;

import java.util.concurrent.Callable;

public final class p implements Callable {
    public final u b;
    public final boolean c;

    public p(u u0, boolean z) {
        super();
        this.b = u0;
        this.c = z;
    }

    @Override
    public final Object call() {
        return this.b.a.getTempWriteCount(this.c);
    }
}

