package com.google.common.collect;

import androidx.compose.ui.contentcapture.a;
import com.google.common.base.j0;
import java.util.Arrays;
import java.util.Comparator;
import java.util.Map.Entry;
import java.util.Map;
import java.util.Objects;

public final class n2 extends V1 {
    public transient Object[] f;
    public transient Object[] g;
    public final Comparator h;

    public n2(Comparator comparator0) {
        super();
        this.h = (Comparator)j0.checkNotNull(comparator0);
        this.f = new Object[4];
        this.g = new Object[4];
    }

    @Override  // com.google.common.collect.V1
    public ImmutableMap build() {
        return this.build();
    }

    public ImmutableSortedMap build() {
        return this.buildOrThrow();
    }

    @Override  // com.google.common.collect.V1
    @Deprecated
    public ImmutableMap buildKeepingLast() {
        return this.buildKeepingLast();
    }

    @Deprecated
    public final ImmutableSortedMap buildKeepingLast() {
        throw new UnsupportedOperationException("ImmutableSortedMap.Builder does not yet implement buildKeepingLast()");
    }

    @Override  // com.google.common.collect.V1
    public ImmutableMap buildOrThrow() {
        return this.buildOrThrow();
    }

    public ImmutableSortedMap buildOrThrow() {
        int v1 = this.c;
        Comparator comparator0 = this.h;
        switch(v1) {
            case 0: {
                return ImmutableSortedMap.emptyMap(comparator0);
            }
            case 1: {
                Object object2 = this.f[0];
                Objects.requireNonNull(object2);
                Object object3 = this.g[0];
                Objects.requireNonNull(object3);
                return ImmutableSortedMap.of(comparator0, object2, object3);
            }
            default: {
                Object[] arr_object = Arrays.copyOf(this.f, v1);
                Arrays.sort(arr_object, comparator0);
                Object[] arr_object1 = new Object[this.c];
                for(int v = 0; v < this.c; ++v) {
                    if(v > 0 && comparator0.compare(arr_object[v - 1], arr_object[v]) == 0) {
                        String s = String.valueOf(arr_object[v - 1]);
                        String s1 = String.valueOf(arr_object[v]);
                        throw new IllegalArgumentException(a.n("keys required to be distinct but compared as equal: ", s1.length() + (s.length() + 57), s, " and ", s1));
                    }
                    Object object0 = this.f[v];
                    Objects.requireNonNull(object0);
                    int v2 = Arrays.binarySearch(arr_object, object0, comparator0);
                    Object object1 = this.g[v];
                    Objects.requireNonNull(object1);
                    arr_object1[v2] = object1;
                }
                return new ImmutableSortedMap(new RegularImmutableSortedSet(ImmutableList.asImmutableList(arr_object), comparator0), ImmutableList.asImmutableList(arr_object1));
            }
        }
    }

    @Override  // com.google.common.collect.V1
    @Deprecated
    public V1 orderEntriesByValue(Comparator comparator0) {
        return this.orderEntriesByValue(comparator0);
    }

    @Deprecated
    public final n2 orderEntriesByValue(Comparator comparator0) {
        throw new UnsupportedOperationException("Not available on ImmutableSortedMap.Builder");
    }

    @Override  // com.google.common.collect.V1
    public V1 put(Object object0, Object object1) {
        return this.put(object0, object1);
    }

    @Override  // com.google.common.collect.V1
    public V1 put(Map.Entry map$Entry0) {
        return this.put(map$Entry0);
    }

    public n2 put(Object object0, Object object1) {
        int v = this.c + 1;
        Object[] arr_object = this.f;
        if(v > arr_object.length) {
            int v1 = O1.a(arr_object.length, v);
            this.f = Arrays.copyOf(this.f, v1);
            this.g = Arrays.copyOf(this.g, v1);
        }
        V6.e(object0, object1);
        int v2 = this.c;
        this.f[v2] = object0;
        this.g[v2] = object1;
        this.c = v2 + 1;
        return this;
    }

    public n2 put(Map.Entry map$Entry0) {
        super.put(map$Entry0);
        return this;
    }

    @Override  // com.google.common.collect.V1
    public V1 putAll(Iterable iterable0) {
        return this.putAll(iterable0);
    }

    @Override  // com.google.common.collect.V1
    public V1 putAll(Map map0) {
        return this.putAll(map0);
    }

    public n2 putAll(Iterable iterable0) {
        super.putAll(iterable0);
        return this;
    }

    public n2 putAll(Map map0) {
        super.putAll(map0);
        return this;
    }
}

