package com.google.common.collect;

import java.util.Arrays;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.Objects;

class CompactLinkedHashMap extends CompactHashMap {
    private static final int ENDPOINT = -2;
    private final boolean accessOrder;
    private transient int firstEntry;
    private transient int lastEntry;
    transient long[] links;

    public CompactLinkedHashMap() {
        this(3);
    }

    public CompactLinkedHashMap(int v) {
        this(v, false);
    }

    public CompactLinkedHashMap(int v, boolean z) {
        super(v);
        this.accessOrder = z;
    }

    @Override  // com.google.common.collect.CompactHashMap
    public void accessEntry(int v) {
        if(this.accessOrder) {
            this.setSucceeds(this.getPredecessor(v), this.getSuccessor(v));
            this.setSucceeds(this.lastEntry, v);
            this.setSucceeds(v, -2);
            this.incrementModCount();
        }
    }

    @Override  // com.google.common.collect.CompactHashMap
    public int adjustAfterRemove(int v, int v1) {
        return v < this.size() ? v : v1;
    }

    @Override  // com.google.common.collect.CompactHashMap
    public int allocArrays() {
        int v = super.allocArrays();
        this.links = new long[v];
        return v;
    }

    @Override  // com.google.common.collect.CompactHashMap
    public void clear() {
        if(this.needsAllocArrays()) {
            return;
        }
        this.firstEntry = -2;
        this.lastEntry = -2;
        long[] arr_v = this.links;
        if(arr_v != null) {
            Arrays.fill(arr_v, 0, this.size(), 0L);
        }
        super.clear();
    }

    @Override  // com.google.common.collect.CompactHashMap
    public Map convertToHashFloodingResistantImplementation() {
        Map map0 = super.convertToHashFloodingResistantImplementation();
        this.links = null;
        return map0;
    }

    public static CompactLinkedHashMap create() {
        return new CompactLinkedHashMap();
    }

    @Override  // com.google.common.collect.CompactHashMap
    public Map createHashFloodingResistantDelegate(int v) {
        return new LinkedHashMap(v, 1.0f, this.accessOrder);
    }

    public static CompactLinkedHashMap createWithExpectedSize(int v) {
        return new CompactLinkedHashMap(v);
    }

    @Override  // com.google.common.collect.CompactHashMap
    public int firstEntryIndex() {
        return this.firstEntry;
    }

    private int getPredecessor(int v) {
        return ((int)(this.link(v) >>> 0x20)) - 1;
    }

    @Override  // com.google.common.collect.CompactHashMap
    public int getSuccessor(int v) {
        return ((int)this.link(v)) - 1;
    }

    @Override  // com.google.common.collect.CompactHashMap
    public void init(int v) {
        super.init(v);
        this.firstEntry = -2;
        this.lastEntry = -2;
    }

    @Override  // com.google.common.collect.CompactHashMap
    public void insertEntry(int v, Object object0, Object object1, int v1, int v2) {
        super.insertEntry(v, object0, object1, v1, v2);
        this.setSucceeds(this.lastEntry, v);
        this.setSucceeds(v, -2);
    }

    private long link(int v) {
        return this.requireLinks()[v];
    }

    @Override  // com.google.common.collect.CompactHashMap
    public void moveLastEntry(int v, int v1) {
        int v2 = this.size();
        super.moveLastEntry(v, v1);
        this.setSucceeds(this.getPredecessor(v), this.getSuccessor(v));
        if(v < v2 - 1) {
            this.setSucceeds(this.getPredecessor(v2 - 1), v);
            this.setSucceeds(v, this.getSuccessor(v2 - 1));
        }
        this.setLink(v2 - 1, 0L);
    }

    private long[] requireLinks() {
        long[] arr_v = this.links;
        Objects.requireNonNull(arr_v);
        return arr_v;
    }

    @Override  // com.google.common.collect.CompactHashMap
    public void resizeEntries(int v) {
        super.resizeEntries(v);
        this.links = Arrays.copyOf(this.requireLinks(), v);
    }

    private void setLink(int v, long v1) {
        this.requireLinks()[v] = v1;
    }

    private void setPredecessor(int v, int v1) {
        this.setLink(v, this.link(v) & 0xFFFFFFFFL | ((long)(v1 + 1)) << 0x20);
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
        this.setLink(v, this.link(v) & 0xFFFFFFFF00000000L | ((long)(v1 + 1)) & 0xFFFFFFFFL);
    }
}

