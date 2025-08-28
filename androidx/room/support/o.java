package androidx.room.support;

import C1.l;
import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.internal.A;

public final class o implements l {
    public final ArrayList b;

    public o() {
        super();
        this.b = new ArrayList();
    }

    public final void a(int v, Object object0) {
        ArrayList arrayList0 = this.b;
        if(v - 1 >= arrayList0.size()) {
            int v1 = arrayList0.size();
            if(v1 <= v - 1) {
                while(true) {
                    arrayList0.add(null);
                    if(v1 == v - 1) {
                        break;
                    }
                    ++v1;
                }
            }
        }
        arrayList0.set(v - 1, object0);
    }

    @Override  // C1.l
    public void bindBlob(int v, byte[] arr_b) {
        A.checkNotNullParameter(arr_b, "value");
        this.a(v, arr_b);
    }

    @Override  // C1.l
    public void bindDouble(int v, double f) {
        this.a(v, f);
    }

    @Override  // C1.l
    public void bindLong(int v, long v1) {
        this.a(v, v1);
    }

    @Override  // C1.l
    public void bindNull(int v) {
        this.a(v, null);
    }

    @Override  // C1.l
    public void bindString(int v, String s) {
        A.checkNotNullParameter(s, "value");
        this.a(v, s);
    }

    @Override  // C1.l
    public void clearBindings() {
        this.b.clear();
    }

    @Override
    public void close() {
    }

    public final List getBindArgsCache$room_runtime_release() {
        return this.b;
    }
}

