package androidx.navigation.serialization;

import android.os.Bundle;
import androidx.compose.ui.contentcapture.a;
import androidx.navigation.t0;
import kotlin.jvm.internal.A;

public final class j extends t0 {
    public Long get(Bundle bundle0, String s) {
        Object object0 = a.f(bundle0, "bundle", s, "key", s);
        return object0 instanceof Long ? ((Long)object0) : null;
    }

    @Override  // androidx.navigation.t0
    public Object get(Bundle bundle0, String s) {
        return this.get(bundle0, s);
    }

    @Override  // androidx.navigation.t0
    public String getName() {
        return "long_nullable";
    }

    public Long parseValue(String s) {
        A.checkNotNullParameter(s, "value");
        return A.areEqual(s, "null") ? null : ((Long)t0.LongType.parseValue(s));
    }

    @Override  // androidx.navigation.t0
    public Object parseValue(String s) {
        return this.parseValue(s);
    }

    public void put(Bundle bundle0, String s, Long long0) {
        A.checkNotNullParameter(bundle0, "bundle");
        A.checkNotNullParameter(s, "key");
        if(long0 == null) {
            bundle0.putSerializable(s, null);
            return;
        }
        t0.LongType.put(bundle0, s, long0);
    }

    @Override  // androidx.navigation.t0
    public void put(Bundle bundle0, String s, Object object0) {
        this.put(bundle0, s, ((Long)object0));
    }
}

