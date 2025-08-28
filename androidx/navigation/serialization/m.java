package androidx.navigation.serialization;

import android.net.Uri;
import android.os.Bundle;
import androidx.compose.ui.contentcapture.a;
import androidx.navigation.f;
import androidx.navigation.t0;
import java.util.ArrayList;
import java.util.List;
import kotlin.collections.G;
import kotlin.collections.h0;
import kotlin.collections.x;
import kotlin.jvm.internal.A;

public final class m extends f {
    @Override  // androidx.navigation.f
    public Object emptyCollection() {
        return this.emptyCollection();
    }

    public String[] emptyCollection() {
        return new String[0];
    }

    @Override  // androidx.navigation.t0
    public Object get(Bundle bundle0, String s) {
        return this.get(bundle0, s);
    }

    public String[] get(Bundle bundle0, String s) {
        return (String[])a.f(bundle0, "bundle", s, "key", s);
    }

    @Override  // androidx.navigation.t0
    public String getName() {
        return "string_nullable[]";
    }

    @Override  // androidx.navigation.t0
    public Object parseValue(String s) {
        return this.parseValue(s);
    }

    @Override  // androidx.navigation.t0
    public Object parseValue(String s, Object object0) {
        return this.parseValue(s, ((String[])object0));
    }

    public String[] parseValue(String s) {
        A.checkNotNullParameter(s, "value");
        return new String[]{t0.StringType.parseValue(s)};
    }

    public String[] parseValue(String s, String[] arr_s) {
        A.checkNotNullParameter(s, "value");
        if(arr_s != null) {
            String[] arr_s1 = (String[])G.plus(arr_s, this.parseValue(s));
            return arr_s1 == null ? this.parseValue(s) : arr_s1;
        }
        return this.parseValue(s);
    }

    @Override  // androidx.navigation.t0
    public void put(Bundle bundle0, String s, Object object0) {
        this.put(bundle0, s, ((String[])object0));
    }

    public void put(Bundle bundle0, String s, String[] arr_s) {
        A.checkNotNullParameter(bundle0, "bundle");
        A.checkNotNullParameter(s, "key");
        bundle0.putStringArray(s, arr_s);
    }

    @Override  // androidx.navigation.f
    public List serializeAsValues(Object object0) {
        return this.serializeAsValues(((String[])object0));
    }

    public List serializeAsValues(String[] arr_s) {
        if(arr_s != null) {
            List list0 = new ArrayList(arr_s.length);
            for(int v = 0; v < arr_s.length; ++v) {
                list0.add(Uri.encode(arr_s[v]));
            }
            return list0;
        }
        return h0.emptyList();
    }

    @Override  // androidx.navigation.t0
    public boolean valueEquals(Object object0, Object object1) {
        return this.valueEquals(((String[])object0), ((String[])object1));
    }

    public boolean valueEquals(String[] arr_s, String[] arr_s1) {
        return x.contentDeepEquals(arr_s, arr_s1);
    }
}

