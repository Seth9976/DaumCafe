package androidx.navigation.serialization;

import android.os.Bundle;
import androidx.compose.ui.contentcapture.a;
import androidx.navigation.t0;
import kotlin.jvm.internal.A;

public final class h extends t0 {
    public Float get(Bundle bundle0, String s) {
        Object object0 = a.f(bundle0, "bundle", s, "key", s);
        return object0 instanceof Float ? ((Float)object0) : null;
    }

    @Override  // androidx.navigation.t0
    public Object get(Bundle bundle0, String s) {
        return this.get(bundle0, s);
    }

    @Override  // androidx.navigation.t0
    public String getName() {
        return "float_nullable";
    }

    public Float parseValue(String s) {
        A.checkNotNullParameter(s, "value");
        return A.areEqual(s, "null") ? null : ((Float)t0.FloatType.parseValue(s));
    }

    @Override  // androidx.navigation.t0
    public Object parseValue(String s) {
        return this.parseValue(s);
    }

    public void put(Bundle bundle0, String s, Float float0) {
        A.checkNotNullParameter(bundle0, "bundle");
        A.checkNotNullParameter(s, "key");
        if(float0 == null) {
            bundle0.putSerializable(s, null);
            return;
        }
        t0.FloatType.put(bundle0, s, float0);
    }

    @Override  // androidx.navigation.t0
    public void put(Bundle bundle0, String s, Object object0) {
        this.put(bundle0, s, ((Float)object0));
    }
}

