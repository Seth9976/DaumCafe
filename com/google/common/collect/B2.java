package com.google.common.collect;

import com.google.common.base.j0;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.Comparator;
import java.util.Iterator;
import java.util.Map.Entry;
import java.util.Map;
import java.util.Set;

public class b2 {
    public final Map a;
    public Comparator b;
    public Comparator c;

    public b2() {
        super();
        this.a = CompactHashMap.create();
    }

    public Collection a() {
        return new ArrayList();
    }

    public ImmutableMultimap build() {
        Set set0 = this.a.entrySet();
        Comparator comparator0 = this.b;
        if(comparator0 != null) {
            set0 = H5.from(comparator0).onKeys().immutableSortedCopy(set0);
        }
        return ImmutableListMultimap.fromMapEntries(set0, this.c);
    }

    public b2 orderKeysBy(Comparator comparator0) {
        this.b = (Comparator)j0.checkNotNull(comparator0);
        return this;
    }

    public b2 orderValuesBy(Comparator comparator0) {
        this.c = (Comparator)j0.checkNotNull(comparator0);
        return this;
    }

    public b2 put(Object object0, Object object1) {
        V6.e(object0, object1);
        Map map0 = this.a;
        Collection collection0 = (Collection)map0.get(object0);
        if(collection0 == null) {
            collection0 = this.a();
            map0.put(object0, collection0);
        }
        collection0.add(object1);
        return this;
    }

    public b2 put(Map.Entry map$Entry0) {
        return this.put(map$Entry0.getKey(), map$Entry0.getValue());
    }

    public b2 putAll(U4 u40) {
        for(Object object0: u40.asMap().entrySet()) {
            this.putAll(((Map.Entry)object0).getKey(), ((Iterable)((Map.Entry)object0).getValue()));
        }
        return this;
    }

    public b2 putAll(Iterable iterable0) {
        for(Object object0: iterable0) {
            this.put(((Map.Entry)object0));
        }
        return this;
    }

    public b2 putAll(Object object0, Iterable iterable0) {
        if(object0 == null) {
            String s = D2.toString(iterable0);
            throw new NullPointerException((s.length() == 0 ? new String("null key in entry: null=") : "null key in entry: null=" + s));
        }
        Map map0 = this.a;
        Collection collection0 = (Collection)map0.get(object0);
        if(collection0 != null) {
            for(Object object1: iterable0) {
                V6.e(object0, object1);
                collection0.add(object1);
            }
            return this;
        }
        Iterator iterator1 = iterable0.iterator();
        if(!iterator1.hasNext()) {
            return this;
        }
        Collection collection1 = this.a();
        while(iterator1.hasNext()) {
            Object object2 = iterator1.next();
            V6.e(object0, object2);
            collection1.add(object2);
        }
        map0.put(object0, collection1);
        return this;
    }

    public b2 putAll(Object object0, Object[] arr_object) {
        return this.putAll(object0, Arrays.asList(arr_object));
    }
}

