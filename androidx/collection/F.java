package androidx.collection;

import java.util.Collection;
import java.util.Map.Entry;
import java.util.Map;
import java.util.Set;

public class f extends z0 implements Map {
    public a e;
    public c f;
    public e g;

    public f() {
        super();
    }

    public f(int v) {
        super(v);
    }

    public f(z0 z00) {
        super(z00);
    }

    public boolean containsAll(Collection collection0) {
        for(Object object0: collection0) {
            if(!this.containsKey(object0)) {
                return false;
            }
            if(false) {
                break;
            }
        }
        return true;
    }

    @Override  // androidx.collection.z0
    public boolean containsKey(Object object0) {
        return super.containsKey(object0);
    }

    @Override  // androidx.collection.z0
    public boolean containsValue(Object object0) {
        return super.containsValue(object0);
    }

    @Override
    public Set entrySet() {
        a a0 = this.e;
        if(a0 == null) {
            a0 = new a(this);
            this.e = a0;
        }
        return a0;
    }

    @Override  // androidx.collection.z0
    public Object get(Object object0) {
        return super.get(object0);
    }

    @Override
    public Set keySet() {
        c c0 = this.f;
        if(c0 == null) {
            c0 = new c(this);
            this.f = c0;
        }
        return c0;
    }

    @Override
    public void putAll(Map map0) {
        this.ensureCapacity(map0.size() + this.size());
        for(Object object0: map0.entrySet()) {
            this.put(((Map.Entry)object0).getKey(), ((Map.Entry)object0).getValue());
        }
    }

    @Override  // androidx.collection.z0
    public Object remove(Object object0) {
        return super.remove(object0);
    }

    public boolean removeAll(Collection collection0) {
        int v = this.size();
        for(Object object0: collection0) {
            this.remove(object0);
        }
        return v != this.size();
    }

    public boolean retainAll(Collection collection0) {
        int v = this.size();
        for(int v1 = this.size() - 1; v1 >= 0; --v1) {
            if(!collection0.contains(this.keyAt(v1))) {
                this.removeAt(v1);
            }
        }
        return v != this.size();
    }

    @Override
    public Collection values() {
        e e0 = this.g;
        if(e0 == null) {
            e0 = new e(this);
            this.g = e0;
        }
        return e0;
    }
}

