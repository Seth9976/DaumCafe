package kotlin.collections.builders;

import java.util.Collection;
import java.util.Iterator;
import kotlin.jvm.internal.A;

public final class n extends kotlin.collections.n {
    public final MapBuilder b;

    public n(MapBuilder mapBuilder0) {
        A.checkNotNullParameter(mapBuilder0, "backing");
        super();
        this.b = mapBuilder0;
    }

    @Override  // kotlin.collections.n
    public boolean add(Object object0) {
        throw new UnsupportedOperationException();
    }

    @Override
    public boolean addAll(Collection collection0) {
        A.checkNotNullParameter(collection0, "elements");
        throw new UnsupportedOperationException();
    }

    @Override
    public void clear() {
        this.b.clear();
    }

    @Override
    public boolean contains(Object object0) {
        return this.b.containsValue(object0);
    }

    public final MapBuilder getBacking() {
        return this.b;
    }

    @Override  // kotlin.collections.n
    public int getSize() {
        return this.b.size();
    }

    @Override
    public boolean isEmpty() {
        return this.b.isEmpty();
    }

    @Override
    public Iterator iterator() {
        return this.b.valuesIterator$kotlin_stdlib();
    }

    @Override
    public boolean remove(Object object0) {
        return this.b.removeValue$kotlin_stdlib(object0);
    }

    @Override
    public boolean removeAll(Collection collection0) {
        A.checkNotNullParameter(collection0, "elements");
        this.b.checkIsMutable$kotlin_stdlib();
        return super.removeAll(collection0);
    }

    @Override
    public boolean retainAll(Collection collection0) {
        A.checkNotNullParameter(collection0, "elements");
        this.b.checkIsMutable$kotlin_stdlib();
        return super.retainAll(collection0);
    }
}

