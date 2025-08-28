package kotlin.reflect.jvm.internal.impl.utils;

import java.util.ArrayList;
import java.util.Collection;
import java.util.HashMap;
import java.util.HashSet;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Map;
import kotlin.collections.f0;
import kotlin.collections.h0;
import kotlin.collections.s0;
import kotlin.jvm.internal.A;

public abstract class a {
    public static final void addIfNotNull(Collection collection0, Object object0) {
        A.checkNotNullParameter(collection0, "<this>");
        if(object0 != null) {
            collection0.add(object0);
        }
    }

    public static final List compact(ArrayList arrayList0) {
        A.checkNotNullParameter(arrayList0, "<this>");
        switch(arrayList0.size()) {
            case 0: {
                return h0.emptyList();
            }
            case 1: {
                return f0.listOf(s0.first(arrayList0));
            }
            default: {
                arrayList0.trimToSize();
                return arrayList0;
            }
        }
    }

    public static final Map mapToIndex(Iterable iterable0) {
        A.checkNotNullParameter(iterable0, "<this>");
        Map map0 = new LinkedHashMap();
        int v = 0;
        for(Object object0: iterable0) {
            map0.put(object0, v);
            ++v;
        }
        return map0;
    }

    public static final HashMap newHashMapWithExpectedSize(int v) {
        return new HashMap((v < 3 ? 3 : v / 3 + v + 1));
    }

    public static final HashSet newHashSetWithExpectedSize(int v) {
        return new HashSet((v < 3 ? 3 : v / 3 + v + 1));
    }

    public static final LinkedHashSet newLinkedHashSetWithExpectedSize(int v) {
        return new LinkedHashSet((v < 3 ? 3 : v / 3 + v + 1));
    }
}

