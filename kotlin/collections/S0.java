package kotlin.collections;

import M7.d;
import M7.e;
import U7.l;
import U7.p;
import U7.q;
import Z7.B;
import androidx.compose.animation.j0;
import androidx.room.support.c;
import com.google.common.base.z;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Comparator;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.ListIterator;
import java.util.Map;
import java.util.NoSuchElementException;
import java.util.RandomAccess;
import java.util.Set;
import kotlin.Pair;
import kotlin.f;
import kotlin.jvm.internal.A;
import kotlin.random.g;
import kotlin.sequences.SequencesKt___SequencesKt;
import kotlin.sequences.t;
import kotlin.text.F;

public class s0 extends p0 {
    public s0() {
        super();
    }

    public static boolean all(Iterable iterable0, l l0) {
        A.checkNotNullParameter(iterable0, "<this>");
        A.checkNotNullParameter(l0, "predicate");
        if(iterable0 instanceof Collection && ((Collection)iterable0).isEmpty()) {
            return true;
        }
        for(Object object0: iterable0) {
            if(!((Boolean)l0.invoke(object0)).booleanValue()) {
                return false;
            }
            if(false) {
                break;
            }
        }
        return true;
    }

    public static final boolean any(Iterable iterable0) {
        A.checkNotNullParameter(iterable0, "<this>");
        return iterable0 instanceof Collection ? !((Collection)iterable0).isEmpty() : iterable0.iterator().hasNext();
    }

    public static final boolean any(Iterable iterable0, l l0) {
        A.checkNotNullParameter(iterable0, "<this>");
        A.checkNotNullParameter(l0, "predicate");
        if(iterable0 instanceof Collection && ((Collection)iterable0).isEmpty()) {
            return false;
        }
        for(Object object0: iterable0) {
            if(((Boolean)l0.invoke(object0)).booleanValue()) {
                return true;
            }
            if(false) {
                break;
            }
        }
        return false;
    }

    public static t asSequence(Iterable iterable0) {
        A.checkNotNullParameter(iterable0, "<this>");
        return new q0(iterable0);
    }

    public static final Map associate(Iterable iterable0, l l0) {
        A.checkNotNullParameter(iterable0, "<this>");
        A.checkNotNullParameter(l0, "transform");
        Map map0 = new LinkedHashMap(B.coerceAtLeast(F0.mapCapacity(i0.collectionSizeOrDefault(iterable0, 10)), 16));
        for(Object object0: iterable0) {
            Pair pair0 = (Pair)l0.invoke(object0);
            map0.put(pair0.getFirst(), pair0.getSecond());
        }
        return map0;
    }

    public static final Map associateBy(Iterable iterable0, l l0) {
        A.checkNotNullParameter(iterable0, "<this>");
        A.checkNotNullParameter(l0, "keySelector");
        Map map0 = new LinkedHashMap(B.coerceAtLeast(F0.mapCapacity(i0.collectionSizeOrDefault(iterable0, 10)), 16));
        for(Object object0: iterable0) {
            map0.put(l0.invoke(object0), object0);
        }
        return map0;
    }

    public static final Map associateBy(Iterable iterable0, l l0, l l1) {
        A.checkNotNullParameter(iterable0, "<this>");
        A.checkNotNullParameter(l0, "keySelector");
        A.checkNotNullParameter(l1, "valueTransform");
        Map map0 = new LinkedHashMap(B.coerceAtLeast(F0.mapCapacity(i0.collectionSizeOrDefault(iterable0, 10)), 16));
        for(Object object0: iterable0) {
            map0.put(l0.invoke(object0), l1.invoke(object0));
        }
        return map0;
    }

    public static final Map associateByTo(Iterable iterable0, Map map0, l l0) {
        A.checkNotNullParameter(iterable0, "<this>");
        A.checkNotNullParameter(map0, "destination");
        A.checkNotNullParameter(l0, "keySelector");
        for(Object object0: iterable0) {
            map0.put(l0.invoke(object0), object0);
        }
        return map0;
    }

    public static final Map associateByTo(Iterable iterable0, Map map0, l l0, l l1) {
        A.checkNotNullParameter(iterable0, "<this>");
        A.checkNotNullParameter(map0, "destination");
        A.checkNotNullParameter(l0, "keySelector");
        A.checkNotNullParameter(l1, "valueTransform");
        for(Object object0: iterable0) {
            map0.put(l0.invoke(object0), l1.invoke(object0));
        }
        return map0;
    }

    public static final Map associateTo(Iterable iterable0, Map map0, l l0) {
        A.checkNotNullParameter(iterable0, "<this>");
        A.checkNotNullParameter(map0, "destination");
        A.checkNotNullParameter(l0, "transform");
        for(Object object0: iterable0) {
            Pair pair0 = (Pair)l0.invoke(object0);
            map0.put(pair0.getFirst(), pair0.getSecond());
        }
        return map0;
    }

    public static final Map associateWith(Iterable iterable0, l l0) {
        A.checkNotNullParameter(iterable0, "<this>");
        A.checkNotNullParameter(l0, "valueSelector");
        Map map0 = new LinkedHashMap(j0.h(iterable0, 10, 16));
        for(Object object0: iterable0) {
            map0.put(object0, l0.invoke(object0));
        }
        return map0;
    }

    public static final Map associateWithTo(Iterable iterable0, Map map0, l l0) {
        A.checkNotNullParameter(iterable0, "<this>");
        A.checkNotNullParameter(map0, "destination");
        A.checkNotNullParameter(l0, "valueSelector");
        for(Object object0: iterable0) {
            map0.put(object0, l0.invoke(object0));
        }
        return map0;
    }

    public static final double averageOfByte(Iterable iterable0) {
        A.checkNotNullParameter(iterable0, "<this>");
        double f = 0.0;
        int v = 0;
        for(Object object0: iterable0) {
            f += (double)((Number)object0).byteValue();
            ++v;
            if(v < 0) {
                h0.throwCountOverflow();
            }
        }
        return v == 0 ? NaN : f / ((double)v);
    }

    public static final double averageOfDouble(Iterable iterable0) {
        A.checkNotNullParameter(iterable0, "<this>");
        double f = 0.0;
        int v = 0;
        for(Object object0: iterable0) {
            f += ((Number)object0).doubleValue();
            ++v;
            if(v < 0) {
                h0.throwCountOverflow();
            }
        }
        return v == 0 ? NaN : f / ((double)v);
    }

    public static final double averageOfFloat(Iterable iterable0) {
        A.checkNotNullParameter(iterable0, "<this>");
        double f = 0.0;
        int v = 0;
        for(Object object0: iterable0) {
            f += (double)((Number)object0).floatValue();
            ++v;
            if(v < 0) {
                h0.throwCountOverflow();
            }
        }
        return v == 0 ? NaN : f / ((double)v);
    }

    public static final double averageOfInt(Iterable iterable0) {
        A.checkNotNullParameter(iterable0, "<this>");
        double f = 0.0;
        int v = 0;
        for(Object object0: iterable0) {
            f += (double)((Number)object0).intValue();
            ++v;
            if(v < 0) {
                h0.throwCountOverflow();
            }
        }
        return v == 0 ? NaN : f / ((double)v);
    }

    public static final double averageOfLong(Iterable iterable0) {
        A.checkNotNullParameter(iterable0, "<this>");
        double f = 0.0;
        int v = 0;
        for(Object object0: iterable0) {
            f += (double)((Number)object0).longValue();
            ++v;
            if(v < 0) {
                h0.throwCountOverflow();
            }
        }
        return v == 0 ? NaN : f / ((double)v);
    }

    public static final double averageOfShort(Iterable iterable0) {
        A.checkNotNullParameter(iterable0, "<this>");
        double f = 0.0;
        int v = 0;
        for(Object object0: iterable0) {
            f += (double)((Number)object0).shortValue();
            ++v;
            if(v < 0) {
                h0.throwCountOverflow();
            }
        }
        return v == 0 ? NaN : f / ((double)v);
    }

    public static List chunked(Iterable iterable0, int v) {
        A.checkNotNullParameter(iterable0, "<this>");
        return s0.windowed(iterable0, v, v, true);
    }

    public static final List chunked(Iterable iterable0, int v, l l0) {
        A.checkNotNullParameter(iterable0, "<this>");
        A.checkNotNullParameter(l0, "transform");
        return s0.windowed(iterable0, v, v, true, l0);
    }

    public static boolean contains(Iterable iterable0, Object object0) {
        A.checkNotNullParameter(iterable0, "<this>");
        return iterable0 instanceof Collection ? ((Collection)iterable0).contains(object0) : s0.indexOf(iterable0, object0) >= 0;
    }

    public static int count(Iterable iterable0) {
        A.checkNotNullParameter(iterable0, "<this>");
        if(iterable0 instanceof Collection) {
            return ((Collection)iterable0).size();
        }
        int v = 0;
        Iterator iterator0 = iterable0.iterator();
        while(iterator0.hasNext()) {
            iterator0.next();
            ++v;
            if(v < 0) {
                h0.throwCountOverflow();
            }
        }
        return v;
    }

    public static final int count(Iterable iterable0, l l0) {
        A.checkNotNullParameter(iterable0, "<this>");
        A.checkNotNullParameter(l0, "predicate");
        int v = 0;
        if(iterable0 instanceof Collection && ((Collection)iterable0).isEmpty()) {
            return 0;
        }
        for(Object object0: iterable0) {
            if(((Boolean)l0.invoke(object0)).booleanValue()) {
                ++v;
                if(v < 0) {
                    h0.throwCountOverflow();
                }
            }
        }
        return v;
    }

    public static List distinct(Iterable iterable0) {
        A.checkNotNullParameter(iterable0, "<this>");
        return s0.toList(s0.toMutableSet(iterable0));
    }

    public static final List distinctBy(Iterable iterable0, l l0) {
        A.checkNotNullParameter(iterable0, "<this>");
        A.checkNotNullParameter(l0, "selector");
        HashSet hashSet0 = new HashSet();
        List list0 = new ArrayList();
        for(Object object0: iterable0) {
            if(hashSet0.add(l0.invoke(object0))) {
                ((ArrayList)list0).add(object0);
            }
        }
        return list0;
    }

    public static List drop(Iterable iterable0, int v) {
        List list0;
        A.checkNotNullParameter(iterable0, "<this>");
        if(v < 0) {
            throw new IllegalArgumentException(("Requested element count " + v + " is less than zero.").toString());
        }
        if(v == 0) {
            return s0.toList(iterable0);
        }
        if(iterable0 instanceof Collection) {
            int v1 = ((Collection)iterable0).size() - v;
            if(v1 <= 0) {
                return h0.emptyList();
            }
            if(v1 == 1) {
                return f0.listOf(s0.last(iterable0));
            }
            list0 = new ArrayList(v1);
            if(iterable0 instanceof List) {
                if(iterable0 instanceof RandomAccess) {
                    int v2 = ((List)iterable0).size();
                    while(v < v2) {
                        ((ArrayList)list0).add(((List)iterable0).get(v));
                        ++v;
                    }
                    return list0;
                }
                ListIterator listIterator0 = ((List)iterable0).listIterator(v);
                while(listIterator0.hasNext()) {
                    Object object0 = listIterator0.next();
                    ((ArrayList)list0).add(object0);
                }
                return list0;
            }
        }
        else {
            list0 = new ArrayList();
        }
        int v3 = 0;
        for(Object object1: iterable0) {
            if(v3 >= v) {
                ((ArrayList)list0).add(object1);
            }
            else {
                ++v3;
            }
        }
        return h0.optimizeReadOnlyList(list0);
    }

    public static List dropLast(List list0, int v) {
        A.checkNotNullParameter(list0, "<this>");
        if(v < 0) {
            throw new IllegalArgumentException(("Requested element count " + v + " is less than zero.").toString());
        }
        return s0.take(list0, B.coerceAtLeast(list0.size() - v, 0));
    }

    public static final List dropLastWhile(List list0, l l0) {
        A.checkNotNullParameter(list0, "<this>");
        A.checkNotNullParameter(l0, "predicate");
        if(!list0.isEmpty()) {
            ListIterator listIterator0 = list0.listIterator(list0.size());
            while(listIterator0.hasPrevious()) {
                if(!((Boolean)l0.invoke(listIterator0.previous())).booleanValue()) {
                    return s0.take(list0, listIterator0.nextIndex() + 1);
                }
                if(false) {
                    break;
                }
            }
        }
        return h0.emptyList();
    }

    public static final List dropWhile(Iterable iterable0, l l0) {
        A.checkNotNullParameter(iterable0, "<this>");
        A.checkNotNullParameter(l0, "predicate");
        List list0 = new ArrayList();
        boolean z = false;
        for(Object object0: iterable0) {
            if(z) {
                ((ArrayList)list0).add(object0);
            }
            else if(!((Boolean)l0.invoke(object0)).booleanValue()) {
                ((ArrayList)list0).add(object0);
                z = true;
            }
        }
        return list0;
    }

    public static Object elementAt(Iterable iterable0, int v) {
        A.checkNotNullParameter(iterable0, "<this>");
        return iterable0 instanceof List ? ((List)iterable0).get(v) : s0.elementAtOrElse(iterable0, v, new c(v, 3));
    }

    public static final Object elementAtOrElse(Iterable iterable0, int v, l l0) {
        A.checkNotNullParameter(iterable0, "<this>");
        A.checkNotNullParameter(l0, "defaultValue");
        if(iterable0 instanceof List) {
            return v < 0 || v >= ((List)iterable0).size() ? l0.invoke(v) : ((List)iterable0).get(v);
        }
        if(v < 0) {
            return l0.invoke(v);
        }
        int v1 = 0;
        for(Object object0: iterable0) {
            if(v == v1) {
                return object0;
            }
            ++v1;
        }
        return l0.invoke(v);
    }

    public static final Object elementAtOrNull(Iterable iterable0, int v) {
        A.checkNotNullParameter(iterable0, "<this>");
        if(iterable0 instanceof List) {
            return s0.getOrNull(((List)iterable0), v);
        }
        if(v < 0) {
            return null;
        }
        int v1 = 0;
        for(Object object0: iterable0) {
            if(v == v1) {
                return object0;
            }
            ++v1;
        }
        return null;
    }

    public static List filter(Iterable iterable0, l l0) {
        A.checkNotNullParameter(iterable0, "<this>");
        A.checkNotNullParameter(l0, "predicate");
        List list0 = new ArrayList();
        for(Object object0: iterable0) {
            if(((Boolean)l0.invoke(object0)).booleanValue()) {
                list0.add(object0);
            }
        }
        return list0;
    }

    public static final List filterIndexed(Iterable iterable0, p p0) {
        A.checkNotNullParameter(iterable0, "<this>");
        A.checkNotNullParameter(p0, "predicate");
        List list0 = new ArrayList();
        int v = 0;
        for(Object object0: iterable0) {
            if(v < 0) {
                h0.throwIndexOverflow();
            }
            if(((Boolean)p0.invoke(v, object0)).booleanValue()) {
                list0.add(object0);
            }
            ++v;
        }
        return list0;
    }

    public static final Collection filterIndexedTo(Iterable iterable0, Collection collection0, p p0) {
        A.checkNotNullParameter(iterable0, "<this>");
        A.checkNotNullParameter(collection0, "destination");
        A.checkNotNullParameter(p0, "predicate");
        int v = 0;
        for(Object object0: iterable0) {
            if(v < 0) {
                h0.throwIndexOverflow();
            }
            if(((Boolean)p0.invoke(v, object0)).booleanValue()) {
                collection0.add(object0);
            }
            ++v;
        }
        return collection0;
    }

    public static final List filterIsInstance(Iterable iterable0) {
        A.checkNotNullParameter(iterable0, "<this>");
        List list0 = new ArrayList();
        for(Object object0: iterable0) {
            A.reifiedOperationMarker(3, "R");
            if(object0 != null) {
                list0.add(object0);
            }
        }
        return list0;
    }

    public static final Collection filterIsInstanceTo(Iterable iterable0, Collection collection0) {
        A.checkNotNullParameter(iterable0, "<this>");
        A.checkNotNullParameter(collection0, "destination");
        for(Object object0: iterable0) {
            A.reifiedOperationMarker(3, "R");
            if(object0 != null) {
                collection0.add(object0);
            }
        }
        return collection0;
    }

    public static final List filterNot(Iterable iterable0, l l0) {
        A.checkNotNullParameter(iterable0, "<this>");
        A.checkNotNullParameter(l0, "predicate");
        List list0 = new ArrayList();
        for(Object object0: iterable0) {
            if(!((Boolean)l0.invoke(object0)).booleanValue()) {
                list0.add(object0);
            }
        }
        return list0;
    }

    public static List filterNotNull(Iterable iterable0) {
        A.checkNotNullParameter(iterable0, "<this>");
        return (List)s0.filterNotNullTo(iterable0, new ArrayList());
    }

    public static final Collection filterNotNullTo(Iterable iterable0, Collection collection0) {
        A.checkNotNullParameter(iterable0, "<this>");
        A.checkNotNullParameter(collection0, "destination");
        for(Object object0: iterable0) {
            if(object0 != null) {
                collection0.add(object0);
            }
        }
        return collection0;
    }

    public static final Collection filterNotTo(Iterable iterable0, Collection collection0, l l0) {
        A.checkNotNullParameter(iterable0, "<this>");
        A.checkNotNullParameter(collection0, "destination");
        A.checkNotNullParameter(l0, "predicate");
        for(Object object0: iterable0) {
            if(!((Boolean)l0.invoke(object0)).booleanValue()) {
                collection0.add(object0);
            }
        }
        return collection0;
    }

    public static final Collection filterTo(Iterable iterable0, Collection collection0, l l0) {
        A.checkNotNullParameter(iterable0, "<this>");
        A.checkNotNullParameter(collection0, "destination");
        A.checkNotNullParameter(l0, "predicate");
        for(Object object0: iterable0) {
            if(((Boolean)l0.invoke(object0)).booleanValue()) {
                collection0.add(object0);
            }
        }
        return collection0;
    }

    public static Object first(Iterable iterable0) {
        A.checkNotNullParameter(iterable0, "<this>");
        if(iterable0 instanceof List) {
            return s0.first(((List)iterable0));
        }
        Iterator iterator0 = iterable0.iterator();
        if(!iterator0.hasNext()) {
            throw new NoSuchElementException("Collection is empty.");
        }
        return iterator0.next();
    }

    public static final Object first(Iterable iterable0, l l0) {
        Iterator iterator0 = z.q(iterable0, "<this>", l0, "predicate");
        while(iterator0.hasNext()) {
            Object object0 = iterator0.next();
            if(((Boolean)l0.invoke(object0)).booleanValue()) {
                return object0;
            }
            if(false) {
                break;
            }
        }
        throw new NoSuchElementException("Collection contains no element matching the predicate.");
    }

    public static Object first(List list0) {
        A.checkNotNullParameter(list0, "<this>");
        if(list0.isEmpty()) {
            throw new NoSuchElementException("List is empty.");
        }
        return list0.get(0);
    }

    public static Object firstOrNull(Iterable iterable0) {
        A.checkNotNullParameter(iterable0, "<this>");
        if(iterable0 instanceof List) {
            return ((List)iterable0).isEmpty() ? null : ((List)iterable0).get(0);
        }
        Iterator iterator0 = iterable0.iterator();
        return !iterator0.hasNext() ? null : iterator0.next();
    }

    public static final Object firstOrNull(Iterable iterable0, l l0) {
        Iterator iterator0 = z.q(iterable0, "<this>", l0, "predicate");
        while(iterator0.hasNext()) {
            Object object0 = iterator0.next();
            if(((Boolean)l0.invoke(object0)).booleanValue()) {
                return object0;
            }
            if(false) {
                break;
            }
        }
        return null;
    }

    public static Object firstOrNull(List list0) {
        A.checkNotNullParameter(list0, "<this>");
        return list0.isEmpty() ? null : list0.get(0);
    }

    public static final List flatMap(Iterable iterable0, l l0) {
        A.checkNotNullParameter(iterable0, "<this>");
        A.checkNotNullParameter(l0, "transform");
        List list0 = new ArrayList();
        for(Object object0: iterable0) {
            n0.addAll(list0, ((Iterable)l0.invoke(object0)));
        }
        return list0;
    }

    public static final List flatMapSequence(Iterable iterable0, l l0) {
        A.checkNotNullParameter(iterable0, "<this>");
        A.checkNotNullParameter(l0, "transform");
        List list0 = new ArrayList();
        for(Object object0: iterable0) {
            n0.addAll(list0, ((t)l0.invoke(object0)));
        }
        return list0;
    }

    public static final Collection flatMapSequenceTo(Iterable iterable0, Collection collection0, l l0) {
        A.checkNotNullParameter(iterable0, "<this>");
        A.checkNotNullParameter(collection0, "destination");
        A.checkNotNullParameter(l0, "transform");
        for(Object object0: iterable0) {
            n0.addAll(collection0, ((t)l0.invoke(object0)));
        }
        return collection0;
    }

    public static final Collection flatMapTo(Iterable iterable0, Collection collection0, l l0) {
        A.checkNotNullParameter(iterable0, "<this>");
        A.checkNotNullParameter(collection0, "destination");
        A.checkNotNullParameter(l0, "transform");
        for(Object object0: iterable0) {
            n0.addAll(collection0, ((Iterable)l0.invoke(object0)));
        }
        return collection0;
    }

    public static final Object fold(Iterable iterable0, Object object0, p p0) {
        A.checkNotNullParameter(iterable0, "<this>");
        A.checkNotNullParameter(p0, "operation");
        for(Object object1: iterable0) {
            object0 = p0.invoke(object0, object1);
        }
        return object0;
    }

    public static final Object foldIndexed(Iterable iterable0, Object object0, q q0) {
        A.checkNotNullParameter(iterable0, "<this>");
        A.checkNotNullParameter(q0, "operation");
        int v = 0;
        for(Object object1: iterable0) {
            if(v < 0) {
                h0.throwIndexOverflow();
            }
            object0 = q0.invoke(v, object0, object1);
            ++v;
        }
        return object0;
    }

    public static final Object foldRight(List list0, Object object0, p p0) {
        A.checkNotNullParameter(list0, "<this>");
        A.checkNotNullParameter(p0, "operation");
        if(!list0.isEmpty()) {
            ListIterator listIterator0 = list0.listIterator(list0.size());
            while(listIterator0.hasPrevious()) {
                object0 = p0.invoke(listIterator0.previous(), object0);
            }
        }
        return object0;
    }

    public static final Object foldRightIndexed(List list0, Object object0, q q0) {
        A.checkNotNullParameter(list0, "<this>");
        A.checkNotNullParameter(q0, "operation");
        if(!list0.isEmpty()) {
            ListIterator listIterator0 = list0.listIterator(list0.size());
            while(listIterator0.hasPrevious()) {
                object0 = q0.invoke(listIterator0.previousIndex(), listIterator0.previous(), object0);
            }
        }
        return object0;
    }

    public static final void forEach(Iterable iterable0, l l0) {
        Iterator iterator0 = z.q(iterable0, "<this>", l0, "action");
        while(iterator0.hasNext()) {
            Object object0 = iterator0.next();
            l0.invoke(object0);
        }
    }

    public static final void forEachIndexed(Iterable iterable0, p p0) {
        A.checkNotNullParameter(iterable0, "<this>");
        A.checkNotNullParameter(p0, "action");
        int v = 0;
        for(Object object0: iterable0) {
            if(v < 0) {
                h0.throwIndexOverflow();
            }
            p0.invoke(v, object0);
            ++v;
        }
    }

    public static Object getOrNull(List list0, int v) {
        A.checkNotNullParameter(list0, "<this>");
        return v < 0 || v >= list0.size() ? null : list0.get(v);
    }

    public static final Map groupBy(Iterable iterable0, l l0) {
        A.checkNotNullParameter(iterable0, "<this>");
        A.checkNotNullParameter(l0, "keySelector");
        Map map0 = new LinkedHashMap();
        for(Object object0: iterable0) {
            Object object1 = l0.invoke(object0);
            Object object2 = map0.get(object1);
            if(object2 == null) {
                object2 = z.p(((LinkedHashMap)map0), object1);
            }
            ((List)object2).add(object0);
        }
        return map0;
    }

    public static final Map groupBy(Iterable iterable0, l l0, l l1) {
        A.checkNotNullParameter(iterable0, "<this>");
        A.checkNotNullParameter(l0, "keySelector");
        A.checkNotNullParameter(l1, "valueTransform");
        Map map0 = new LinkedHashMap();
        for(Object object0: iterable0) {
            Object object1 = l0.invoke(object0);
            Object object2 = map0.get(object1);
            if(object2 == null) {
                object2 = z.p(((LinkedHashMap)map0), object1);
            }
            ((List)object2).add(l1.invoke(object0));
        }
        return map0;
    }

    public static final Map groupByTo(Iterable iterable0, Map map0, l l0) {
        A.checkNotNullParameter(iterable0, "<this>");
        A.checkNotNullParameter(map0, "destination");
        A.checkNotNullParameter(l0, "keySelector");
        for(Object object0: iterable0) {
            Object object1 = l0.invoke(object0);
            Object object2 = map0.get(object1);
            if(object2 == null) {
                object2 = j0.u(map0, object1);
            }
            ((List)object2).add(object0);
        }
        return map0;
    }

    public static final Map groupByTo(Iterable iterable0, Map map0, l l0, l l1) {
        A.checkNotNullParameter(iterable0, "<this>");
        A.checkNotNullParameter(map0, "destination");
        A.checkNotNullParameter(l0, "keySelector");
        A.checkNotNullParameter(l1, "valueTransform");
        for(Object object0: iterable0) {
            Object object1 = l0.invoke(object0);
            Object object2 = map0.get(object1);
            if(object2 == null) {
                object2 = j0.u(map0, object1);
            }
            ((List)object2).add(l1.invoke(object0));
        }
        return map0;
    }

    public static final w0 groupingBy(Iterable iterable0, l l0) {
        A.checkNotNullParameter(iterable0, "<this>");
        A.checkNotNullParameter(l0, "keySelector");
        return new r0(iterable0, l0);
    }

    public static int indexOf(Iterable iterable0, Object object0) {
        A.checkNotNullParameter(iterable0, "<this>");
        if(iterable0 instanceof List) {
            return ((List)iterable0).indexOf(object0);
        }
        int v = 0;
        for(Object object1: iterable0) {
            if(v < 0) {
                h0.throwIndexOverflow();
            }
            if(A.areEqual(object0, object1)) {
                return v;
            }
            ++v;
        }
        return -1;
    }

    public static int indexOf(List list0, Object object0) {
        A.checkNotNullParameter(list0, "<this>");
        return list0.indexOf(object0);
    }

    public static final int indexOfFirst(Iterable iterable0, l l0) {
        Iterator iterator0 = z.q(iterable0, "<this>", l0, "predicate");
        for(int v = 0; iterator0.hasNext(); ++v) {
            Object object0 = iterator0.next();
            if(v < 0) {
                h0.throwIndexOverflow();
            }
            if(((Boolean)l0.invoke(object0)).booleanValue()) {
                return v;
            }
        }
        return -1;
    }

    public static final int indexOfFirst(List list0, l l0) {
        A.checkNotNullParameter(list0, "<this>");
        A.checkNotNullParameter(l0, "predicate");
        int v = 0;
        for(Object object0: list0) {
            if(((Boolean)l0.invoke(object0)).booleanValue()) {
                return v;
            }
            ++v;
        }
        return -1;
    }

    public static final int indexOfLast(Iterable iterable0, l l0) {
        int v = -1;
        Iterator iterator0 = z.q(iterable0, "<this>", l0, "predicate");
        for(int v1 = 0; iterator0.hasNext(); ++v1) {
            Object object0 = iterator0.next();
            if(v1 < 0) {
                h0.throwIndexOverflow();
            }
            if(((Boolean)l0.invoke(object0)).booleanValue()) {
                v = v1;
            }
        }
        return v;
    }

    public static final int indexOfLast(List list0, l l0) {
        A.checkNotNullParameter(list0, "<this>");
        A.checkNotNullParameter(l0, "predicate");
        ListIterator listIterator0 = list0.listIterator(list0.size());
        while(listIterator0.hasPrevious()) {
            if(((Boolean)l0.invoke(listIterator0.previous())).booleanValue()) {
                return listIterator0.nextIndex();
            }
            if(false) {
                break;
            }
        }
        return -1;
    }

    public static Set intersect(Iterable iterable0, Iterable iterable1) {
        A.checkNotNullParameter(iterable0, "<this>");
        A.checkNotNullParameter(iterable1, "other");
        Set set0 = s0.toMutableSet(iterable0);
        n0.retainAll(set0, iterable1);
        return set0;
    }

    public static final Appendable joinTo(Iterable iterable0, Appendable appendable0, CharSequence charSequence0, CharSequence charSequence1, CharSequence charSequence2, int v, CharSequence charSequence3, l l0) {
        A.checkNotNullParameter(iterable0, "<this>");
        A.checkNotNullParameter(appendable0, "buffer");
        A.checkNotNullParameter(charSequence0, "separator");
        A.checkNotNullParameter(charSequence1, "prefix");
        A.checkNotNullParameter(charSequence2, "postfix");
        A.checkNotNullParameter(charSequence3, "truncated");
        appendable0.append(charSequence1);
        int v1 = 0;
        for(Object object0: iterable0) {
            ++v1;
            if(v1 > 1) {
                appendable0.append(charSequence0);
            }
            if(v >= 0 && v1 > v) {
                break;
            }
            F.appendElement(appendable0, object0, l0);
        }
        if(v >= 0 && v1 > v) {
            appendable0.append(charSequence3);
        }
        appendable0.append(charSequence2);
        return appendable0;
    }

    public static Appendable joinTo$default(Iterable iterable0, Appendable appendable0, CharSequence charSequence0, CharSequence charSequence1, CharSequence charSequence2, int v, CharSequence charSequence3, l l0, int v1, Object object0) {
        CharSequence charSequence4 = (v1 & 2) == 0 ? charSequence0 : ", ";
        CharSequence charSequence5 = "";
        CharSequence charSequence6 = (v1 & 4) == 0 ? charSequence1 : "";
        if((v1 & 8) == 0) {
            charSequence5 = charSequence2;
        }
        int v2 = (v1 & 16) == 0 ? v : -1;
        if((v1 & 0x20) != 0) {
            return (v1 & 0x40) == 0 ? s0.joinTo(iterable0, appendable0, charSequence4, charSequence6, charSequence5, v2, "...", l0) : s0.joinTo(iterable0, appendable0, charSequence4, charSequence6, charSequence5, v2, "...", null);
        }
        return (v1 & 0x40) == 0 ? s0.joinTo(iterable0, appendable0, charSequence4, charSequence6, charSequence5, v2, charSequence3, l0) : s0.joinTo(iterable0, appendable0, charSequence4, charSequence6, charSequence5, v2, charSequence3, null);
    }

    public static final String joinToString(Iterable iterable0, CharSequence charSequence0, CharSequence charSequence1, CharSequence charSequence2, int v, CharSequence charSequence3, l l0) {
        A.checkNotNullParameter(iterable0, "<this>");
        A.checkNotNullParameter(charSequence0, "separator");
        A.checkNotNullParameter(charSequence1, "prefix");
        A.checkNotNullParameter(charSequence2, "postfix");
        A.checkNotNullParameter(charSequence3, "truncated");
        return ((StringBuilder)s0.joinTo(iterable0, new StringBuilder(), charSequence0, charSequence1, charSequence2, v, charSequence3, l0)).toString();
    }

    public static String joinToString$default(Iterable iterable0, CharSequence charSequence0, CharSequence charSequence1, CharSequence charSequence2, int v, CharSequence charSequence3, l l0, int v1, Object object0) {
        if((v1 & 1) != 0) {
            charSequence0 = ", ";
        }
        CharSequence charSequence4 = "";
        CharSequence charSequence5 = (v1 & 2) == 0 ? charSequence1 : "";
        if((v1 & 4) == 0) {
            charSequence4 = charSequence2;
        }
        if((v1 & 8) != 0) {
            v = -1;
        }
        if((v1 & 16) != 0) {
            charSequence3 = "...";
        }
        if((v1 & 0x20) != 0) {
            l0 = null;
        }
        return s0.joinToString(iterable0, charSequence0, charSequence5, charSequence4, v, charSequence3, l0);
    }

    public static Object last(Iterable iterable0) {
        A.checkNotNullParameter(iterable0, "<this>");
        if(iterable0 instanceof List) {
            return s0.last(((List)iterable0));
        }
        Iterator iterator0 = iterable0.iterator();
        if(!iterator0.hasNext()) {
            throw new NoSuchElementException("Collection is empty.");
        }
        Object object0;
        for(object0 = iterator0.next(); iterator0.hasNext(); object0 = iterator0.next()) {
        }
        return object0;
    }

    public static final Object last(Iterable iterable0, l l0) {
        Object object0 = null;
        boolean z = false;
        Iterator iterator0 = z.q(iterable0, "<this>", l0, "predicate");
        while(iterator0.hasNext()) {
            Object object1 = iterator0.next();
            if(((Boolean)l0.invoke(object1)).booleanValue()) {
                z = true;
                object0 = object1;
            }
        }
        if(!z) {
            throw new NoSuchElementException("Collection contains no element matching the predicate.");
        }
        return object0;
    }

    public static Object last(List list0) {
        A.checkNotNullParameter(list0, "<this>");
        if(list0.isEmpty()) {
            throw new NoSuchElementException("List is empty.");
        }
        return list0.get(h0.getLastIndex(list0));
    }

    public static final Object last(List list0, l l0) {
        A.checkNotNullParameter(list0, "<this>");
        A.checkNotNullParameter(l0, "predicate");
        ListIterator listIterator0 = list0.listIterator(list0.size());
        while(listIterator0.hasPrevious()) {
            Object object0 = listIterator0.previous();
            if(((Boolean)l0.invoke(object0)).booleanValue()) {
                return object0;
            }
            if(false) {
                break;
            }
        }
        throw new NoSuchElementException("List contains no element matching the predicate.");
    }

    public static final int lastIndexOf(Iterable iterable0, Object object0) {
        A.checkNotNullParameter(iterable0, "<this>");
        if(iterable0 instanceof List) {
            return ((List)iterable0).lastIndexOf(object0);
        }
        int v = -1;
        int v1 = 0;
        for(Object object1: iterable0) {
            if(v1 < 0) {
                h0.throwIndexOverflow();
            }
            if(A.areEqual(object0, object1)) {
                v = v1;
            }
            ++v1;
        }
        return v;
    }

    public static final int lastIndexOf(List list0, Object object0) {
        A.checkNotNullParameter(list0, "<this>");
        return list0.lastIndexOf(object0);
    }

    public static Object lastOrNull(Iterable iterable0) {
        A.checkNotNullParameter(iterable0, "<this>");
        if(iterable0 instanceof List) {
            return ((List)iterable0).isEmpty() ? null : j0.l(1, ((List)iterable0));
        }
        Iterator iterator0 = iterable0.iterator();
        if(!iterator0.hasNext()) {
            return null;
        }
        Object object0;
        for(object0 = iterator0.next(); iterator0.hasNext(); object0 = iterator0.next()) {
        }
        return object0;
    }

    public static final Object lastOrNull(Iterable iterable0, l l0) {
        Object object0 = null;
        Iterator iterator0 = z.q(iterable0, "<this>", l0, "predicate");
        while(iterator0.hasNext()) {
            Object object1 = iterator0.next();
            if(((Boolean)l0.invoke(object1)).booleanValue()) {
                object0 = object1;
            }
        }
        return object0;
    }

    public static Object lastOrNull(List list0) {
        A.checkNotNullParameter(list0, "<this>");
        return list0.isEmpty() ? null : j0.l(1, list0);
    }

    public static final Object lastOrNull(List list0, l l0) {
        A.checkNotNullParameter(list0, "<this>");
        A.checkNotNullParameter(l0, "predicate");
        ListIterator listIterator0 = list0.listIterator(list0.size());
        while(listIterator0.hasPrevious()) {
            Object object0 = listIterator0.previous();
            if(((Boolean)l0.invoke(object0)).booleanValue()) {
                return object0;
            }
            if(false) {
                break;
            }
        }
        return null;
    }

    public static List map(Iterable iterable0, l l0) {
        A.checkNotNullParameter(iterable0, "<this>");
        A.checkNotNullParameter(l0, "transform");
        List list0 = new ArrayList(i0.collectionSizeOrDefault(iterable0, 10));
        for(Object object0: iterable0) {
            list0.add(l0.invoke(object0));
        }
        return list0;
    }

    public static final List mapIndexed(Iterable iterable0, p p0) {
        A.checkNotNullParameter(iterable0, "<this>");
        A.checkNotNullParameter(p0, "transform");
        List list0 = new ArrayList(i0.collectionSizeOrDefault(iterable0, 10));
        int v = 0;
        for(Object object0: iterable0) {
            if(v < 0) {
                h0.throwIndexOverflow();
            }
            list0.add(p0.invoke(v, object0));
            ++v;
        }
        return list0;
    }

    public static final List mapIndexedNotNull(Iterable iterable0, p p0) {
        A.checkNotNullParameter(iterable0, "<this>");
        A.checkNotNullParameter(p0, "transform");
        List list0 = new ArrayList();
        int v = 0;
        for(Object object0: iterable0) {
            if(v < 0) {
                h0.throwIndexOverflow();
            }
            Object object1 = p0.invoke(v, object0);
            if(object1 != null) {
                list0.add(object1);
            }
            ++v;
        }
        return list0;
    }

    public static final Collection mapIndexedNotNullTo(Iterable iterable0, Collection collection0, p p0) {
        A.checkNotNullParameter(iterable0, "<this>");
        A.checkNotNullParameter(collection0, "destination");
        A.checkNotNullParameter(p0, "transform");
        int v = 0;
        for(Object object0: iterable0) {
            if(v < 0) {
                h0.throwIndexOverflow();
            }
            Object object1 = p0.invoke(v, object0);
            if(object1 != null) {
                collection0.add(object1);
            }
            ++v;
        }
        return collection0;
    }

    public static final Collection mapIndexedTo(Iterable iterable0, Collection collection0, p p0) {
        A.checkNotNullParameter(iterable0, "<this>");
        A.checkNotNullParameter(collection0, "destination");
        A.checkNotNullParameter(p0, "transform");
        int v = 0;
        for(Object object0: iterable0) {
            if(v < 0) {
                h0.throwIndexOverflow();
            }
            collection0.add(p0.invoke(v, object0));
            ++v;
        }
        return collection0;
    }

    public static final List mapNotNull(Iterable iterable0, l l0) {
        A.checkNotNullParameter(iterable0, "<this>");
        A.checkNotNullParameter(l0, "transform");
        List list0 = new ArrayList();
        for(Object object0: iterable0) {
            Object object1 = l0.invoke(object0);
            if(object1 != null) {
                list0.add(object1);
            }
        }
        return list0;
    }

    public static final Collection mapNotNullTo(Iterable iterable0, Collection collection0, l l0) {
        A.checkNotNullParameter(iterable0, "<this>");
        A.checkNotNullParameter(collection0, "destination");
        A.checkNotNullParameter(l0, "transform");
        for(Object object0: iterable0) {
            Object object1 = l0.invoke(object0);
            if(object1 != null) {
                collection0.add(object1);
            }
        }
        return collection0;
    }

    public static final Collection mapTo(Iterable iterable0, Collection collection0, l l0) {
        A.checkNotNullParameter(iterable0, "<this>");
        A.checkNotNullParameter(collection0, "destination");
        A.checkNotNullParameter(l0, "transform");
        for(Object object0: iterable0) {
            collection0.add(l0.invoke(object0));
        }
        return collection0;
    }

    public static final Object maxByOrNull(Iterable iterable0, l l0) {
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

    public static final Object maxByOrThrow(Iterable iterable0, l l0) {
        Iterator iterator0 = z.q(iterable0, "<this>", l0, "selector");
        if(!iterator0.hasNext()) {
            throw new NoSuchElementException();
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

    public static Comparable maxOrNull(Iterable iterable0) {
        A.checkNotNullParameter(iterable0, "<this>");
        Iterator iterator0 = iterable0.iterator();
        if(!iterator0.hasNext()) {
            return null;
        }
        Object object0 = iterator0.next();
        Comparable comparable0 = (Comparable)object0;
        while(iterator0.hasNext()) {
            Object object1 = iterator0.next();
            Comparable comparable1 = (Comparable)object1;
            if(comparable0.compareTo(comparable1) < 0) {
                comparable0 = comparable1;
            }
        }
        return comparable0;
    }

    public static final Double maxOrNull(Iterable iterable0) {
        A.checkNotNullParameter(iterable0, "<this>");
        Iterator iterator0 = iterable0.iterator();
        if(!iterator0.hasNext()) {
            return null;
        }
        Object object0 = iterator0.next();
        double f;
        for(f = ((Number)object0).doubleValue(); iterator0.hasNext(); f = Math.max(f, ((Number)object1).doubleValue())) {
            Object object1 = iterator0.next();
        }
        return f;
    }

    public static Float maxOrNull(Iterable iterable0) {
        A.checkNotNullParameter(iterable0, "<this>");
        Iterator iterator0 = iterable0.iterator();
        if(!iterator0.hasNext()) {
            return null;
        }
        Object object0 = iterator0.next();
        float f;
        for(f = ((Number)object0).floatValue(); iterator0.hasNext(); f = Math.max(f, ((Number)object1).floatValue())) {
            Object object1 = iterator0.next();
        }
        return f;
    }

    public static final double maxOrThrow(Iterable iterable0) {
        A.checkNotNullParameter(iterable0, "<this>");
        Iterator iterator0 = iterable0.iterator();
        if(!iterator0.hasNext()) {
            throw new NoSuchElementException();
        }
        Object object0 = iterator0.next();
        double f;
        for(f = ((Number)object0).doubleValue(); iterator0.hasNext(); f = Math.max(f, ((Number)object1).doubleValue())) {
            Object object1 = iterator0.next();
        }
        return f;
    }

    public static final float maxOrThrow(Iterable iterable0) {
        A.checkNotNullParameter(iterable0, "<this>");
        Iterator iterator0 = iterable0.iterator();
        if(!iterator0.hasNext()) {
            throw new NoSuchElementException();
        }
        Object object0 = iterator0.next();
        float f;
        for(f = ((Number)object0).floatValue(); iterator0.hasNext(); f = Math.max(f, ((Number)object1).floatValue())) {
            Object object1 = iterator0.next();
        }
        return f;
    }

    public static final Comparable maxOrThrow(Iterable iterable0) {
        A.checkNotNullParameter(iterable0, "<this>");
        Iterator iterator0 = iterable0.iterator();
        if(!iterator0.hasNext()) {
            throw new NoSuchElementException();
        }
        Object object0 = iterator0.next();
        Comparable comparable0 = (Comparable)object0;
        while(iterator0.hasNext()) {
            Object object1 = iterator0.next();
            Comparable comparable1 = (Comparable)object1;
            if(comparable0.compareTo(comparable1) < 0) {
                comparable0 = comparable1;
            }
        }
        return comparable0;
    }

    public static final Object maxWithOrNull(Iterable iterable0, Comparator comparator0) {
        A.checkNotNullParameter(iterable0, "<this>");
        A.checkNotNullParameter(comparator0, "comparator");
        Iterator iterator0 = iterable0.iterator();
        if(!iterator0.hasNext()) {
            return null;
        }
        Object object0 = iterator0.next();
        while(iterator0.hasNext()) {
            Object object1 = iterator0.next();
            if(comparator0.compare(object0, object1) < 0) {
                object0 = object1;
            }
        }
        return object0;
    }

    public static final Object maxWithOrThrow(Iterable iterable0, Comparator comparator0) {
        A.checkNotNullParameter(iterable0, "<this>");
        A.checkNotNullParameter(comparator0, "comparator");
        Iterator iterator0 = iterable0.iterator();
        if(!iterator0.hasNext()) {
            throw new NoSuchElementException();
        }
        Object object0 = iterator0.next();
        while(iterator0.hasNext()) {
            Object object1 = iterator0.next();
            if(comparator0.compare(object0, object1) < 0) {
                object0 = object1;
            }
        }
        return object0;
    }

    public static final Object minByOrNull(Iterable iterable0, l l0) {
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

    public static final Object minByOrThrow(Iterable iterable0, l l0) {
        Iterator iterator0 = z.q(iterable0, "<this>", l0, "selector");
        if(!iterator0.hasNext()) {
            throw new NoSuchElementException();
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

    public static Comparable minOrNull(Iterable iterable0) {
        A.checkNotNullParameter(iterable0, "<this>");
        Iterator iterator0 = iterable0.iterator();
        if(!iterator0.hasNext()) {
            return null;
        }
        Object object0 = iterator0.next();
        Comparable comparable0 = (Comparable)object0;
        while(iterator0.hasNext()) {
            Object object1 = iterator0.next();
            Comparable comparable1 = (Comparable)object1;
            if(comparable0.compareTo(comparable1) > 0) {
                comparable0 = comparable1;
            }
        }
        return comparable0;
    }

    public static final Double minOrNull(Iterable iterable0) {
        A.checkNotNullParameter(iterable0, "<this>");
        Iterator iterator0 = iterable0.iterator();
        if(!iterator0.hasNext()) {
            return null;
        }
        Object object0 = iterator0.next();
        double f;
        for(f = ((Number)object0).doubleValue(); iterator0.hasNext(); f = Math.min(f, ((Number)object1).doubleValue())) {
            Object object1 = iterator0.next();
        }
        return f;
    }

    public static Float minOrNull(Iterable iterable0) {
        A.checkNotNullParameter(iterable0, "<this>");
        Iterator iterator0 = iterable0.iterator();
        if(!iterator0.hasNext()) {
            return null;
        }
        Object object0 = iterator0.next();
        float f;
        for(f = ((Number)object0).floatValue(); iterator0.hasNext(); f = Math.min(f, ((Number)object1).floatValue())) {
            Object object1 = iterator0.next();
        }
        return f;
    }

    public static final double minOrThrow(Iterable iterable0) {
        A.checkNotNullParameter(iterable0, "<this>");
        Iterator iterator0 = iterable0.iterator();
        if(!iterator0.hasNext()) {
            throw new NoSuchElementException();
        }
        Object object0 = iterator0.next();
        double f;
        for(f = ((Number)object0).doubleValue(); iterator0.hasNext(); f = Math.min(f, ((Number)object1).doubleValue())) {
            Object object1 = iterator0.next();
        }
        return f;
    }

    public static final float minOrThrow(Iterable iterable0) {
        A.checkNotNullParameter(iterable0, "<this>");
        Iterator iterator0 = iterable0.iterator();
        if(!iterator0.hasNext()) {
            throw new NoSuchElementException();
        }
        Object object0 = iterator0.next();
        float f;
        for(f = ((Number)object0).floatValue(); iterator0.hasNext(); f = Math.min(f, ((Number)object1).floatValue())) {
            Object object1 = iterator0.next();
        }
        return f;
    }

    public static final Comparable minOrThrow(Iterable iterable0) {
        A.checkNotNullParameter(iterable0, "<this>");
        Iterator iterator0 = iterable0.iterator();
        if(!iterator0.hasNext()) {
            throw new NoSuchElementException();
        }
        Object object0 = iterator0.next();
        Comparable comparable0 = (Comparable)object0;
        while(iterator0.hasNext()) {
            Object object1 = iterator0.next();
            Comparable comparable1 = (Comparable)object1;
            if(comparable0.compareTo(comparable1) > 0) {
                comparable0 = comparable1;
            }
        }
        return comparable0;
    }

    public static final Object minWithOrNull(Iterable iterable0, Comparator comparator0) {
        A.checkNotNullParameter(iterable0, "<this>");
        A.checkNotNullParameter(comparator0, "comparator");
        Iterator iterator0 = iterable0.iterator();
        if(!iterator0.hasNext()) {
            return null;
        }
        Object object0 = iterator0.next();
        while(iterator0.hasNext()) {
            Object object1 = iterator0.next();
            if(comparator0.compare(object0, object1) > 0) {
                object0 = object1;
            }
        }
        return object0;
    }

    public static final Object minWithOrThrow(Iterable iterable0, Comparator comparator0) {
        A.checkNotNullParameter(iterable0, "<this>");
        A.checkNotNullParameter(comparator0, "comparator");
        Iterator iterator0 = iterable0.iterator();
        if(!iterator0.hasNext()) {
            throw new NoSuchElementException();
        }
        Object object0 = iterator0.next();
        while(iterator0.hasNext()) {
            Object object1 = iterator0.next();
            if(comparator0.compare(object0, object1) > 0) {
                object0 = object1;
            }
        }
        return object0;
    }

    public static final List minus(Iterable iterable0, Iterable iterable1) {
        A.checkNotNullParameter(iterable0, "<this>");
        A.checkNotNullParameter(iterable1, "elements");
        Collection collection0 = n0.convertToListIfNotCollection(iterable1);
        if(collection0.isEmpty()) {
            return s0.toList(iterable0);
        }
        List list0 = new ArrayList();
        for(Object object0: iterable0) {
            if(!collection0.contains(object0)) {
                list0.add(object0);
            }
        }
        return list0;
    }

    public static List minus(Iterable iterable0, Object object0) {
        A.checkNotNullParameter(iterable0, "<this>");
        List list0 = new ArrayList(i0.collectionSizeOrDefault(iterable0, 10));
        boolean z = false;
        for(Object object1: iterable0) {
            boolean z1 = true;
            if(!z && A.areEqual(object1, object0)) {
                z = true;
                z1 = false;
            }
            if(z1) {
                list0.add(object1);
            }
        }
        return list0;
    }

    public static final List minus(Iterable iterable0, t t0) {
        A.checkNotNullParameter(iterable0, "<this>");
        A.checkNotNullParameter(t0, "elements");
        List list0 = SequencesKt___SequencesKt.toList(t0);
        if(list0.isEmpty()) {
            return s0.toList(iterable0);
        }
        List list1 = new ArrayList();
        for(Object object0: iterable0) {
            if(!list0.contains(object0)) {
                list1.add(object0);
            }
        }
        return list1;
    }

    public static final List minus(Iterable iterable0, Object[] arr_object) {
        A.checkNotNullParameter(iterable0, "<this>");
        A.checkNotNullParameter(arr_object, "elements");
        if(arr_object.length == 0) {
            return s0.toList(iterable0);
        }
        List list0 = new ArrayList();
        for(Object object0: iterable0) {
            if(!b0.contains(arr_object, object0)) {
                list0.add(object0);
            }
        }
        return list0;
    }

    public static final boolean none(Iterable iterable0) {
        A.checkNotNullParameter(iterable0, "<this>");
        return iterable0 instanceof Collection ? ((Collection)iterable0).isEmpty() : !iterable0.iterator().hasNext();
    }

    public static final boolean none(Iterable iterable0, l l0) {
        A.checkNotNullParameter(iterable0, "<this>");
        A.checkNotNullParameter(l0, "predicate");
        if(iterable0 instanceof Collection && ((Collection)iterable0).isEmpty()) {
            return true;
        }
        for(Object object0: iterable0) {
            if(((Boolean)l0.invoke(object0)).booleanValue()) {
                return false;
            }
            if(false) {
                break;
            }
        }
        return true;
    }

    public static final Iterable onEach(Iterable iterable0, l l0) {
        Iterator iterator0 = z.q(iterable0, "<this>", l0, "action");
        while(iterator0.hasNext()) {
            Object object0 = iterator0.next();
            l0.invoke(object0);
        }
        return iterable0;
    }

    public static final Iterable onEachIndexed(Iterable iterable0, p p0) {
        A.checkNotNullParameter(iterable0, "<this>");
        A.checkNotNullParameter(p0, "action");
        int v = 0;
        for(Object object0: iterable0) {
            if(v < 0) {
                h0.throwIndexOverflow();
            }
            p0.invoke(v, object0);
            ++v;
        }
        return iterable0;
    }

    public static final Pair partition(Iterable iterable0, l l0) {
        A.checkNotNullParameter(iterable0, "<this>");
        A.checkNotNullParameter(l0, "predicate");
        ArrayList arrayList0 = new ArrayList();
        ArrayList arrayList1 = new ArrayList();
        for(Object object0: iterable0) {
            if(((Boolean)l0.invoke(object0)).booleanValue()) {
                arrayList0.add(object0);
            }
            else {
                arrayList1.add(object0);
            }
        }
        return new Pair(arrayList0, arrayList1);
    }

    public static List plus(Iterable iterable0, Iterable iterable1) {
        A.checkNotNullParameter(iterable0, "<this>");
        A.checkNotNullParameter(iterable1, "elements");
        if(iterable0 instanceof Collection) {
            return s0.plus(((Collection)iterable0), iterable1);
        }
        List list0 = new ArrayList();
        n0.addAll(list0, iterable0);
        n0.addAll(list0, iterable1);
        return list0;
    }

    public static List plus(Iterable iterable0, Object object0) {
        A.checkNotNullParameter(iterable0, "<this>");
        if(iterable0 instanceof Collection) {
            return s0.plus(((Collection)iterable0), object0);
        }
        List list0 = new ArrayList();
        n0.addAll(list0, iterable0);
        ((ArrayList)list0).add(object0);
        return list0;
    }

    public static final List plus(Iterable iterable0, t t0) {
        A.checkNotNullParameter(iterable0, "<this>");
        A.checkNotNullParameter(t0, "elements");
        List list0 = new ArrayList();
        n0.addAll(list0, iterable0);
        n0.addAll(list0, t0);
        return list0;
    }

    public static final List plus(Iterable iterable0, Object[] arr_object) {
        A.checkNotNullParameter(iterable0, "<this>");
        A.checkNotNullParameter(arr_object, "elements");
        if(iterable0 instanceof Collection) {
            return s0.plus(((Collection)iterable0), arr_object);
        }
        List list0 = new ArrayList();
        n0.addAll(list0, iterable0);
        n0.addAll(list0, arr_object);
        return list0;
    }

    public static List plus(Collection collection0, Iterable iterable0) {
        A.checkNotNullParameter(collection0, "<this>");
        A.checkNotNullParameter(iterable0, "elements");
        if(iterable0 instanceof Collection) {
            List list0 = new ArrayList(((Collection)iterable0).size() + collection0.size());
            ((ArrayList)list0).addAll(collection0);
            ((ArrayList)list0).addAll(((Collection)iterable0));
            return list0;
        }
        List list1 = new ArrayList(collection0);
        n0.addAll(list1, iterable0);
        return list1;
    }

    public static List plus(Collection collection0, Object object0) {
        A.checkNotNullParameter(collection0, "<this>");
        List list0 = new ArrayList(collection0.size() + 1);
        ((ArrayList)list0).addAll(collection0);
        ((ArrayList)list0).add(object0);
        return list0;
    }

    public static final List plus(Collection collection0, t t0) {
        A.checkNotNullParameter(collection0, "<this>");
        A.checkNotNullParameter(t0, "elements");
        List list0 = new ArrayList(collection0.size() + 10);
        ((ArrayList)list0).addAll(collection0);
        n0.addAll(list0, t0);
        return list0;
    }

    public static final List plus(Collection collection0, Object[] arr_object) {
        A.checkNotNullParameter(collection0, "<this>");
        A.checkNotNullParameter(arr_object, "elements");
        List list0 = new ArrayList(collection0.size() + arr_object.length);
        ((ArrayList)list0).addAll(collection0);
        n0.addAll(list0, arr_object);
        return list0;
    }

    public static Object random(Collection collection0, g g0) {
        A.checkNotNullParameter(collection0, "<this>");
        A.checkNotNullParameter(g0, "random");
        if(collection0.isEmpty()) {
            throw new NoSuchElementException("Collection is empty.");
        }
        return s0.elementAt(collection0, g0.nextInt(collection0.size()));
    }

    public static final Object randomOrNull(Collection collection0, g g0) {
        A.checkNotNullParameter(collection0, "<this>");
        A.checkNotNullParameter(g0, "random");
        return collection0.isEmpty() ? null : s0.elementAt(collection0, g0.nextInt(collection0.size()));
    }

    public static final Object reduce(Iterable iterable0, p p0) {
        A.checkNotNullParameter(iterable0, "<this>");
        A.checkNotNullParameter(p0, "operation");
        Iterator iterator0 = iterable0.iterator();
        if(!iterator0.hasNext()) {
            throw new UnsupportedOperationException("Empty collection can\'t be reduced.");
        }
        Object object0;
        for(object0 = iterator0.next(); iterator0.hasNext(); object0 = p0.invoke(object0, object1)) {
            Object object1 = iterator0.next();
        }
        return object0;
    }

    public static final Object reduceIndexed(Iterable iterable0, q q0) {
        A.checkNotNullParameter(iterable0, "<this>");
        A.checkNotNullParameter(q0, "operation");
        Iterator iterator0 = iterable0.iterator();
        if(!iterator0.hasNext()) {
            throw new UnsupportedOperationException("Empty collection can\'t be reduced.");
        }
        Object object0 = iterator0.next();
        for(int v = 1; iterator0.hasNext(); ++v) {
            if(v < 0) {
                h0.throwIndexOverflow();
            }
            Object object1 = iterator0.next();
            object0 = q0.invoke(v, object0, object1);
        }
        return object0;
    }

    public static final Object reduceIndexedOrNull(Iterable iterable0, q q0) {
        A.checkNotNullParameter(iterable0, "<this>");
        A.checkNotNullParameter(q0, "operation");
        Iterator iterator0 = iterable0.iterator();
        if(!iterator0.hasNext()) {
            return null;
        }
        Object object0 = iterator0.next();
        for(int v = 1; iterator0.hasNext(); ++v) {
            if(v < 0) {
                h0.throwIndexOverflow();
            }
            Object object1 = iterator0.next();
            object0 = q0.invoke(v, object0, object1);
        }
        return object0;
    }

    public static final Object reduceOrNull(Iterable iterable0, p p0) {
        A.checkNotNullParameter(iterable0, "<this>");
        A.checkNotNullParameter(p0, "operation");
        Iterator iterator0 = iterable0.iterator();
        if(!iterator0.hasNext()) {
            return null;
        }
        Object object0;
        for(object0 = iterator0.next(); iterator0.hasNext(); object0 = p0.invoke(object0, object1)) {
            Object object1 = iterator0.next();
        }
        return object0;
    }

    public static final Object reduceRight(List list0, p p0) {
        A.checkNotNullParameter(list0, "<this>");
        A.checkNotNullParameter(p0, "operation");
        ListIterator listIterator0 = list0.listIterator(list0.size());
        if(!listIterator0.hasPrevious()) {
            throw new UnsupportedOperationException("Empty list can\'t be reduced.");
        }
        Object object0;
        for(object0 = listIterator0.previous(); listIterator0.hasPrevious(); object0 = p0.invoke(listIterator0.previous(), object0)) {
        }
        return object0;
    }

    public static final Object reduceRightIndexed(List list0, q q0) {
        A.checkNotNullParameter(list0, "<this>");
        A.checkNotNullParameter(q0, "operation");
        ListIterator listIterator0 = list0.listIterator(list0.size());
        if(!listIterator0.hasPrevious()) {
            throw new UnsupportedOperationException("Empty list can\'t be reduced.");
        }
        Object object0;
        for(object0 = listIterator0.previous(); listIterator0.hasPrevious(); object0 = q0.invoke(listIterator0.previousIndex(), listIterator0.previous(), object0)) {
        }
        return object0;
    }

    public static final Object reduceRightIndexedOrNull(List list0, q q0) {
        A.checkNotNullParameter(list0, "<this>");
        A.checkNotNullParameter(q0, "operation");
        ListIterator listIterator0 = list0.listIterator(list0.size());
        if(!listIterator0.hasPrevious()) {
            return null;
        }
        Object object0;
        for(object0 = listIterator0.previous(); listIterator0.hasPrevious(); object0 = q0.invoke(listIterator0.previousIndex(), listIterator0.previous(), object0)) {
        }
        return object0;
    }

    public static final Object reduceRightOrNull(List list0, p p0) {
        A.checkNotNullParameter(list0, "<this>");
        A.checkNotNullParameter(p0, "operation");
        ListIterator listIterator0 = list0.listIterator(list0.size());
        if(!listIterator0.hasPrevious()) {
            return null;
        }
        Object object0;
        for(object0 = listIterator0.previous(); listIterator0.hasPrevious(); object0 = p0.invoke(listIterator0.previous(), object0)) {
        }
        return object0;
    }

    public static final Iterable requireNoNulls(Iterable iterable0) {
        A.checkNotNullParameter(iterable0, "<this>");
        for(Object object0: iterable0) {
            if(object0 == null) {
                throw new IllegalArgumentException("null element found in " + iterable0 + '.');
            }
            if(false) {
                break;
            }
        }
        return iterable0;
    }

    public static final List requireNoNulls(List list0) {
        A.checkNotNullParameter(list0, "<this>");
        for(Object object0: list0) {
            if(object0 == null) {
                throw new IllegalArgumentException("null element found in " + list0 + '.');
            }
            if(false) {
                break;
            }
        }
        return list0;
    }

    public static List reversed(Iterable iterable0) {
        A.checkNotNullParameter(iterable0, "<this>");
        if(iterable0 instanceof Collection && ((Collection)iterable0).size() <= 1) {
            return s0.toList(iterable0);
        }
        List list0 = s0.toMutableList(iterable0);
        p0.reverse(list0);
        return list0;
    }

    public static final List runningFold(Iterable iterable0, Object object0, p p0) {
        A.checkNotNullParameter(iterable0, "<this>");
        A.checkNotNullParameter(p0, "operation");
        int v = i0.collectionSizeOrDefault(iterable0, 9);
        if(v == 0) {
            return f0.listOf(object0);
        }
        List list0 = new ArrayList(v + 1);
        ((ArrayList)list0).add(object0);
        for(Object object1: iterable0) {
            object0 = p0.invoke(object0, object1);
            ((ArrayList)list0).add(object0);
        }
        return list0;
    }

    public static final List runningFoldIndexed(Iterable iterable0, Object object0, q q0) {
        A.checkNotNullParameter(iterable0, "<this>");
        A.checkNotNullParameter(q0, "operation");
        int v = i0.collectionSizeOrDefault(iterable0, 9);
        if(v == 0) {
            return f0.listOf(object0);
        }
        List list0 = new ArrayList(v + 1);
        ((ArrayList)list0).add(object0);
        int v1 = 0;
        for(Object object1: iterable0) {
            object0 = q0.invoke(v1, object0, object1);
            ((ArrayList)list0).add(object0);
            ++v1;
        }
        return list0;
    }

    public static final List runningReduce(Iterable iterable0, p p0) {
        A.checkNotNullParameter(iterable0, "<this>");
        A.checkNotNullParameter(p0, "operation");
        Iterator iterator0 = iterable0.iterator();
        if(!iterator0.hasNext()) {
            return h0.emptyList();
        }
        Object object0 = iterator0.next();
        List list0 = new ArrayList(i0.collectionSizeOrDefault(iterable0, 10));
        ((ArrayList)list0).add(object0);
        while(iterator0.hasNext()) {
            Object object1 = iterator0.next();
            object0 = p0.invoke(object0, object1);
            ((ArrayList)list0).add(object0);
        }
        return list0;
    }

    public static final List runningReduceIndexed(Iterable iterable0, q q0) {
        A.checkNotNullParameter(iterable0, "<this>");
        A.checkNotNullParameter(q0, "operation");
        Iterator iterator0 = iterable0.iterator();
        if(!iterator0.hasNext()) {
            return h0.emptyList();
        }
        Object object0 = iterator0.next();
        List list0 = new ArrayList(i0.collectionSizeOrDefault(iterable0, 10));
        ((ArrayList)list0).add(object0);
        for(int v = 1; iterator0.hasNext(); ++v) {
            Object object1 = iterator0.next();
            object0 = q0.invoke(v, object0, object1);
            ((ArrayList)list0).add(object0);
        }
        return list0;
    }

    public static final List scan(Iterable iterable0, Object object0, p p0) {
        A.checkNotNullParameter(iterable0, "<this>");
        A.checkNotNullParameter(p0, "operation");
        int v = i0.collectionSizeOrDefault(iterable0, 9);
        if(v == 0) {
            return f0.listOf(object0);
        }
        ArrayList arrayList0 = new ArrayList(v + 1);
        arrayList0.add(object0);
        for(Object object1: iterable0) {
            object0 = p0.invoke(object0, object1);
            arrayList0.add(object0);
        }
        return arrayList0;
    }

    public static final List scanIndexed(Iterable iterable0, Object object0, q q0) {
        A.checkNotNullParameter(iterable0, "<this>");
        A.checkNotNullParameter(q0, "operation");
        int v = i0.collectionSizeOrDefault(iterable0, 9);
        if(v == 0) {
            return f0.listOf(object0);
        }
        ArrayList arrayList0 = new ArrayList(v + 1);
        arrayList0.add(object0);
        int v1 = 0;
        for(Object object1: iterable0) {
            object0 = q0.invoke(v1, object0, object1);
            arrayList0.add(object0);
            ++v1;
        }
        return arrayList0;
    }

    public static final void shuffle(List list0, g g0) {
        A.checkNotNullParameter(list0, "<this>");
        A.checkNotNullParameter(g0, "random");
        for(int v = h0.getLastIndex(list0); v > 0; --v) {
            int v1 = g0.nextInt(v + 1);
            list0.set(v1, list0.set(v, list0.get(v1)));
        }
    }

    public static Object single(Iterable iterable0) {
        A.checkNotNullParameter(iterable0, "<this>");
        if(iterable0 instanceof List) {
            return s0.single(((List)iterable0));
        }
        Iterator iterator0 = iterable0.iterator();
        if(!iterator0.hasNext()) {
            throw new NoSuchElementException("Collection is empty.");
        }
        Object object0 = iterator0.next();
        if(iterator0.hasNext()) {
            throw new IllegalArgumentException("Collection has more than one element.");
        }
        return object0;
    }

    public static final Object single(Iterable iterable0, l l0) {
        Object object0 = null;
        boolean z = false;
        Iterator iterator0 = z.q(iterable0, "<this>", l0, "predicate");
        while(iterator0.hasNext()) {
            Object object1 = iterator0.next();
            if(((Boolean)l0.invoke(object1)).booleanValue()) {
                if(z) {
                    throw new IllegalArgumentException("Collection contains more than one matching element.");
                }
                z = true;
                object0 = object1;
            }
        }
        if(!z) {
            throw new NoSuchElementException("Collection contains no element matching the predicate.");
        }
        return object0;
    }

    public static Object single(List list0) {
        A.checkNotNullParameter(list0, "<this>");
        switch(list0.size()) {
            case 0: {
                throw new NoSuchElementException("List is empty.");
            }
            case 1: {
                return list0.get(0);
            }
            default: {
                throw new IllegalArgumentException("List has more than one element.");
            }
        }
    }

    public static Object singleOrNull(Iterable iterable0) {
        A.checkNotNullParameter(iterable0, "<this>");
        if(iterable0 instanceof List) {
            return ((List)iterable0).size() == 1 ? ((List)iterable0).get(0) : null;
        }
        Iterator iterator0 = iterable0.iterator();
        if(!iterator0.hasNext()) {
            return null;
        }
        Object object0 = iterator0.next();
        return iterator0.hasNext() ? null : object0;
    }

    public static final Object singleOrNull(Iterable iterable0, l l0) {
        boolean z = false;
        Object object0 = null;
        Iterator iterator0 = z.q(iterable0, "<this>", l0, "predicate");
        while(iterator0.hasNext()) {
            Object object1 = iterator0.next();
            if(((Boolean)l0.invoke(object1)).booleanValue()) {
                if(z) {
                    return null;
                }
                z = true;
                object0 = object1;
            }
        }
        return z ? object0 : null;
    }

    public static Object singleOrNull(List list0) {
        A.checkNotNullParameter(list0, "<this>");
        return list0.size() == 1 ? list0.get(0) : null;
    }

    public static List slice(List list0, Z7.q q0) {
        A.checkNotNullParameter(list0, "<this>");
        A.checkNotNullParameter(q0, "indices");
        return q0.isEmpty() ? h0.emptyList() : s0.toList(list0.subList(((int)q0.getStart()), ((int)q0.getEndInclusive()) + 1));
    }

    public static final List slice(List list0, Iterable iterable0) {
        A.checkNotNullParameter(list0, "<this>");
        A.checkNotNullParameter(iterable0, "indices");
        int v = i0.collectionSizeOrDefault(iterable0, 10);
        if(v == 0) {
            return h0.emptyList();
        }
        List list1 = new ArrayList(v);
        for(Object object0: iterable0) {
            ((ArrayList)list1).add(list0.get(((Number)object0).intValue()));
        }
        return list1;
    }

    public static final void sortBy(List list0, l l0) {
        A.checkNotNullParameter(list0, "<this>");
        A.checkNotNullParameter(l0, "selector");
        if(list0.size() > 1) {
            m0.sortWith(list0, new M7.c(l0));
        }
    }

    public static final void sortByDescending(List list0, l l0) {
        A.checkNotNullParameter(list0, "<this>");
        A.checkNotNullParameter(l0, "selector");
        if(list0.size() > 1) {
            m0.sortWith(list0, new d(l0));
        }
    }

    public static final void sortDescending(List list0) {
        A.checkNotNullParameter(list0, "<this>");
        m0.sortWith(list0, e.reverseOrder());
    }

    public static List sorted(Iterable iterable0) {
        A.checkNotNullParameter(iterable0, "<this>");
        if(iterable0 instanceof Collection) {
            if(((Collection)iterable0).size() <= 1) {
                return s0.toList(iterable0);
            }
            Object[] arr_object = ((Collection)iterable0).toArray(new Comparable[0]);
            G.sort(((Comparable[])arr_object));
            return G.asList(arr_object);
        }
        List list0 = s0.toMutableList(iterable0);
        m0.sort(list0);
        return list0;
    }

    public static final List sortedBy(Iterable iterable0, l l0) {
        A.checkNotNullParameter(iterable0, "<this>");
        A.checkNotNullParameter(l0, "selector");
        return s0.sortedWith(iterable0, new M7.c(l0));
    }

    public static final List sortedByDescending(Iterable iterable0, l l0) {
        A.checkNotNullParameter(iterable0, "<this>");
        A.checkNotNullParameter(l0, "selector");
        return s0.sortedWith(iterable0, new d(l0));
    }

    public static final List sortedDescending(Iterable iterable0) {
        A.checkNotNullParameter(iterable0, "<this>");
        return s0.sortedWith(iterable0, e.reverseOrder());
    }

    public static List sortedWith(Iterable iterable0, Comparator comparator0) {
        A.checkNotNullParameter(iterable0, "<this>");
        A.checkNotNullParameter(comparator0, "comparator");
        if(iterable0 instanceof Collection) {
            if(((Collection)iterable0).size() <= 1) {
                return s0.toList(iterable0);
            }
            Object[] arr_object = ((Collection)iterable0).toArray(new Object[0]);
            G.sortWith(arr_object, comparator0);
            return G.asList(arr_object);
        }
        List list0 = s0.toMutableList(iterable0);
        m0.sortWith(list0, comparator0);
        return list0;
    }

    public static Set subtract(Iterable iterable0, Iterable iterable1) {
        A.checkNotNullParameter(iterable0, "<this>");
        A.checkNotNullParameter(iterable1, "other");
        Set set0 = s0.toMutableSet(iterable0);
        n0.removeAll(set0, iterable1);
        return set0;
    }

    @f
    public static final int sumBy(Iterable iterable0, l l0) {
        int v = 0;
        Iterator iterator0 = z.q(iterable0, "<this>", l0, "selector");
        while(iterator0.hasNext()) {
            Object object0 = iterator0.next();
            v += ((Number)l0.invoke(object0)).intValue();
        }
        return v;
    }

    @f
    public static final double sumByDouble(Iterable iterable0, l l0) {
        double f = 0.0;
        Iterator iterator0 = z.q(iterable0, "<this>", l0, "selector");
        while(iterator0.hasNext()) {
            Object object0 = iterator0.next();
            f += ((Number)l0.invoke(object0)).doubleValue();
        }
        return f;
    }

    public static final int sumOfByte(Iterable iterable0) {
        A.checkNotNullParameter(iterable0, "<this>");
        int v = 0;
        for(Object object0: iterable0) {
            v += ((Number)object0).byteValue();
        }
        return v;
    }

    public static double sumOfDouble(Iterable iterable0) {
        A.checkNotNullParameter(iterable0, "<this>");
        double f = 0.0;
        for(Object object0: iterable0) {
            f += ((Number)object0).doubleValue();
        }
        return f;
    }

    public static final float sumOfFloat(Iterable iterable0) {
        A.checkNotNullParameter(iterable0, "<this>");
        float f = 0.0f;
        for(Object object0: iterable0) {
            f += ((Number)object0).floatValue();
        }
        return f;
    }

    public static int sumOfInt(Iterable iterable0) {
        A.checkNotNullParameter(iterable0, "<this>");
        int v = 0;
        for(Object object0: iterable0) {
            v += ((Number)object0).intValue();
        }
        return v;
    }

    public static final long sumOfLong(Iterable iterable0) {
        A.checkNotNullParameter(iterable0, "<this>");
        long v = 0L;
        for(Object object0: iterable0) {
            v += ((Number)object0).longValue();
        }
        return v;
    }

    public static final int sumOfShort(Iterable iterable0) {
        A.checkNotNullParameter(iterable0, "<this>");
        int v = 0;
        for(Object object0: iterable0) {
            v += ((Number)object0).shortValue();
        }
        return v;
    }

    public static List take(Iterable iterable0, int v) {
        A.checkNotNullParameter(iterable0, "<this>");
        if(v < 0) {
            throw new IllegalArgumentException(("Requested element count " + v + " is less than zero.").toString());
        }
        if(v == 0) {
            return h0.emptyList();
        }
        if(iterable0 instanceof Collection) {
            if(v >= ((Collection)iterable0).size()) {
                return s0.toList(iterable0);
            }
            if(v == 1) {
                return f0.listOf(s0.first(iterable0));
            }
        }
        ArrayList arrayList0 = new ArrayList(v);
        int v1 = 0;
        for(Object object0: iterable0) {
            arrayList0.add(object0);
            ++v1;
            if(v1 == v) {
                break;
            }
        }
        return h0.optimizeReadOnlyList(arrayList0);
    }

    public static List takeLast(List list0, int v) {
        A.checkNotNullParameter(list0, "<this>");
        if(v < 0) {
            throw new IllegalArgumentException(("Requested element count " + v + " is less than zero.").toString());
        }
        if(v == 0) {
            return h0.emptyList();
        }
        int v1 = list0.size();
        if(v >= v1) {
            return s0.toList(list0);
        }
        if(v == 1) {
            return f0.listOf(s0.last(list0));
        }
        List list1 = new ArrayList(v);
        if(list0 instanceof RandomAccess) {
            for(int v2 = v1 - v; v2 < v1; ++v2) {
                ((ArrayList)list1).add(list0.get(v2));
            }
            return list1;
        }
        ListIterator listIterator0 = list0.listIterator(v1 - v);
        while(listIterator0.hasNext()) {
            Object object0 = listIterator0.next();
            ((ArrayList)list1).add(object0);
        }
        return list1;
    }

    public static final List takeLastWhile(List list0, l l0) {
        A.checkNotNullParameter(list0, "<this>");
        A.checkNotNullParameter(l0, "predicate");
        if(list0.isEmpty()) {
            return h0.emptyList();
        }
        ListIterator listIterator0 = list0.listIterator(list0.size());
        while(listIterator0.hasPrevious()) {
            if(!((Boolean)l0.invoke(listIterator0.previous())).booleanValue()) {
                listIterator0.next();
                int v = list0.size() - listIterator0.nextIndex();
                if(v == 0) {
                    return h0.emptyList();
                }
                List list1 = new ArrayList(v);
                while(listIterator0.hasNext()) {
                    ((ArrayList)list1).add(listIterator0.next());
                }
                return list1;
            }
            if(false) {
                break;
            }
        }
        return s0.toList(list0);
    }

    public static final List takeWhile(Iterable iterable0, l l0) {
        A.checkNotNullParameter(iterable0, "<this>");
        A.checkNotNullParameter(l0, "predicate");
        List list0 = new ArrayList();
        for(Object object0: iterable0) {
            if(!((Boolean)l0.invoke(object0)).booleanValue()) {
                break;
            }
            ((ArrayList)list0).add(object0);
        }
        return list0;
    }

    public static boolean[] toBooleanArray(Collection collection0) {
        A.checkNotNullParameter(collection0, "<this>");
        boolean[] arr_z = new boolean[collection0.size()];
        int v = 0;
        for(Object object0: collection0) {
            arr_z[v] = ((Boolean)object0).booleanValue();
            ++v;
        }
        return arr_z;
    }

    public static final byte[] toByteArray(Collection collection0) {
        A.checkNotNullParameter(collection0, "<this>");
        byte[] arr_b = new byte[collection0.size()];
        int v = 0;
        for(Object object0: collection0) {
            arr_b[v] = ((Number)object0).byteValue();
            ++v;
        }
        return arr_b;
    }

    public static final char[] toCharArray(Collection collection0) {
        A.checkNotNullParameter(collection0, "<this>");
        char[] arr_c = new char[collection0.size()];
        int v = 0;
        for(Object object0: collection0) {
            arr_c[v] = ((Character)object0).charValue();
            ++v;
        }
        return arr_c;
    }

    public static final Collection toCollection(Iterable iterable0, Collection collection0) [...] // Inlined contents

    public static double[] toDoubleArray(Collection collection0) {
        A.checkNotNullParameter(collection0, "<this>");
        double[] arr_f = new double[collection0.size()];
        int v = 0;
        for(Object object0: collection0) {
            arr_f[v] = ((Number)object0).doubleValue();
            ++v;
        }
        return arr_f;
    }

    public static float[] toFloatArray(Collection collection0) {
        A.checkNotNullParameter(collection0, "<this>");
        float[] arr_f = new float[collection0.size()];
        int v = 0;
        for(Object object0: collection0) {
            arr_f[v] = ((Number)object0).floatValue();
            ++v;
        }
        return arr_f;
    }

    public static HashSet toHashSet(Iterable iterable0) {
        A.checkNotNullParameter(iterable0, "<this>");
        return (HashSet)s0.toCollection(iterable0, new HashSet(F0.mapCapacity(i0.collectionSizeOrDefault(iterable0, 12))));
    }

    public static int[] toIntArray(Collection collection0) {
        A.checkNotNullParameter(collection0, "<this>");
        int[] arr_v = new int[collection0.size()];
        int v = 0;
        for(Object object0: collection0) {
            arr_v[v] = ((Number)object0).intValue();
            ++v;
        }
        return arr_v;
    }

    public static List toList(Iterable iterable0) {
        A.checkNotNullParameter(iterable0, "<this>");
        if(iterable0 instanceof Collection) {
            switch(((Collection)iterable0).size()) {
                case 0: {
                    return h0.emptyList();
                }
                case 1: {
                    if(iterable0 instanceof List) {
                        return f0.listOf(((List)iterable0).get(0));
                    }
                    Object object0 = ((Collection)iterable0).iterator().next();
                    return f0.listOf(object0);
                }
                default: {
                    return s0.toMutableList(((Collection)iterable0));
                }
            }
        }
        return h0.optimizeReadOnlyList(s0.toMutableList(iterable0));
    }

    public static long[] toLongArray(Collection collection0) {
        A.checkNotNullParameter(collection0, "<this>");
        long[] arr_v = new long[collection0.size()];
        int v = 0;
        for(Object object0: collection0) {
            arr_v[v] = ((Number)object0).longValue();
            ++v;
        }
        return arr_v;
    }

    public static final List toMutableList(Iterable iterable0) {
        A.checkNotNullParameter(iterable0, "<this>");
        return iterable0 instanceof Collection ? s0.toMutableList(((Collection)iterable0)) : ((List)s0.toCollection(iterable0, new ArrayList()));
    }

    public static List toMutableList(Collection collection0) {
        A.checkNotNullParameter(collection0, "<this>");
        return new ArrayList(collection0);
    }

    public static Set toMutableSet(Iterable iterable0) {
        A.checkNotNullParameter(iterable0, "<this>");
        return iterable0 instanceof Collection ? new LinkedHashSet(((Collection)iterable0)) : ((Set)s0.toCollection(iterable0, new LinkedHashSet()));
    }

    public static Set toSet(Iterable iterable0) [...] // Inlined contents

    public static final short[] toShortArray(Collection collection0) {
        A.checkNotNullParameter(collection0, "<this>");
        short[] arr_v = new short[collection0.size()];
        int v = 0;
        for(Object object0: collection0) {
            arr_v[v] = ((Number)object0).shortValue();
            ++v;
        }
        return arr_v;
    }

    public static Set union(Iterable iterable0, Iterable iterable1) {
        A.checkNotNullParameter(iterable0, "<this>");
        A.checkNotNullParameter(iterable1, "other");
        Set set0 = s0.toMutableSet(iterable0);
        n0.addAll(set0, iterable1);
        return set0;
    }

    public static final List windowed(Iterable iterable0, int v, int v1, boolean z) {
        A.checkNotNullParameter(iterable0, "<this>");
        SlidingWindowKt.checkWindowSizeStep(v, v1);
        if(iterable0 instanceof RandomAccess && iterable0 instanceof List) {
            int v2 = ((List)iterable0).size();
            List list0 = new ArrayList(v2 / v1 + (v2 % v1 == 0 ? 0 : 1));
            for(int v3 = 0; v3 >= 0 && v3 < v2; v3 += v1) {
                int v4 = B.coerceAtMost(v, v2 - v3);
                if(v4 < v && !z) {
                    break;
                }
                ArrayList arrayList0 = new ArrayList(v4);
                for(int v5 = 0; v5 < v4; ++v5) {
                    arrayList0.add(((List)iterable0).get(v5 + v3));
                }
                ((ArrayList)list0).add(arrayList0);
            }
            return list0;
        }
        List list1 = new ArrayList();
        Iterator iterator0 = SlidingWindowKt.windowedIterator(iterable0.iterator(), v, v1, z, false);
        while(iterator0.hasNext()) {
            Object object0 = iterator0.next();
            ((ArrayList)list1).add(((List)object0));
        }
        return list1;
    }

    public static final List windowed(Iterable iterable0, int v, int v1, boolean z, l l0) {
        A.checkNotNullParameter(iterable0, "<this>");
        A.checkNotNullParameter(l0, "transform");
        SlidingWindowKt.checkWindowSizeStep(v, v1);
        int v2 = 1;
        if(iterable0 instanceof RandomAccess && iterable0 instanceof List) {
            int v3 = ((List)iterable0).size();
            if(v3 % v1 == 0) {
                v2 = 0;
            }
            List list0 = new ArrayList(v3 / v1 + v2);
            J0 j00 = new J0(((List)iterable0));
            for(int v4 = 0; v4 >= 0 && v4 < v3; v4 += v1) {
                int v5 = B.coerceAtMost(v, v3 - v4);
                if(!z && v5 < v) {
                    break;
                }
                j00.move(v4, v5 + v4);
                ((ArrayList)list0).add(l0.invoke(j00));
            }
            return list0;
        }
        List list1 = new ArrayList();
        Iterator iterator0 = SlidingWindowKt.windowedIterator(iterable0.iterator(), v, v1, z, true);
        while(iterator0.hasNext()) {
            Object object0 = iterator0.next();
            ((ArrayList)list1).add(l0.invoke(((List)object0)));
        }
        return list1;
    }

    public static List windowed$default(Iterable iterable0, int v, int v1, boolean z, int v2, Object object0) {
        if((v2 & 2) != 0) {
            v1 = 1;
        }
        if((v2 & 4) != 0) {
            z = false;
        }
        return s0.windowed(iterable0, v, v1, z);
    }

    public static List windowed$default(Iterable iterable0, int v, int v1, boolean z, l l0, int v2, Object object0) {
        if((v2 & 2) != 0) {
            v1 = 1;
        }
        if((v2 & 4) != 0) {
            z = false;
        }
        return s0.windowed(iterable0, v, v1, z, l0);
    }

    public static Iterable withIndex(Iterable iterable0) {
        A.checkNotNullParameter(iterable0, "<this>");
        return new y0(new E9.f(iterable0, 23));
    }

    public static List zip(Iterable iterable0, Iterable iterable1) {
        A.checkNotNullParameter(iterable0, "<this>");
        A.checkNotNullParameter(iterable1, "other");
        Iterator iterator0 = iterable0.iterator();
        Iterator iterator1 = iterable1.iterator();
        List list0 = new ArrayList(Math.min(i0.collectionSizeOrDefault(iterable0, 10), i0.collectionSizeOrDefault(iterable1, 10)));
        while(iterator0.hasNext() && iterator1.hasNext()) {
            Object object0 = iterator0.next();
            Object object1 = iterator1.next();
            ((ArrayList)list0).add(kotlin.t.to(object0, object1));
        }
        return list0;
    }

    public static final List zip(Iterable iterable0, Iterable iterable1, p p0) {
        A.checkNotNullParameter(iterable0, "<this>");
        A.checkNotNullParameter(iterable1, "other");
        A.checkNotNullParameter(p0, "transform");
        Iterator iterator0 = iterable0.iterator();
        Iterator iterator1 = iterable1.iterator();
        List list0 = new ArrayList(Math.min(i0.collectionSizeOrDefault(iterable0, 10), i0.collectionSizeOrDefault(iterable1, 10)));
        while(iterator0.hasNext() && iterator1.hasNext()) {
            Object object0 = iterator0.next();
            Object object1 = iterator1.next();
            ((ArrayList)list0).add(p0.invoke(object0, object1));
        }
        return list0;
    }

    public static final List zip(Iterable iterable0, Object[] arr_object) {
        A.checkNotNullParameter(iterable0, "<this>");
        A.checkNotNullParameter(arr_object, "other");
        List list0 = new ArrayList(Math.min(i0.collectionSizeOrDefault(iterable0, 10), arr_object.length));
        int v = 0;
        for(Object object0: iterable0) {
            if(v >= arr_object.length) {
                break;
            }
            ((ArrayList)list0).add(kotlin.t.to(object0, arr_object[v]));
            ++v;
        }
        return list0;
    }

    public static final List zip(Iterable iterable0, Object[] arr_object, p p0) {
        A.checkNotNullParameter(iterable0, "<this>");
        A.checkNotNullParameter(arr_object, "other");
        A.checkNotNullParameter(p0, "transform");
        List list0 = new ArrayList(Math.min(i0.collectionSizeOrDefault(iterable0, 10), arr_object.length));
        int v = 0;
        for(Object object0: iterable0) {
            if(v >= arr_object.length) {
                break;
            }
            ((ArrayList)list0).add(p0.invoke(object0, arr_object[v]));
            ++v;
        }
        return list0;
    }

    public static final List zipWithNext(Iterable iterable0) {
        A.checkNotNullParameter(iterable0, "<this>");
        Iterator iterator0 = iterable0.iterator();
        if(!iterator0.hasNext()) {
            return h0.emptyList();
        }
        ArrayList arrayList0 = new ArrayList();
        for(Object object0 = iterator0.next(); iterator0.hasNext(); object0 = object1) {
            Object object1 = iterator0.next();
            arrayList0.add(kotlin.t.to(object0, object1));
        }
        return arrayList0;
    }

    public static final List zipWithNext(Iterable iterable0, p p0) {
        A.checkNotNullParameter(iterable0, "<this>");
        A.checkNotNullParameter(p0, "transform");
        Iterator iterator0 = iterable0.iterator();
        if(!iterator0.hasNext()) {
            return h0.emptyList();
        }
        List list0 = new ArrayList();
        for(Object object0 = iterator0.next(); iterator0.hasNext(); object0 = object1) {
            Object object1 = iterator0.next();
            list0.add(p0.invoke(object0, object1));
        }
        return list0;
    }
}

