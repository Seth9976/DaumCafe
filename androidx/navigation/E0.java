package androidx.navigation;

import android.os.Bundle;
import androidx.compose.ui.contentcapture.a;
import java.util.ArrayList;
import java.util.List;
import kotlin.collections.b0;
import kotlin.collections.f0;
import kotlin.collections.h0;
import kotlin.collections.i0;
import kotlin.collections.s0;
import kotlin.collections.x;
import kotlin.jvm.internal.A;

public final class e0 extends f {
    @Override  // androidx.navigation.f
    public Object emptyCollection() {
        return this.emptyCollection();
    }

    public List emptyCollection() {
        return h0.emptyList();
    }

    @Override  // androidx.navigation.t0
    public Object get(Bundle bundle0, String s) {
        return this.get(bundle0, s);
    }

    public List get(Bundle bundle0, String s) {
        int[] arr_v = (int[])a.f(bundle0, "bundle", s, "key", s);
        return arr_v == null ? null : b0.toList(arr_v);
    }

    @Override  // androidx.navigation.t0
    public String getName() {
        return "List<Int>";
    }

    @Override  // androidx.navigation.t0
    public Object parseValue(String s) {
        return this.parseValue(s);
    }

    @Override  // androidx.navigation.t0
    public Object parseValue(String s, Object object0) {
        return this.parseValue(s, ((List)object0));
    }

    public List parseValue(String s) {
        A.checkNotNullParameter(s, "value");
        return f0.listOf(t0.IntType.parseValue(s));
    }

    public List parseValue(String s, List list0) {
        A.checkNotNullParameter(s, "value");
        if(list0 != null) {
            List list1 = s0.plus(list0, this.parseValue(s));
            return list1 == null ? this.parseValue(s) : list1;
        }
        return this.parseValue(s);
    }

    @Override  // androidx.navigation.t0
    public void put(Bundle bundle0, String s, Object object0) {
        this.put(bundle0, s, ((List)object0));
    }

    public void put(Bundle bundle0, String s, List list0) {
        A.checkNotNullParameter(bundle0, "bundle");
        A.checkNotNullParameter(s, "key");
        bundle0.putIntArray(s, (list0 == null ? null : s0.toIntArray(list0)));
    }

    @Override  // androidx.navigation.f
    public List serializeAsValues(Object object0) {
        return this.serializeAsValues(((List)object0));
    }

    public List serializeAsValues(List list0) {
        if(list0 != null) {
            List list1 = new ArrayList(i0.collectionSizeOrDefault(list0, 10));
            for(Object object0: list0) {
                list1.add(String.valueOf(((Number)object0).intValue()));
            }
            return list1;
        }
        return h0.emptyList();
    }

    @Override  // androidx.navigation.t0
    public boolean valueEquals(Object object0, Object object1) {
        return this.valueEquals(((List)object0), ((List)object1));
    }

    public boolean valueEquals(List list0, List list1) {
        Integer[] arr_integer = null;
        Integer[] arr_integer1 = list0 == null ? null : ((Integer[])list0.toArray(new Integer[0]));
        if(list1 != null) {
            arr_integer = (Integer[])list1.toArray(new Integer[0]);
        }
        return x.contentDeepEquals(arr_integer1, arr_integer);
    }
}

