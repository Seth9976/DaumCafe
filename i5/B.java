package I5;

import M5.J1;
import androidx.work.impl.r;
import c6.a;
import c6.c;
import com.google.firebase.concurrent.d;
import com.google.firebase.concurrent.e;
import com.google.firebase.concurrent.g;
import com.google.firebase.concurrent.h;
import f3.E;
import java.util.concurrent.Callable;
import java.util.concurrent.ScheduledFuture;
import java.util.concurrent.TimeUnit;
import m3.n;

public final class b implements a, h, o3.a {
    public final int b;
    public final long c;
    public final Object d;
    public final Object e;
    public final Object f;

    public b(Object object0, Object object1, long v, Object object2, int v1) {
        this.b = v1;
        this.d = object0;
        this.e = object1;
        this.c = v;
        this.f = object2;
        super();
    }

    public b(n n0, Iterable iterable0, E e0, long v) {
        this.b = 3;
        super();
        this.d = n0;
        this.e = iterable0;
        this.f = e0;
        this.c = v;
    }

    @Override  // com.google.firebase.concurrent.h
    public ScheduledFuture addCompleter(g g0) {
        if(this.b != 1) {
            ((e)this.d).getClass();
            r r0 = new r(((e)this.d), 1, ((Callable)this.e), g0);
            return ((e)this.d).c.schedule(r0, this.c, ((TimeUnit)this.f));
        }
        ((e)this.d).getClass();
        d d0 = new d(((e)this.d), ((Runnable)this.e), g0, 1);
        return ((e)this.d).c.schedule(d0, this.c, ((TimeUnit)this.f));
    }

    @Override  // o3.a
    public Object execute() {
        n3.r r0 = (n3.r)((n)this.d).c;
        r0.recordFailure(((Iterable)this.e));
        long v = ((n)this.d).g.getTime();
        r0.recordNextCallTime(((E)this.f), v + this.c);
        return null;
    }

    @Override  // c6.a
    public void handle(c c0) {
        ((I5.d)(((I5.a)c0.get()))).prepareNativeSession(((String)this.d), ((String)this.e), this.c, ((J1)this.f));
    }
}

