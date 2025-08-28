package com.google.common.collect;

import com.google.common.base.j0;
import java.io.Serializable;
import java.util.Collection;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.NavigableMap;
import java.util.RandomAccess;
import java.util.Set;
import java.util.SortedMap;

abstract class AbstractMapBasedMultimap extends H implements Serializable {
    private transient Map map;
    private static final long serialVersionUID = 0x21F766B1F568C81DL;
    private transient int totalSize;

    public AbstractMapBasedMultimap(Map map0) {
        super();
        j0.checkArgument(map0.isEmpty());
        this.map = map0;
    }

    public static int access$208(AbstractMapBasedMultimap abstractMapBasedMultimap0) {
        int v = abstractMapBasedMultimap0.totalSize;
        abstractMapBasedMultimap0.totalSize = v + 1;
        return v;
    }

    public static int access$210(AbstractMapBasedMultimap abstractMapBasedMultimap0) {
        int v = abstractMapBasedMultimap0.totalSize;
        abstractMapBasedMultimap0.totalSize = v - 1;
        return v;
    }

    public static int access$212(AbstractMapBasedMultimap abstractMapBasedMultimap0, int v) {
        int v1 = abstractMapBasedMultimap0.totalSize + v;
        abstractMapBasedMultimap0.totalSize = v1;
        return v1;
    }

    public static int access$220(AbstractMapBasedMultimap abstractMapBasedMultimap0, int v) {
        int v1 = abstractMapBasedMultimap0.totalSize - v;
        abstractMapBasedMultimap0.totalSize = v1;
        return v1;
    }

    public Map backingMap() {
        return this.map;
    }

    @Override  // com.google.common.collect.H
    public void clear() {
        for(Object object0: this.map.values()) {
            ((Collection)object0).clear();
        }
        this.map.clear();
        this.totalSize = 0;
    }

    @Override  // com.google.common.collect.H
    public boolean containsKey(Object object0) {
        return this.map.containsKey(object0);
    }

    @Override  // com.google.common.collect.H
    public Map createAsMap() {
        return new l(this, this.map);
    }

    public abstract Collection createCollection();

    public Collection createCollection(Object object0) {
        return this.createCollection();
    }

    @Override  // com.google.common.collect.H
    public Collection createEntries() {
        return this instanceof U5 ? new F(this) : new E(this);  // 初始化器: Lcom/google/common/collect/E;-><init>(Lcom/google/common/collect/H;)V
    }

    @Override  // com.google.common.collect.H
    public Set createKeySet() {
        return new o(this, this.map);
    }

    @Override  // com.google.common.collect.H
    public j5 createKeys() {
        return new a5(this);
    }

    public final Map createMaybeNavigableAsMap() {
        Map map0 = this.map;
        if(map0 instanceof NavigableMap) {
            return new p(this, ((NavigableMap)this.map));
        }
        return map0 instanceof SortedMap ? new s(this, ((SortedMap)this.map)) : new l(this, this.map);
    }

    public final Set createMaybeNavigableKeySet() {
        Map map0 = this.map;
        if(map0 instanceof NavigableMap) {
            return new q(this, ((NavigableMap)this.map));
        }
        return map0 instanceof SortedMap ? new t(this, ((SortedMap)this.map)) : new o(this, this.map);
    }

    public Collection createUnmodifiableEmptyCollection() {
        return this.unmodifiableCollectionSubclass(this.createCollection());
    }

    @Override  // com.google.common.collect.H
    public Collection createValues() {
        return new G(this);
    }

    @Override  // com.google.common.collect.H
    public Collection entries() {
        return super.entries();
    }

    @Override  // com.google.common.collect.H
    public Iterator entryIterator() {
        return new i(this, 1);
    }

    @Override  // com.google.common.collect.H
    public Collection get(Object object0) {
        Collection collection0 = (Collection)this.map.get(object0);
        if(collection0 == null) {
            collection0 = this.createCollection(object0);
        }
        return this.wrapCollection(object0, collection0);
    }

    private Collection getOrCreateCollection(Object object0) {
        Collection collection0 = (Collection)this.map.get(object0);
        if(collection0 == null) {
            collection0 = this.createCollection(object0);
            this.map.put(object0, collection0);
        }
        return collection0;
    }

    private static Iterator iteratorOrListIterator(Collection collection0) {
        return collection0 instanceof List ? ((List)collection0).listIterator() : collection0.iterator();
    }

    @Override  // com.google.common.collect.H
    public boolean put(Object object0, Object object1) {
        Collection collection0 = (Collection)this.map.get(object0);
        if(collection0 == null) {
            Collection collection1 = this.createCollection(object0);
            if(!collection1.add(object1)) {
                throw new AssertionError("New Collection violated the Collection spec");
            }
            ++this.totalSize;
            this.map.put(object0, collection1);
            return true;
        }
        if(collection0.add(object1)) {
            ++this.totalSize;
            return true;
        }
        return false;
    }

    @Override  // com.google.common.collect.H
    public Collection removeAll(Object object0) {
        Collection collection0 = (Collection)this.map.remove(object0);
        if(collection0 == null) {
            return this.createUnmodifiableEmptyCollection();
        }
        Collection collection1 = this.createCollection();
        collection1.addAll(collection0);
        this.totalSize -= collection0.size();
        collection0.clear();
        return this.unmodifiableCollectionSubclass(collection1);
    }

    private void removeValuesForKey(Object object0) {
        Object object1;
        Map map0 = this.map;
        j0.checkNotNull(map0);
        try {
            object1 = map0.remove(object0);
        }
        catch(ClassCastException | NullPointerException unused_ex) {
            object1 = null;
        }
        if(((Collection)object1) != null) {
            ((Collection)object1).clear();
            this.totalSize -= ((Collection)object1).size();
        }
    }

    @Override  // com.google.common.collect.H
    public Collection replaceValues(Object object0, Iterable iterable0) {
        Iterator iterator0 = iterable0.iterator();
        if(!iterator0.hasNext()) {
            return this.removeAll(object0);
        }
        Collection collection0 = this.getOrCreateCollection(object0);
        Collection collection1 = this.createCollection();
        collection1.addAll(collection0);
        this.totalSize -= collection0.size();
        collection0.clear();
        while(iterator0.hasNext()) {
            Object object1 = iterator0.next();
            if(collection0.add(object1)) {
                ++this.totalSize;
            }
        }
        return this.unmodifiableCollectionSubclass(collection1);
    }

    public final void setMap(Map map0) {
        this.map = map0;
        this.totalSize = 0;
        for(Object object0: map0.values()) {
            j0.checkArgument(!((Collection)object0).isEmpty());
            this.totalSize = ((Collection)object0).size() + this.totalSize;
        }
    }

    @Override  // com.google.common.collect.H
    public int size() {
        return this.totalSize;
    }

    public Collection unmodifiableCollectionSubclass(Collection collection0) {
        return Collections.unmodifiableCollection(collection0);
    }

    @Override  // com.google.common.collect.H
    public Iterator valueIterator() {
        return new i(this, 0);
    }

    @Override  // com.google.common.collect.H
    public Collection values() {
        return super.values();
    }

    public Collection wrapCollection(Object object0, Collection collection0) {
        return new v(this, object0, collection0, null);
    }

    public final List wrapList(Object object0, List list0, v v0) {
        return list0 instanceof RandomAccess ? new r(this, object0, list0, v0) : new x(this, object0, list0, v0);  // 初始化器: Lcom/google/common/collect/x;-><init>(Lcom/google/common/collect/AbstractMapBasedMultimap;Ljava/lang/Object;Ljava/util/List;Lcom/google/common/collect/v;)V
    }
}

