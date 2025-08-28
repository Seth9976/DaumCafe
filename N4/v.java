package N4;

import java.util.concurrent.Executor;

public final class v implements I {
    public final Executor b;
    public final c c;
    public final O d;

    public v(Executor executor0, c c0, O o0) {
        super();
        this.b = executor0;
        this.c = c0;
        this.d = o0;
    }

    @Override  // N4.I
    public final void zzc() {
        throw new UnsupportedOperationException();
    }

    @Override  // N4.I
    public final void zzd(j j0) {
        u u0 = new u(this, j0);
        this.b.execute(u0);
    }
}

