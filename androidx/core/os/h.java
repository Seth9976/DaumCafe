package androidx.core.os;

import H1.t;
import android.os.CancellationSignal;

public final class h {
    public boolean a;
    public g b;
    public CancellationSignal c;
    public boolean d;

    public h() {
        super();
    }

    public void cancel() {
        __monitor_enter(this);
        if(this.a) {
            __monitor_exit(this);
            return;
        }
        this.a = true;
        this.d = true;
        g g0 = this.b;
        CancellationSignal cancellationSignal0 = this.c;
        __monitor_exit(this);
        try {
            if(g0 != null) {
                ((t)g0).onCancel();
            }
            if(cancellationSignal0 != null) {
                cancellationSignal0.cancel();
            }
        }
        catch(Throwable throwable0) {
            __monitor_enter(this);
            try {
                this.d = false;
                this.notifyAll();
            }
            catch(Throwable throwable1) {
                __monitor_exit(this);
                throw throwable1;
            }
            __monitor_exit(this);
            throw throwable0;
        }
        __monitor_enter(this);
        try {
            this.d = false;
            this.notifyAll();
        }
        catch(Throwable throwable2) {
            __monitor_exit(this);
            throw throwable2;
        }
        __monitor_exit(this);
    }

    public Object getCancellationSignalObject() {
        __monitor_enter(this);
        try {
            if(this.c == null) {
                CancellationSignal cancellationSignal0 = new CancellationSignal();
                this.c = cancellationSignal0;
                if(this.a) {
                    cancellationSignal0.cancel();
                }
            }
        }
        catch(Throwable throwable0) {
            __monitor_exit(this);
            throw throwable0;
        }
        __monitor_exit(this);
        return this.c;
    }

    public boolean isCanceled() {
        __monitor_enter(this);
        __monitor_exit(this);
        return this.a;
    }

    public void setOnCancelListener(g g0) {
        __monitor_enter(this);
        while(this.d) {
            try {
                this.wait();
                continue;
            }
            catch(InterruptedException unused_ex) {
                continue;
            }
            catch(Throwable throwable0) {
            }
            __monitor_exit(this);
            throw throwable0;
        }
        if(this.b != g0) {
            this.b = g0;
            if(this.a && g0 != null) {
                __monitor_exit(this);
                ((t)g0).onCancel();
                return;
            }
            __monitor_exit(this);
            return;
        }
        __monitor_exit(this);
    }

    public void throwIfCanceled() {
        if(this.isCanceled()) {
            throw new OperationCanceledException();
        }
    }
}

