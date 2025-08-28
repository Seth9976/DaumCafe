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

public final class g0 extends f {
    @Override  // androidx.navigation.f
    public Object emptyCollection() {
        return this.emptyCollection();
    }

    public long[] emptyCollection() {
        return new long[0];
    }

    @Override  // androidx.navigation.t0
    public Object get(Bundle bundle0, String s) {
        return this.get(bundle0, s);
    }

    public long[] get(Bundle bundle0, String s) {
        return (long[])a.f(bundle0, "bundle", s, "key", s);
    }

    @Override  // androidx.navigation.t0
    public String getName() {
        return "long[]";
    }

    @Override  // androidx.navigation.t0
    public Object parseValue(String s) {
        return this.parseValue(s);
    }

    @Override  // androidx.navigation.t0
    public Object parseValue(String s, Object object0) {
        return this.parseValue(s, ((long[])object0));
    }

    public long[] parseValue(String s) {
        A.checkNotNullParameter(s, "value");
        return new long[]{((Number)t0.LongType.parseValue(s)).longValue()};
    }

    public long[] parseValue(String s, long[] arr_v) {
        A.checkNotNullParameter(s, "value");
        if(arr_v != null) {
            long[] arr_v1 = G.plus(arr_v, this.parseValue(s));
            return arr_v1 == null ? this.parseValue(s) : arr_v1;
        }
        return this.parseValue(s);
    }

    @Override  // androidx.navigation.t0
    public void put(Bundle bundle0, String s, Object object0) {
        this.put(bundle0, s, ((long[])object0));
    }

    public void put(Bundle bundle0, String s, long[] arr_v) {
        A.checkNotNullParameter(bundle0, "bundle");
        A.checkNotNullParameter(s, "key");
        bundle0.putLongArray(s, arr_v);
    }

    @Override  // androidx.navigation.f
    public List serializeAsValues(Object object0) {
        return this.serializeAsValues(((long[])object0));
    }

    public List serializeAsValues(long[] arr_v) {
        if(arr_v != null) {
            List list0 = b0.toList(arr_v);
            if(list0 != null) {
                List list1 = new ArrayList(i0.collectionSizeOrDefault(list0, 10));
                for(Object object0: list0) {
                    list1.add(String.valueOf(((Number)object0).longValue()));
                }
                return list1;
            }
        }
        return h0.emptyList();
    }

    @Override  // androidx.navigation.t0
    public boolean valueEquals(Object object0, Object object1) {
        return this.valueEquals(((long[])object0), ((long[])object1));
    }

    public boolean valueEquals(long[] arr_v, long[] arr_v1) {
        Long[] arr_long = null;
        Long[] arr_long1 = arr_v == null ? null : G.toTypedArray(arr_v);
        if(arr_v1 != null) {
            arr_long = G.toTypedArray(arr_v1);
        }
        return x.contentDeepEquals(arr_long1, arr_long);
    }
}

