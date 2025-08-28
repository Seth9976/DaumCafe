package androidx.concurrent.futures;

public final class b {
    public final Throwable a;
    public static final b b;

    static {
        b.b = new b(new AbstractResolvableFuture.Failure.1("Failure occurred while trying to finish a future."));
    }

    public b(Throwable throwable0) {
        super();
        throwable0.getClass();
        this.a = throwable0;
    }
}

