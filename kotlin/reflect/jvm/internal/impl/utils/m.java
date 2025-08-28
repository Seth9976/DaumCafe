package kotlin.reflect.jvm.internal.impl.utils;

import java.util.Iterator;
import java.util.NoSuchElementException;

public final class m implements Iterator {
    public static final m b;

    static {
        m.b = new m();  // 初始化器: Ljava/lang/Object;-><init>()V
    }

    public static m getInstance() {
        return m.b;
    }

    @Override
    public boolean hasNext() {
        return false;
    }

    @Override
    public Object next() {
        throw new NoSuchElementException();
    }

    @Override
    public void remove() {
        throw new IllegalStateException();
    }
}

