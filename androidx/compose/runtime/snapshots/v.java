package androidx.compose.runtime.snapshots;

import V7.h;
import java.util.Set;
import kotlin.jvm.internal.r;

public abstract class v implements h, Set {
    public final B b;

    public v(B b0) {
        super();
        this.b = b0;
    }

    @Override
    public void clear() {
        this.b.clear();
    }

    public final B getMap() {
        return this.b;
    }

    public int getSize() {
        return this.b.size();
    }

    @Override
    public boolean isEmpty() {
        return this.b.isEmpty();
    }

    @Override
    public final int size() {
        return this.getSize();
    }

    @Override
    public Object[] toArray() {
        return r.toArray(this);
    }

    @Override
    public Object[] toArray(Object[] arr_object) {
        return r.toArray(this, arr_object);
    }
}

