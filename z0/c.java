package Z0;

import java.util.LinkedHashMap;
import java.util.Map.Entry;
import java.util.Map;
import java.util.Set;
import kotlin.collections.G0;
import kotlin.collections.T0;
import kotlin.jvm.internal.A;

public final class c {
    public static final b Companion;
    public static final c LAX;
    public final Set a;
    public final LinkedHashMap b;

    static {
        c.Companion = new b(null);
        c.LAX = new c(T0.emptySet(), null, G0.emptyMap());
    }

    public c(Set set0, a a0, Map map0) {
        A.checkNotNullParameter(set0, "flags");
        A.checkNotNullParameter(map0, "allowedViolations");
        super();
        this.a = set0;
        LinkedHashMap linkedHashMap0 = new LinkedHashMap();
        for(Object object0: map0.entrySet()) {
            linkedHashMap0.put(((String)((Map.Entry)object0).getKey()), ((Set)((Map.Entry)object0).getValue()));
        }
        this.b = linkedHashMap0;
    }

    public final Set getFlags$fragment_release() {
        return this.a;
    }

    public final a getListener$fragment_release() [...] // Inlined contents

    public final Map getMAllowedViolations$fragment_release() {
        return this.b;
    }
}

