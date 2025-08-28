package com.google.common.collect;

import com.google.common.base.Q;
import com.google.common.base.j0;
import com.google.common.primitives.l;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.Collections;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.List;
import java.util.RandomAccess;
import java.util.concurrent.CopyOnWriteArrayList;

public abstract class p3 {
    public static List asList(Object object0, Object object1, Object[] arr_object) {
        return new Lists.TwoPlusArrayList(object0, object1, arr_object);
    }

    public static List asList(Object object0, Object[] arr_object) {
        return new Lists.OnePlusArrayList(object0, arr_object);
    }

    public static List cartesianProduct(List list0) {
        R1 r10 = new R1(list0.size());  // 初始化器: Lcom/google/common/collect/N1;-><init>(I)V
        for(Object object0: list0) {
            ImmutableList immutableList0 = ImmutableList.copyOf(((List)object0));
            if(immutableList0.isEmpty()) {
                return ImmutableList.of();
            }
            r10.add(immutableList0);
        }
        return new CartesianList(r10.build());
    }

    @SafeVarargs
    public static List cartesianProduct(List[] arr_list) {
        return p3.cartesianProduct(Arrays.asList(arr_list));
    }

    public static ImmutableList charactersOf(String s) {
        return new Lists.StringAsImmutableList(((String)j0.checkNotNull(s)));
    }

    public static List charactersOf(CharSequence charSequence0) {
        return new i3(((CharSequence)j0.checkNotNull(charSequence0)));
    }

    public static ArrayList newArrayList() {
        return new ArrayList();
    }

    public static ArrayList newArrayList(Iterable iterable0) {
        j0.checkNotNull(iterable0);
        return iterable0 instanceof Collection ? new ArrayList(((Collection)iterable0)) : p3.newArrayList(iterable0.iterator());
    }

    public static ArrayList newArrayList(Iterator iterator0) {
        ArrayList arrayList0 = p3.newArrayList();
        S2.addAll(arrayList0, iterator0);
        return arrayList0;
    }

    @SafeVarargs
    public static ArrayList newArrayList(Object[] arr_object) {
        j0.checkNotNull(arr_object);
        V6.f(arr_object.length, "arraySize");
        ArrayList arrayList0 = new ArrayList(l.saturatedCast(((long)arr_object.length) + 5L + ((long)(arr_object.length / 10))));
        Collections.addAll(arrayList0, arr_object);
        return arrayList0;
    }

    public static ArrayList newArrayListWithCapacity(int v) {
        V6.f(v, "initialArraySize");
        return new ArrayList(v);
    }

    public static ArrayList newArrayListWithExpectedSize(int v) {
        V6.f(v, "arraySize");
        return new ArrayList(l.saturatedCast(((long)v) + 5L + ((long)(v / 10))));
    }

    public static CopyOnWriteArrayList newCopyOnWriteArrayList() {
        return new CopyOnWriteArrayList();
    }

    // 去混淆评级： 低(20)
    public static CopyOnWriteArrayList newCopyOnWriteArrayList(Iterable iterable0) {
        return iterable0 instanceof Collection ? new CopyOnWriteArrayList(((Collection)iterable0)) : new CopyOnWriteArrayList(p3.newArrayList(iterable0));
    }

    public static LinkedList newLinkedList() {
        return new LinkedList();
    }

    public static LinkedList newLinkedList(Iterable iterable0) {
        LinkedList linkedList0 = p3.newLinkedList();
        D2.addAll(linkedList0, iterable0);
        return linkedList0;
    }

    public static List partition(List list0, int v) {
        j0.checkNotNull(list0);
        j0.checkArgument(v > 0);
        return list0 instanceof RandomAccess ? new k3(list0, v) : new j3(list0, v);  // 初始化器: Lcom/google/common/collect/j3;-><init>(Ljava/util/List;I)V
    }

    public static List reverse(List list0) {
        if(list0 instanceof ImmutableList) {
            return ((ImmutableList)list0).reverse();
        }
        if(list0 instanceof n3) {
            return ((n3)list0).b;
        }
        return list0 instanceof RandomAccess ? new l3(list0) : new n3(list0);  // 初始化器: Lcom/google/common/collect/n3;-><init>(Ljava/util/List;)V
    }

    public static List transform(List list0, Q q0) {
        return list0 instanceof RandomAccess ? new Lists.TransformingRandomAccessList(list0, q0) : new Lists.TransformingSequentialList(list0, q0);
    }
}

