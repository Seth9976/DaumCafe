package N4;

import java.util.concurrent.Executor;

public final class x implements I, d, f, g {
    public final Executor b;
    public final c c;
    public final O d;

    public x(Executor executor0, c c0, O o0) {
        super();
        this.b = executor0;
        this.c = c0;
        this.d = o0;
    }

    @Override  // N4.d
    public final void onCanceled() {
        this.d.zzc();
    }

    @Override  // N4.f
    public final void onFailure(Exception exception0) {
        this.d.zza(exception0);
    }

    @Override  // N4.g
    public final void onSuccess(Object object0) {
        this.d.zzb(object0);
    }

    @Override  // N4.I
    public final void zzc() {
        throw new UnsupportedOperationException();
    }

    @Override  // N4.I
    public final void zzd(j j0) {
        w w0 = new w(this, j0);
        this.b.execute(w0);
    }
}

