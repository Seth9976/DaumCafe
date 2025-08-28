package kotlin.reflect.jvm.internal.impl.descriptors;

import java.util.ArrayList;
import java.util.Collection;
import java.util.List;
import kotlin.jvm.internal.A;
import kotlin.reflect.jvm.internal.impl.name.d;

public abstract class b0 {
    public static final void collectPackageFragmentsOptimizedIfPossible(a0 a00, d d0, Collection collection0) {
        A.checkNotNullParameter(a00, "<this>");
        A.checkNotNullParameter(d0, "fqName");
        A.checkNotNullParameter(collection0, "packageFragments");
        if(a00 instanceof c0) {
            ((c0)a00).collectPackageFragments(d0, collection0);
            return;
        }
        collection0.addAll(a00.getPackageFragments(d0));
    }

    public static final boolean isEmpty(a0 a00, d d0) {
        A.checkNotNullParameter(a00, "<this>");
        A.checkNotNullParameter(d0, "fqName");
        return a00 instanceof c0 ? ((c0)a00).isEmpty(d0) : b0.packageFragments(a00, d0).isEmpty();
    }

    public static final List packageFragments(a0 a00, d d0) {
        A.checkNotNullParameter(a00, "<this>");
        A.checkNotNullParameter(d0, "fqName");
        List list0 = new ArrayList();
        b0.collectPackageFragmentsOptimizedIfPossible(a00, d0, list0);
        return list0;
    }
}

