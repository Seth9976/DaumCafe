package dagger.internal;

import java.util.Collection;
import java.util.Map;
import java.util.Set;

public final class c implements Map {
    public final Map b;

    public c(Map map0) {
        super();
        this.b = map0;
    }

    @Override
    public void clear() {
        throw new UnsupportedOperationException("Dagger map bindings are immutable");
    }

    @Override
    public boolean containsKey(Object object0) {
        if(!(object0 instanceof Class)) {
            throw new IllegalArgumentException("Key must be a class");
        }
        return this.b.containsKey(((Class)object0).getName());
    }

    @Override
    public boolean containsValue(Object object0) {
        return this.b.containsValue(object0);
    }

    @Override
    public Set entrySet() {
        throw new UnsupportedOperationException("Maps created with @LazyClassKey do not support usage of entrySet(). Consider @ClassKey instead.");
    }

    @Override
    public Object get(Object object0) {
        if(!(object0 instanceof Class)) {
            throw new IllegalArgumentException("Key must be a class");
        }
        return this.b.get(((Class)object0).getName());
    }

    @Override
    public boolean isEmpty() {
        return this.b.isEmpty();
    }

    @Override
    public Set keySet() {
        throw new UnsupportedOperationException("Maps created with @LazyClassKey do not support usage of keySet(). Consider @ClassKey instead.");
    }

    public static Map of(Map map0) {
        return new c(map0);
    }

    public Object put(Class class0, Object object0) {
        throw new UnsupportedOperationException("Dagger map bindings are immutable");
    }

    @Override
    public Object put(Object object0, Object object1) {
        return this.put(((Class)object0), object1);
    }

    @Override
    public void putAll(Map map0) {
        throw new UnsupportedOperationException("Dagger map bindings are immutable");
    }

    @Override
    public Object remove(Object object0) {
        throw new UnsupportedOperationException("Dagger map bindings are immutable");
    }

    @Override
    public int size() {
        return this.b.size();
    }

    @Override
    public Collection values() {
        return this.b.values();
    }
}

