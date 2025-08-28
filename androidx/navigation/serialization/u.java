package androidx.navigation.serialization;

import android.os.Bundle;
import androidx.navigation.t0;
import kotlin.jvm.internal.A;

public final class u extends t0 {
    public static final u INSTANCE;

    static {
        u.INSTANCE = new u(false);  // 初始化器: Landroidx/navigation/t0;-><init>(Z)V
    }

    @Override  // androidx.navigation.t0
    public Object get(Bundle bundle0, String s) {
        return this.get(bundle0, s);
    }

    public String get(Bundle bundle0, String s) {
        A.checkNotNullParameter(bundle0, "bundle");
        A.checkNotNullParameter(s, "key");
        return null;
    }

    @Override  // androidx.navigation.t0
    public String getName() {
        return "unknown";
    }

    @Override  // androidx.navigation.t0
    public Object parseValue(String s) {
        return this.parseValue(s);
    }

    public String parseValue(String s) {
        A.checkNotNullParameter(s, "value");
        return "null";
    }

    @Override  // androidx.navigation.t0
    public void put(Bundle bundle0, String s, Object object0) {
        this.put(bundle0, s, ((String)object0));
    }

    public void put(Bundle bundle0, String s, String s1) {
        A.checkNotNullParameter(bundle0, "bundle");
        A.checkNotNullParameter(s, "key");
        A.checkNotNullParameter(s1, "value");
    }
}

