package io.reactivex.disposables;

final class RunnableDisposable extends ReferenceDisposable {
    private static final long serialVersionUID = 0x8DEDA7D87411765FL;

    public RunnableDisposable(Runnable runnable0) {
        super(runnable0);
    }

    @Override  // io.reactivex.disposables.ReferenceDisposable
    public void onDisposed(Object object0) {
        this.onDisposed(((Runnable)object0));
    }

    public void onDisposed(Runnable runnable0) {
        runnable0.run();
    }

    @Override
    public String toString() {
        return "RunnableDisposable(disposed=" + this.isDisposed() + ", " + this.get() + ")";
    }
}

