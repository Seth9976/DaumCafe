package androidx.navigation.serialization;

import android.os.Bundle;
import androidx.compose.ui.contentcapture.a;
import androidx.navigation.f;
import java.util.ArrayList;
import java.util.List;
import kotlin.collections.G;
import kotlin.collections.b0;
import kotlin.collections.h0;
import kotlin.collections.i0;
import kotlin.collections.x;
import kotlin.jvm.internal.A;

public final class b extends f {
    @Override  // androidx.navigation.f
    public Object emptyCollection() {
        return this.emptyCollection();
    }

    public double[] emptyCollection() {
        return new double[0];
    }

    @Override  // androidx.navigation.t0
    public Object get(Bundle bundle0, String s) {
        return this.get(bundle0, s);
    }

    public double[] get(Bundle bundle0, String s) {
        return (double[])a.f(bundle0, "bundle", s, "key", s);
    }

    @Override  // androidx.navigation.t0
    public String getName() {
        return "double[]";
    }

    @Override  // androidx.navigation.t0
    public Object parseValue(String s) {
        return this.parseValue(s);
    }

    @Override  // androidx.navigation.t0
    public Object parseValue(String s, Object object0) {
        return this.parseValue(s, ((double[])object0));
    }

    public double[] parseValue(String s) {
        A.checkNotNullParameter(s, "value");
        return new double[]{((Number)o.INSTANCE.getDoubleType().parseValue(s)).doubleValue()};
    }

    public double[] parseValue(String s, double[] arr_f) {
        A.checkNotNullParameter(s, "value");
        if(arr_f != null) {
            double[] arr_f1 = G.plus(arr_f, this.parseValue(s));
            return arr_f1 == null ? this.parseValue(s) : arr_f1;
        }
        return this.parseValue(s);
    }

    @Override  // androidx.navigation.t0
    public void put(Bundle bundle0, String s, Object object0) {
        this.put(bundle0, s, ((double[])object0));
    }

    public void put(Bundle bundle0, String s, double[] arr_f) {
        A.checkNotNullParameter(bundle0, "bundle");
        A.checkNotNullParameter(s, "key");
        bundle0.putDoubleArray(s, arr_f);
    }

    @Override  // androidx.navigation.f
    public List serializeAsValues(Object object0) {
        return this.serializeAsValues(((double[])object0));
    }

    public List serializeAsValues(double[] arr_f) {
        if(arr_f != null) {
            List list0 = b0.toList(arr_f);
            if(list0 != null) {
                List list1 = new ArrayList(i0.collectionSizeOrDefault(list0, 10));
                for(Object object0: list0) {
                    list1.add(String.valueOf(((Number)object0).doubleValue()));
                }
                return list1;
            }
        }
        return h0.emptyList();
    }

    @Override  // androidx.navigation.t0
    public boolean valueEquals(Object object0, Object object1) {
        return this.valueEquals(((double[])object0), ((double[])object1));
    }

    public boolean valueEquals(double[] arr_f, double[] arr_f1) {
        Double[] arr_double = null;
        Double[] arr_double1 = arr_f == null ? null : G.toTypedArray(arr_f);
        if(arr_f1 != null) {
            arr_double = G.toTypedArray(arr_f1);
        }
        return x.contentDeepEquals(arr_double1, arr_double);
    }
}

