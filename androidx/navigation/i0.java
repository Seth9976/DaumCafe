package androidx.navigation;

import android.os.Bundle;
import androidx.compose.ui.contentcapture.a;
import kotlin.jvm.internal.A;
import kotlin.text.N;

public final class i0 extends t0 {
    public Long get(Bundle bundle0, String s) {
        Object object0 = a.f(bundle0, "bundle", s, "key", s);
        A.checkNotNull(object0, "null cannot be cast to non-null type kotlin.Long");
        return (Long)object0;
    }

    @Override  // androidx.navigation.t0
    public Object get(Bundle bundle0, String s) {
        return this.get(bundle0, s);
    }

    @Override  // androidx.navigation.t0
    public String getName() {
        return "long";
    }

    public Long parseValue(String s) {
        String s1;
        A.checkNotNullParameter(s, "value");
        if(N.endsWith$default(s, "L", false, 2, null)) {
            s1 = s.substring(0, s.length() - 1);
            A.checkNotNullExpressionValue(s1, "substring(...)");
        }
        else {
            s1 = s;
        }
        if(N.startsWith$default(s, "0x", false, 2, null)) {
            String s2 = s1.substring(2);
            A.checkNotNullExpressionValue(s2, "substring(...)");
            return Long.parseLong(s2, 16);
        }
        return Long.parseLong(s1);
    }

    @Override  // androidx.navigation.t0
    public Object parseValue(String s) {
        return this.parseValue(s);
    }

    public void put(Bundle bundle0, String s, long v) {
        A.checkNotNullParameter(bundle0, "bundle");
        A.checkNotNullParameter(s, "key");
        bundle0.putLong(s, v);
    }

    @Override  // androidx.navigation.t0
    public void put(Bundle bundle0, String s, Object object0) {
        this.put(bundle0, s, ((Number)object0).longValue());
    }
}

