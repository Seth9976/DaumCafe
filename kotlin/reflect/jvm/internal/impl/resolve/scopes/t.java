package kotlin.reflect.jvm.internal.impl.resolve.scopes;

import java.util.ArrayList;
import java.util.Collection;
import kotlin.collections.i0;
import kotlin.jvm.internal.A;
import kotlin.jvm.internal.s;
import kotlin.reflect.jvm.internal.impl.types.L;
import kotlin.reflect.jvm.internal.impl.utils.p;
import z8.a;

public final class t {
    public t(s s0) {
        super();
    }

    public final o create(String s, Collection collection0) {
        A.checkNotNullParameter(s, "message");
        A.checkNotNullParameter(collection0, "types");
        ArrayList arrayList0 = new ArrayList(i0.collectionSizeOrDefault(collection0, 10));
        for(Object object0: collection0) {
            arrayList0.add(((L)object0).getMemberScope());
        }
        p p0 = a.listOfNonEmptyScopes(arrayList0);
        o o0 = c.Companion.createOrSingle$descriptors(s, p0);
        return p0.size() <= 1 ? o0 : new TypeIntersectionScope(s, o0, null);
    }
}

