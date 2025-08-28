package com.google.common.collect;

import java.io.Serializable;
import java.util.Iterator;
import java.util.Map.Entry;

final class ImmutableMapValues extends ImmutableCollection {
    static class SerializedForm implements Serializable {
        final ImmutableMap map;
        private static final long serialVersionUID;

        public SerializedForm(ImmutableMap immutableMap0) {
            super();
            this.map = immutableMap0;
        }

        public Object readResolve() {
            return this.map.values();
        }
    }

    private final ImmutableMap map;

    public ImmutableMapValues(ImmutableMap immutableMap0) {
        super();
        this.map = immutableMap0;
    }

    @Override  // com.google.common.collect.ImmutableCollection
    public ImmutableList asList() {
        return new ImmutableList(this.map.entrySet().asList()) {
            final ImmutableList val$entryList;

            {
                this.val$entryList = immutableList0;
                super();
            }

            @Override
            public Object get(int v) {
                return ((Map.Entry)this.val$entryList.get(v)).getValue();
            }

            @Override  // com.google.common.collect.ImmutableCollection
            public boolean isPartialView() {
                return true;
            }

            @Override
            public int size() {
                return this.val$entryList.size();
            }
        };
    }

    @Override  // com.google.common.collect.ImmutableCollection
    public boolean contains(Object object0) {
        return object0 != null && S2.contains(this.iterator(), object0);
    }

    @Override  // com.google.common.collect.ImmutableCollection
    public boolean isPartialView() {
        return true;
    }

    @Override  // com.google.common.collect.ImmutableCollection
    public x7 iterator() {
        return new Y1(this);
    }

    @Override  // com.google.common.collect.ImmutableCollection
    public Iterator iterator() {
        return this.iterator();
    }

    @Override
    public int size() {
        return this.map.size();
    }

    @Override  // com.google.common.collect.ImmutableCollection
    public Object writeReplace() {
        return new SerializedForm(this.map);
    }
}

