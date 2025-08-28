package com.google.common.collect;

import java.util.Collection;
import java.util.Iterator;

class Synchronized.SynchronizedAsMapValues extends Synchronized.SynchronizedCollection {
    private static final long serialVersionUID;

    public Synchronized.SynchronizedAsMapValues(Collection collection0, Object object0) {
        super(collection0, object0, null);
    }

    @Override  // com.google.common.collect.Synchronized$SynchronizedCollection
    public Iterator iterator() {
        return new S6(this, super.iterator(), 1);
    }
}

