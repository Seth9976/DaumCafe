package com.google.common.collect;

import com.google.common.base.j0;
import com.google.common.base.k0;
import com.google.common.base.m0;
import java.util.Arrays;
import java.util.Collection;
import java.util.Collections;
import java.util.Comparator;
import java.util.EnumSet;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Map;
import java.util.NavigableSet;
import java.util.Set;
import java.util.SortedSet;
import java.util.TreeSet;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.CopyOnWriteArraySet;

public abstract class m6 {
    public static boolean a(Set set0, Object object0) {
        if(set0 == object0) {
            return true;
        }
        if(object0 instanceof Set) {
            Set set1 = (Set)object0;
            try {
                return set0.size() != set1.size() || !set0.containsAll(set1) ? false : true;
            }
            catch(NullPointerException | ClassCastException unused_ex) {
            }
        }
        return false;
    }

    public static int b(Set set0) {
        int v = 0;
        for(Object object0: set0) {
            v += (object0 == null ? 0 : object0.hashCode());
        }
        return v;
    }

    public static boolean c(Set set0, Collection collection0) {
        j0.checkNotNull(collection0);
        if(collection0 instanceof j5) {
            collection0 = ((j5)collection0).elementSet();
        }
        return !(collection0 instanceof Set) || collection0.size() <= set0.size() ? m6.d(set0, collection0.iterator()) : S2.removeAll(set0.iterator(), collection0);
    }

    public static Set cartesianProduct(List list0) {
        R1 r10 = new R1(list0.size());  // 初始化器: Lcom/google/common/collect/N1;-><init>(I)V
        for(Object object0: list0) {
            ImmutableSet immutableSet0 = ImmutableSet.copyOf(((Set)object0));
            if(immutableSet0.isEmpty()) {
                return ImmutableSet.of();
            }
            r10.add(immutableSet0);
        }
        ImmutableList immutableList0 = r10.build();
        return new d6(immutableList0, new CartesianList(new Sets.CartesianSet.1(immutableList0)));
    }

    @SafeVarargs
    public static Set cartesianProduct(Set[] arr_set) {
        return m6.cartesianProduct(Arrays.asList(arr_set));
    }

    public static Set combinations(Set set0, int v) {
        ImmutableMap immutableMap0 = T4.e(set0);
        V6.f(v, "size");
        j0.checkArgument(v <= immutableMap0.size(), "size (%s) must be <= set.size() (%s)", v, immutableMap0.size());
        if(v == 0) {
            return ImmutableSet.of(ImmutableSet.of());
        }
        return v == immutableMap0.size() ? ImmutableSet.of(immutableMap0.keySet()) : new c6(immutableMap0, v);
    }

    public static EnumSet complementOf(Collection collection0) {
        if(collection0 instanceof EnumSet) {
            return EnumSet.complementOf(((EnumSet)collection0));
        }
        j0.checkArgument(!collection0.isEmpty(), "collection is empty; use the other version of this method");
        Object object0 = collection0.iterator().next();
        EnumSet enumSet0 = EnumSet.allOf(((Enum)object0).getDeclaringClass());
        enumSet0.removeAll(collection0);
        return enumSet0;
    }

    public static EnumSet complementOf(Collection collection0, Class class0) {
        j0.checkNotNull(collection0);
        if(collection0 instanceof EnumSet) {
            return EnumSet.complementOf(((EnumSet)collection0));
        }
        EnumSet enumSet0 = EnumSet.allOf(class0);
        enumSet0.removeAll(collection0);
        return enumSet0;
    }

    public static boolean d(Set set0, Iterator iterator0) {
        boolean z;
        for(z = false; iterator0.hasNext(); z |= set0.remove(object0)) {
            Object object0 = iterator0.next();
        }
        return z;
    }

    public static j6 difference(Set set0, Set set1) {
        j0.checkNotNull(set0, "set1");
        j0.checkNotNull(set1, "set2");
        return new X5(set0, set1);
    }

    public static NavigableSet filter(NavigableSet navigableSet0, k0 k00) {
        if(navigableSet0 instanceof f6) {
            k0 k01 = m0.and(((f6)navigableSet0).c, k00);
            return new e6(((NavigableSet)((f6)navigableSet0).b), k01);  // 初始化器: Lcom/google/common/collect/h0;-><init>(Ljava/util/Collection;Lcom/google/common/base/k0;)V
        }
        return new e6(((NavigableSet)j0.checkNotNull(navigableSet0)), ((k0)j0.checkNotNull(k00)));  // 初始化器: Lcom/google/common/collect/h0;-><init>(Ljava/util/Collection;Lcom/google/common/base/k0;)V
    }

    public static Set filter(Set set0, k0 k00) {
        if(set0 instanceof SortedSet) {
            return m6.filter(((SortedSet)set0), k00);
        }
        if(set0 instanceof f6) {
            k0 k01 = m0.and(((f6)set0).c, k00);
            return new f6(((Set)((f6)set0).b), k01);  // 初始化器: Lcom/google/common/collect/h0;-><init>(Ljava/util/Collection;Lcom/google/common/base/k0;)V
        }
        return new f6(((Set)j0.checkNotNull(set0)), ((k0)j0.checkNotNull(k00)));  // 初始化器: Lcom/google/common/collect/h0;-><init>(Ljava/util/Collection;Lcom/google/common/base/k0;)V
    }

    public static SortedSet filter(SortedSet sortedSet0, k0 k00) {
        if(sortedSet0 instanceof f6) {
            k0 k01 = m0.and(((f6)sortedSet0).c, k00);
            return new g6(((SortedSet)((f6)sortedSet0).b), k01);  // 初始化器: Lcom/google/common/collect/h0;-><init>(Ljava/util/Collection;Lcom/google/common/base/k0;)V
        }
        return new g6(((SortedSet)j0.checkNotNull(sortedSet0)), ((k0)j0.checkNotNull(k00)));  // 初始化器: Lcom/google/common/collect/h0;-><init>(Ljava/util/Collection;Lcom/google/common/base/k0;)V
    }

    public static ImmutableSet immutableEnumSet(Enum enum0, Enum[] arr_enum) {
        return ImmutableEnumSet.asImmutable(EnumSet.of(enum0, arr_enum));
    }

    public static ImmutableSet immutableEnumSet(Iterable iterable0) {
        if(iterable0 instanceof ImmutableEnumSet) {
            return (ImmutableEnumSet)iterable0;
        }
        if(iterable0 instanceof Collection) {
            return ((Collection)iterable0).isEmpty() ? ImmutableSet.of() : ImmutableEnumSet.asImmutable(EnumSet.copyOf(((Collection)iterable0)));
        }
        Iterator iterator0 = iterable0.iterator();
        if(iterator0.hasNext()) {
            Object object0 = iterator0.next();
            EnumSet enumSet0 = EnumSet.of(((Enum)object0));
            S2.addAll(enumSet0, iterator0);
            return ImmutableEnumSet.asImmutable(enumSet0);
        }
        return ImmutableSet.of();
    }

    public static j6 intersection(Set set0, Set set1) {
        j0.checkNotNull(set0, "set1");
        j0.checkNotNull(set1, "set2");
        return new W5(set0, set1);
    }

    public static Set newConcurrentHashSet() {
        return Collections.newSetFromMap(new ConcurrentHashMap());
    }

    public static Set newConcurrentHashSet(Iterable iterable0) {
        Set set0 = m6.newConcurrentHashSet();
        D2.addAll(set0, iterable0);
        return set0;
    }

    public static CopyOnWriteArraySet newCopyOnWriteArraySet() {
        return new CopyOnWriteArraySet();
    }

    // 去混淆评级： 低(20)
    public static CopyOnWriteArraySet newCopyOnWriteArraySet(Iterable iterable0) {
        return iterable0 instanceof Collection ? new CopyOnWriteArraySet(((Collection)iterable0)) : new CopyOnWriteArraySet(p3.newArrayList(iterable0));
    }

    public static EnumSet newEnumSet(Iterable iterable0, Class class0) {
        EnumSet enumSet0 = EnumSet.noneOf(class0);
        D2.addAll(enumSet0, iterable0);
        return enumSet0;
    }

    public static HashSet newHashSet() {
        return new HashSet();
    }

    // 去混淆评级： 低(20)
    public static HashSet newHashSet(Iterable iterable0) {
        return iterable0 instanceof Collection ? new HashSet(((Collection)iterable0)) : m6.newHashSet(iterable0.iterator());
    }

    public static HashSet newHashSet(Iterator iterator0) {
        HashSet hashSet0 = m6.newHashSet();
        S2.addAll(hashSet0, iterator0);
        return hashSet0;
    }

    public static HashSet newHashSet(Object[] arr_object) {
        HashSet hashSet0 = m6.newHashSetWithExpectedSize(arr_object.length);
        Collections.addAll(hashSet0, arr_object);
        return hashSet0;
    }

    public static HashSet newHashSetWithExpectedSize(int v) {
        return new HashSet(T4.c(v));
    }

    public static Set newIdentityHashSet() {
        return Collections.newSetFromMap(T4.newIdentityHashMap());
    }

    public static LinkedHashSet newLinkedHashSet() {
        return new LinkedHashSet();
    }

    public static LinkedHashSet newLinkedHashSet(Iterable iterable0) {
        if(iterable0 instanceof Collection) {
            return new LinkedHashSet(((Collection)iterable0));
        }
        LinkedHashSet linkedHashSet0 = m6.newLinkedHashSet();
        D2.addAll(linkedHashSet0, iterable0);
        return linkedHashSet0;
    }

    public static LinkedHashSet newLinkedHashSetWithExpectedSize(int v) {
        return new LinkedHashSet(T4.c(v));
    }

    @Deprecated
    public static Set newSetFromMap(Map map0) {
        return Collections.newSetFromMap(map0);
    }

    public static TreeSet newTreeSet() {
        return new TreeSet();
    }

    public static TreeSet newTreeSet(Iterable iterable0) {
        TreeSet treeSet0 = m6.newTreeSet();
        D2.addAll(treeSet0, iterable0);
        return treeSet0;
    }

    public static TreeSet newTreeSet(Comparator comparator0) {
        return new TreeSet(((Comparator)j0.checkNotNull(comparator0)));
    }

    public static Set powerSet(Set set0) {
        return new i6(set0);
    }

    public static NavigableSet subSet(NavigableSet navigableSet0, Range range0) {
        boolean z = false;
        if(navigableSet0.comparator() != null && navigableSet0.comparator() != H5.natural() && range0.hasLowerBound() && range0.hasUpperBound()) {
            j0.checkArgument(navigableSet0.comparator().compare(range0.lowerEndpoint(), range0.upperEndpoint()) <= 0, "set is using a custom comparator which is inconsistent with the natural ordering.");
        }
        if(range0.hasLowerBound() && range0.hasUpperBound()) {
            Comparable comparable0 = range0.lowerEndpoint();
            boolean z1 = range0.lowerBoundType() == BoundType.CLOSED;
            Comparable comparable1 = range0.upperEndpoint();
            if(range0.upperBoundType() == BoundType.CLOSED) {
                z = true;
            }
            return navigableSet0.subSet(comparable0, z1, comparable1, z);
        }
        if(range0.hasLowerBound()) {
            Comparable comparable2 = range0.lowerEndpoint();
            if(range0.lowerBoundType() == BoundType.CLOSED) {
                z = true;
            }
            return navigableSet0.tailSet(comparable2, z);
        }
        if(range0.hasUpperBound()) {
            Comparable comparable3 = range0.upperEndpoint();
            if(range0.upperBoundType() == BoundType.CLOSED) {
                z = true;
            }
            return navigableSet0.headSet(comparable3, z);
        }
        return (NavigableSet)j0.checkNotNull(navigableSet0);
    }

    public static j6 symmetricDifference(Set set0, Set set1) {
        j0.checkNotNull(set0, "set1");
        j0.checkNotNull(set1, "set2");
        return new Z5(set0, set1);
    }

    public static NavigableSet synchronizedNavigableSet(NavigableSet navigableSet0) {
        return new Synchronized.SynchronizedNavigableSet(navigableSet0, null);
    }

    public static j6 union(Set set0, Set set1) {
        j0.checkNotNull(set0, "set1");
        j0.checkNotNull(set1, "set2");
        return new V5(set0, set1);
    }

    public static NavigableSet unmodifiableNavigableSet(NavigableSet navigableSet0) {
        return !(navigableSet0 instanceof ImmutableCollection) && !(navigableSet0 instanceof Sets.UnmodifiableNavigableSet) ? new Sets.UnmodifiableNavigableSet(navigableSet0) : navigableSet0;
    }
}

