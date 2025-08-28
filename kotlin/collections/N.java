package kotlin.collections;

import V7.b;
import java.util.AbstractCollection;
import java.util.Collection;

public abstract class n extends AbstractCollection implements b, Collection {
    @Override
    public abstract boolean add(Object arg1);

    public abstract int getSize();

    @Override
    public final int size() {
        return this.getSize();
    }
}

