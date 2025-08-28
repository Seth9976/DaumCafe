package com.google.common.collect;

import com.google.common.base.j0;
import java.util.Comparator;
import java.util.Map;
import java.util.NoSuchElementException;
import java.util.Set;
import java.util.SortedMap;
import java.util.SortedSet;

public final class l7 extends L6 implements SortedMap {
    public final Object e;
    public final Object f;
    public transient SortedMap g;
    public final TreeBasedTable h;

    public l7(TreeBasedTable treeBasedTable0, Object object0, Object object1, Object object2) {
        this.h = treeBasedTable0;
        super(treeBasedTable0, object0);
        this.e = object1;
        this.f = object2;
        j0.checkArgument(object1 == null || object2 == null || this.comparator().compare(object1, object2) <= 0);
    }

    @Override  // com.google.common.collect.L6
    public final Map b() {
        this.h();
        Map map0 = this.g;
        if(map0 != null) {
            Object object0 = this.e;
            if(object0 != null) {
                map0 = ((SortedMap)map0).tailMap(object0);
            }
            Object object1 = this.f;
            return object1 != null ? ((SortedMap)map0).headMap(object1) : map0;
        }
        return null;
    }

    @Override  // com.google.common.collect.L6
    public final void c() {
        this.h();
        if(this.g != null && this.g.isEmpty()) {
            this.h.backingMap.remove(this.b);
            this.g = null;
            this.c = null;
        }
    }

    @Override
    public Comparator comparator() {
        return this.h.columnComparator();
    }

    // 去混淆评级： 低(20)
    @Override  // com.google.common.collect.L6
    public boolean containsKey(Object object0) {
        return this.e(object0) && super.containsKey(object0);
    }

    // 去混淆评级： 低(20)
    public final boolean e(Object object0) {
        return object0 != null && (this.e == null || this.comparator().compare(this.e, object0) <= 0) && (this.f == null || this.comparator().compare(this.f, object0) > 0);
    }

    @Override
    public Object firstKey() {
        this.d();
        Map map0 = this.c;
        if(map0 == null) {
            throw new NoSuchElementException();
        }
        return ((SortedMap)map0).firstKey();
    }

    public final void h() {
        Object object0 = this.b;
        TreeBasedTable treeBasedTable0 = this.h;
        if(this.g == null || this.g.isEmpty() && treeBasedTable0.backingMap.containsKey(object0)) {
            this.g = (SortedMap)treeBasedTable0.backingMap.get(object0);
        }
    }

    @Override
    public SortedMap headMap(Object object0) {
        j0.checkArgument(this.e(j0.checkNotNull(object0)));
        return new l7(this.h, this.b, this.e, object0);
    }

    @Override
    public Set keySet() {
        return this.keySet();
    }

    public SortedSet keySet() {
        return new J4(this);  // 初始化器: Lcom/google/common/collect/E4;-><init>(Ljava/util/Map;)V
    }

    @Override
    public Object lastKey() {
        this.d();
        Map map0 = this.c;
        if(map0 == null) {
            throw new NoSuchElementException();
        }
        return ((SortedMap)map0).lastKey();
    }

    @Override  // com.google.common.collect.L6
    public Object put(Object object0, Object object1) {
        j0.checkArgument(this.e(j0.checkNotNull(object0)));
        return super.put(object0, object1);
    }

    @Override
    public SortedMap subMap(Object object0, Object object1) {
        j0.checkArgument(this.e(j0.checkNotNull(object0)) && this.e(j0.checkNotNull(object1)));
        return new l7(this.h, this.b, object0, object1);
    }

    @Override
    public SortedMap tailMap(Object object0) {
        j0.checkArgument(this.e(j0.checkNotNull(object0)));
        return new l7(this.h, this.b, object0, this.f);
    }
}

