package androidx.navigation;

import android.net.Uri;
import android.os.Bundle;
import androidx.compose.ui.contentcapture.a;
import kotlin.jvm.internal.A;

public final class m0 extends t0 {
    @Override  // androidx.navigation.t0
    public Object get(Bundle bundle0, String s) {
        return this.get(bundle0, s);
    }

    public String get(Bundle bundle0, String s) {
        return (String)a.f(bundle0, "bundle", s, "key", s);
    }

    @Override  // androidx.navigation.t0
    public String getName() {
        return "string";
    }

    @Override  // androidx.navigation.t0
    public Object parseValue(String s) {
        return this.parseValue(s);
    }

    public String parseValue(String s) {
        A.checkNotNullParameter(s, "value");
        return A.areEqual(s, "null") ? null : s;
    }

    @Override  // androidx.navigation.t0
    public void put(Bundle bundle0, String s, Object object0) {
        this.put(bundle0, s, ((String)object0));
    }

    public void put(Bundle bundle0, String s, String s1) {
        A.checkNotNullParameter(bundle0, "bundle");
        A.checkNotNullParameter(s, "key");
        bundle0.putString(s, s1);
    }

    @Override  // androidx.navigation.t0
    public String serializeAsValue(Object object0) {
        return this.serializeAsValue(((String)object0));
    }

    public String serializeAsValue(String s) {
        String s1 = s == null ? null : Uri.encode(s);
        return s1 == null ? "null" : s1;
    }
}

