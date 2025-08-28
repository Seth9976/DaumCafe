package androidx.core.view;

import U7.l;
import V7.a;
import java.util.ArrayList;
import java.util.Iterator;
import kotlin.collections.n0;
import kotlin.collections.s0;

public final class m0 implements a, Iterator {
    public final l b;
    public final ArrayList c;
    public Iterator d;

    public m0(Iterator iterator0, l l0) {
        super();
        this.b = l0;
        this.c = new ArrayList();
        this.d = iterator0;
    }

    @Override
    public boolean hasNext() {
        return this.d.hasNext();
    }

    @Override
    public Object next() {
        Object object0 = this.d.next();
        Iterator iterator0 = (Iterator)this.b.invoke(object0);
        ArrayList arrayList0 = this.c;
        if(iterator0 != null && iterator0.hasNext()) {
            arrayList0.add(this.d);
            this.d = iterator0;
            return object0;
        }
        while(!this.d.hasNext() && !arrayList0.isEmpty()) {
            this.d = (Iterator)s0.last(arrayList0);
            n0.removeLast(arrayList0);
        }
        return object0;
    }

    @Override
    public void remove() {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }
}

