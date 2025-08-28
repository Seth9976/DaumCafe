package androidx.collection;

import A.a;
import java.util.Iterator;
import java.util.Map.Entry;
import java.util.NoSuchElementException;

public final class d implements Iterator, Map.Entry {
    public int b;
    public int c;
    public boolean d;
    public final f e;

    public d(f f0) {
        super();
        this.e = f0;
        this.b = f0.size() - 1;
        this.c = -1;
    }

    @Override
    public boolean equals(Object object0) {
        if(!this.d) {
            throw new IllegalStateException("This container does not support retaining Map.Entry objects");
        }
        return object0 instanceof Map.Entry ? a.equal(((Map.Entry)object0).getKey(), this.e.keyAt(this.c)) && a.equal(((Map.Entry)object0).getValue(), this.e.valueAt(this.c)) : false;
    }

    @Override
    public Object getKey() {
        if(!this.d) {
            throw new IllegalStateException("This container does not support retaining Map.Entry objects");
        }
        return this.e.keyAt(this.c);
    }

    @Override
    public Object getValue() {
        if(!this.d) {
            throw new IllegalStateException("This container does not support retaining Map.Entry objects");
        }
        return this.e.valueAt(this.c);
    }

    @Override
    public boolean hasNext() {
        return this.c < this.b;
    }

    @Override
    public int hashCode() {
        if(!this.d) {
            throw new IllegalStateException("This container does not support retaining Map.Entry objects");
        }
        Object object0 = this.e.keyAt(this.c);
        Object object1 = this.e.valueAt(this.c);
        int v = 0;
        int v1 = object0 == null ? 0 : object0.hashCode();
        if(object1 != null) {
            v = object1.hashCode();
        }
        return v1 ^ v;
    }

    @Override
    public Object next() {
        return this.next();
    }

    public Map.Entry next() {
        if(!this.hasNext()) {
            throw new NoSuchElementException();
        }
        ++this.c;
        this.d = true;
        return this;
    }

    @Override
    public void remove() {
        if(!this.d) {
            throw new IllegalStateException();
        }
        this.e.removeAt(this.c);
        --this.c;
        --this.b;
        this.d = false;
    }

    @Override
    public Object setValue(Object object0) {
        if(!this.d) {
            throw new IllegalStateException("This container does not support retaining Map.Entry objects");
        }
        return this.e.setValueAt(this.c, object0);
    }

    @Override
    public String toString() {
        return this.getKey() + "=" + this.getValue();
    }
}

