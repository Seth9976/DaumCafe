package kotlin.sequences;

import Db.b;
import U7.l;
import U7.p;
import Vc.m0;
import androidx.compose.animation.j0;
import bd.a;
import com.google.common.base.z;
import java.util.AbstractCollection;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Comparator;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Map;
import java.util.NoSuchElementException;
import java.util.Set;
import kotlin.L;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.collections.S0;
import kotlin.collections.SlidingWindowKt;
import kotlin.collections.T0;
import kotlin.collections.f0;
import kotlin.collections.h0;
import kotlin.collections.n0;
import kotlin.collections.s0;
import kotlin.collections.w0;
import kotlin.coroutines.d;
import kotlin.jvm.internal.A;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.r;

public class SequencesKt___SequencesKt extends C {
    public SequencesKt___SequencesKt() {
        super();
    }

    public static final boolean all(t t0, l l0) {
        Iterator iterator0 = z.r(t0, "<this>", l0, "predicate");
        while(iterator0.hasNext()) {
            Object object0 = iterator0.next();
            if(!((Boolean)l0.invoke(object0)).booleanValue()) {
                return false;
            }
            if(false) {
                break;
            }
        }
        return true;
    }

    public static final boolean any(t t0) {
        A.checkNotNullParameter(t0, "<this>");
        return t0.iterator().hasNext();
    }

    public static final boolean any(t t0, l l0) {
        Iterator iterator0 = z.r(t0, "<this>", l0, "predicate");
        while(iterator0.hasNext()) {
            Object object0 = iterator0.next();
            if(((Boolean)l0.invoke(object0)).booleanValue()) {
                return true;
            }
            if(false) {
                break;
            }
        }
        return false;
    }

    public static Iterable asIterable(t t0) {
        A.checkNotNullParameter(t0, "<this>");
        return new D(t0);
    }

    public static final Map associate(t t0, l l0) {
        A.checkNotNullParameter(t0, "<this>");
        A.checkNotNullParameter(l0, "transform");
        Map map0 = new LinkedHashMap();
        for(Object object0: t0) {
            Pair pair0 = (Pair)l0.invoke(object0);
            map0.put(pair0.getFirst(), pair0.getSecond());
        }
        return map0;
    }

    public static final Map associateBy(t t0, l l0) {
        A.checkNotNullParameter(t0, "<this>");
        A.checkNotNullParameter(l0, "keySelector");
        Map map0 = new LinkedHashMap();
        for(Object object0: t0) {
            map0.put(l0.invoke(object0), object0);
        }
        return map0;
    }

    public static final Map associateBy(t t0, l l0, l l1) {
        A.checkNotNullParameter(t0, "<this>");
        A.checkNotNullParameter(l0, "keySelector");
        A.checkNotNullParameter(l1, "valueTransform");
        Map map0 = new LinkedHashMap();
        for(Object object0: t0) {
            map0.put(l0.invoke(object0), l1.invoke(object0));
        }
        return map0;
    }

    public static final Map associateByTo(t t0, Map map0, l l0) {
        A.checkNotNullParameter(t0, "<this>");
        A.checkNotNullParameter(map0, "destination");
        A.checkNotNullParameter(l0, "keySelector");
        for(Object object0: t0) {
            map0.put(l0.invoke(object0), object0);
        }
        return map0;
    }

    public static final Map associateByTo(t t0, Map map0, l l0, l l1) {
        A.checkNotNullParameter(t0, "<this>");
        A.checkNotNullParameter(map0, "destination");
        A.checkNotNullParameter(l0, "keySelector");
        A.checkNotNullParameter(l1, "valueTransform");
        for(Object object0: t0) {
            map0.put(l0.invoke(object0), l1.invoke(object0));
        }
        return map0;
    }

    public static final Map associateTo(t t0, Map map0, l l0) {
        A.checkNotNullParameter(t0, "<this>");
        A.checkNotNullParameter(map0, "destination");
        A.checkNotNullParameter(l0, "transform");
        for(Object object0: t0) {
            Pair pair0 = (Pair)l0.invoke(object0);
            map0.put(pair0.getFirst(), pair0.getSecond());
        }
        return map0;
    }

    public static final Map associateWith(t t0, l l0) {
        A.checkNotNullParameter(t0, "<this>");
        A.checkNotNullParameter(l0, "valueSelector");
        Map map0 = new LinkedHashMap();
        for(Object object0: t0) {
            map0.put(object0, l0.invoke(object0));
        }
        return map0;
    }

    public static final Map associateWithTo(t t0, Map map0, l l0) {
        A.checkNotNullParameter(t0, "<this>");
        A.checkNotNullParameter(map0, "destination");
        A.checkNotNullParameter(l0, "valueSelector");
        for(Object object0: t0) {
            map0.put(object0, l0.invoke(object0));
        }
        return map0;
    }

    public static final double averageOfByte(t t0) {
        A.checkNotNullParameter(t0, "<this>");
        double f = 0.0;
        int v = 0;
        for(Object object0: t0) {
            f += (double)((Number)object0).byteValue();
            ++v;
            if(v < 0) {
                h0.throwCountOverflow();
            }
        }
        return v == 0 ? NaN : f / ((double)v);
    }

    public static final double averageOfDouble(t t0) {
        A.checkNotNullParameter(t0, "<this>");
        double f = 0.0;
        int v = 0;
        for(Object object0: t0) {
            f += ((Number)object0).doubleValue();
            ++v;
            if(v < 0) {
                h0.throwCountOverflow();
            }
        }
        return v == 0 ? NaN : f / ((double)v);
    }

    public static final double averageOfFloat(t t0) {
        A.checkNotNullParameter(t0, "<this>");
        double f = 0.0;
        int v = 0;
        for(Object object0: t0) {
            f += (double)((Number)object0).floatValue();
            ++v;
            if(v < 0) {
                h0.throwCountOverflow();
            }
        }
        return v == 0 ? NaN : f / ((double)v);
    }

    public static final double averageOfInt(t t0) {
        A.checkNotNullParameter(t0, "<this>");
        double f = 0.0;
        int v = 0;
        for(Object object0: t0) {
            f += (double)((Number)object0).intValue();
            ++v;
            if(v < 0) {
                h0.throwCountOverflow();
            }
        }
        return v == 0 ? NaN : f / ((double)v);
    }

    public static final double averageOfLong(t t0) {
        A.checkNotNullParameter(t0, "<this>");
        double f = 0.0;
        int v = 0;
        for(Object object0: t0) {
            f += (double)((Number)object0).longValue();
            ++v;
            if(v < 0) {
                h0.throwCountOverflow();
            }
        }
        return v == 0 ? NaN : f / ((double)v);
    }

    public static final double averageOfShort(t t0) {
        A.checkNotNullParameter(t0, "<this>");
        double f = 0.0;
        int v = 0;
        for(Object object0: t0) {
            f += (double)((Number)object0).shortValue();
            ++v;
            if(v < 0) {
                h0.throwCountOverflow();
            }
        }
        return v == 0 ? NaN : f / ((double)v);
    }

    public static final t chunked(t t0, int v) {
        A.checkNotNullParameter(t0, "<this>");
        return SequencesKt___SequencesKt.windowed(t0, v, v, true);
    }

    public static final t chunked(t t0, int v, l l0) {
        A.checkNotNullParameter(t0, "<this>");
        A.checkNotNullParameter(l0, "transform");
        return SequencesKt___SequencesKt.windowed(t0, v, v, true, l0);
    }

    public static boolean contains(t t0, Object object0) {
        A.checkNotNullParameter(t0, "<this>");
        return SequencesKt___SequencesKt.indexOf(t0, object0) >= 0;
    }

    public static int count(t t0) {
        A.checkNotNullParameter(t0, "<this>");
        int v = 0;
        Iterator iterator0 = t0.iterator();
        while(iterator0.hasNext()) {
            iterator0.next();
            ++v;
            if(v < 0) {
                h0.throwCountOverflow();
            }
        }
        return v;
    }

    public static final int count(t t0, l l0) {
        int v = 0;
        Iterator iterator0 = z.r(t0, "<this>", l0, "predicate");
        while(iterator0.hasNext()) {
            Object object0 = iterator0.next();
            if(((Boolean)l0.invoke(object0)).booleanValue()) {
                ++v;
                if(v < 0) {
                    h0.throwCountOverflow();
                }
            }
        }
        return v;
    }

    public static final t distinct(t t0) {
        A.checkNotNullParameter(t0, "<this>");
        return SequencesKt___SequencesKt.distinctBy(t0, new a(7));
    }

    public static final t distinctBy(t t0, l l0) {
        A.checkNotNullParameter(t0, "<this>");
        A.checkNotNullParameter(l0, "selector");
        return new c(t0, l0);
    }

    public static t drop(t t0, int v) {
        A.checkNotNullParameter(t0, "<this>");
        if(v < 0) {
            throw new IllegalArgumentException(("Requested element count " + v + " is less than zero.").toString());
        }
        if(v != 0) {
            return t0 instanceof f ? ((f)t0).drop(v) : new e(t0, v);
        }
        return t0;
    }

    public static final t dropWhile(t t0, l l0) {
        A.checkNotNullParameter(t0, "<this>");
        A.checkNotNullParameter(l0, "predicate");
        return new h(t0, l0);
    }

    public static final Object elementAt(t t0, int v) {
        A.checkNotNullParameter(t0, "<this>");
        return SequencesKt___SequencesKt.elementAtOrElse(t0, v, new androidx.room.support.c(v, 4));
    }

    public static final Object elementAtOrElse(t t0, int v, l l0) {
        A.checkNotNullParameter(t0, "<this>");
        A.checkNotNullParameter(l0, "defaultValue");
        if(v < 0) {
            return l0.invoke(v);
        }
        int v1 = 0;
        for(Object object0: t0) {
            if(v == v1) {
                return object0;
            }
            ++v1;
        }
        return l0.invoke(v);
    }

    public static final Object elementAtOrNull(t t0, int v) {
        A.checkNotNullParameter(t0, "<this>");
        if(v < 0) {
            return null;
        }
        int v1 = 0;
        for(Object object0: t0) {
            if(v == v1) {
                return object0;
            }
            ++v1;
        }
        return null;
    }

    public static t filter(t t0, l l0) {
        A.checkNotNullParameter(t0, "<this>");
        A.checkNotNullParameter(l0, "predicate");
        return new k(t0, true, l0);
    }

    public static final t filterIndexed(t t0, p p0) {
        A.checkNotNullParameter(t0, "<this>");
        A.checkNotNullParameter(p0, "predicate");
        return new W(new k(new q(t0), true, new Ac.c(p0, 19)), new a(8));
    }

    public static final Collection filterIndexedTo(t t0, Collection collection0, p p0) {
        A.checkNotNullParameter(t0, "<this>");
        A.checkNotNullParameter(collection0, "destination");
        A.checkNotNullParameter(p0, "predicate");
        int v = 0;
        for(Object object0: t0) {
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

    public static final t filterIsInstance(t t0) {
        A.checkNotNullParameter(t0, "<this>");
        A.needClassReification();
        t t1 = SequencesKt___SequencesKt.filter(t0, E.INSTANCE);
        A.checkNotNull(t1, "null cannot be cast to non-null type kotlin.sequences.Sequence<R of kotlin.sequences.SequencesKt___SequencesKt.filterIsInstance>");
        return t1;
    }

    public static final Collection filterIsInstanceTo(t t0, Collection collection0) {
        A.checkNotNullParameter(t0, "<this>");
        A.checkNotNullParameter(collection0, "destination");
        for(Object object0: t0) {
            A.reifiedOperationMarker(3, "R");
            if(object0 != null) {
                collection0.add(object0);
            }
        }
        return collection0;
    }

    public static t filterNot(t t0, l l0) {
        A.checkNotNullParameter(t0, "<this>");
        A.checkNotNullParameter(l0, "predicate");
        return new k(t0, false, l0);
    }

    public static t filterNotNull(t t0) {
        A.checkNotNullParameter(t0, "<this>");
        t t1 = SequencesKt___SequencesKt.filterNot(t0, new a(9));
        A.checkNotNull(t1, "null cannot be cast to non-null type kotlin.sequences.Sequence<T of kotlin.sequences.SequencesKt___SequencesKt.filterNotNull>");
        return t1;
    }

    public static final Collection filterNotNullTo(t t0, Collection collection0) {
        A.checkNotNullParameter(t0, "<this>");
        A.checkNotNullParameter(collection0, "destination");
        for(Object object0: t0) {
            if(object0 != null) {
                collection0.add(object0);
            }
        }
        return collection0;
    }

    public static final Collection filterNotTo(t t0, Collection collection0, l l0) {
        A.checkNotNullParameter(t0, "<this>");
        A.checkNotNullParameter(collection0, "destination");
        A.checkNotNullParameter(l0, "predicate");
        for(Object object0: t0) {
            if(!((Boolean)l0.invoke(object0)).booleanValue()) {
                collection0.add(object0);
            }
        }
        return collection0;
    }

    public static final Collection filterTo(t t0, Collection collection0, l l0) {
        A.checkNotNullParameter(t0, "<this>");
        A.checkNotNullParameter(collection0, "destination");
        A.checkNotNullParameter(l0, "predicate");
        for(Object object0: t0) {
            if(((Boolean)l0.invoke(object0)).booleanValue()) {
                collection0.add(object0);
            }
        }
        return collection0;
    }

    public static final Object first(t t0) {
        A.checkNotNullParameter(t0, "<this>");
        Iterator iterator0 = t0.iterator();
        if(!iterator0.hasNext()) {
            throw new NoSuchElementException("Sequence is empty.");
        }
        return iterator0.next();
    }

    public static final Object first(t t0, l l0) {
        Iterator iterator0 = z.r(t0, "<this>", l0, "predicate");
        while(iterator0.hasNext()) {
            Object object0 = iterator0.next();
            if(((Boolean)l0.invoke(object0)).booleanValue()) {
                return object0;
            }
            if(false) {
                break;
            }
        }
        throw new NoSuchElementException("Sequence contains no element matching the predicate.");
    }

    public static Object firstOrNull(t t0) {
        A.checkNotNullParameter(t0, "<this>");
        Iterator iterator0 = t0.iterator();
        return !iterator0.hasNext() ? null : iterator0.next();
    }

    public static final Object firstOrNull(t t0, l l0) {
        Iterator iterator0 = z.r(t0, "<this>", l0, "predicate");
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

    public static t flatMap(t t0, l l0) {
        A.checkNotNullParameter(t0, "<this>");
        A.checkNotNullParameter(l0, "transform");
        return new m(t0, l0, kotlin.sequences.SequencesKt___SequencesKt.flatMap.2.INSTANCE);

        @Metadata(k = 3, mv = {2, 2, 0}, xi = 0x30)
        final class kotlin.sequences.SequencesKt___SequencesKt.flatMap.2 extends FunctionReferenceImpl implements l {
            public static final kotlin.sequences.SequencesKt___SequencesKt.flatMap.2 INSTANCE;

            static {
                kotlin.sequences.SequencesKt___SequencesKt.flatMap.2.INSTANCE = new kotlin.sequences.SequencesKt___SequencesKt.flatMap.2();
            }

            public kotlin.sequences.SequencesKt___SequencesKt.flatMap.2() {
                super(1, t.class, "iterator", "iterator()Ljava/util/Iterator;", 0);
            }

            @Override  // U7.l
            public Object invoke(Object object0) {
                return this.invoke(((t)object0));
            }

            public final Iterator invoke(t t0) {
                A.checkNotNullParameter(t0, "p0");
                return t0.iterator();
            }
        }

    }

    public static final t flatMapIndexedIterable(t t0, p p0) {
        A.checkNotNullParameter(t0, "<this>");
        A.checkNotNullParameter(p0, "transform");
        return SequencesKt__SequencesKt.flatMapIndexed(t0, p0, kotlin.sequences.SequencesKt___SequencesKt.flatMapIndexed.1.INSTANCE);

        @Metadata(k = 3, mv = {2, 2, 0}, xi = 0x30)
        final class kotlin.sequences.SequencesKt___SequencesKt.flatMapIndexed.1 extends FunctionReferenceImpl implements l {
            public static final kotlin.sequences.SequencesKt___SequencesKt.flatMapIndexed.1 INSTANCE;

            static {
                kotlin.sequences.SequencesKt___SequencesKt.flatMapIndexed.1.INSTANCE = new kotlin.sequences.SequencesKt___SequencesKt.flatMapIndexed.1();
            }

            public kotlin.sequences.SequencesKt___SequencesKt.flatMapIndexed.1() {
                super(1, Iterable.class, "iterator", "iterator()Ljava/util/Iterator;", 0);
            }

            @Override  // U7.l
            public Object invoke(Object object0) {
                return this.invoke(((Iterable)object0));
            }

            public final Iterator invoke(Iterable iterable0) {
                A.checkNotNullParameter(iterable0, "p0");
                return iterable0.iterator();
            }
        }

    }

    public static final t flatMapIndexedSequence(t t0, p p0) {
        A.checkNotNullParameter(t0, "<this>");
        A.checkNotNullParameter(p0, "transform");
        return SequencesKt__SequencesKt.flatMapIndexed(t0, p0, kotlin.sequences.SequencesKt___SequencesKt.flatMapIndexed.2.INSTANCE);

        @Metadata(k = 3, mv = {2, 2, 0}, xi = 0x30)
        final class kotlin.sequences.SequencesKt___SequencesKt.flatMapIndexed.2 extends FunctionReferenceImpl implements l {
            public static final kotlin.sequences.SequencesKt___SequencesKt.flatMapIndexed.2 INSTANCE;

            static {
                kotlin.sequences.SequencesKt___SequencesKt.flatMapIndexed.2.INSTANCE = new kotlin.sequences.SequencesKt___SequencesKt.flatMapIndexed.2();
            }

            public kotlin.sequences.SequencesKt___SequencesKt.flatMapIndexed.2() {
                super(1, t.class, "iterator", "iterator()Ljava/util/Iterator;", 0);
            }

            @Override  // U7.l
            public Object invoke(Object object0) {
                return this.invoke(((t)object0));
            }

            public final Iterator invoke(t t0) {
                A.checkNotNullParameter(t0, "p0");
                return t0.iterator();
            }
        }

    }

    public static final t flatMapIterable(t t0, l l0) {
        A.checkNotNullParameter(t0, "<this>");
        A.checkNotNullParameter(l0, "transform");
        return new m(t0, l0, kotlin.sequences.SequencesKt___SequencesKt.flatMap.1.INSTANCE);

        @Metadata(k = 3, mv = {2, 2, 0}, xi = 0x30)
        final class kotlin.sequences.SequencesKt___SequencesKt.flatMap.1 extends FunctionReferenceImpl implements l {
            public static final kotlin.sequences.SequencesKt___SequencesKt.flatMap.1 INSTANCE;

            static {
                kotlin.sequences.SequencesKt___SequencesKt.flatMap.1.INSTANCE = new kotlin.sequences.SequencesKt___SequencesKt.flatMap.1();
            }

            public kotlin.sequences.SequencesKt___SequencesKt.flatMap.1() {
                super(1, Iterable.class, "iterator", "iterator()Ljava/util/Iterator;", 0);
            }

            @Override  // U7.l
            public Object invoke(Object object0) {
                return this.invoke(((Iterable)object0));
            }

            public final Iterator invoke(Iterable iterable0) {
                A.checkNotNullParameter(iterable0, "p0");
                return iterable0.iterator();
            }
        }

    }

    public static final Collection flatMapIterableTo(t t0, Collection collection0, l l0) {
        A.checkNotNullParameter(t0, "<this>");
        A.checkNotNullParameter(collection0, "destination");
        A.checkNotNullParameter(l0, "transform");
        for(Object object0: t0) {
            n0.addAll(collection0, ((Iterable)l0.invoke(object0)));
        }
        return collection0;
    }

    public static final Collection flatMapTo(t t0, Collection collection0, l l0) {
        A.checkNotNullParameter(t0, "<this>");
        A.checkNotNullParameter(collection0, "destination");
        A.checkNotNullParameter(l0, "transform");
        for(Object object0: t0) {
            n0.addAll(collection0, ((t)l0.invoke(object0)));
        }
        return collection0;
    }

    public static final Object fold(t t0, Object object0, p p0) {
        A.checkNotNullParameter(t0, "<this>");
        A.checkNotNullParameter(p0, "operation");
        for(Object object1: t0) {
            object0 = p0.invoke(object0, object1);
        }
        return object0;
    }

    public static final Object foldIndexed(t t0, Object object0, U7.q q0) {
        A.checkNotNullParameter(t0, "<this>");
        A.checkNotNullParameter(q0, "operation");
        int v = 0;
        for(Object object1: t0) {
            if(v < 0) {
                h0.throwIndexOverflow();
            }
            object0 = q0.invoke(v, object0, object1);
            ++v;
        }
        return object0;
    }

    public static final void forEach(t t0, l l0) {
        Iterator iterator0 = z.r(t0, "<this>", l0, "action");
        while(iterator0.hasNext()) {
            Object object0 = iterator0.next();
            l0.invoke(object0);
        }
    }

    public static final void forEachIndexed(t t0, p p0) {
        A.checkNotNullParameter(t0, "<this>");
        A.checkNotNullParameter(p0, "action");
        int v = 0;
        for(Object object0: t0) {
            if(v < 0) {
                h0.throwIndexOverflow();
            }
            p0.invoke(v, object0);
            ++v;
        }
    }

    public static final Map groupBy(t t0, l l0) {
        A.checkNotNullParameter(t0, "<this>");
        A.checkNotNullParameter(l0, "keySelector");
        Map map0 = new LinkedHashMap();
        for(Object object0: t0) {
            Object object1 = l0.invoke(object0);
            Object object2 = map0.get(object1);
            if(object2 == null) {
                object2 = z.p(((LinkedHashMap)map0), object1);
            }
            ((List)object2).add(object0);
        }
        return map0;
    }

    public static final Map groupBy(t t0, l l0, l l1) {
        A.checkNotNullParameter(t0, "<this>");
        A.checkNotNullParameter(l0, "keySelector");
        A.checkNotNullParameter(l1, "valueTransform");
        Map map0 = new LinkedHashMap();
        for(Object object0: t0) {
            Object object1 = l0.invoke(object0);
            Object object2 = map0.get(object1);
            if(object2 == null) {
                object2 = z.p(((LinkedHashMap)map0), object1);
            }
            ((List)object2).add(l1.invoke(object0));
        }
        return map0;
    }

    public static final Map groupByTo(t t0, Map map0, l l0) {
        A.checkNotNullParameter(t0, "<this>");
        A.checkNotNullParameter(map0, "destination");
        A.checkNotNullParameter(l0, "keySelector");
        for(Object object0: t0) {
            Object object1 = l0.invoke(object0);
            Object object2 = map0.get(object1);
            if(object2 == null) {
                object2 = j0.u(map0, object1);
            }
            ((List)object2).add(object0);
        }
        return map0;
    }

    public static final Map groupByTo(t t0, Map map0, l l0, l l1) {
        A.checkNotNullParameter(t0, "<this>");
        A.checkNotNullParameter(map0, "destination");
        A.checkNotNullParameter(l0, "keySelector");
        A.checkNotNullParameter(l1, "valueTransform");
        for(Object object0: t0) {
            Object object1 = l0.invoke(object0);
            Object object2 = map0.get(object1);
            if(object2 == null) {
                object2 = j0.u(map0, object1);
            }
            ((List)object2).add(l1.invoke(object0));
        }
        return map0;
    }

    public static final w0 groupingBy(t t0, l l0) {
        A.checkNotNullParameter(t0, "<this>");
        A.checkNotNullParameter(l0, "keySelector");
        return new F(t0, l0);
    }

    public static final int indexOf(t t0, Object object0) {
        A.checkNotNullParameter(t0, "<this>");
        int v = 0;
        for(Object object1: t0) {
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

    public static final int indexOfFirst(t t0, l l0) {
        Iterator iterator0 = z.r(t0, "<this>", l0, "predicate");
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

    public static final int indexOfLast(t t0, l l0) {
        int v = -1;
        Iterator iterator0 = z.r(t0, "<this>", l0, "predicate");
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

    public static final Appendable joinTo(t t0, Appendable appendable0, CharSequence charSequence0, CharSequence charSequence1, CharSequence charSequence2, int v, CharSequence charSequence3, l l0) {
        A.checkNotNullParameter(t0, "<this>");
        A.checkNotNullParameter(appendable0, "buffer");
        A.checkNotNullParameter(charSequence0, "separator");
        A.checkNotNullParameter(charSequence1, "prefix");
        A.checkNotNullParameter(charSequence2, "postfix");
        A.checkNotNullParameter(charSequence3, "truncated");
        appendable0.append(charSequence1);
        int v1 = 0;
        for(Object object0: t0) {
            ++v1;
            if(v1 > 1) {
                appendable0.append(charSequence0);
            }
            if(v >= 0 && v1 > v) {
                break;
            }
            kotlin.text.F.appendElement(appendable0, object0, l0);
        }
        if(v >= 0 && v1 > v) {
            appendable0.append(charSequence3);
        }
        appendable0.append(charSequence2);
        return appendable0;
    }

    public static Appendable joinTo$default(t t0, Appendable appendable0, CharSequence charSequence0, CharSequence charSequence1, CharSequence charSequence2, int v, CharSequence charSequence3, l l0, int v1, Object object0) {
        CharSequence charSequence4 = (v1 & 2) == 0 ? charSequence0 : ", ";
        CharSequence charSequence5 = "";
        CharSequence charSequence6 = (v1 & 4) == 0 ? charSequence1 : "";
        if((v1 & 8) == 0) {
            charSequence5 = charSequence2;
        }
        int v2 = (v1 & 16) == 0 ? v : -1;
        if((v1 & 0x20) != 0) {
            return (v1 & 0x40) == 0 ? SequencesKt___SequencesKt.joinTo(t0, appendable0, charSequence4, charSequence6, charSequence5, v2, "...", l0) : SequencesKt___SequencesKt.joinTo(t0, appendable0, charSequence4, charSequence6, charSequence5, v2, "...", null);
        }
        return (v1 & 0x40) == 0 ? SequencesKt___SequencesKt.joinTo(t0, appendable0, charSequence4, charSequence6, charSequence5, v2, charSequence3, l0) : SequencesKt___SequencesKt.joinTo(t0, appendable0, charSequence4, charSequence6, charSequence5, v2, charSequence3, null);
    }

    public static final String joinToString(t t0, CharSequence charSequence0, CharSequence charSequence1, CharSequence charSequence2, int v, CharSequence charSequence3, l l0) {
        A.checkNotNullParameter(t0, "<this>");
        A.checkNotNullParameter(charSequence0, "separator");
        A.checkNotNullParameter(charSequence1, "prefix");
        A.checkNotNullParameter(charSequence2, "postfix");
        A.checkNotNullParameter(charSequence3, "truncated");
        return ((StringBuilder)SequencesKt___SequencesKt.joinTo(t0, new StringBuilder(), charSequence0, charSequence1, charSequence2, v, charSequence3, l0)).toString();
    }

    public static String joinToString$default(t t0, CharSequence charSequence0, CharSequence charSequence1, CharSequence charSequence2, int v, CharSequence charSequence3, l l0, int v1, Object object0) {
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
        return SequencesKt___SequencesKt.joinToString(t0, charSequence0, charSequence5, charSequence4, v, charSequence3, l0);
    }

    public static Object last(t t0) {
        A.checkNotNullParameter(t0, "<this>");
        Iterator iterator0 = t0.iterator();
        if(!iterator0.hasNext()) {
            throw new NoSuchElementException("Sequence is empty.");
        }
        Object object0;
        for(object0 = iterator0.next(); iterator0.hasNext(); object0 = iterator0.next()) {
        }
        return object0;
    }

    public static final Object last(t t0, l l0) {
        Object object0 = null;
        boolean z = false;
        Iterator iterator0 = z.r(t0, "<this>", l0, "predicate");
        while(iterator0.hasNext()) {
            Object object1 = iterator0.next();
            if(((Boolean)l0.invoke(object1)).booleanValue()) {
                z = true;
                object0 = object1;
            }
        }
        if(!z) {
            throw new NoSuchElementException("Sequence contains no element matching the predicate.");
        }
        return object0;
    }

    public static final int lastIndexOf(t t0, Object object0) {
        A.checkNotNullParameter(t0, "<this>");
        int v = -1;
        int v1 = 0;
        for(Object object1: t0) {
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

    public static final Object lastOrNull(t t0) {
        A.checkNotNullParameter(t0, "<this>");
        Iterator iterator0 = t0.iterator();
        if(!iterator0.hasNext()) {
            return null;
        }
        Object object0;
        for(object0 = iterator0.next(); iterator0.hasNext(); object0 = iterator0.next()) {
        }
        return object0;
    }

    public static final Object lastOrNull(t t0, l l0) {
        Object object0 = null;
        Iterator iterator0 = z.r(t0, "<this>", l0, "predicate");
        while(iterator0.hasNext()) {
            Object object1 = iterator0.next();
            if(((Boolean)l0.invoke(object1)).booleanValue()) {
                object0 = object1;
            }
        }
        return object0;
    }

    public static t map(t t0, l l0) {
        A.checkNotNullParameter(t0, "<this>");
        A.checkNotNullParameter(l0, "transform");
        return new W(t0, l0);
    }

    public static final t mapIndexed(t t0, p p0) {
        A.checkNotNullParameter(t0, "<this>");
        A.checkNotNullParameter(p0, "transform");
        return new U(t0, p0);
    }

    public static final t mapIndexedNotNull(t t0, p p0) {
        A.checkNotNullParameter(t0, "<this>");
        A.checkNotNullParameter(p0, "transform");
        return SequencesKt___SequencesKt.filterNotNull(new U(t0, p0));
    }

    public static final Collection mapIndexedNotNullTo(t t0, Collection collection0, p p0) {
        A.checkNotNullParameter(t0, "<this>");
        A.checkNotNullParameter(collection0, "destination");
        A.checkNotNullParameter(p0, "transform");
        int v = 0;
        for(Object object0: t0) {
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

    public static final Collection mapIndexedTo(t t0, Collection collection0, p p0) {
        A.checkNotNullParameter(t0, "<this>");
        A.checkNotNullParameter(collection0, "destination");
        A.checkNotNullParameter(p0, "transform");
        int v = 0;
        for(Object object0: t0) {
            if(v < 0) {
                h0.throwIndexOverflow();
            }
            collection0.add(p0.invoke(v, object0));
            ++v;
        }
        return collection0;
    }

    public static t mapNotNull(t t0, l l0) {
        A.checkNotNullParameter(t0, "<this>");
        A.checkNotNullParameter(l0, "transform");
        return SequencesKt___SequencesKt.filterNotNull(new W(t0, l0));
    }

    public static final Collection mapNotNullTo(t t0, Collection collection0, l l0) {
        A.checkNotNullParameter(t0, "<this>");
        A.checkNotNullParameter(collection0, "destination");
        A.checkNotNullParameter(l0, "transform");
        for(Object object0: t0) {
            Object object1 = l0.invoke(object0);
            if(object1 != null) {
                collection0.add(object1);
            }
        }
        return collection0;
    }

    public static final Collection mapTo(t t0, Collection collection0, l l0) {
        A.checkNotNullParameter(t0, "<this>");
        A.checkNotNullParameter(collection0, "destination");
        A.checkNotNullParameter(l0, "transform");
        for(Object object0: t0) {
            collection0.add(l0.invoke(object0));
        }
        return collection0;
    }

    public static final Object maxByOrNull(t t0, l l0) {
        Iterator iterator0 = z.r(t0, "<this>", l0, "selector");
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

    public static final Object maxByOrThrow(t t0, l l0) {
        Iterator iterator0 = z.r(t0, "<this>", l0, "selector");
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

    public static final Comparable maxOrNull(t t0) {
        A.checkNotNullParameter(t0, "<this>");
        Iterator iterator0 = t0.iterator();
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

    public static final Double maxOrNull(t t0) {
        A.checkNotNullParameter(t0, "<this>");
        Iterator iterator0 = t0.iterator();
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

    public static final Float maxOrNull(t t0) {
        A.checkNotNullParameter(t0, "<this>");
        Iterator iterator0 = t0.iterator();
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

    public static final double maxOrThrow(t t0) {
        A.checkNotNullParameter(t0, "<this>");
        Iterator iterator0 = t0.iterator();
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

    public static final float maxOrThrow(t t0) {
        A.checkNotNullParameter(t0, "<this>");
        Iterator iterator0 = t0.iterator();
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

    public static final Comparable maxOrThrow(t t0) {
        A.checkNotNullParameter(t0, "<this>");
        Iterator iterator0 = t0.iterator();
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

    public static final Object maxWithOrNull(t t0, Comparator comparator0) {
        A.checkNotNullParameter(t0, "<this>");
        A.checkNotNullParameter(comparator0, "comparator");
        Iterator iterator0 = t0.iterator();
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

    public static final Object maxWithOrThrow(t t0, Comparator comparator0) {
        A.checkNotNullParameter(t0, "<this>");
        A.checkNotNullParameter(comparator0, "comparator");
        Iterator iterator0 = t0.iterator();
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

    public static final Object minByOrNull(t t0, l l0) {
        Iterator iterator0 = z.r(t0, "<this>", l0, "selector");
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

    public static final Object minByOrThrow(t t0, l l0) {
        Iterator iterator0 = z.r(t0, "<this>", l0, "selector");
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

    public static final Comparable minOrNull(t t0) {
        A.checkNotNullParameter(t0, "<this>");
        Iterator iterator0 = t0.iterator();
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

    public static final Double minOrNull(t t0) {
        A.checkNotNullParameter(t0, "<this>");
        Iterator iterator0 = t0.iterator();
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

    public static final Float minOrNull(t t0) {
        A.checkNotNullParameter(t0, "<this>");
        Iterator iterator0 = t0.iterator();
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

    public static final double minOrThrow(t t0) {
        A.checkNotNullParameter(t0, "<this>");
        Iterator iterator0 = t0.iterator();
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

    public static final float minOrThrow(t t0) {
        A.checkNotNullParameter(t0, "<this>");
        Iterator iterator0 = t0.iterator();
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

    public static final Comparable minOrThrow(t t0) {
        A.checkNotNullParameter(t0, "<this>");
        Iterator iterator0 = t0.iterator();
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

    public static final Object minWithOrNull(t t0, Comparator comparator0) {
        A.checkNotNullParameter(t0, "<this>");
        A.checkNotNullParameter(comparator0, "comparator");
        Iterator iterator0 = t0.iterator();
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

    public static final Object minWithOrThrow(t t0, Comparator comparator0) {
        A.checkNotNullParameter(t0, "<this>");
        A.checkNotNullParameter(comparator0, "comparator");
        Iterator iterator0 = t0.iterator();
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

    public static final t minus(t t0, Iterable iterable0) {
        A.checkNotNullParameter(t0, "<this>");
        A.checkNotNullParameter(iterable0, "elements");
        return new I(iterable0, t0);
    }

    public static final t minus(t t0, Object object0) {
        A.checkNotNullParameter(t0, "<this>");
        return new G(t0, object0);
    }

    public static final t minus(t t0, t t1) {
        A.checkNotNullParameter(t0, "<this>");
        A.checkNotNullParameter(t1, "elements");
        return new J(t1, t0);
    }

    public static final t minus(t t0, Object[] arr_object) {
        A.checkNotNullParameter(t0, "<this>");
        A.checkNotNullParameter(arr_object, "elements");
        return arr_object.length == 0 ? t0 : new H(t0, arr_object);
    }

    public static final boolean none(t t0) {
        A.checkNotNullParameter(t0, "<this>");
        return !t0.iterator().hasNext();
    }

    public static final boolean none(t t0, l l0) {
        Iterator iterator0 = z.r(t0, "<this>", l0, "predicate");
        while(iterator0.hasNext()) {
            Object object0 = iterator0.next();
            if(((Boolean)l0.invoke(object0)).booleanValue()) {
                return false;
            }
            if(false) {
                break;
            }
        }
        return true;
    }

    public static final t onEach(t t0, l l0) {
        A.checkNotNullParameter(t0, "<this>");
        A.checkNotNullParameter(l0, "action");
        return SequencesKt___SequencesKt.map(t0, new m0(l0, 3));
    }

    public static final t onEachIndexed(t t0, p p0) {
        A.checkNotNullParameter(t0, "<this>");
        A.checkNotNullParameter(p0, "action");
        return SequencesKt___SequencesKt.mapIndexed(t0, new b(p0, 1));
    }

    public static final Pair partition(t t0, l l0) {
        A.checkNotNullParameter(t0, "<this>");
        A.checkNotNullParameter(l0, "predicate");
        ArrayList arrayList0 = new ArrayList();
        ArrayList arrayList1 = new ArrayList();
        for(Object object0: t0) {
            if(((Boolean)l0.invoke(object0)).booleanValue()) {
                arrayList0.add(object0);
            }
            else {
                arrayList1.add(object0);
            }
        }
        return new Pair(arrayList0, arrayList1);
    }

    public static t plus(t t0, Iterable iterable0) {
        A.checkNotNullParameter(t0, "<this>");
        A.checkNotNullParameter(iterable0, "elements");
        return SequencesKt__SequencesKt.flatten(SequencesKt__SequencesKt.sequenceOf(new t[]{t0, s0.asSequence(iterable0)}));
    }

    public static t plus(t t0, Object object0) {
        A.checkNotNullParameter(t0, "<this>");
        return SequencesKt__SequencesKt.flatten(SequencesKt__SequencesKt.sequenceOf(new t[]{t0, SequencesKt__SequencesKt.sequenceOf(object0)}));
    }

    public static final t plus(t t0, t t1) {
        A.checkNotNullParameter(t0, "<this>");
        A.checkNotNullParameter(t1, "elements");
        return SequencesKt__SequencesKt.flatten(SequencesKt__SequencesKt.sequenceOf(new t[]{t0, t1}));
    }

    public static final t plus(t t0, Object[] arr_object) {
        A.checkNotNullParameter(t0, "<this>");
        A.checkNotNullParameter(arr_object, "elements");
        return SequencesKt___SequencesKt.plus(t0, kotlin.collections.G.asList(arr_object));
    }

    public static final Object reduce(t t0, p p0) {
        A.checkNotNullParameter(t0, "<this>");
        A.checkNotNullParameter(p0, "operation");
        Iterator iterator0 = t0.iterator();
        if(!iterator0.hasNext()) {
            throw new UnsupportedOperationException("Empty sequence can\'t be reduced.");
        }
        Object object0;
        for(object0 = iterator0.next(); iterator0.hasNext(); object0 = p0.invoke(object0, object1)) {
            Object object1 = iterator0.next();
        }
        return object0;
    }

    public static final Object reduceIndexed(t t0, U7.q q0) {
        A.checkNotNullParameter(t0, "<this>");
        A.checkNotNullParameter(q0, "operation");
        Iterator iterator0 = t0.iterator();
        if(!iterator0.hasNext()) {
            throw new UnsupportedOperationException("Empty sequence can\'t be reduced.");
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

    public static final Object reduceIndexedOrNull(t t0, U7.q q0) {
        A.checkNotNullParameter(t0, "<this>");
        A.checkNotNullParameter(q0, "operation");
        Iterator iterator0 = t0.iterator();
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

    public static final Object reduceOrNull(t t0, p p0) {
        A.checkNotNullParameter(t0, "<this>");
        A.checkNotNullParameter(p0, "operation");
        Iterator iterator0 = t0.iterator();
        if(!iterator0.hasNext()) {
            return null;
        }
        Object object0;
        for(object0 = iterator0.next(); iterator0.hasNext(); object0 = p0.invoke(object0, object1)) {
            Object object1 = iterator0.next();
        }
        return object0;
    }

    public static final t requireNoNulls(t t0) {
        A.checkNotNullParameter(t0, "<this>");
        return SequencesKt___SequencesKt.map(t0, new Ac.c(t0, 18));
    }

    public static final t runningFold(t t0, Object object0, p p0) {
        A.checkNotNullParameter(t0, "<this>");
        A.checkNotNullParameter(p0, "operation");
        return x.sequence(new p(object0, t0, p0, null) {
            final Object $initial;
            final p $operation;
            final t $this_runningFold;
            private Object L$0;
            Object L$1;
            Object L$2;
            Object L$3;
            int label;

            {
                this.$initial = object0;
                this.$this_runningFold = t0;
                this.$operation = p0;
                super(2, d0);
            }

            @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final d create(Object object0, d d0) {
                d d1 = new kotlin.sequences.SequencesKt___SequencesKt.runningFold.1(this.$initial, this.$this_runningFold, this.$operation, d0);
                d1.L$0 = object0;
                return d1;
            }

            @Override  // U7.p
            public Object invoke(Object object0, Object object1) {
                return this.invoke(((v)object0), ((d)object1));
            }

            public final Object invoke(v v0, d d0) {
                return ((kotlin.sequences.SequencesKt___SequencesKt.runningFold.1)this.create(v0, d0)).invokeSuspend(L.INSTANCE);
            }

            @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object object0) {
                Iterator iterator0;
                Object object2;
                v v0 = (v)this.L$0;
                Object object1 = kotlin.coroutines.intrinsics.a.getCOROUTINE_SUSPENDED();
                switch(this.label) {
                    case 0: {
                        r.throwOnFailure(object0);
                        this.L$0 = v0;
                        this.label = 1;
                        if(v0.yield(this.$initial, this) == object1) {
                            return object1;
                        }
                        object2 = this.$initial;
                        iterator0 = this.$this_runningFold.iterator();
                        break;
                    }
                    case 1: {
                        r.throwOnFailure(object0);
                        object2 = this.$initial;
                        iterator0 = this.$this_runningFold.iterator();
                        break;
                    }
                    case 2: {
                        iterator0 = (Iterator)this.L$2;
                        Object object3 = this.L$1;
                        r.throwOnFailure(object0);
                        object2 = object3;
                        break;
                    }
                    default: {
                        throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
                    }
                }
                while(iterator0.hasNext()) {
                    Object object4 = iterator0.next();
                    object2 = this.$operation.invoke(object2, object4);
                    this.L$0 = v0;
                    this.L$1 = object2;
                    this.L$2 = iterator0;
                    this.L$3 = null;
                    this.label = 2;
                    if(v0.yield(object2, this) == object1) {
                        return object1;
                    }
                    if(false) {
                        break;
                    }
                }
                return L.INSTANCE;
            }
        });
    }

    public static final t runningFoldIndexed(t t0, Object object0, U7.q q0) {
        A.checkNotNullParameter(t0, "<this>");
        A.checkNotNullParameter(q0, "operation");
        return x.sequence(new p(object0, t0, q0, null) {
            final Object $initial;
            final U7.q $operation;
            final t $this_runningFoldIndexed;
            int I$0;
            private Object L$0;
            Object L$1;
            Object L$2;
            Object L$3;
            int label;

            {
                this.$initial = object0;
                this.$this_runningFoldIndexed = t0;
                this.$operation = q0;
                super(2, d0);
            }

            @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final d create(Object object0, d d0) {
                d d1 = new kotlin.sequences.SequencesKt___SequencesKt.runningFoldIndexed.1(this.$initial, this.$this_runningFoldIndexed, this.$operation, d0);
                d1.L$0 = object0;
                return d1;
            }

            @Override  // U7.p
            public Object invoke(Object object0, Object object1) {
                return this.invoke(((v)object0), ((d)object1));
            }

            public final Object invoke(v v0, d d0) {
                return ((kotlin.sequences.SequencesKt___SequencesKt.runningFoldIndexed.1)this.create(v0, d0)).invokeSuspend(L.INSTANCE);
            }

            @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object object0) {
                int v1;
                Iterator iterator0;
                Object object2;
                v v0 = (v)this.L$0;
                Object object1 = kotlin.coroutines.intrinsics.a.getCOROUTINE_SUSPENDED();
                switch(this.label) {
                    case 0: {
                        r.throwOnFailure(object0);
                        this.L$0 = v0;
                        this.label = 1;
                        if(v0.yield(this.$initial, this) == object1) {
                            return object1;
                        }
                        object2 = this.$initial;
                        iterator0 = this.$this_runningFoldIndexed.iterator();
                        v1 = 0;
                        break;
                    }
                    case 1: {
                        r.throwOnFailure(object0);
                        object2 = this.$initial;
                        iterator0 = this.$this_runningFoldIndexed.iterator();
                        v1 = 0;
                        break;
                    }
                    case 2: {
                        v1 = this.I$0;
                        iterator0 = (Iterator)this.L$2;
                        Object object3 = this.L$1;
                        r.throwOnFailure(object0);
                        object2 = object3;
                        break;
                    }
                    default: {
                        throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
                    }
                }
                while(iterator0.hasNext()) {
                    Object object4 = iterator0.next();
                    U7.q q0 = this.$operation;
                    if(v1 < 0) {
                        h0.throwIndexOverflow();
                    }
                    object2 = q0.invoke(O7.a.boxInt(v1), object2, object4);
                    this.L$0 = v0;
                    this.L$1 = object2;
                    this.L$2 = iterator0;
                    this.L$3 = null;
                    this.I$0 = v1 + 1;
                    this.label = 2;
                    if(v0.yield(object2, this) == object1) {
                        return object1;
                    }
                    ++v1;
                }
                return L.INSTANCE;
            }
        });
    }

    public static final t runningReduce(t t0, p p0) {
        A.checkNotNullParameter(t0, "<this>");
        A.checkNotNullParameter(p0, "operation");
        return x.sequence(new p(t0, p0, null) {
            final p $operation;
            final t $this_runningReduce;
            private Object L$0;
            Object L$1;
            Object L$2;
            int label;

            {
                this.$this_runningReduce = t0;
                this.$operation = p0;
                super(2, d0);
            }

            @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final d create(Object object0, d d0) {
                d d1 = new kotlin.sequences.SequencesKt___SequencesKt.runningReduce.1(this.$this_runningReduce, this.$operation, d0);
                d1.L$0 = object0;
                return d1;
            }

            @Override  // U7.p
            public Object invoke(Object object0, Object object1) {
                return this.invoke(((v)object0), ((d)object1));
            }

            public final Object invoke(v v0, d d0) {
                return ((kotlin.sequences.SequencesKt___SequencesKt.runningReduce.1)this.create(v0, d0)).invokeSuspend(L.INSTANCE);
            }

            @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object object0) {
                Iterator iterator1;
                Object object2;
                v v0 = (v)this.L$0;
                Object object1 = kotlin.coroutines.intrinsics.a.getCOROUTINE_SUSPENDED();
            alab1:
                switch(this.label) {
                    case 0: {
                        r.throwOnFailure(object0);
                        Iterator iterator0 = this.$this_runningReduce.iterator();
                        if(iterator0.hasNext()) {
                            object2 = iterator0.next();
                            this.L$0 = v0;
                            this.L$1 = iterator0;
                            this.L$2 = object2;
                            this.label = 1;
                            if(v0.yield(object2, this) == object1) {
                                return object1;
                            }
                            iterator1 = iterator0;
                            goto label_19;
                        }
                        break;
                    }
                    case 1: 
                    case 2: {
                        object2 = this.L$2;
                        iterator1 = (Iterator)this.L$1;
                        r.throwOnFailure(object0);
                        while(true) {
                        label_19:
                            if(!iterator1.hasNext()) {
                                break alab1;
                            }
                            Object object3 = iterator1.next();
                            object2 = this.$operation.invoke(object2, object3);
                            this.L$0 = v0;
                            this.L$1 = iterator1;
                            this.L$2 = object2;
                            this.label = 2;
                            if(v0.yield(object2, this) == object1) {
                                return object1;
                            }
                            if(false) {
                                break alab1;
                            }
                        }
                    }
                    default: {
                        throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
                    }
                }
                return L.INSTANCE;
            }
        });
    }

    public static final t runningReduceIndexed(t t0, U7.q q0) {
        A.checkNotNullParameter(t0, "<this>");
        A.checkNotNullParameter(q0, "operation");
        return x.sequence(new p(t0, q0, null) {
            final U7.q $operation;
            final t $this_runningReduceIndexed;
            int I$0;
            private Object L$0;
            Object L$1;
            Object L$2;
            int label;

            {
                this.$this_runningReduceIndexed = t0;
                this.$operation = q0;
                super(2, d0);
            }

            @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final d create(Object object0, d d0) {
                d d1 = new kotlin.sequences.SequencesKt___SequencesKt.runningReduceIndexed.1(this.$this_runningReduceIndexed, this.$operation, d0);
                d1.L$0 = object0;
                return d1;
            }

            @Override  // U7.p
            public Object invoke(Object object0, Object object1) {
                return this.invoke(((v)object0), ((d)object1));
            }

            public final Object invoke(v v0, d d0) {
                return ((kotlin.sequences.SequencesKt___SequencesKt.runningReduceIndexed.1)this.create(v0, d0)).invokeSuspend(L.INSTANCE);
            }

            @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object object0) {
                Object object2;
                Iterator iterator0;
                v v0 = (v)this.L$0;
                Object object1 = kotlin.coroutines.intrinsics.a.getCOROUTINE_SUSPENDED();
                int v1 = 1;
            alab1:
                switch(this.label) {
                    case 0: {
                        r.throwOnFailure(object0);
                        iterator0 = this.$this_runningReduceIndexed.iterator();
                        if(iterator0.hasNext()) {
                            object2 = iterator0.next();
                            this.L$0 = v0;
                            this.L$1 = iterator0;
                            this.L$2 = object2;
                            this.label = 1;
                            if(v0.yield(object2, this) == object1) {
                                return object1;
                            }
                            goto label_25;
                        }
                        break;
                    }
                    case 1: {
                        object2 = this.L$2;
                        iterator0 = (Iterator)this.L$1;
                        r.throwOnFailure(object0);
                        goto label_25;
                    }
                    case 2: {
                        int v2 = this.I$0;
                        Object object3 = this.L$2;
                        iterator0 = (Iterator)this.L$1;
                        r.throwOnFailure(object0);
                        v1 = v2;
                        object2 = object3;
                        while(true) {
                        label_25:
                            if(!iterator0.hasNext()) {
                                break alab1;
                            }
                            U7.q q0 = this.$operation;
                            if(v1 < 0) {
                                h0.throwIndexOverflow();
                            }
                            Object object4 = iterator0.next();
                            Object object5 = q0.invoke(O7.a.boxInt(v1), object2, object4);
                            this.L$0 = v0;
                            this.L$1 = iterator0;
                            this.L$2 = object5;
                            this.I$0 = v1 + 1;
                            this.label = 2;
                            if(v0.yield(object5, this) == object1) {
                                return object1;
                            }
                            object2 = object5;
                            ++v1;
                        }
                    }
                    default: {
                        throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
                    }
                }
                return L.INSTANCE;
            }
        });
    }

    public static final t scan(t t0, Object object0, p p0) {
        A.checkNotNullParameter(t0, "<this>");
        A.checkNotNullParameter(p0, "operation");
        return SequencesKt___SequencesKt.runningFold(t0, object0, p0);
    }

    public static final t scanIndexed(t t0, Object object0, U7.q q0) {
        A.checkNotNullParameter(t0, "<this>");
        A.checkNotNullParameter(q0, "operation");
        return SequencesKt___SequencesKt.runningFoldIndexed(t0, object0, q0);
    }

    public static final Object single(t t0) {
        A.checkNotNullParameter(t0, "<this>");
        Iterator iterator0 = t0.iterator();
        if(!iterator0.hasNext()) {
            throw new NoSuchElementException("Sequence is empty.");
        }
        Object object0 = iterator0.next();
        if(iterator0.hasNext()) {
            throw new IllegalArgumentException("Sequence has more than one element.");
        }
        return object0;
    }

    public static final Object single(t t0, l l0) {
        Object object0 = null;
        boolean z = false;
        Iterator iterator0 = z.r(t0, "<this>", l0, "predicate");
        while(iterator0.hasNext()) {
            Object object1 = iterator0.next();
            if(((Boolean)l0.invoke(object1)).booleanValue()) {
                if(z) {
                    throw new IllegalArgumentException("Sequence contains more than one matching element.");
                }
                z = true;
                object0 = object1;
            }
        }
        if(!z) {
            throw new NoSuchElementException("Sequence contains no element matching the predicate.");
        }
        return object0;
    }

    public static final Object singleOrNull(t t0) {
        A.checkNotNullParameter(t0, "<this>");
        Iterator iterator0 = t0.iterator();
        if(!iterator0.hasNext()) {
            return null;
        }
        Object object0 = iterator0.next();
        return iterator0.hasNext() ? null : object0;
    }

    public static final Object singleOrNull(t t0, l l0) {
        boolean z = false;
        Object object0 = null;
        Iterator iterator0 = z.r(t0, "<this>", l0, "predicate");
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

    public static final t sorted(t t0) {
        A.checkNotNullParameter(t0, "<this>");
        return new K(t0);
    }

    public static final t sortedBy(t t0, l l0) {
        A.checkNotNullParameter(t0, "<this>");
        A.checkNotNullParameter(l0, "selector");
        return SequencesKt___SequencesKt.sortedWith(t0, new M7.c(l0));
    }

    public static final t sortedByDescending(t t0, l l0) {
        A.checkNotNullParameter(t0, "<this>");
        A.checkNotNullParameter(l0, "selector");
        return SequencesKt___SequencesKt.sortedWith(t0, new M7.d(l0));
    }

    public static final t sortedDescending(t t0) {
        A.checkNotNullParameter(t0, "<this>");
        return SequencesKt___SequencesKt.sortedWith(t0, M7.e.reverseOrder());
    }

    public static t sortedWith(t t0, Comparator comparator0) {
        A.checkNotNullParameter(t0, "<this>");
        A.checkNotNullParameter(comparator0, "comparator");
        return new kotlin.sequences.L(t0, comparator0);
    }

    @kotlin.f
    public static final int sumBy(t t0, l l0) {
        int v = 0;
        Iterator iterator0 = z.r(t0, "<this>", l0, "selector");
        while(iterator0.hasNext()) {
            Object object0 = iterator0.next();
            v += ((Number)l0.invoke(object0)).intValue();
        }
        return v;
    }

    @kotlin.f
    public static final double sumByDouble(t t0, l l0) {
        double f = 0.0;
        Iterator iterator0 = z.r(t0, "<this>", l0, "selector");
        while(iterator0.hasNext()) {
            Object object0 = iterator0.next();
            f += ((Number)l0.invoke(object0)).doubleValue();
        }
        return f;
    }

    public static final int sumOfByte(t t0) {
        A.checkNotNullParameter(t0, "<this>");
        int v = 0;
        for(Object object0: t0) {
            v += ((Number)object0).byteValue();
        }
        return v;
    }

    public static final double sumOfDouble(t t0) {
        A.checkNotNullParameter(t0, "<this>");
        double f = 0.0;
        for(Object object0: t0) {
            f += ((Number)object0).doubleValue();
        }
        return f;
    }

    public static final float sumOfFloat(t t0) {
        A.checkNotNullParameter(t0, "<this>");
        float f = 0.0f;
        for(Object object0: t0) {
            f += ((Number)object0).floatValue();
        }
        return f;
    }

    public static final int sumOfInt(t t0) {
        A.checkNotNullParameter(t0, "<this>");
        int v = 0;
        for(Object object0: t0) {
            v += ((Number)object0).intValue();
        }
        return v;
    }

    public static final long sumOfLong(t t0) {
        A.checkNotNullParameter(t0, "<this>");
        long v = 0L;
        for(Object object0: t0) {
            v += ((Number)object0).longValue();
        }
        return v;
    }

    public static final int sumOfShort(t t0) {
        A.checkNotNullParameter(t0, "<this>");
        int v = 0;
        for(Object object0: t0) {
            v += ((Number)object0).shortValue();
        }
        return v;
    }

    public static final t take(t t0, int v) {
        A.checkNotNullParameter(t0, "<this>");
        if(v < 0) {
            throw new IllegalArgumentException(("Requested element count " + v + " is less than zero.").toString());
        }
        if(v == 0) {
            return SequencesKt__SequencesKt.emptySequence();
        }
        return t0 instanceof f ? ((f)t0).take(v) : new P(t0, v);
    }

    public static t takeWhile(t t0, l l0) {
        A.checkNotNullParameter(t0, "<this>");
        A.checkNotNullParameter(l0, "predicate");
        return new S(t0, l0);
    }

    public static final Collection toCollection(t t0, Collection collection0) {
        A.checkNotNullParameter(t0, "<this>");
        A.checkNotNullParameter(collection0, "destination");
        for(Object object0: t0) {
            collection0.add(object0);
        }
        return collection0;
    }

    public static final HashSet toHashSet(t t0) {
        A.checkNotNullParameter(t0, "<this>");
        return (HashSet)SequencesKt___SequencesKt.toCollection(t0, new HashSet());
    }

    public static List toList(t t0) {
        A.checkNotNullParameter(t0, "<this>");
        Iterator iterator0 = t0.iterator();
        if(!iterator0.hasNext()) {
            return h0.emptyList();
        }
        Object object0 = iterator0.next();
        if(!iterator0.hasNext()) {
            return f0.listOf(object0);
        }
        List list0 = new ArrayList();
        ((ArrayList)list0).add(object0);
        while(iterator0.hasNext()) {
            Object object1 = iterator0.next();
            ((ArrayList)list0).add(object1);
        }
        return list0;
    }

    public static List toMutableList(t t0) {
        A.checkNotNullParameter(t0, "<this>");
        return (List)SequencesKt___SequencesKt.toCollection(t0, new ArrayList());
    }

    public static final Set toMutableSet(t t0) {
        A.checkNotNullParameter(t0, "<this>");
        Set set0 = new LinkedHashSet();
        for(Object object0: t0) {
            ((AbstractCollection)set0).add(object0);
        }
        return set0;
    }

    public static final Set toSet(t t0) {
        A.checkNotNullParameter(t0, "<this>");
        Iterator iterator0 = t0.iterator();
        if(!iterator0.hasNext()) {
            return T0.emptySet();
        }
        Object object0 = iterator0.next();
        if(!iterator0.hasNext()) {
            return S0.setOf(object0);
        }
        Set set0 = new LinkedHashSet();
        ((AbstractCollection)set0).add(object0);
        while(iterator0.hasNext()) {
            Object object1 = iterator0.next();
            ((AbstractCollection)set0).add(object1);
        }
        return set0;
    }

    public static t windowed(t t0, int v, int v1, boolean z) {
        A.checkNotNullParameter(t0, "<this>");
        return SlidingWindowKt.windowedSequence(t0, v, v1, z, false);
    }

    public static final t windowed(t t0, int v, int v1, boolean z, l l0) {
        A.checkNotNullParameter(t0, "<this>");
        A.checkNotNullParameter(l0, "transform");
        return SequencesKt___SequencesKt.map(SlidingWindowKt.windowedSequence(t0, v, v1, z, true), l0);
    }

    public static t windowed$default(t t0, int v, int v1, boolean z, int v2, Object object0) {
        if((v2 & 2) != 0) {
            v1 = 1;
        }
        if((v2 & 4) != 0) {
            z = false;
        }
        return SequencesKt___SequencesKt.windowed(t0, v, v1, z);
    }

    public static t windowed$default(t t0, int v, int v1, boolean z, l l0, int v2, Object object0) {
        if((v2 & 2) != 0) {
            v1 = 1;
        }
        if((v2 & 4) != 0) {
            z = false;
        }
        return SequencesKt___SequencesKt.windowed(t0, v, v1, z, l0);
    }

    public static final t withIndex(t t0) {
        A.checkNotNullParameter(t0, "<this>");
        return new q(t0);
    }

    public static final t zip(t t0, t t1) {
        A.checkNotNullParameter(t0, "<this>");
        A.checkNotNullParameter(t1, "other");
        return new s(t0, t1, new Ca.b(21));
    }

    public static final t zip(t t0, t t1, p p0) {
        A.checkNotNullParameter(t0, "<this>");
        A.checkNotNullParameter(t1, "other");
        A.checkNotNullParameter(p0, "transform");
        return new s(t0, t1, p0);
    }

    public static final t zipWithNext(t t0) {
        A.checkNotNullParameter(t0, "<this>");
        return SequencesKt___SequencesKt.zipWithNext(t0, new Ca.b(22));
    }

    public static final t zipWithNext(t t0, p p0) {
        A.checkNotNullParameter(t0, "<this>");
        A.checkNotNullParameter(p0, "transform");
        return x.sequence(new p(t0, p0, null) {
            final t $this_zipWithNext;
            final p $transform;
            private Object L$0;
            Object L$1;
            Object L$2;
            Object L$3;
            int label;

            {
                this.$this_zipWithNext = t0;
                this.$transform = p0;
                super(2, d0);
            }

            @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final d create(Object object0, d d0) {
                d d1 = new kotlin.sequences.SequencesKt___SequencesKt.zipWithNext.2(this.$this_zipWithNext, this.$transform, d0);
                d1.L$0 = object0;
                return d1;
            }

            @Override  // U7.p
            public Object invoke(Object object0, Object object1) {
                return this.invoke(((v)object0), ((d)object1));
            }

            public final Object invoke(v v0, d d0) {
                return ((kotlin.sequences.SequencesKt___SequencesKt.zipWithNext.2)this.create(v0, d0)).invokeSuspend(L.INSTANCE);
            }

            @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object object0) {
                Iterator iterator1;
                Object object2;
                v v0 = (v)this.L$0;
                Object object1 = kotlin.coroutines.intrinsics.a.getCOROUTINE_SUSPENDED();
                switch(this.label) {
                    case 0: {
                        r.throwOnFailure(object0);
                        Iterator iterator0 = this.$this_zipWithNext.iterator();
                        if(!iterator0.hasNext()) {
                            return L.INSTANCE;
                        }
                        object2 = iterator0.next();
                        iterator1 = iterator0;
                        break;
                    }
                    case 1: {
                        object2 = this.L$3;
                        iterator1 = (Iterator)this.L$1;
                        r.throwOnFailure(object0);
                        break;
                    }
                    default: {
                        throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
                    }
                }
                while(iterator1.hasNext()) {
                    Object object3 = iterator1.next();
                    Object object4 = this.$transform.invoke(object2, object3);
                    this.L$0 = v0;
                    this.L$1 = iterator1;
                    this.L$2 = null;
                    this.L$3 = object3;
                    this.label = 1;
                    if(v0.yield(object4, this) == object1) {
                        return object1;
                    }
                    object2 = object3;
                }
                return L.INSTANCE;
            }
        });
    }
}

