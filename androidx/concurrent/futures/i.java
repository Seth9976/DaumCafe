package androidx.concurrent.futures;

import java.util.concurrent.Executor;

public final class i {
    public Object a;
    public l b;
    public n c;
    public boolean d;

    public void addCancellationListener(Runnable runnable0, Executor executor0) {
        n n0 = this.c;
        if(n0 != null) {
            n0.addListener(runnable0, executor0);
        }
    }

    @Override
    public final void finalize() {
        l l0 = this.b;
        if(l0 != null && !l0.isDone()) {
            CallbackToFutureAdapter.FutureGarbageCollectedException callbackToFutureAdapter$FutureGarbageCollectedException0 = new CallbackToFutureAdapter.FutureGarbageCollectedException("The completer object was garbage collected - this future would otherwise never complete. The tag was: " + this.a);
            l0.c.setException(callbackToFutureAdapter$FutureGarbageCollectedException0);
        }
        if(!this.d) {
            n n0 = this.c;
            if(n0 != null) {
                n0.set(null);
            }
        }
    }

    public boolean set(Object object0) {
        this.d = true;
        if(this.b == null || !this.b.c.set(object0)) {
            return false;
        }
        this.a = null;
        this.b = null;
        this.c = null;
        return true;
    }

    public boolean setCancelled() {
        this.d = true;
        if(this.b == null || !this.b.c.cancel(true)) {
            return false;
        }
        this.a = null;
        this.b = null;
        this.c = null;
        return true;
    }

    public boolean setException(Throwable throwable0) {
        this.d = true;
        if(this.b == null || !this.b.c.setException(throwable0)) {
            return false;
        }
        this.a = null;
        this.b = null;
        this.c = null;
        return true;
    }
}

