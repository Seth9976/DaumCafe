package androidx.navigation;

import android.os.Bundle;
import androidx.compose.ui.contentcapture.a;
import kotlin.jvm.internal.A;
import kotlin.text.N;

public final class j0 extends t0 {
    public Integer get(Bundle bundle0, String s) {
        Object object0 = a.f(bundle0, "bundle", s, "key", s);
        A.checkNotNull(object0, "null cannot be cast to non-null type kotlin.Int");
        return (Integer)object0;
    }

    @Override  // androidx.navigation.t0
    public Object get(Bundle bundle0, String s) {
        return this.get(bundle0, s);
    }

    @Override  // androidx.navigation.t0
    public String getName() {
        return "reference";
    }

    public Integer parseValue(String s) {
        A.checkNotNullParameter(s, "value");
        if(N.startsWith$default(s, "0x", false, 2, null)) {
            String s1 = s.substring(2);
            A.checkNotNullExpressionValue(s1, "substring(...)");
            return Integer.parseInt(s1, 16);
        }
        return Integer.parseInt(s);
    }

    @Override  // androidx.navigation.t0
    public Object parseValue(String s) {
        return this.parseValue(s);
    }

    public void put(Bundle bundle0, String s, int v) {
        A.checkNotNullParameter(bundle0, "bundle");
        A.checkNotNullParameter(s, "key");
        bundle0.putInt(s, v);
    }

    @Override  // androidx.navigation.t0
    public void put(Bundle bundle0, String s, Object object0) {
        this.put(bundle0, s, ((Number)object0).intValue());
    }
}

