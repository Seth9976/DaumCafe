package androidx.compose.ui.node;

import U7.a;
import U7.l;
import androidx.compose.runtime.collection.e;
import java.util.List;

public final class t0 {
    public static final int $stable;
    public final e a;
    public final a b;

    static {
        t0.$stable = e.$stable;
    }

    public t0(e e0, a a0) {
        super();
        this.a = e0;
        this.b = a0;
    }

    public final void add(int v, Object object0) {
        this.a.add(v, object0);
        this.b.invoke();
    }

    public final List asList() {
        return this.a.asMutableList();
    }

    public final void clear() {
        this.a.clear();
        this.b.invoke();
    }

    public final void forEach(l l0) {
        e e0 = this.getVector();
        int v = e0.getSize();
        if(v > 0) {
            Object[] arr_object = e0.getContent();
            int v1 = 0;
            while(true) {
                l0.invoke(arr_object[v1]);
                ++v1;
                if(v1 >= v) {
                    break;
                }
            }
        }
    }

    public final Object get(int v) {
        return this.a.getContent()[v];
    }

    public final a getOnVectorMutated() {
        return this.b;
    }

    public final int getSize() {
        return this.a.getSize();
    }

    public final e getVector() {
        return this.a;
    }

    public final Object removeAt(int v) {
        Object object0 = this.a.removeAt(v);
        this.b.invoke();
        return object0;
    }
}

