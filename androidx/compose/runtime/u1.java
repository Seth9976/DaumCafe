package androidx.compose.runtime;

import V7.a;
import java.util.ArrayList;
import java.util.Iterator;

public final class U1 implements a, Iterable, Iterator {
    public final x1 b;
    public final int c;
    public final int d;
    public final int e;
    public final g f;
    public int g;

    public U1(x1 x10, int v, j0 j00) {
        super();
        this.b = x10;
        int v1 = z1.access$dataAnchor(x10.getGroups(), v);
        this.c = v1;
        this.d = j00.getDataStartOffset();
        this.e = j00.getDataEndOffset() > 0 ? j00.getDataEndOffset() : (v + 1 >= x10.getGroupsSize() ? x10.getSlotsSize() : z1.access$dataAnchor(x10.getGroups(), v + 1)) - v1;
        g g0 = new g();
        ArrayList arrayList0 = j00.getGroups();
        if(arrayList0 != null) {
            int v2 = arrayList0.size();
            for(int v3 = 0; v3 < v2; ++v3) {
                Object object0 = arrayList0.get(v3);
                if(object0 instanceof j0) {
                    g0.setRange(((j0)object0).getDataStartOffset(), ((j0)object0).getDataEndOffset());
                }
            }
        }
        this.f = g0;
        this.g = g0.nextClear(this.d);
    }

    public final x1 getTable() {
        return this.b;
    }

    @Override
    public boolean hasNext() {
        return this.g < this.e;
    }

    @Override
    public Iterator iterator() {
        return this;
    }

    @Override
    public Object next() {
        Object object0 = this.g < 0 || this.g >= this.e ? null : this.b.getSlots()[this.c + this.g];
        this.g = this.f.nextClear(this.g + 1);
        return object0;
    }

    @Override
    public void remove() {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }
}

