package com.google.common.collect;

import com.google.common.base.E0;
import com.google.common.base.j0;
import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;
import java.util.Collection;
import java.util.List;
import java.util.Map;
import java.util.Set;

class Multimaps.CustomListMultimap extends AbstractListMultimap {
    transient E0 factory;
    private static final long serialVersionUID;

    public Multimaps.CustomListMultimap(Map map0, E0 e00) {
        super(map0);
        this.factory = (E0)j0.checkNotNull(e00);
    }

    @Override  // com.google.common.collect.AbstractMapBasedMultimap
    public Map createAsMap() {
        return this.createMaybeNavigableAsMap();
    }

    @Override  // com.google.common.collect.AbstractListMultimap
    public Collection createCollection() {
        return this.createCollection();
    }

    @Override  // com.google.common.collect.AbstractListMultimap
    public List createCollection() {
        return (List)this.factory.get();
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

    private void writeObject(ObjectOutputStream objectOutputStream0) {
        objectOutputStream0.defaultWriteObject();
        objectOutputStream0.writeObject(this.factory);
        objectOutputStream0.writeObject(this.backingMap());
    }
}

