package com.google.common.collect;

import com.google.common.base.d0;
import com.google.common.base.j0;
import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;
import java.io.Serializable;
import java.util.Collection;
import java.util.Iterator;
import java.util.Map.Entry;
import java.util.Map;
import java.util.Set;

abstract class AbstractBiMap extends r1 implements f0, Serializable {
    static class Inverse extends AbstractBiMap {
        private static final long serialVersionUID;

        public Inverse(Map map0, AbstractBiMap abstractBiMap0) {
            super(map0, abstractBiMap0, null);
        }

        @Override  // com.google.common.collect.AbstractBiMap
        public Object checkKey(Object object0) {
            return this.inverse.checkValue(object0);
        }

        @Override  // com.google.common.collect.AbstractBiMap
        public Object checkValue(Object object0) {
            return this.inverse.checkKey(object0);
        }

        @Override  // com.google.common.collect.AbstractBiMap
        public Object delegate() {
            return super.delegate();
        }

        private void readObject(ObjectInputStream objectInputStream0) {
            objectInputStream0.defaultReadObject();
            this.setInverse(((AbstractBiMap)objectInputStream0.readObject()));
        }

        public Object readResolve() {
            return this.inverse().inverse();
        }

        @Override  // com.google.common.collect.AbstractBiMap
        public Collection values() {
            return super.values();
        }

        private void writeObject(ObjectOutputStream objectOutputStream0) {
            objectOutputStream0.defaultWriteObject();
            objectOutputStream0.writeObject(this.inverse());
        }
    }

    private transient Map delegate;
    private transient Set entrySet;
    transient AbstractBiMap inverse;
    private transient Set keySet;
    private static final long serialVersionUID;
    private transient Set valueSet;

    private AbstractBiMap(Map map0, AbstractBiMap abstractBiMap0) {
        super();
        this.delegate = map0;
        this.inverse = abstractBiMap0;
    }

    public AbstractBiMap(Map map0, AbstractBiMap abstractBiMap0, a a0) {
        this(map0, abstractBiMap0);
    }

    public AbstractBiMap(Map map0, Map map1) {
        super();
        this.setDelegates(map0, map1);
    }

    public Object checkKey(Object object0) {
        return object0;
    }

    public Object checkValue(Object object0) {
        return object0;
    }

    @Override  // com.google.common.collect.r1
    public void clear() {
        this.delegate.clear();
        this.inverse.delegate.clear();
    }

    @Override  // com.google.common.collect.r1
    public boolean containsValue(Object object0) {
        return this.inverse.containsKey(object0);
    }

    @Override  // com.google.common.collect.w1
    public Object delegate() {
        return this.delegate();
    }

    @Override  // com.google.common.collect.r1
    public Map delegate() {
        return this.delegate;
    }

    @Override  // com.google.common.collect.r1
    public Set entrySet() {
        Set set0 = this.entrySet;
        if(set0 == null) {
            set0 = new c(this);
            this.entrySet = set0;
        }
        return set0;
    }

    public Iterator entrySetIterator() {
        return new a(this, this.delegate.entrySet().iterator());
    }

    @Override  // com.google.common.collect.f0
    public Object forcePut(Object object0, Object object1) {
        return this.putInBothMaps(object0, object1, true);
    }

    @Override  // com.google.common.collect.f0
    public f0 inverse() {
        return this.inverse;
    }

    @Override  // com.google.common.collect.r1
    public Set keySet() {
        Set set0 = this.keySet;
        if(set0 == null) {
            set0 = new d(this);
            this.keySet = set0;
        }
        return set0;
    }

    public AbstractBiMap makeInverse(Map map0) {
        return new Inverse(map0, this);
    }

    @Override  // com.google.common.collect.r1, com.google.common.collect.f0
    public Object put(Object object0, Object object1) {
        return this.putInBothMaps(object0, object1, false);
    }

    @Override  // com.google.common.collect.r1, com.google.common.collect.f0
    public void putAll(Map map0) {
        for(Object object0: map0.entrySet()) {
            this.put(((Map.Entry)object0).getKey(), ((Map.Entry)object0).getValue());
        }
    }

    private Object putInBothMaps(Object object0, Object object1, boolean z) {
        this.checkKey(object0);
        this.checkValue(object1);
        boolean z1 = this.containsKey(object0);
        if(z1 && d0.equal(object1, this.get(object0))) {
            return object1;
        }
        if(z) {
            this.inverse().remove(object1);
        }
        else {
            j0.checkArgument(!this.containsValue(object1), "value already present: %s", object1);
        }
        Object object2 = this.delegate.put(object0, object1);
        this.updateInverseMap(object0, z1, object2, object1);
        return object2;
    }

    // 去混淆评级： 低(20)
    @Override  // com.google.common.collect.r1
    public Object remove(Object object0) {
        return this.containsKey(object0) ? this.removeFromBothMaps(object0) : null;
    }

    private Object removeFromBothMaps(Object object0) {
        Object object1 = this.delegate.remove(object0);
        this.removeFromInverseMap(object1);
        return object1;
    }

    private void removeFromInverseMap(Object object0) {
        this.inverse.delegate.remove(object0);
    }

    public void setDelegates(Map map0, Map map1) {
        boolean z = false;
        j0.checkState(this.delegate == null);
        j0.checkState(this.inverse == null);
        j0.checkArgument(map0.isEmpty());
        j0.checkArgument(map1.isEmpty());
        if(map0 != map1) {
            z = true;
        }
        j0.checkArgument(z);
        this.delegate = map0;
        this.inverse = this.makeInverse(map1);
    }

    public void setInverse(AbstractBiMap abstractBiMap0) {
        this.inverse = abstractBiMap0;
    }

    private void updateInverseMap(Object object0, boolean z, Object object1, Object object2) {
        if(z) {
            this.removeFromInverseMap(object1);
        }
        this.inverse.delegate.put(object2, object0);
    }

    @Override  // com.google.common.collect.r1, com.google.common.collect.f0
    public Collection values() {
        return this.values();
    }

    @Override  // com.google.common.collect.f0
    public Set values() {
        Set set0 = this.valueSet;
        if(set0 == null) {
            set0 = new e(this);
            this.valueSet = set0;
        }
        return set0;
    }
}

