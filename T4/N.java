package t4;

import android.os.Looper;
import java.util.concurrent.Executor;
import u4.s;
import z4.a;

public final class n {
    public final Executor a;
    public volatile Object b;
    public volatile l c;

    public n(Object object0, Looper looper0, String s) {
        super();
        this.a = new a(looper0);
        this.b = s.checkNotNull(object0, "Listener must not be null");
        this.c = new l(object0, s.checkNotEmpty(s));
    }

    public n(Object object0, Executor executor0, String s) {
        super();
        this.a = (Executor)s.checkNotNull(executor0, "Executor must not be null");
        this.b = s.checkNotNull(object0, "Listener must not be null");
        this.c = new l(object0, s.checkNotEmpty(s));
    }

    public void clear() {
        this.b = null;
        this.c = null;
    }

    public l getListenerKey() {
        return this.c;
    }

    public boolean hasListener() {
        return this.b != null;
    }

    public void notifyListener(m m0) {
        s.checkNotNull(m0, "Notifier must not be null");
        A0 a00 = new A0(this, m0);
        this.a.execute(a00);
    }
}

