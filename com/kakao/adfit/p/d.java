package com.kakao.adfit.p;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Map.Entry;
import java.util.Map;
import java.util.TreeMap;

public class d {
    public final int a;
    public final byte[] b;
    public final Map c;
    public final List d;
    public final boolean e;
    public final long f;

    private d(int v, byte[] arr_b, Map map0, List list0, boolean z, long v1) {
        super();
        this.a = v;
        this.b = arr_b;
        this.c = map0;
        this.d = list0 == null ? null : Collections.unmodifiableList(list0);
        this.e = z;
        this.f = v1;
    }

    public d(int v, byte[] arr_b, Map map0, boolean z, long v1) {
        this(v, arr_b, map0, d.a(map0), z, v1);
    }

    public d(int v, byte[] arr_b, boolean z, long v1, List list0) {
        this(v, arr_b, d.a(list0), list0, z, v1);
    }

    public d(byte[] arr_b, Map map0) {
        this(200, arr_b, map0, false, 0L);
    }

    private static List a(Map map0) {
        if(map0 == null) {
            return null;
        }
        if(map0.isEmpty()) {
            return Collections.emptyList();
        }
        List list0 = new ArrayList(map0.size());
        for(Object object0: map0.entrySet()) {
            ((ArrayList)list0).add(new b(((String)((Map.Entry)object0).getKey()), ((String)((Map.Entry)object0).getValue())));
        }
        return list0;
    }

    private static Map a(List list0) {
        if(list0 == null) {
            return null;
        }
        if(list0.isEmpty()) {
            return Collections.emptyMap();
        }
        Map map0 = new TreeMap(String.CASE_INSENSITIVE_ORDER);
        for(Object object0: list0) {
            ((TreeMap)map0).put(((b)object0).a(), ((b)object0).b());
        }
        return map0;
    }
}

