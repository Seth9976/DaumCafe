package kotlin.reflect.jvm.internal.impl.resolve.scopes;

import java.util.HashSet;
import java.util.Set;
import kotlin.collections.n0;
import kotlin.jvm.internal.A;

public abstract class q {
    public static final Set flatMapClassifierNamesOrNull(Iterable iterable0) {
        A.checkNotNullParameter(iterable0, "<this>");
        Set set0 = new HashSet();
        for(Object object0: iterable0) {
            Iterable iterable1 = ((o)object0).getClassifierNames();
            if(iterable1 == null) {
                return null;
            }
            n0.addAll(set0, iterable1);
        }
        return set0;
    }
}

