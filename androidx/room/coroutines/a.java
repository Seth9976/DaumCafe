package androidx.room.coroutines;

import B1.c;
import E9.f;
import U7.p;
import kotlin.jvm.internal.A;
import kotlin.l;
import kotlin.n;

public final class a implements g {
    public final c b;
    public final String c;
    public final l d;

    public a(c c0, String s) {
        A.checkNotNullParameter(c0, "driver");
        A.checkNotNullParameter(s, "fileName");
        super();
        this.b = c0;
        this.c = s;
        this.d = n.lazy(new f(this, 15));
    }

    @Override  // androidx.room.coroutines.g
    public void close() {
        ((d)this.d.getValue()).getDelegate().close();
    }

    @Override  // androidx.room.coroutines.g
    public Object useConnection(boolean z, p p0, kotlin.coroutines.d d0) {
        return p0.invoke(((d)this.d.getValue()), d0);
    }
}

