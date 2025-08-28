package retrofit2;

import java.util.Objects;
import java.util.concurrent.Executor;
import okhttp3.w0;
import okio.j0;

public final class v implements h {
    public final Executor b;
    public final h c;

    public v(Executor executor0, h h0) {
        super();
        this.b = executor0;
        this.c = h0;
    }

    @Override  // retrofit2.h
    public void cancel() {
        this.c.cancel();
    }

    @Override
    public Object clone() {
        return this.clone();
    }

    @Override  // retrofit2.h
    public h clone() {
        h h0 = this.c.clone();
        return new v(this.b, h0);
    }

    @Override  // retrofit2.h
    public void enqueue(k k0) {
        Objects.requireNonNull(k0, "callback == null");
        u u0 = new u(this, k0);
        this.c.enqueue(u0);
    }

    @Override  // retrofit2.h
    public d0 execute() {
        return this.c.execute();
    }

    @Override  // retrofit2.h
    public boolean isCanceled() {
        return this.c.isCanceled();
    }

    @Override  // retrofit2.h
    public boolean isExecuted() {
        return this.c.isExecuted();
    }

    @Override  // retrofit2.h
    public w0 request() {
        return this.c.request();
    }

    @Override  // retrofit2.h
    public j0 timeout() {
        return this.c.timeout();
    }
}

