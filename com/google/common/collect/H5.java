package com.google.common.collect;

import com.google.common.base.E0;
import com.google.common.base.Q;
import com.google.common.base.j0;
import com.google.common.base.k0;
import com.google.common.base.m0;
import java.util.Collection;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import java.util.Map.Entry;
import java.util.Map;
import java.util.Set;
import java.util.SortedSet;

public abstract class h5 {
    public static Collection a(Collection collection0) {
        if(collection0 instanceof SortedSet) {
            return Collections.unmodifiableSortedSet(((SortedSet)collection0));
        }
        if(collection0 instanceof Set) {
            return Collections.unmodifiableSet(((Set)collection0));
        }
        return collection0 instanceof List ? Collections.unmodifiableList(((List)collection0)) : Collections.unmodifiableCollection(collection0);
    }

    public static Map asMap(U4 u40) {
        return u40.asMap();
    }

    public static Map asMap(U5 u50) {
        return u50.asMap();
    }

    public static Map asMap(h3 h30) {
        return h30.asMap();
    }

    public static Map asMap(w6 w60) {
        return w60.asMap();
    }

    public static U4 filterEntries(U4 u40, k0 k00) {
        j0.checkNotNull(k00);
        if(u40 instanceof U5) {
            return h5.filterEntries(((U5)u40), k00);
        }
        if(u40 instanceof f1) {
            k0 k01 = m0.and(((f1)u40).entryPredicate(), k00);
            return new W0(((f1)u40).unfiltered(), k01);
        }
        return new W0(((U4)j0.checkNotNull(u40)), k00);
    }

    public static U5 filterEntries(U5 u50, k0 k00) {
        j0.checkNotNull(k00);
        if(u50 instanceof h1) {
            k0 k01 = m0.and(((h1)u50).entryPredicate(), k00);
            return new X0(((h1)u50).unfiltered(), k01);  // 初始化器: Lcom/google/common/collect/W0;-><init>(Lcom/google/common/collect/U4;Lcom/google/common/base/k0;)V
        }
        return new X0(((U5)j0.checkNotNull(u50)), k00);  // 初始化器: Lcom/google/common/collect/W0;-><init>(Lcom/google/common/collect/U4;Lcom/google/common/base/k0;)V
    }

    public static U4 filterKeys(U4 u40, k0 k00) {
        if(u40 instanceof U5) {
            return h5.filterKeys(((U5)u40), k00);
        }
        if(u40 instanceof h3) {
            return h5.filterKeys(((h3)u40), k00);
        }
        if(u40 instanceof c1) {
            k0 k01 = m0.and(((c1)u40).c, k00);
            return new c1(((c1)u40).b, k01);
        }
        if(u40 instanceof f1) {
            k0 k02 = m0.compose(k00, Maps.EntryFunction.KEY);
            k0 k03 = m0.and(((f1)u40).entryPredicate(), k02);
            return new W0(((f1)u40).unfiltered(), k03);
        }
        return new c1(u40, k00);
    }

    public static U5 filterKeys(U5 u50, k0 k00) {
        if(u50 instanceof e1) {
            return new e1(((e1)u50).unfiltered(), m0.and(((e1)u50).c, k00));  // 初始化器: Lcom/google/common/collect/c1;-><init>(Lcom/google/common/collect/U4;Lcom/google/common/base/k0;)V
        }
        if(u50 instanceof h1) {
            k0 k01 = m0.compose(k00, Maps.EntryFunction.KEY);
            k0 k02 = m0.and(((h1)u50).entryPredicate(), k01);
            return new X0(((h1)u50).unfiltered(), k02);  // 初始化器: Lcom/google/common/collect/W0;-><init>(Lcom/google/common/collect/U4;Lcom/google/common/base/k0;)V
        }
        return new e1(u50, k00);  // 初始化器: Lcom/google/common/collect/c1;-><init>(Lcom/google/common/collect/U4;Lcom/google/common/base/k0;)V
    }

    // 去混淆评级： 低(20)
    public static h3 filterKeys(h3 h30, k0 k00) {
        return h30 instanceof Y0 ? new Y0(((Y0)h30).unfiltered(), m0.and(((Y0)h30).c, k00)) : new Y0(h30, k00);  // 初始化器: Lcom/google/common/collect/c1;-><init>(Lcom/google/common/collect/U4;Lcom/google/common/base/k0;)V / 初始化器: Lcom/google/common/collect/c1;-><init>(Lcom/google/common/collect/U4;Lcom/google/common/base/k0;)V
    }

    public static U4 filterValues(U4 u40, k0 k00) {
        return h5.filterEntries(u40, m0.compose(k00, Maps.EntryFunction.VALUE));
    }

    public static U5 filterValues(U5 u50, k0 k00) {
        return h5.filterEntries(u50, m0.compose(k00, Maps.EntryFunction.VALUE));
    }

    public static U5 forMap(Map map0) {
        return new Multimaps.MapMultimap(map0);
    }

    public static ImmutableListMultimap index(Iterable iterable0, Q q0) {
        return h5.index(iterable0.iterator(), q0);
    }

    public static ImmutableListMultimap index(Iterator iterator0, Q q0) {
        j0.checkNotNull(q0);
        S1 s10 = ImmutableListMultimap.builder();
        while(iterator0.hasNext()) {
            Object object0 = iterator0.next();
            j0.checkNotNull(object0, iterator0);
            s10.put(q0.apply(object0), object0);
        }
        return s10.build();
    }

    public static U4 invertFrom(U4 u40, U4 u41) {
        j0.checkNotNull(u41);
        for(Object object0: u40.entries()) {
            u41.put(((Map.Entry)object0).getValue(), ((Map.Entry)object0).getKey());
        }
        return u41;
    }

    public static h3 newListMultimap(Map map0, E0 e00) {
        return new Multimaps.CustomListMultimap(map0, e00);
    }

    public static U4 newMultimap(Map map0, E0 e00) {
        return new Multimaps.CustomMultimap(map0, e00);
    }

    public static U5 newSetMultimap(Map map0, E0 e00) {
        return new Multimaps.CustomSetMultimap(map0, e00);
    }

    public static w6 newSortedSetMultimap(Map map0, E0 e00) {
        return new Multimaps.CustomSortedSetMultimap(map0, e00);
    }

    public static h3 synchronizedListMultimap(h3 h30) {
        return !(h30 instanceof Synchronized.SynchronizedListMultimap) && !(h30 instanceof e0) ? new Synchronized.SynchronizedListMultimap(h30, null) : h30;
    }

    public static U4 synchronizedMultimap(U4 u40) {
        return !(u40 instanceof Synchronized.SynchronizedMultimap) && !(u40 instanceof e0) ? new Synchronized.SynchronizedMultimap(u40, null) : u40;
    }

    public static U5 synchronizedSetMultimap(U5 u50) {
        return !(u50 instanceof Synchronized.SynchronizedSetMultimap) && !(u50 instanceof e0) ? new Synchronized.SynchronizedSetMultimap(u50, null) : u50;
    }

    public static w6 synchronizedSortedSetMultimap(w6 w60) {
        return !(w60 instanceof Synchronized.SynchronizedSortedSetMultimap) ? new Synchronized.SynchronizedSortedSetMultimap(w60, null) : w60;
    }

    public static U4 transformEntries(U4 u40, p4 p40) {
        return new f5(u40, p40);
    }

    public static h3 transformEntries(h3 h30, p4 p40) {
        return new d5(h30, p40);  // 初始化器: Lcom/google/common/collect/f5;-><init>(Lcom/google/common/collect/U4;Lcom/google/common/collect/p4;)V
    }

    public static U4 transformValues(U4 u40, Q q0) {
        j0.checkNotNull(q0);
        j0.checkNotNull(q0);
        return h5.transformEntries(u40, new i4(q0));
    }

    public static h3 transformValues(h3 h30, Q q0) {
        j0.checkNotNull(q0);
        j0.checkNotNull(q0);
        return h5.transformEntries(h30, new i4(q0));
    }

    @Deprecated
    public static h3 unmodifiableListMultimap(ImmutableListMultimap immutableListMultimap0) {
        return (h3)j0.checkNotNull(immutableListMultimap0);
    }

    public static h3 unmodifiableListMultimap(h3 h30) {
        return !(h30 instanceof Multimaps.UnmodifiableListMultimap) && !(h30 instanceof ImmutableListMultimap) ? new Multimaps.UnmodifiableListMultimap(h30) : h30;
    }

    @Deprecated
    public static U4 unmodifiableMultimap(ImmutableMultimap immutableMultimap0) {
        return (U4)j0.checkNotNull(immutableMultimap0);
    }

    public static U4 unmodifiableMultimap(U4 u40) {
        return !(u40 instanceof Multimaps.UnmodifiableMultimap) && !(u40 instanceof ImmutableMultimap) ? new Multimaps.UnmodifiableMultimap(u40) : u40;
    }

    @Deprecated
    public static U5 unmodifiableSetMultimap(ImmutableSetMultimap immutableSetMultimap0) {
        return (U5)j0.checkNotNull(immutableSetMultimap0);
    }

    public static U5 unmodifiableSetMultimap(U5 u50) {
        return !(u50 instanceof Multimaps.UnmodifiableSetMultimap) && !(u50 instanceof ImmutableSetMultimap) ? new Multimaps.UnmodifiableSetMultimap(u50) : u50;
    }

    public static w6 unmodifiableSortedSetMultimap(w6 w60) {
        return w60 instanceof Multimaps.UnmodifiableSortedSetMultimap ? w60 : new Multimaps.UnmodifiableSortedSetMultimap(w60);
    }
}

