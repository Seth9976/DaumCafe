package com.google.common.collect;

import com.google.common.base.j0;
import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;
import java.util.EnumMap;
import java.util.Map;
import java.util.Set;

public final class EnumBiMap extends AbstractBiMap {
    private transient Class keyType;
    private static final long serialVersionUID;
    private transient Class valueType;

    private EnumBiMap(Class class0, Class class1) {
        super(new EnumMap(class0), new EnumMap(class1));
        this.keyType = class0;
        this.valueType = class1;
    }

    public Enum checkKey(Enum enum0) {
        return (Enum)j0.checkNotNull(enum0);
    }

    @Override  // com.google.common.collect.AbstractBiMap
    public Object checkKey(Object object0) {
        return this.checkKey(((Enum)object0));
    }

    public Enum checkValue(Enum enum0) {
        return (Enum)j0.checkNotNull(enum0);
    }

    @Override  // com.google.common.collect.AbstractBiMap
    public Object checkValue(Object object0) {
        return this.checkValue(((Enum)object0));
    }

    @Override  // com.google.common.collect.AbstractBiMap
    public void clear() {
        super.clear();
    }

    @Override  // com.google.common.collect.AbstractBiMap
    public boolean containsValue(Object object0) {
        return super.containsValue(object0);
    }

    public static EnumBiMap create(Class class0, Class class1) {
        return new EnumBiMap(class0, class1);
    }

    public static EnumBiMap create(Map map0) {
        EnumBiMap enumBiMap0 = EnumBiMap.create(EnumBiMap.inferKeyType(map0), EnumBiMap.inferValueType(map0));
        enumBiMap0.putAll(map0);
        return enumBiMap0;
    }

    @Override  // com.google.common.collect.AbstractBiMap
    public Set entrySet() {
        return super.entrySet();
    }

    @Override  // com.google.common.collect.AbstractBiMap
    public Object forcePut(Object object0, Object object1) {
        return super.forcePut(object0, object1);
    }

    public static Class inferKeyType(Map map0) {
        if(map0 instanceof EnumBiMap) {
            return ((EnumBiMap)map0).keyType();
        }
        if(map0 instanceof EnumHashBiMap) {
            return ((EnumHashBiMap)map0).keyType();
        }
        j0.checkArgument(!map0.isEmpty());
        Object object0 = map0.keySet().iterator().next();
        return ((Enum)object0).getDeclaringClass();
    }

    private static Class inferValueType(Map map0) {
        if(map0 instanceof EnumBiMap) {
            return ((EnumBiMap)map0).valueType;
        }
        j0.checkArgument(!map0.isEmpty());
        Object object0 = map0.values().iterator().next();
        return ((Enum)object0).getDeclaringClass();
    }

    @Override  // com.google.common.collect.AbstractBiMap
    public f0 inverse() {
        return super.inverse();
    }

    @Override  // com.google.common.collect.AbstractBiMap
    public Set keySet() {
        return super.keySet();
    }

    public Class keyType() {
        return this.keyType;
    }

    @Override  // com.google.common.collect.AbstractBiMap
    public Object put(Object object0, Object object1) {
        return super.put(object0, object1);
    }

    @Override  // com.google.common.collect.AbstractBiMap
    public void putAll(Map map0) {
        super.putAll(map0);
    }

    private void readObject(ObjectInputStream objectInputStream0) {
        objectInputStream0.defaultReadObject();
        this.keyType = (Class)objectInputStream0.readObject();
        this.valueType = (Class)objectInputStream0.readObject();
        this.setDelegates(new EnumMap(this.keyType), new EnumMap(this.valueType));
        V6.p(this, objectInputStream0, objectInputStream0.readInt());
    }

    @Override  // com.google.common.collect.AbstractBiMap
    public Object remove(Object object0) {
        return super.remove(object0);
    }

    public Class valueType() {
        return this.valueType;
    }

    @Override  // com.google.common.collect.AbstractBiMap
    public Set values() {
        return super.values();
    }

    private void writeObject(ObjectOutputStream objectOutputStream0) {
        objectOutputStream0.defaultWriteObject();
        objectOutputStream0.writeObject(this.keyType);
        objectOutputStream0.writeObject(this.valueType);
        V6.y(this, objectOutputStream0);
    }
}

