package kotlin.collections.builders;

import java.util.Collection;
import java.util.Iterator;
import java.util.Map.Entry;
import kotlin.jvm.internal.A;

public final class l extends a {
    public final MapBuilder b;

    public l(MapBuilder mapBuilder0) {
        A.checkNotNullParameter(mapBuilder0, "backing");
        super();
        this.b = mapBuilder0;
    }

    @Override  // kotlin.collections.q
    public boolean add(Object object0) {
        return this.add(((Map.Entry)object0));
    }

    public boolean add(Map.Entry map$Entry0) {
        A.checkNotNullParameter(map$Entry0, "element");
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
    public boolean containsAll(Collection collection0) {
        A.checkNotNullParameter(collection0, "elements");
        return this.b.containsAllEntries$kotlin_stdlib(collection0);
    }

    @Override  // kotlin.collections.builders.a
    public boolean containsEntry(Map.Entry map$Entry0) {
        A.checkNotNullParameter(map$Entry0, "element");
        return this.b.containsEntry$kotlin_stdlib(map$Entry0);
    }

    public final MapBuilder getBacking() {
        return this.b;
    }

    @Override  // kotlin.collections.q
    public int getSize() {
        return this.b.size();
    }

    @Override
    public boolean isEmpty() {
        return this.b.isEmpty();
    }

    @Override
    public Iterator iterator() {
        return this.b.entriesIterator$kotlin_stdlib();
    }

    @Override  // kotlin.collections.builders.a
    public boolean remove(Map.Entry map$Entry0) {
        A.checkNotNullParameter(map$Entry0, "element");
        return this.b.removeEntry$kotlin_stdlib(map$Entry0);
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

