package kotlin.collections;

import V7.a;
import java.util.ListIterator;
import java.util.NoSuchElementException;

public final class u0 implements a, ListIterator {
    public static final u0 INSTANCE;

    static {
        u0.INSTANCE = new u0();  // 初始化器: Ljava/lang/Object;-><init>()V
    }

    @Override
    public void add(Object object0) {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }

    public void add(Void void0) {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }

    @Override
    public boolean hasNext() {
        return false;
    }

    @Override
    public boolean hasPrevious() {
        return false;
    }

    @Override
    public Object next() {
        return this.next();
    }

    public Void next() {
        throw new NoSuchElementException();
    }

    @Override
    public int nextIndex() {
        return 0;
    }

    @Override
    public Object previous() {
        return this.previous();
    }

    public Void previous() {
        throw new NoSuchElementException();
    }

    @Override
    public int previousIndex() {
        return -1;
    }

    @Override
    public void remove() {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }

    @Override
    public void set(Object object0) {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }

    public void set(Void void0) {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }
}

