package okhttp3;

import V7.c;
import java.io.Closeable;
import java.io.IOException;
import java.util.Iterator;
import java.util.NoSuchElementException;
import kotlin.jvm.internal.A;
import okhttp3.internal.cache.k;
import okio.N;

public final class l implements c, Iterator {
    public final Iterator b;
    public String c;
    public boolean d;

    public l(m m0) {
        super();
        this.b = m0.getCache$okhttp().snapshots();
    }

    @Override
    public boolean hasNext() {
        Closeable closeable0;
        if(this.c != null) {
            return true;
        }
        this.d = false;
    label_3:
        Iterator iterator0 = this.b;
        if(iterator0.hasNext()) {
            try {
                Object object0 = iterator0.next();
                closeable0 = (Closeable)object0;
            }
            catch(IOException unused_ex) {
                goto label_3;
            }
            try {
                this.c = N.buffer(((k)closeable0).getSource(0)).readUtf8LineStrict();
                goto label_12;
            }
            catch(Throwable throwable0) {
                try {
                    kotlin.io.c.closeFinally(closeable0, throwable0);
                    throw throwable0;
                label_12:
                    kotlin.io.c.closeFinally(closeable0, null);
                    return true;
                }
                catch(IOException unused_ex) {
                    goto label_3;
                }
            }
        }
        return false;
    }

    @Override
    public Object next() {
        return this.next();
    }

    public String next() {
        if(!this.hasNext()) {
            throw new NoSuchElementException();
        }
        String s = this.c;
        A.checkNotNull(s);
        this.c = null;
        this.d = true;
        return s;
    }

    @Override
    public void remove() {
        if(!this.d) {
            throw new IllegalStateException("remove() before next()");
        }
        this.b.remove();
    }
}

