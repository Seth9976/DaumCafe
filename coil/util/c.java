package coil.util;

import U7.l;
import U7.p;
import java.util.ArrayList;
import java.util.Collections;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map.Entry;
import java.util.Map;
import kotlin.collections.G0;
import kotlin.collections.h0;
import kotlin.collections.s0;

public abstract class c {
    public static final Object firstNotNullOfOrNullIndices(List list0, l l0) {
        int v = list0.size();
        for(int v1 = 0; v1 < v; ++v1) {
            Object object0 = l0.invoke(list0.get(v1));
            if(object0 != null) {
                return object0;
            }
        }
        return null;
    }

    public static final Object foldIndices(List list0, Object object0, p p0) {
        int v = list0.size();
        for(int v1 = 0; v1 < v; ++v1) {
            object0 = p0.invoke(object0, list0.get(v1));
        }
        return object0;
    }

    public static final void forEachIndexedIndices(List list0, p p0) {
        int v = list0.size();
        for(int v1 = 0; v1 < v; ++v1) {
            p0.invoke(v1, list0.get(v1));
        }
    }

    public static final void forEachIndices(List list0, l l0) {
        int v = list0.size();
        for(int v1 = 0; v1 < v; ++v1) {
            l0.invoke(list0.get(v1));
        }
    }

    public static final Map mapNotNullValues(Map map0, l l0) {
        Map map1 = new LinkedHashMap();
        for(Object object0: map0.entrySet()) {
            Map.Entry map$Entry0 = (Map.Entry)object0;
            Object object1 = l0.invoke(map$Entry0);
            if(object1 != null) {
                map1.put(map$Entry0.getKey(), object1);
            }
        }
        return map1;
    }

    public static final void removeIfIndices(List list0, l l0) {
        int v = list0.size();
        int v2 = 0;
        for(int v1 = 0; v1 < v; ++v1) {
            int v3 = v1 - v2;
            if(((Boolean)l0.invoke(list0.get(v3))).booleanValue()) {
                list0.remove(v3);
                ++v2;
            }
        }
    }

    public static final List toImmutableList(List list0) {
        switch(list0.size()) {
            case 0: {
                return h0.emptyList();
            }
            case 1: {
                return Collections.singletonList(s0.first(list0));
            }
            default: {
                return Collections.unmodifiableList(new ArrayList(list0));
            }
        }
    }

    public static final Map toImmutableMap(Map map0) {
        switch(map0.size()) {
            case 0: {
                return G0.emptyMap();
            }
            case 1: {
                Map.Entry map$Entry0 = (Map.Entry)s0.first(map0.entrySet());
                return Collections.singletonMap(map$Entry0.getKey(), map$Entry0.getValue());
            }
            default: {
                return Collections.unmodifiableMap(new LinkedHashMap(map0));
            }
        }
    }
}

