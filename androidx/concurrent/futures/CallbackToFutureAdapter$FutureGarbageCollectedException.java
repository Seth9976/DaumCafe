package androidx.concurrent.futures;

final class CallbackToFutureAdapter.FutureGarbageCollectedException extends Throwable {
    public CallbackToFutureAdapter.FutureGarbageCollectedException(String s) {
        super(s);
    }

    @Override
    public Throwable fillInStackTrace() {
        __monitor_enter(this);
        __monitor_exit(this);
        return this;
    }
}

