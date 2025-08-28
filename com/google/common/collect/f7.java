package com.google.common.collect;

import com.google.common.base.j0;
import java.util.Collection;
import java.util.Iterator;
import java.util.Map;
import java.util.Set;

public final class f7 extends V {
    public final X6 b;
    public static final e7 c;

    static {
        f7.c = new e7();  // 初始化器: Ljava/lang/Object;-><init>()V
    }

    public f7(X6 x60) {
        super();
        this.b = (X6)j0.checkNotNull(x60);
    }

    @Override  // com.google.common.collect.V
    public final Iterator cellIterator() {
        return S2.transform(this.b.cellSet().iterator(), f7.c);
    }

    @Override  // com.google.common.collect.V
    public void clear() {
        this.b.clear();
    }

    @Override  // com.google.common.collect.V
    public Map column(Object object0) {
        return this.b.row(object0);
    }

    @Override  // com.google.common.collect.V
    public Set columnKeySet() {
        return this.b.rowKeySet();
    }

    @Override  // com.google.common.collect.V
    public Map columnMap() {
        return this.b.rowMap();
    }

    @Override  // com.google.common.collect.V
    public boolean contains(Object object0, Object object1) {
        return this.b.contains(object1, object0);
    }

    @Override  // com.google.common.collect.V
    public boolean containsColumn(Object object0) {
        return this.b.containsRow(object0);
    }

    @Override  // com.google.common.collect.V
    public boolean containsRow(Object object0) {
        return this.b.containsColumn(object0);
    }

    @Override  // com.google.common.collect.V
    public boolean containsValue(Object object0) {
        return this.b.containsValue(object0);
    }

    @Override  // com.google.common.collect.V
    public Object get(Object object0, Object object1) {
        return this.b.get(object1, object0);
    }

    @Override  // com.google.common.collect.V
    public Object put(Object object0, Object object1, Object object2) {
        return this.b.put(object1, object0, object2);
    }

    @Override  // com.google.common.collect.V
    public void putAll(X6 x60) {
        X6 x61 = g7.transpose(x60);
        this.b.putAll(x61);
    }

    @Override  // com.google.common.collect.V
    public Object remove(Object object0, Object object1) {
        return this.b.remove(object1, object0);
    }

    @Override  // com.google.common.collect.V
    public Map row(Object object0) {
        return this.b.column(object0);
    }

    @Override  // com.google.common.collect.V
    public Set rowKeySet() {
        return this.b.columnKeySet();
    }

    @Override  // com.google.common.collect.V
    public Map rowMap() {
        return this.b.columnMap();
    }

    @Override  // com.google.common.collect.V
    public int size() {
        return this.b.size();
    }

    @Override  // com.google.common.collect.V
    public Collection values() {
        return this.b.values();
    }
}

