package kotlin.reflect.jvm.internal.impl.resolve.scopes;

import java.util.List;
import kotlin.collections.n0;
import kotlin.jvm.internal.A;
import kotlin.jvm.internal.s;
import kotlin.reflect.jvm.internal.impl.utils.p;

public final class b {
    public b(s s0) {
        super();
    }

    public final o create(String s, Iterable iterable0) {
        A.checkNotNullParameter(s, "debugName");
        A.checkNotNullParameter(iterable0, "scopes");
        p p0 = new p();
        for(Object object0: iterable0) {
            o o0 = (o)object0;
            if(o0 == n.INSTANCE) {
            }
            else if(o0 instanceof c) {
                n0.addAll(p0, c.access$getScopes$p(((c)o0)));
            }
            else {
                p0.add(o0);
            }
        }
        return this.createOrSingle$descriptors(s, p0);
    }

    public final o createOrSingle$descriptors(String s, List list0) {
        A.checkNotNullParameter(s, "debugName");
        A.checkNotNullParameter(list0, "scopes");
        switch(list0.size()) {
            case 0: {
                return n.INSTANCE;
            }
            case 1: {
                return (o)list0.get(0);
            }
            default: {
                return new c(s, ((o[])list0.toArray(new o[0])), null);
            }
        }
    }
}

