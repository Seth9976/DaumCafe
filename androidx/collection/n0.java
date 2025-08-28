package androidx.collection;

import V7.h;
import java.util.Collection;
import java.util.Iterator;
import kotlin.jvm.internal.A;

public final class n0 extends ScatterSet.SetWrapper implements h {
    public final o0 c;

    public n0(o0 o00) {
        this.c = o00;
        super(o00);
    }

    @Override  // androidx.collection.ScatterSet$SetWrapper
    public boolean add(Object object0) {
        return this.c.add(object0);
    }

    @Override  // androidx.collection.ScatterSet$SetWrapper
    public boolean addAll(Collection collection0) {
        A.checkNotNullParameter(collection0, "elements");
        return this.c.addAll(collection0);
    }

    @Override  // androidx.collection.ScatterSet$SetWrapper
    public void clear() {
        this.c.clear();
    }

    @Override  // androidx.collection.ScatterSet$SetWrapper
    public Iterator iterator() {
        return new m0(this.c);
    }

    @Override  // androidx.collection.ScatterSet$SetWrapper
    public boolean remove(Object object0) {
        return this.c.remove(object0);
    }

    @Override  // androidx.collection.ScatterSet$SetWrapper
    public boolean removeAll(Collection collection0) {
        A.checkNotNullParameter(collection0, "elements");
        o0 o00 = this.c;
        int v = o00.getSize();
        for(Object object0: collection0) {
            o00.minusAssign(object0);
        }
        return v != o00.getSize();
    }

    @Override  // androidx.collection.ScatterSet$SetWrapper
    public boolean retainAll(Collection collection0) {
        A.checkNotNullParameter(collection0, "elements");
        o0 o00 = this.c;
        long[] arr_v = o00.metadata;
        int v = arr_v.length - 2;
        if(v >= 0) {
            boolean z = false;
            for(int v1 = 0; true; ++v1) {
                long v2 = arr_v[v1];
                if((~v2 << 7 & v2 & 0x8080808080808080L) != 0x8080808080808080L) {
                    int v3 = 8 - (~(v1 - v) >>> 0x1F);
                    for(int v4 = 0; v4 < v3; ++v4) {
                        if((0xFFL & v2) < 0x80L) {
                            int v5 = (v1 << 3) + v4;
                            if(!collection0.contains(o00.elements[v5])) {
                                o00.removeElementAt(v5);
                                z = true;
                            }
                        }
                        v2 >>= 8;
                    }
                    if(v3 != 8) {
                        return z;
                    }
                }
                if(v1 == v) {
                    break;
                }
            }
            return z;
        }
        return false;
    }
}

