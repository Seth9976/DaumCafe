package androidx.compose.ui.text;

import androidx.compose.ui.text.font.T;
import androidx.compose.ui.text.font.p;
import androidx.compose.ui.text.font.q;
import androidx.compose.ui.text.font.s;
import androidx.compose.ui.text.font.y;
import androidx.compose.ui.text.platform.t;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.f;

public final class l implements p {
    public static final k Companion;
    public final s a;
    public static Map b;
    public static final t c;

    static {
        l.Companion = new k(null);
        l.b = new LinkedHashMap();
        l.c = androidx.compose.ui.text.platform.s.createSynchronizedObject();
    }

    public l(s s0, kotlin.jvm.internal.s s1) {
        super();
        this.a = s0;
    }

    public static final Map access$getCache$cp() {
        return l.b;
    }

    public static final t access$getLock$cp() {
        return l.c;
    }

    public static final void access$setCache$cp(Map map0) {
        l.b = map0;
    }

    @Override  // androidx.compose.ui.text.font.p
    @f
    public Object load(q q0) {
        androidx.compose.ui.text.font.t t0 = y.toFontFamily(q0);
        T t1 = q0.getWeight();
        int v = q0.getStyle-_-LCdwA();
        return s.resolve-DPcqOEQ$default(this.a, t0, t1, v, 0, 8, null).getValue();
    }
}

