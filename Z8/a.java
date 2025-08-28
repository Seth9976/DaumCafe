package z8;

import java.util.AbstractCollection;
import java.util.Collection;
import java.util.LinkedHashSet;
import kotlin.jvm.internal.A;
import kotlin.reflect.jvm.internal.impl.resolve.scopes.n;
import kotlin.reflect.jvm.internal.impl.resolve.scopes.o;
import kotlin.reflect.jvm.internal.impl.utils.p;

public abstract class a {
    public static final Collection concat(Collection collection0, Collection collection1) {
        A.checkNotNullParameter(collection1, "collection");
        if(collection1.isEmpty()) {
            return collection0;
        }
        if(collection0 == null) {
            return collection1;
        }
        if(collection0 instanceof LinkedHashSet) {
            ((LinkedHashSet)collection0).addAll(collection1);
            return collection0;
        }
        Collection collection2 = new LinkedHashSet(collection0);
        ((AbstractCollection)collection2).addAll(collection1);
        return collection2;
    }

    public static final p listOfNonEmptyScopes(Iterable iterable0) {
        A.checkNotNullParameter(iterable0, "scopes");
        p p0 = new p();
        for(Object object0: iterable0) {
            if(((o)object0) != null && ((o)object0) != n.INSTANCE) {
                p0.add(object0);
            }
        }
        return p0;
    }
}

