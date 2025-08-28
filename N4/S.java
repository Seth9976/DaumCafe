package N4;

import java.util.concurrent.ExecutionException;

public final class s implements r {
    public final Object b;
    public final int c;
    public final O d;
    public int e;
    public int f;
    public int g;
    public Exception h;
    public boolean i;

    public s(int v, O o0) {
        super();
        this.b = new Object();
        this.c = v;
        this.d = o0;
    }

    public final void a() {
        int v = this.c;
        if(this.e + this.f + this.g == v) {
            O o0 = this.d;
            if(this.h != null) {
                o0.zza(new ExecutionException(this.f + " out of " + v + " underlying tasks failed", this.h));
                return;
            }
            if(this.i) {
                o0.zzc();
                return;
            }
            o0.zzb(null);
        }
    }

    @Override  // N4.r
    public final void onCanceled() {
        Object object0 = this.b;
        __monitor_enter(object0);
        try {
            ++this.g;
            this.i = true;
            this.a();
        }
        catch(Throwable throwable0) {
            __monitor_exit(object0);
            throw throwable0;
        }
        __monitor_exit(object0);
    }

    @Override  // N4.r
    public final void onFailure(Exception exception0) {
        Object object0 = this.b;
        __monitor_enter(object0);
        try {
            ++this.f;
            this.h = exception0;
            this.a();
        }
        catch(Throwable throwable0) {
            __monitor_exit(object0);
            throw throwable0;
        }
        __monitor_exit(object0);
    }

    @Override  // N4.r
    public final void onSuccess(Object object0) {
        Object object1 = this.b;
        __monitor_enter(object1);
        try {
            ++this.e;
            this.a();
        }
        catch(Throwable throwable0) {
            __monitor_exit(object1);
            throw throwable0;
        }
        __monitor_exit(object1);
    }
}

