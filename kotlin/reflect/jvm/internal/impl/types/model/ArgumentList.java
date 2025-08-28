package kotlin.reflect.jvm.internal.impl.types.model;

import java.util.ArrayList;
import x8.j;
import x8.k;

public final class ArgumentList extends ArrayList implements j {
    public ArgumentList(int v) {
        super(v);
    }

    @Override
    public final boolean contains(Object object0) {
        return object0 instanceof k ? this.contains(((k)object0)) : false;
    }

    public boolean contains(k k0) {
        return super.contains(k0);
    }

    public int getSize() {
        return super.size();
    }

    @Override
    public final int indexOf(Object object0) {
        return object0 instanceof k ? this.indexOf(((k)object0)) : -1;
    }

    public int indexOf(k k0) {
        return super.indexOf(k0);
    }

    @Override
    public final int lastIndexOf(Object object0) {
        return object0 instanceof k ? this.lastIndexOf(((k)object0)) : -1;
    }

    public int lastIndexOf(k k0) {
        return super.lastIndexOf(k0);
    }

    @Override
    public final boolean remove(Object object0) {
        return object0 instanceof k ? this.remove(((k)object0)) : false;
    }

    public boolean remove(k k0) {
        return super.remove(k0);
    }

    @Override
    public final int size() {
        return this.getSize();
    }
}

