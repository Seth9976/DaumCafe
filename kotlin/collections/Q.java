package kotlin.collections;

import V7.h;
import java.util.AbstractSet;
import java.util.Set;

public abstract class q extends AbstractSet implements h, Set {
    public q() {
        super();
    }

    @Override
    public abstract boolean add(Object arg1);

    public abstract int getSize();

    @Override
    public final int size() {
        return this.getSize();
    }
}

