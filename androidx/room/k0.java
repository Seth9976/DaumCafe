package androidx.room;

import C1.l;
import kotlin.jvm.internal.A;

public final class k0 implements l {
    public final m0 b;

    public k0(m0 m00) {
        super();
        this.b = m00;
    }

    @Override  // C1.l
    public void bindBlob(int v, byte[] arr_b) {
        A.checkNotNullParameter(arr_b, "value");
        this.b.bindBlob(v, arr_b);
    }

    @Override  // C1.l
    public void bindDouble(int v, double f) {
        this.b.bindDouble(v, f);
    }

    @Override  // C1.l
    public void bindLong(int v, long v1) {
        this.b.bindLong(v, v1);
    }

    @Override  // C1.l
    public void bindNull(int v) {
        this.b.bindNull(v);
    }

    @Override  // C1.l
    public void bindString(int v, String s) {
        A.checkNotNullParameter(s, "value");
        this.b.bindString(v, s);
    }

    @Override  // C1.l
    public void clearBindings() {
        this.b.clearBindings();
    }

    @Override
    public void close() {
        this.b.close();
    }
}

