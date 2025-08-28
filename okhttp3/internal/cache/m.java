package okhttp3.internal.cache;

import V7.c;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.NoSuchElementException;
import kotlin.jvm.internal.A;

public final class m implements c, Iterator {
    public final Iterator b;
    public k c;
    public k d;
    public final n e;

    public m(n n0) {
        super();
        this.e = n0;
        Iterator iterator0 = new ArrayList(n0.getLruEntries$okhttp().values()).iterator();
        A.checkNotNullExpressionValue(iterator0, "ArrayList(lruEntries.values).iterator()");
        this.b = iterator0;
    }

    @Override
    public boolean hasNext() {
        if(this.c != null) {
            return true;
        }
        n n0 = this.e;
        __monitor_enter(n0);
        try {
            if(!n0.getClosed$okhttp()) {
                while(true) {
                    if(!this.b.hasNext()) {
                        goto label_19;
                    }
                    Object object0 = this.b.next();
                    j j0 = (j)object0;
                    if(j0 != null) {
                        k k0 = j0.snapshot$okhttp();
                        if(k0 != null) {
                            this.c = k0;
                            goto label_16;
                        }
                    }
                }
            }
            goto label_21;
        }
        catch(Throwable throwable0) {
            __monitor_exit(n0);
            throw throwable0;
        }
    label_16:
        __monitor_exit(n0);
        return true;
    label_19:
        __monitor_exit(n0);
        return false;
    label_21:
        __monitor_exit(n0);
        return false;
    }

    @Override
    public Object next() {
        return this.next();
    }

    public k next() {
        if(!this.hasNext()) {
            throw new NoSuchElementException();
        }
        k k0 = this.c;
        this.d = k0;
        this.c = null;
        A.checkNotNull(k0);
        return k0;
    }

    @Override
    public void remove() {
        k k0 = this.d;
        if(k0 == null) {
            throw new IllegalStateException("remove() before next()");
        }
        try {
            this.e.remove(k0.key());
        }
        catch(IOException throwable0) {
            this.d = null;
            throw throwable0;
        }
        catch(Throwable unused_ex) {
        }
        this.d = null;
    }
}

