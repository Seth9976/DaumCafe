package kotlin.sequences;

import V7.a;
import java.util.Iterator;
import java.util.NoSuchElementException;
import kotlin.jvm.internal.A;

public final class n implements a, Iterator {
    public Object b;
    public int c;
    public final o d;

    public n(o o0) {
        super();
        this.d = o0;
        this.c = -2;
    }

    public final void a() {
        Object object0;
        o o0 = this.d;
        if(this.c == -2) {
            object0 = o.access$getGetInitialValue$p(o0).invoke();
        }
        else {
            Object object1 = this.b;
            A.checkNotNull(object1);
            object0 = o.access$getGetNextValue$p(o0).invoke(object1);
        }
        this.b = object0;
        this.c = object0 == null ? 0 : 1;
    }

    public final Object getNextItem() {
        return this.b;
    }

    public final int getNextState() {
        return this.c;
    }

    @Override
    public boolean hasNext() {
        if(this.c < 0) {
            this.a();
        }
        return this.c == 1;
    }

    @Override
    public Object next() {
        if(this.c < 0) {
            this.a();
        }
        if(this.c == 0) {
            throw new NoSuchElementException();
        }
        Object object0 = this.b;
        A.checkNotNull(object0, "null cannot be cast to non-null type T of kotlin.sequences.GeneratorSequence");
        this.c = -1;
        return object0;
    }

    @Override
    public void remove() {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }

    public final void setNextItem(Object object0) {
        this.b = object0;
    }

    public final void setNextState(int v) {
        this.c = v;
    }
}

