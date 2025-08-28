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

public final class a0 extends f {
    @Override  // androidx.navigation.f
    public Object emptyCollection() {
        return this.emptyCollection();
    }

    public float[] emptyCollection() {
        return new float[0];
    }

    @Override  // androidx.navigation.t0
    public Object get(Bundle bundle0, String s) {
        return this.get(bundle0, s);
    }

    public float[] get(Bundle bundle0, String s) {
        return (float[])a.f(bundle0, "bundle", s, "key", s);
    }

    @Override  // androidx.navigation.t0
    public String getName() {
        return "float[]";
    }

    @Override  // androidx.navigation.t0
    public Object parseValue(String s) {
        return this.parseValue(s);
    }

    @Override  // androidx.navigation.t0
    public Object parseValue(String s, Object object0) {
        return this.parseValue(s, ((float[])object0));
    }

    public float[] parseValue(String s) {
        A.checkNotNullParameter(s, "value");
        return new float[]{((Number)t0.FloatType.parseValue(s)).floatValue()};
    }

    public float[] parseValue(String s, float[] arr_f) {
        A.checkNotNullParameter(s, "value");
        if(arr_f != null) {
            float[] arr_f1 = G.plus(arr_f, this.parseValue(s));
            return arr_f1 == null ? this.parseValue(s) : arr_f1;
        }
        return this.parseValue(s);
    }

    @Override  // androidx.navigation.t0
    public void put(Bundle bundle0, String s, Object object0) {
        this.put(bundle0, s, ((float[])object0));
    }

    public void put(Bundle bundle0, String s, float[] arr_f) {
        A.checkNotNullParameter(bundle0, "bundle");
        A.checkNotNullParameter(s, "key");
        bundle0.putFloatArray(s, arr_f);
    }

    @Override  // androidx.navigation.f
    public List serializeAsValues(Object object0) {
        return this.serializeAsValues(((float[])object0));
    }

    public List serializeAsValues(float[] arr_f) {
        if(arr_f != null) {
            List list0 = b0.toList(arr_f);
            if(list0 != null) {
                List list1 = new ArrayList(i0.collectionSizeOrDefault(list0, 10));
                for(Object object0: list0) {
                    list1.add(String.valueOf(((Number)object0).floatValue()));
                }
                return list1;
            }
        }
        return h0.emptyList();
    }

    @Override  // androidx.navigation.t0
    public boolean valueEquals(Object object0, Object object1) {
        return this.valueEquals(((float[])object0), ((float[])object1));
    }

    public boolean valueEquals(float[] arr_f, float[] arr_f1) {
        Float[] arr_float = null;
        Float[] arr_float1 = arr_f == null ? null : G.toTypedArray(arr_f);
        if(arr_f1 != null) {
            arr_float = G.toTypedArray(arr_f1);
        }
        return x.contentDeepEquals(arr_float1, arr_float);
    }
}

