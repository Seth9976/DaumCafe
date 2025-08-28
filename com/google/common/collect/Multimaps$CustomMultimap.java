package com.google.common.collect;

import com.google.common.base.E0;
import com.google.common.base.j0;
import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;
import java.util.Collection;
import java.util.Collections;
import java.util.List;
import java.util.Map;
import java.util.NavigableSet;
import java.util.Set;
import java.util.SortedSet;

class Multimaps.CustomMultimap extends AbstractMapBasedMultimap {
    transient E0 factory;
    private static final long serialVersionUID;

    public Multimaps.CustomMultimap(Map map0, E0 e00) {
        super(map0);
        this.factory = (E0)j0.checkNotNull(e00);
    }

    @Override  // com.google.common.collect.AbstractMapBasedMultimap
    public Map createAsMap() {
        return this.createMaybeNavigableAsMap();
    }

    @Override  // com.google.common.collect.AbstractMapBasedMultimap
    public Collection createCollection() {
        return (Collection)this.factory.get();
    }

    @Override  // com.google.common.collect.AbstractMapBasedMultimap
    public Set createKeySet() {
        return this.createMaybeNavigableKeySet();
    }

    private void readObject(ObjectInputStream objectInputStream0) {
        objectInputStream0.defaultReadObject();
        this.factory = (E0)objectInputStream0.readObject();
        this.setMap(((Map)objectInputStream0.readObject()));
    }

    @Override  // com.google.common.collect.AbstractMapBasedMultimap
    public Collection unmodifiableCollectionSubclass(Collection collection0) {
        if(collection0 instanceof NavigableSet) {
            return m6.unmodifiableNavigableSet(((NavigableSet)collection0));
        }
        if(collection0 instanceof SortedSet) {
            return Collections.unmodifiableSortedSet(((SortedSet)collection0));
        }
        if(collection0 instanceof Set) {
            return Collections.unmodifiableSet(((Set)collection0));
        }
        return collection0 instanceof List ? Collections.unmodifiableList(((List)collection0)) : Collections.unmodifiableCollection(collection0);
    }

    @Override  // com.google.common.collect.AbstractMapBasedMultimap
    public Collection wrapCollection(Object object0, Collection collection0) {
        if(collection0 instanceof List) {
            return this.wrapList(object0, ((List)collection0), null);
        }
        if(collection0 instanceof NavigableSet) {
            return new y(this, object0, ((NavigableSet)collection0), null);
        }
        if(collection0 instanceof SortedSet) {
            return new A(this, object0, ((SortedSet)collection0), null);
        }
        return collection0 instanceof Set ? new z(this, object0, ((Set)collection0)) : new v(this, object0, collection0, null);
    }

    private void writeObject(ObjectOutputStream objectOutputStream0) {
        objectOutputStream0.defaultWriteObject();
        objectOutputStream0.writeObject(this.factory);
        objectOutputStream0.writeObject(this.backingMap());
    }
}

