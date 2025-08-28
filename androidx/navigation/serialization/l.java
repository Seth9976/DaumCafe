package androidx.navigation.serialization;

import android.net.Uri;
import android.os.Bundle;
import androidx.navigation.t0;
import kotlin.jvm.internal.A;

public final class l extends t0 {
    @Override  // androidx.navigation.t0
    public Object get(Bundle bundle0, String s) {
        return this.get(bundle0, s);
    }

    public String get(Bundle bundle0, String s) {
        A.checkNotNullParameter(bundle0, "bundle");
        A.checkNotNullParameter(s, "key");
        String s1 = bundle0.getString(s);
        return s1 == null ? "null" : s1;
    }

    @Override  // androidx.navigation.t0
    public String getName() {
        return "string_non_nullable";
    }

    @Override  // androidx.navigation.t0
    public Object parseValue(String s) {
        return this.parseValue(s);
    }

    public String parseValue(String s) {
        A.checkNotNullParameter(s, "value");
        return s;
    }

    @Override  // androidx.navigation.t0
    public void put(Bundle bundle0, String s, Object object0) {
        this.put(bundle0, s, ((String)object0));
    }

    public void put(Bundle bundle0, String s, String s1) {
        A.checkNotNullParameter(bundle0, "bundle");
        A.checkNotNullParameter(s, "key");
        A.checkNotNullParameter(s1, "value");
        bundle0.putString(s, s1);
    }

    @Override  // androidx.navigation.t0
    public String serializeAsValue(Object object0) {
        return this.serializeAsValue(((String)object0));
    }

    public String serializeAsValue(String s) {
        A.checkNotNullParameter(s, "value");
        String s1 = Uri.encode(s);
        A.checkNotNullExpressionValue(s1, "encode(value)");
        return s1;
    }
}

