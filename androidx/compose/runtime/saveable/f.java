package androidx.compose.runtime.saveable;

import U7.a;
import java.util.List;

public final class f implements d {
    public final g a;
    public final String b;
    public final a c;

    public f(g g0, String s, a a0) {
        super();
        this.a = g0;
        this.b = s;
        this.c = a0;
    }

    @Override  // androidx.compose.runtime.saveable.d
    public void unregister() {
        g g0 = this.a;
        String s = this.b;
        List list0 = (List)g.access$getValueProviders$p(g0).remove(s);
        if(list0 != null) {
            list0.remove(this.c);
        }
        if(list0 != null && !list0.isEmpty()) {
            g.access$getValueProviders$p(g0).put(s, list0);
        }
    }
}

