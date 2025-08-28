package com.google.common.collect;

import java.io.InvalidObjectException;
import java.io.ObjectInputStream;
import java.io.Serializable;

abstract class ImmutableAsList extends ImmutableList {
    static class SerializedForm implements Serializable {
        final ImmutableCollection collection;
        private static final long serialVersionUID;

        public SerializedForm(ImmutableCollection immutableCollection0) {
            super();
            this.collection = immutableCollection0;
        }

        public Object readResolve() {
            return this.collection.asList();
        }
    }

    public ImmutableAsList() {
        super();
    }

    @Override  // com.google.common.collect.ImmutableList
    public boolean contains(Object object0) {
        return this.delegateCollection().contains(object0);
    }

    public abstract ImmutableCollection delegateCollection();

    @Override
    public boolean isEmpty() {
        return this.delegateCollection().isEmpty();
    }

    @Override  // com.google.common.collect.ImmutableCollection
    public boolean isPartialView() {
        return this.delegateCollection().isPartialView();
    }

    private void readObject(ObjectInputStream objectInputStream0) {
        throw new InvalidObjectException("Use SerializedForm");
    }

    @Override
    public int size() {
        return this.delegateCollection().size();
    }

    @Override  // com.google.common.collect.ImmutableList
    public Object writeReplace() {
        return new SerializedForm(this.delegateCollection());
    }
}

