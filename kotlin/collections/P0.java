package kotlin.collections;

import U7.l;
import com.google.common.base.z;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.Comparator;
import java.util.Iterator;
import java.util.List;
import java.util.SortedSet;
import java.util.TreeSet;
import kotlin.f;
import kotlin.jvm.internal.A;

public class p0 extends o0 {
    public p0() {
        super();
    }

    public static List filterIsInstance(Iterable iterable0, Class class0) {
        A.checkNotNullParameter(iterable0, "<this>");
        A.checkNotNullParameter(class0, "klass");
        return (List)p0.filterIsInstanceTo(iterable0, new ArrayList(), class0);
    }

    public static final Collection filterIsInstanceTo(Iterable iterable0, Collection collection0, Class class0) {
        A.checkNotNullParameter(iterable0, "<this>");
        A.checkNotNullParameter(collection0, "destination");
        A.checkNotNullParameter(class0, "klass");
        for(Object object0: iterable0) {
            if(class0.isInstance(object0)) {
                collection0.add(object0);
            }
        }
        return collection0;
    }

    @f
    public static final Comparable max(Iterable iterable0) {
        A.checkNotNullParameter(iterable0, "<this>");
        return s0.maxOrNull(iterable0);
    }

    @f
    public static final Double max(Iterable iterable0) {
        A.checkNotNullParameter(iterable0, "<this>");
        return s0.maxOrNull(iterable0);
    }

    @f
    public static final Float max(Iterable iterable0) {
        A.checkNotNullParameter(iterable0, "<this>");
        return s0.maxOrNull(iterable0);
    }

    @f
    public static final Object maxBy(Iterable iterable0, l l0) {
        Iterator iterator0 = z.q(iterable0, "<this>", l0, "selector");
        if(!iterator0.hasNext()) {
            return null;
        }
        Object object0 = iterator0.next();
        if(!iterator0.hasNext()) {
            return object0;
        }
        Comparable comparable0 = (Comparable)l0.invoke(object0);
        do {
            Object object1 = iterator0.next();
            Comparable comparable1 = (Comparable)l0.invoke(object1);
            if(comparable0.compareTo(comparable1) < 0) {
                object0 = object1;
                comparable0 = comparable1;
            }
        }
        while(iterator0.hasNext());
        return object0;
    }

    @f
    public static final Object maxWith(Iterable iterable0, Comparator comparator0) {
        A.checkNotNullParameter(iterable0, "<this>");
        A.checkNotNullParameter(comparator0, "comparator");
        return s0.maxWithOrNull(iterable0, comparator0);
    }

    @f
    public static final Comparable min(Iterable iterable0) {
        A.checkNotNullParameter(iterable0, "<this>");
        return s0.minOrNull(iterable0);
    }

    @f
    public static final Double min(Iterable iterable0) {
        A.checkNotNullParameter(iterable0, "<this>");
        return s0.minOrNull(iterable0);
    }

    @f
    public static final Float min(Iterable iterable0) {
        A.checkNotNullParameter(iterable0, "<this>");
        return s0.minOrNull(iterable0);
    }

    @f
    public static final Object minBy(Iterable iterable0, l l0) {
        Iterator iterator0 = z.q(iterable0, "<this>", l0, "selector");
        if(!iterator0.hasNext()) {
            return null;
        }
        Object object0 = iterator0.next();
        if(!iterator0.hasNext()) {
            return object0;
        }
        Comparable comparable0 = (Comparable)l0.invoke(object0);
        do {
            Object object1 = iterator0.next();
            Comparable comparable1 = (Comparable)l0.invoke(object1);
            if(comparable0.compareTo(comparable1) > 0) {
                object0 = object1;
                comparable0 = comparable1;
            }
        }
        while(iterator0.hasNext());
        return object0;
    }

    @f
    public static final Object minWith(Iterable iterable0, Comparator comparator0) {
        A.checkNotNullParameter(iterable0, "<this>");
        A.checkNotNullParameter(comparator0, "comparator");
        return s0.minWithOrNull(iterable0, comparator0);
    }

    public static void reverse(List list0) {
        A.checkNotNullParameter(list0, "<this>");
        Collections.reverse(list0);
    }

    public static final SortedSet toSortedSet(Iterable iterable0) {
        A.checkNotNullParameter(iterable0, "<this>");
        return (SortedSet)s0.toCollection(iterable0, new TreeSet());
    }

    public static final SortedSet toSortedSet(Iterable iterable0, Comparator comparator0) {
        A.checkNotNullParameter(iterable0, "<this>");
        A.checkNotNullParameter(comparator0, "comparator");
        return (SortedSet)s0.toCollection(iterable0, new TreeSet(comparator0));
    }
}

