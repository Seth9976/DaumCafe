package kotlin.sequences;

import U7.p;
import V7.a;
import java.util.Iterator;

public final class r implements a, Iterator {
    public final Iterator b;
    public final Iterator c;
    public final s d;

    public r(s s0) {
        super();
        this.d = s0;
        this.b = s.access$getSequence1$p(s0).iterator();
        this.c = s.access$getSequence2$p(s0).iterator();
    }

    public final Iterator getIterator1() {
        return this.b;
    }

    public final Iterator getIterator2() {
        return this.c;
    }

    // 去混淆评级： 低(20)
    @Override
    public boolean hasNext() {
        return this.b.hasNext() && this.c.hasNext();
    }

    @Override
    public Object next() {
        p p0 = s.access$getTransform$p(this.d);
        Object object0 = this.b.next();
        Object object1 = this.c.next();
        return p0.invoke(object0, object1);
    }

    @Override
    public void remove() {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }
}

