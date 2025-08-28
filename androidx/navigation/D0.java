package androidx.navigation;

import android.os.Bundle;
import androidx.compose.ui.contentcapture.a;
import java.util.ArrayList;
import java.util.List;
import kotlin.collections.G;
import kotlin.collections.b0;
import kotlin.collections.h0;
import kotlin.collections.i0;
import kotlin.collections.x;
import kotlin.jvm.internal.A;

public final class d0 extends f {
    @Override  // androidx.navigation.f
    public Object emptyCollection() {
        return this.emptyCollection();
    }

    public int[] emptyCollection() {
        return new int[0];
    }

    @Override  // androidx.navigation.t0
    public Object get(Bundle bundle0, String s) {
        return this.get(bundle0, s);
    }

    public int[] get(Bundle bundle0, String s) {
        return (int[])a.f(bundle0, "bundle", s, "key", s);
    }

    @Override  // androidx.navigation.t0
    public String getName() {
        return "integer[]";
    }

    @Override  // androidx.navigation.t0
    public Object parseValue(String s) {
        return this.parseValue(s);
    }

    @Override  // androidx.navigation.t0
    public Object parseValue(String s, Object object0) {
        return this.parseValue(s, ((int[])object0));
    }

    public int[] parseValue(String s) {
        A.checkNotNullParameter(s, "value");
        return new int[]{((Number)t0.IntType.parseValue(s)).intValue()};
    }

    public int[] parseValue(String s, int[] arr_v) {
        A.checkNotNullParameter(s, "value");
        if(arr_v != null) {
            int[] arr_v1 = G.plus(arr_v, this.parseValue(s));
            return arr_v1 == null ? this.parseValue(s) : arr_v1;
        }
        return this.parseValue(s);
    }

    @Override  // androidx.navigation.t0
    public void put(Bundle bundle0, String s, Object object0) {
        this.put(bundle0, s, ((int[])object0));
    }

    public void put(Bundle bundle0, String s, int[] arr_v) {
        A.checkNotNullParameter(bundle0, "bundle");
        A.checkNotNullParameter(s, "key");
        bundle0.putIntArray(s, arr_v);
    }

    @Override  // androidx.navigation.f
    public List serializeAsValues(Object object0) {
        return this.serializeAsValues(((int[])object0));
    }

    public List serializeAsValues(int[] arr_v) {
        if(arr_v != null) {
            List list0 = b0.toList(arr_v);
            if(list0 != null) {
                List list1 = new ArrayList(i0.collectionSizeOrDefault(list0, 10));
                for(Object object0: list0) {
                    list1.add(String.valueOf(((Number)object0).intValue()));
                }
                return list1;
            }
        }
        return h0.emptyList();
    }

    @Override  // androidx.navigation.t0
    public boolean valueEquals(Object object0, Object object1) {
        return this.valueEquals(((int[])object0), ((int[])object1));
    }

    public boolean valueEquals(int[] arr_v, int[] arr_v1) {
        Integer[] arr_integer = null;
        Integer[] arr_integer1 = arr_v == null ? null : G.toTypedArray(arr_v);
        if(arr_v1 != null) {
            arr_integer = G.toTypedArray(arr_v1);
        }
        return x.contentDeepEquals(arr_integer1, arr_integer);
    }
}

