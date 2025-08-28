package N4;

public final class t extends a {
    public final O a;

    public t() {
        super();
        this.a = new O();
    }

    @Override  // N4.a
    public final boolean isCancellationRequested() {
        return this.a.isComplete();
    }

    @Override  // N4.a
    public final a onCanceledRequested(h h0) {
        n n0 = new n(h0);
        this.a.addOnSuccessListener(l.MAIN_THREAD, n0);
        return this;
    }

    public final void zza() {
        this.a.zze(null);
    }
}

