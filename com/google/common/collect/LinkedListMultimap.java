package com.google.common.collect;

import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;
import java.io.Serializable;
import java.util.Collection;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import java.util.Map.Entry;
import java.util.Map;
import java.util.Objects;
import java.util.Set;

public class LinkedListMultimap extends H implements h3, Serializable {
    private transient e3 head;
    private transient Map keyToKeyList;
    private transient int modCount;
    private static final long serialVersionUID;
    private transient int size;
    private transient e3 tail;

    public LinkedListMultimap() {
        this(12);
    }

    private LinkedListMultimap(int v) {
        super();
        this.keyToKeyList = CompactHashMap.createWithExpectedSize(v);
    }

    private LinkedListMultimap(U4 u40) {
        this(u40.keySet().size());
        this.putAll(u40);
    }

    private e3 addNode(Object object0, Object object1, e3 e30) {
        e3 e31 = new e3(object0, object1);
        if(this.head == null) {
            this.tail = e31;
            this.head = e31;
            this.keyToKeyList.put(object0, new d3(e31));
            ++this.modCount;
        }
        else if(e30 == null) {
            e3 e32 = this.tail;
            Objects.requireNonNull(e32);
            e32.d = e31;
            e31.e = this.tail;
            this.tail = e31;
            d3 d30 = (d3)this.keyToKeyList.get(object0);
            if(d30 == null) {
                this.keyToKeyList.put(object0, new d3(e31));
                ++this.modCount;
            }
            else {
                ++d30.c;
                d30.b.f = e31;
                e31.g = d30.b;
                d30.b = e31;
            }
        }
        else {
            d3 d31 = (d3)this.keyToKeyList.get(object0);
            Objects.requireNonNull(d31);
            ++d31.c;
            e31.e = e30.e;
            e31.g = e30.g;
            e31.d = e30;
            e31.f = e30;
            e3 e33 = e30.g;
            if(e33 == null) {
                d31.a = e31;
            }
            else {
                e33.f = e31;
            }
            e3 e34 = e30.e;
            if(e34 == null) {
                this.head = e31;
            }
            else {
                e34.d = e31;
            }
            e30.e = e31;
            e30.g = e31;
        }
        ++this.size;
        return e31;
    }

    @Override  // com.google.common.collect.H, com.google.common.collect.h3
    public Map asMap() {
        return super.asMap();
    }

    @Override  // com.google.common.collect.H, com.google.common.collect.h3
    public void clear() {
        this.head = null;
        this.tail = null;
        this.keyToKeyList.clear();
        this.size = 0;
        ++this.modCount;
    }

    @Override  // com.google.common.collect.H, com.google.common.collect.h3
    public boolean containsEntry(Object object0, Object object1) {
        return super.containsEntry(object0, object1);
    }

    @Override  // com.google.common.collect.H, com.google.common.collect.h3
    public boolean containsKey(Object object0) {
        return this.keyToKeyList.containsKey(object0);
    }

    @Override  // com.google.common.collect.H, com.google.common.collect.h3
    public boolean containsValue(Object object0) {
        return this.values().contains(object0);
    }

    public static LinkedListMultimap create() {
        return new LinkedListMultimap();
    }

    public static LinkedListMultimap create(int v) {
        return new LinkedListMultimap(v);
    }

    public static LinkedListMultimap create(U4 u40) {
        return new LinkedListMultimap(u40);
    }

    @Override  // com.google.common.collect.H
    public Map createAsMap() {
        return new X4(this);
    }

    @Override  // com.google.common.collect.H
    public Collection createEntries() {
        return this.createEntries();
    }

    public List createEntries() {
        return new Y2(this);
    }

    @Override  // com.google.common.collect.H
    public Set createKeySet() {
        return new Z2(this);
    }

    @Override  // com.google.common.collect.H
    public j5 createKeys() {
        return new a5(this);
    }

    @Override  // com.google.common.collect.H
    public Collection createValues() {
        return this.createValues();
    }

    public List createValues() {
        return new b3(this);
    }

    @Override  // com.google.common.collect.H, com.google.common.collect.h3
    public Collection entries() {
        return this.entries();
    }

    public List entries() {
        return (List)super.entries();
    }

    @Override  // com.google.common.collect.H
    public Iterator entryIterator() {
        throw new AssertionError("should never be called");
    }

    @Override  // com.google.common.collect.H, com.google.common.collect.h3
    public boolean equals(Object object0) {
        return super.equals(object0);
    }

    @Override  // com.google.common.collect.H, com.google.common.collect.h3
    public Collection get(Object object0) {
        return this.get(object0);
    }

    @Override  // com.google.common.collect.h3
    public List get(Object object0) {
        return new X2(this, object0);
    }

    private List getCopy(Object object0) {
        return Collections.unmodifiableList(p3.newArrayList(new g3(this, object0)));
    }

    @Override  // com.google.common.collect.H, com.google.common.collect.U4
    public int hashCode() {
        return super.hashCode();
    }

    @Override  // com.google.common.collect.H, com.google.common.collect.h3
    public boolean isEmpty() {
        return this.head == null;
    }

    @Override  // com.google.common.collect.H, com.google.common.collect.h3
    public Set keySet() {
        return super.keySet();
    }

    @Override  // com.google.common.collect.H, com.google.common.collect.h3
    public j5 keys() {
        return super.keys();
    }

    @Override  // com.google.common.collect.H, com.google.common.collect.h3
    public boolean put(Object object0, Object object1) {
        this.addNode(object0, object1, null);
        return true;
    }

    @Override  // com.google.common.collect.H, com.google.common.collect.h3
    public boolean putAll(U4 u40) {
        return super.putAll(u40);
    }

    @Override  // com.google.common.collect.H, com.google.common.collect.h3
    public boolean putAll(Object object0, Iterable iterable0) {
        return super.putAll(object0, iterable0);
    }

    private void readObject(ObjectInputStream objectInputStream0) {
        objectInputStream0.defaultReadObject();
        this.keyToKeyList = CompactLinkedHashMap.create();
        int v = objectInputStream0.readInt();
        for(int v1 = 0; v1 < v; ++v1) {
            this.put(objectInputStream0.readObject(), objectInputStream0.readObject());
        }
    }

    @Override  // com.google.common.collect.H, com.google.common.collect.h3
    public boolean remove(Object object0, Object object1) {
        return super.remove(object0, object1);
    }

    @Override  // com.google.common.collect.H, com.google.common.collect.h3
    public Collection removeAll(Object object0) {
        return this.removeAll(object0);
    }

    @Override  // com.google.common.collect.h3
    public List removeAll(Object object0) {
        List list0 = this.getCopy(object0);
        this.removeAllNodes(object0);
        return list0;
    }

    private void removeAllNodes(Object object0) {
        S2.b(new g3(this, object0));
    }

    private void removeNode(e3 e30) {
        e3 e31 = e30.e;
        if(e31 == null) {
            this.head = e30.d;
        }
        else {
            e31.d = e30.d;
        }
        e3 e32 = e30.d;
        if(e32 == null) {
            this.tail = e31;
        }
        else {
            e32.e = e31;
        }
        Object object0 = e30.b;
        if(e30.g != null || e30.f != null) {
            d3 d31 = (d3)this.keyToKeyList.get(object0);
            Objects.requireNonNull(d31);
            --d31.c;
            e3 e33 = e30.g;
            if(e33 == null) {
                e3 e34 = e30.f;
                Objects.requireNonNull(e34);
                d31.a = e34;
            }
            else {
                e33.f = e30.f;
            }
            e3 e35 = e30.f;
            if(e35 == null) {
                e3 e36 = e30.g;
                Objects.requireNonNull(e36);
                d31.b = e36;
            }
            else {
                e35.g = e30.g;
            }
        }
        else {
            d3 d30 = (d3)this.keyToKeyList.remove(object0);
            Objects.requireNonNull(d30);
            d30.c = 0;
            ++this.modCount;
        }
        --this.size;
    }

    @Override  // com.google.common.collect.H, com.google.common.collect.h3
    public Collection replaceValues(Object object0, Iterable iterable0) {
        return this.replaceValues(object0, iterable0);
    }

    @Override  // com.google.common.collect.h3
    public List replaceValues(Object object0, Iterable iterable0) {
        List list0 = this.getCopy(object0);
        g3 g30 = new g3(this, object0);
        Iterator iterator0 = iterable0.iterator();
        while(g30.hasNext() && iterator0.hasNext()) {
            g30.next();
            Object object1 = iterator0.next();
            g30.set(object1);
        }
        while(g30.hasNext()) {
            g30.next();
            g30.remove();
        }
        while(iterator0.hasNext()) {
            Object object2 = iterator0.next();
            g30.add(object2);
        }
        return list0;
    }

    @Override  // com.google.common.collect.H, com.google.common.collect.h3
    public int size() {
        return this.size;
    }

    @Override  // com.google.common.collect.H
    public String toString() {
        return super.toString();
    }

    @Override  // com.google.common.collect.H, com.google.common.collect.h3
    public Collection values() {
        return this.values();
    }

    public List values() {
        return (List)super.values();
    }

    private void writeObject(ObjectOutputStream objectOutputStream0) {
        objectOutputStream0.defaultWriteObject();
        objectOutputStream0.writeInt(this.size());
        for(Object object0: this.entries()) {
            objectOutputStream0.writeObject(((Map.Entry)object0).getKey());
            objectOutputStream0.writeObject(((Map.Entry)object0).getValue());
        }
    }
}

