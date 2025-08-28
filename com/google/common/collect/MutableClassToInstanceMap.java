package com.google.common.collect;

import com.google.common.base.j0;
import com.google.common.primitives.p;
import java.io.Serializable;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.Map.Entry;
import java.util.Map;
import java.util.Set;

public final class MutableClassToInstanceMap extends r1 implements g0, Serializable {
    static final class SerializedForm implements Serializable {
        private final Map backingMap;
        private static final long serialVersionUID;

        public SerializedForm(Map map0) {
            super();
            this.backingMap = map0;
        }

        public Object readResolve() {
            return MutableClassToInstanceMap.create(this.backingMap);
        }
    }

    private final Map delegate;

    private MutableClassToInstanceMap(Map map0) {
        super();
        this.delegate = (Map)j0.checkNotNull(map0);
    }

    private static Object cast(Class class0, Object object0) {
        return p.wrap(class0).cast(object0);
    }

    public static Map.Entry checkedEntry(Map.Entry map$Entry0) {
        return new z5(map$Entry0);
    }

    public static MutableClassToInstanceMap create() {
        return new MutableClassToInstanceMap(new HashMap());
    }

    public static MutableClassToInstanceMap create(Map map0) {
        return new MutableClassToInstanceMap(map0);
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
        return new A5(this);
    }

    @Override  // com.google.common.collect.g0
    public Object getInstance(Class class0) {
        return MutableClassToInstanceMap.cast(class0, this.get(class0));
    }

    public Object put(Class class0, Object object0) {
        return super.put(class0, MutableClassToInstanceMap.cast(class0, object0));
    }

    @Override  // com.google.common.collect.r1
    public Object put(Object object0, Object object1) {
        return this.put(((Class)object0), object1);
    }

    @Override  // com.google.common.collect.r1
    public void putAll(Map map0) {
        LinkedHashMap linkedHashMap0 = new LinkedHashMap(map0);
        for(Object object0: linkedHashMap0.entrySet()) {
            MutableClassToInstanceMap.cast(((Class)((Map.Entry)object0).getKey()), ((Map.Entry)object0).getValue());
        }
        super.putAll(linkedHashMap0);
    }

    @Override  // com.google.common.collect.g0
    public Object putInstance(Class class0, Object object0) {
        return MutableClassToInstanceMap.cast(class0, this.put(class0, object0));
    }

    private Object writeReplace() {
        return new SerializedForm(this.delegate());
    }
}

