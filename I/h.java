package I;

import V7.c;
import java.util.ConcurrentModificationException;
import java.util.NoSuchElementException;
import kotlin.jvm.internal.A;
import kotlin.jvm.internal.M;

public class h extends f implements c {
    public static final int $stable = 8;
    public final g e;
    public Object f;
    public boolean g;
    public int h;

    public h(g g0, x[] arr_x) {
        super(g0.getNode$runtime_release(), arr_x);
        this.e = g0;
        this.h = g0.getModCount$runtime_release();
    }

    public final void c(int v, w w0, Object object0, int v1) {
        x[] arr_x = this.b;
        if(v1 * 5 > 30) {
            arr_x[v1].reset(w0.getBuffer$runtime_release(), w0.getBuffer$runtime_release().length, 0);
            while(!A.areEqual(arr_x[v1].currentKey(), object0)) {
                arr_x[v1].moveToNextKey();
            }
            this.c = v1;
            return;
        }
        int v2 = v >> v1 * 5 & 0x1F;
        if(w0.hasEntryAt$runtime_release(1 << v2)) {
            arr_x[v1].reset(w0.getBuffer$runtime_release(), w0.entryCount$runtime_release() * 2, w0.entryKeyIndex$runtime_release(1 << v2));
            this.c = v1;
            return;
        }
        int v3 = w0.nodeIndex$runtime_release(1 << v2);
        w w1 = w0.nodeAtIndex$runtime_release(v3);
        arr_x[v1].reset(w0.getBuffer$runtime_release(), w0.entryCount$runtime_release() * 2, v3);
        this.c(v, w1, object0, v1 + 1);
    }

    @Override  // I.f
    public Object next() {
        if(this.e.getModCount$runtime_release() != this.h) {
            throw new ConcurrentModificationException();
        }
        if(!this.hasNext()) {
            throw new NoSuchElementException();
        }
        this.f = this.b[this.c].currentKey();
        this.g = true;
        return super.next();
    }

    @Override  // I.f
    public void remove() {
        if(!this.g) {
            throw new IllegalStateException();
        }
        g g0 = this.e;
        if(this.hasNext()) {
            Object object0 = this.b[this.c].currentKey();
            Object object1 = this.f;
            M.asMutableMap(g0).remove(object1);
            this.c((object0 == null ? 0 : object0.hashCode()), g0.getNode$runtime_release(), object0, 0);
        }
        else {
            Object object2 = this.f;
            M.asMutableMap(g0).remove(object2);
        }
        this.f = null;
        this.g = false;
        this.h = g0.getModCount$runtime_release();
    }

    public final void setValue(Object object0, Object object1) {
        g g0 = this.e;
        if(!g0.containsKey(object0)) {
            return;
        }
        if(this.hasNext()) {
            Object object2 = this.b[this.c].currentKey();
            g0.put(object0, object1);
            this.c((object2 == null ? 0 : object2.hashCode()), g0.getNode$runtime_release(), object2, 0);
        }
        else {
            g0.put(object0, object1);
        }
        this.h = g0.getModCount$runtime_release();
    }
}

