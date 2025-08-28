package androidx.compose.ui.text;

import androidx.compose.ui.text.font.p;
import androidx.compose.ui.text.platform.t;
import java.util.Map;
import kotlin.jvm.internal.s;

public final class k {
    public k(s s0) {
        super();
    }

    public final p from(androidx.compose.ui.text.font.s s0) {
        p p1;
        p p0;
        t t0 = this.getLock();
        __monitor_enter(t0);
        try {
            k k0 = l.Companion;
            p0 = (p)k0.getCache().get(s0);
            if(p0 == null) {
                p1 = new l(s0, null);
                k0.getCache().put(s0, p1);
                goto label_11;
            }
            goto label_13;
        }
        catch(Throwable throwable0) {
            __monitor_exit(t0);
            throw throwable0;
        }
    label_11:
        __monitor_exit(t0);
        return p1;
    label_13:
        __monitor_exit(t0);
        return p0;
    }

    public final Map getCache() {
        return l.access$getCache$cp();
    }

    public final t getLock() {
        return l.access$getLock$cp();
    }

    public final void setCache(Map map0) {
        l.access$setCache$cp(map0);
    }
}

