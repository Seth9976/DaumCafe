package kotlin.collections;

import Ac.c;
import V7.a;
import java.util.Collection;
import java.util.Map.Entry;
import java.util.Map;
import java.util.Set;
import kotlin.jvm.internal.A;

public abstract class m implements a, Map {
    public static final h Companion;
    public volatile j b;
    public volatile l c;

    static {
        m.Companion = new h(null);
    }

    public final Map.Entry a(Object object0) {
        for(Object object1: this.entrySet()) {
            if(A.areEqual(((Map.Entry)object1).getKey(), object0)) {
                return (Map.Entry)object1;
            }
            if(false) {
                break;
            }
        }
        return null;
    }

    @Override
    public void clear() {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }

    public final boolean containsEntry$kotlin_stdlib(Map.Entry map$Entry0) {
        if(map$Entry0 == null) {
            return false;
        }
        Object object0 = map$Entry0.getKey();
        Object object1 = map$Entry0.getValue();
        A.checkNotNull(this, "null cannot be cast to non-null type kotlin.collections.Map<K of kotlin.collections.MapsKt__MapsKt.get, V of kotlin.collections.MapsKt__MapsKt.get>");
        Object object2 = this.get(object0);
        if(!A.areEqual(object1, object2)) {
            return false;
        }
        if(object2 == null) {
            A.checkNotNull(this, "null cannot be cast to non-null type kotlin.collections.Map<K of kotlin.collections.MapsKt__MapsKt.containsKey, *>");
            return this.containsKey(object0);
        }
        return true;
    }

    @Override
    public boolean containsKey(Object object0) {
        return this.a(object0) != null;
    }

    @Override
    public boolean containsValue(Object object0) {
        Iterable iterable0 = this.entrySet();
        if(!(iterable0 instanceof Collection) || !((Collection)iterable0).isEmpty()) {
            for(Object object1: iterable0) {
                if(A.areEqual(((Map.Entry)object1).getValue(), object0)) {
                    return true;
                }
                if(false) {
                    break;
                }
            }
        }
        return false;
    }

    @Override
    public final Set entrySet() {
        return this.getEntries();
    }

    @Override
    public boolean equals(Object object0) {
        if(object0 == this) {
            return true;
        }
        if(!(object0 instanceof Map)) {
            return false;
        }
        if(this.size() != ((Map)object0).size()) {
            return false;
        }
        Iterable iterable0 = ((Map)object0).entrySet();
        if(!(iterable0 instanceof Collection) || !((Collection)iterable0).isEmpty()) {
            for(Object object1: iterable0) {
                if(!this.containsEntry$kotlin_stdlib(((Map.Entry)object1))) {
                    return false;
                }
                if(false) {
                    break;
                }
            }
        }
        return true;
    }

    @Override
    public Object get(Object object0) {
        Map.Entry map$Entry0 = this.a(object0);
        return map$Entry0 == null ? null : map$Entry0.getValue();
    }

    public abstract Set getEntries();

    public Set getKeys() {
        if(this.b == null) {
            this.b = new j(this);
        }
        Set set0 = this.b;
        A.checkNotNull(set0);
        return set0;
    }

    public int getSize() {
        return this.entrySet().size();
    }

    public Collection getValues() {
        if(this.c == null) {
            this.c = new l(this);
        }
        Collection collection0 = this.c;
        A.checkNotNull(collection0);
        return collection0;
    }

    @Override
    public int hashCode() {
        return this.entrySet().hashCode();
    }

    @Override
    public boolean isEmpty() {
        return this.size() == 0;
    }

    @Override
    public final Set keySet() {
        return this.getKeys();
    }

    @Override
    public Object put(Object object0, Object object1) {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }

    @Override
    public void putAll(Map map0) {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }

    @Override
    public Object remove(Object object0) {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }

    @Override
    public final int size() {
        return this.getSize();
    }

    @Override
    public String toString() {
        return s0.joinToString$default(this.entrySet(), ", ", "{", "}", 0, null, new c(this, 15), 24, null);
    }

    @Override
    public final Collection values() {
        return this.getValues();
    }
}

