package com.google.common.collect;

import java.util.Arrays;
import java.util.Collection;
import java.util.Map.Entry;
import java.util.Map;
import java.util.Set;

public abstract class ImmutableBiMap extends ImmutableMap implements f0 {
    static class SerializedForm extends com.google.common.collect.ImmutableMap.SerializedForm {
        private static final long serialVersionUID;

        public SerializedForm(ImmutableBiMap immutableBiMap0) {
            super(immutableBiMap0);
        }

        public K1 makeBuilder(int v) {
            return new K1(v);  // 初始化器: Lcom/google/common/collect/V1;-><init>(I)V
        }

        @Override  // com.google.common.collect.ImmutableMap$SerializedForm
        public V1 makeBuilder(int v) {
            return this.makeBuilder(v);
        }
    }

    public ImmutableBiMap() {
        super();
    }

    public static K1 builder() {
        return new K1();
    }

    public static K1 builderWithExpectedSize(int v) {
        V6.f(v, "expectedSize");
        return new K1(v);  // 初始化器: Lcom/google/common/collect/V1;-><init>(I)V
    }

    // 去混淆评级： 低(20)
    public static ImmutableBiMap copyOf(Iterable iterable0) {
        return iterable0 instanceof Collection ? new K1(((Collection)iterable0).size()).putAll(iterable0).build() : new K1(4).putAll(iterable0).build();  // 初始化器: Lcom/google/common/collect/V1;-><init>(I)V / 初始化器: Lcom/google/common/collect/V1;-><init>(I)V
    }

    // 去混淆评级： 低(20)
    public static ImmutableBiMap copyOf(Map map0) {
        return !(map0 instanceof ImmutableBiMap) || ((ImmutableBiMap)map0).isPartialView() ? ImmutableBiMap.copyOf(map0.entrySet()) : ((ImmutableBiMap)map0);
    }

    @Override  // com.google.common.collect.ImmutableMap
    public ImmutableCollection createValues() {
        return this.createValues();
    }

    public final ImmutableSet createValues() {
        throw new AssertionError("should never be called");
    }

    @Override  // com.google.common.collect.f0
    @Deprecated
    public final Object forcePut(Object object0, Object object1) {
        throw new UnsupportedOperationException();
    }

    public abstract ImmutableBiMap inverse();

    @Override  // com.google.common.collect.f0
    public f0 inverse() {
        return this.inverse();
    }

    public static ImmutableBiMap of() {
        return RegularImmutableBiMap.EMPTY;
    }

    public static ImmutableBiMap of(Object object0, Object object1) {
        V6.e(object0, object1);
        return new RegularImmutableBiMap(new Object[]{object0, object1}, 1);
    }

    public static ImmutableBiMap of(Object object0, Object object1, Object object2, Object object3) {
        V6.e(object0, object1);
        V6.e(object2, object3);
        return new RegularImmutableBiMap(new Object[]{object0, object1, object2, object3}, 2);
    }

    public static ImmutableBiMap of(Object object0, Object object1, Object object2, Object object3, Object object4, Object object5) {
        V6.e(object0, object1);
        V6.e(object2, object3);
        V6.e(object4, object5);
        return new RegularImmutableBiMap(new Object[]{object0, object1, object2, object3, object4, object5}, 3);
    }

    public static ImmutableBiMap of(Object object0, Object object1, Object object2, Object object3, Object object4, Object object5, Object object6, Object object7) {
        V6.e(object0, object1);
        V6.e(object2, object3);
        V6.e(object4, object5);
        V6.e(object6, object7);
        return new RegularImmutableBiMap(new Object[]{object0, object1, object2, object3, object4, object5, object6, object7}, 4);
    }

    public static ImmutableBiMap of(Object object0, Object object1, Object object2, Object object3, Object object4, Object object5, Object object6, Object object7, Object object8, Object object9) {
        V6.e(object0, object1);
        V6.e(object2, object3);
        V6.e(object4, object5);
        V6.e(object6, object7);
        V6.e(object8, object9);
        return new RegularImmutableBiMap(new Object[]{object0, object1, object2, object3, object4, object5, object6, object7, object8, object9}, 5);
    }

    public static ImmutableBiMap of(Object object0, Object object1, Object object2, Object object3, Object object4, Object object5, Object object6, Object object7, Object object8, Object object9, Object object10, Object object11) {
        V6.e(object0, object1);
        V6.e(object2, object3);
        V6.e(object4, object5);
        V6.e(object6, object7);
        V6.e(object8, object9);
        V6.e(object10, object11);
        return new RegularImmutableBiMap(new Object[]{object0, object1, object2, object3, object4, object5, object6, object7, object8, object9, object10, object11}, 6);
    }

    public static ImmutableBiMap of(Object object0, Object object1, Object object2, Object object3, Object object4, Object object5, Object object6, Object object7, Object object8, Object object9, Object object10, Object object11, Object object12, Object object13) {
        V6.e(object0, object1);
        V6.e(object2, object3);
        V6.e(object4, object5);
        V6.e(object6, object7);
        V6.e(object8, object9);
        V6.e(object10, object11);
        V6.e(object12, object13);
        return new RegularImmutableBiMap(new Object[]{object0, object1, object2, object3, object4, object5, object6, object7, object8, object9, object10, object11, object12, object13}, 7);
    }

    public static ImmutableBiMap of(Object object0, Object object1, Object object2, Object object3, Object object4, Object object5, Object object6, Object object7, Object object8, Object object9, Object object10, Object object11, Object object12, Object object13, Object object14, Object object15) {
        V6.e(object0, object1);
        V6.e(object2, object3);
        V6.e(object4, object5);
        V6.e(object6, object7);
        V6.e(object8, object9);
        V6.e(object10, object11);
        V6.e(object12, object13);
        V6.e(object14, object15);
        return new RegularImmutableBiMap(new Object[]{object0, object1, object2, object3, object4, object5, object6, object7, object8, object9, object10, object11, object12, object13, object14, object15}, 8);
    }

    public static ImmutableBiMap of(Object object0, Object object1, Object object2, Object object3, Object object4, Object object5, Object object6, Object object7, Object object8, Object object9, Object object10, Object object11, Object object12, Object object13, Object object14, Object object15, Object object16, Object object17) {
        V6.e(object0, object1);
        V6.e(object2, object3);
        V6.e(object4, object5);
        V6.e(object6, object7);
        V6.e(object8, object9);
        V6.e(object10, object11);
        V6.e(object12, object13);
        V6.e(object14, object15);
        V6.e(object16, object17);
        return new RegularImmutableBiMap(new Object[]{object0, object1, object2, object3, object4, object5, object6, object7, object8, object9, object10, object11, object12, object13, object14, object15, object16, object17}, 9);
    }

    public static ImmutableBiMap of(Object object0, Object object1, Object object2, Object object3, Object object4, Object object5, Object object6, Object object7, Object object8, Object object9, Object object10, Object object11, Object object12, Object object13, Object object14, Object object15, Object object16, Object object17, Object object18, Object object19) {
        V6.e(object0, object1);
        V6.e(object2, object3);
        V6.e(object4, object5);
        V6.e(object6, object7);
        V6.e(object8, object9);
        V6.e(object10, object11);
        V6.e(object12, object13);
        V6.e(object14, object15);
        V6.e(object16, object17);
        V6.e(object18, object19);
        return new RegularImmutableBiMap(new Object[]{object0, object1, object2, object3, object4, object5, object6, object7, object8, object9, object10, object11, object12, object13, object14, object15, object16, object17, object18, object19}, 10);
    }

    @SafeVarargs
    public static ImmutableBiMap ofEntries(Map.Entry[] arr_map$Entry) {
        return ImmutableBiMap.copyOf(Arrays.asList(arr_map$Entry));
    }

    @Override  // com.google.common.collect.ImmutableMap
    public ImmutableCollection values() {
        return this.values();
    }

    public ImmutableSet values() {
        return this.inverse().keySet();
    }

    @Override  // com.google.common.collect.ImmutableMap, com.google.common.collect.f0
    public Collection values() {
        return this.values();
    }

    @Override  // com.google.common.collect.f0
    public Set values() {
        return this.values();
    }

    @Override  // com.google.common.collect.ImmutableMap
    public Object writeReplace() {
        return new SerializedForm(this);
    }
}

