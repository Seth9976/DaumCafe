package androidx.navigation.serialization;

import android.os.Bundle;
import androidx.compose.ui.contentcapture.a;
import androidx.navigation.t0;
import kotlin.jvm.internal.A;

public final class e extends t0 {
    public Double get(Bundle bundle0, String s) {
        Object object0 = a.f(bundle0, "bundle", s, "key", s);
        A.checkNotNull(object0, "null cannot be cast to non-null type kotlin.Double");
        return (Double)object0;
    }

    @Override  // androidx.navigation.t0
    public Object get(Bundle bundle0, String s) {
        return this.get(bundle0, s);
    }

    @Override  // androidx.navigation.t0
    public String getName() {
        return "double";
    }

    public Double parseValue(String s) {
        A.checkNotNullParameter(s, "value");
        return Double.parseDouble(s);
    }

    @Override  // androidx.navigation.t0
    public Object parseValue(String s) {
        return this.parseValue(s);
    }

    public void put(Bundle bundle0, String s, double f) {
        A.checkNotNullParameter(bundle0, "bundle");
        A.checkNotNullParameter(s, "key");
        bundle0.putDouble(s, f);
    }

    @Override  // androidx.navigation.t0
    public void put(Bundle bundle0, String s, Object object0) {
        this.put(bundle0, s, ((Number)object0).doubleValue());
    }
}

