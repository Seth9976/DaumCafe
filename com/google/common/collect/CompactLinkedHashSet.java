package com.google.common.collect;

import java.util.Arrays;
import java.util.Collection;
import java.util.Collections;
import java.util.Objects;
import java.util.Set;

class CompactLinkedHashSet extends CompactHashSet {
    private static final int ENDPOINT = -2;
    private transient int firstEntry;
    private transient int lastEntry;
    private transient int[] predecessor;
    private transient int[] successor;

    public CompactLinkedHashSet() {
        super();
    }

    public CompactLinkedHashSet(int v) {
        super(v);
    }

    @Override  // com.google.common.collect.CompactHashSet
    public int adjustAfterRemove(int v, int v1) {
        return v < this.size() ? v : v1;
    }

    @Override  // com.google.common.collect.CompactHashSet
    public int allocArrays() {
        int v = super.allocArrays();
        this.predecessor = new int[v];
        this.successor = new int[v];
        return v;
    }

    @Override  // com.google.common.collect.CompactHashSet
    public void clear() {
        if(this.needsAllocArrays()) {
            return;
        }
        this.firstEntry = -2;
        this.lastEntry = -2;
        int[] arr_v = this.predecessor;
        if(arr_v != null && this.successor != null) {
            Arrays.fill(arr_v, 0, this.size(), 0);
            Arrays.fill(this.successor, 0, this.size(), 0);
        }
        super.clear();
    }

    @Override  // com.google.common.collect.CompactHashSet
    public Set convertToHashFloodingResistantImplementation() {
        Set set0 = super.convertToHashFloodingResistantImplementation();
        this.predecessor = null;
        this.successor = null;
        return set0;
    }

    public static CompactLinkedHashSet create() {
        return new CompactLinkedHashSet();
    }

    public static CompactLinkedHashSet create(Collection collection0) {
        CompactLinkedHashSet compactLinkedHashSet0 = CompactLinkedHashSet.createWithExpectedSize(collection0.size());
        compactLinkedHashSet0.addAll(collection0);
        return compactLinkedHashSet0;
    }

    @SafeVarargs
    public static CompactLinkedHashSet create(Object[] arr_object) {
        CompactLinkedHashSet compactLinkedHashSet0 = CompactLinkedHashSet.createWithExpectedSize(arr_object.length);
        Collections.addAll(compactLinkedHashSet0, arr_object);
        return compactLinkedHashSet0;
    }

    public static CompactLinkedHashSet createWithExpectedSize(int v) {
        return new CompactLinkedHashSet(v);
    }

    @Override  // com.google.common.collect.CompactHashSet
    public int firstEntryIndex() {
        return this.firstEntry;
    }

    private int getPredecessor(int v) {
        return this.requirePredecessors()[v] - 1;
    }

    @Override  // com.google.common.collect.CompactHashSet
    public int getSuccessor(int v) {
        return this.requireSuccessors()[v] - 1;
    }

    @Override  // com.google.common.collect.CompactHashSet
    public void init(int v) {
        super.init(v);
        this.firstEntry = -2;
        this.lastEntry = -2;
    }

    @Override  // com.google.common.collect.CompactHashSet
    public void insertEntry(int v, Object object0, int v1, int v2) {
        super.insertEntry(v, object0, v1, v2);
        this.setSucceeds(this.lastEntry, v);
        this.setSucceeds(v, -2);
    }

    @Override  // com.google.common.collect.CompactHashSet
    public void moveLastEntry(int v, int v1) {
        int v2 = this.size();
        super.moveLastEntry(v, v1);
        this.setSucceeds(this.getPredecessor(v), this.getSuccessor(v));
        if(v < v2 - 1) {
            this.setSucceeds(this.getPredecessor(v2 - 1), v);
            this.setSucceeds(v, this.getSuccessor(v2 - 1));
        }
        this.requirePredecessors()[v2 - 1] = 0;
        this.requireSuccessors()[v2 - 1] = 0;
    }

    private int[] requirePredecessors() {
        int[] arr_v = this.predecessor;
        Objects.requireNonNull(arr_v);
        return arr_v;
    }

    private int[] requireSuccessors() {
        int[] arr_v = this.successor;
        Objects.requireNonNull(arr_v);
        return arr_v;
    }

    @Override  // com.google.common.collect.CompactHashSet
    public void resizeEntries(int v) {
        super.resizeEntries(v);
        this.predecessor = Arrays.copyOf(this.requirePredecessors(), v);
        this.successor = Arrays.copyOf(this.requireSuccessors(), v);
    }

    private void setPredecessor(int v, int v1) {
        this.requirePredecessors()[v] = v1 + 1;
    }

    private void setSucceeds(int v, int v1) {
        if(v == -2) {
            this.firstEntry = v1;
        }
        else {
            this.setSuccessor(v, v1);
        }
        if(v1 == -2) {
            this.lastEntry = v;
            return;
        }
        this.setPredecessor(v1, v);
    }

    private void setSuccessor(int v, int v1) {
        this.requireSuccessors()[v] = v1 + 1;
    }

    @Override  // com.google.common.collect.CompactHashSet
    public Object[] toArray() {
        Object[] arr_object = new Object[this.size()];
        B5.b(this, arr_object);
        return arr_object;
    }

    @Override  // com.google.common.collect.CompactHashSet
    public Object[] toArray(Object[] arr_object) {
        return B5.c(this, arr_object);
    }
}

