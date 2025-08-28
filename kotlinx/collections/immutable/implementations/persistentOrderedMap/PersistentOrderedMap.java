package kotlinx.collections.immutable.implementations.persistentOrderedMap;

import D8.b;
import D8.g;
import D8.n;
import U7.p;
import java.util.Collection;
import java.util.Map;
import java.util.Set;
import kotlin.Metadata;
import kotlin.collections.m;
import kotlin.jvm.internal.A;
import kotlin.jvm.internal.Lambda;
import kotlinx.collections.immutable.implementations.immutableMap.PersistentHashMap;
import kotlinx.collections.immutable.implementations.immutableMap.PersistentHashMapBuilder;

public final class PersistentOrderedMap extends m implements n {
    public static final c Companion;
    public final Object d;
    public final Object e;
    public final PersistentHashMap f;
    public static final PersistentOrderedMap g;

    static {
        PersistentOrderedMap.Companion = new c(null);
        PersistentHashMap persistentHashMap0 = PersistentHashMap.Companion.emptyOf$kotlinx_collections_immutable();
        PersistentOrderedMap.g = new PersistentOrderedMap(F8.c.INSTANCE, F8.c.INSTANCE, persistentHashMap0);
    }

    public PersistentOrderedMap(Object object0, Object object1, PersistentHashMap persistentHashMap0) {
        A.checkNotNullParameter(persistentHashMap0, "hashMap");
        super();
        this.d = object0;
        this.e = object1;
        this.f = persistentHashMap0;
    }

    @Override  // D8.n
    public D8.m builder() {
        return new PersistentOrderedMapBuilder(this);
    }

    @Override  // D8.n
    public n clear() {
        return PersistentOrderedMap.Companion.emptyOf$kotlinx_collections_immutable();
    }

    @Override  // kotlin.collections.m
    public boolean containsKey(Object object0) {
        return this.f.containsKey(object0);
    }

    public final g entrySet() {
        return this.getEntries();
    }

    @Override  // kotlin.collections.m
    public boolean equals(Object object0) {
        if(object0 == this) {
            return true;
        }
        if(!(object0 instanceof Map)) {
            return false;
        }
        if(this.size() != ((Map)object0).size()) {
            return false;
        }
        PersistentHashMap persistentHashMap0 = this.f;
        if(((Map)object0) instanceof PersistentOrderedMap) {
            return persistentHashMap0.getNode$kotlinx_collections_immutable().equalsWith$kotlinx_collections_immutable(((PersistentOrderedMap)object0).f.getNode$kotlinx_collections_immutable(), kotlinx.collections.immutable.implementations.persistentOrderedMap.PersistentOrderedMap.equals.1.INSTANCE);
        }
        if(((Map)object0) instanceof PersistentOrderedMapBuilder) {
            return persistentHashMap0.getNode$kotlinx_collections_immutable().equalsWith$kotlinx_collections_immutable(((PersistentOrderedMapBuilder)object0).getHashMapBuilder$kotlinx_collections_immutable().getNode$kotlinx_collections_immutable(), kotlinx.collections.immutable.implementations.persistentOrderedMap.PersistentOrderedMap.equals.2.INSTANCE);
        }
        if(((Map)object0) instanceof PersistentHashMap) {
            return persistentHashMap0.getNode$kotlinx_collections_immutable().equalsWith$kotlinx_collections_immutable(((PersistentHashMap)object0).getNode$kotlinx_collections_immutable(), kotlinx.collections.immutable.implementations.persistentOrderedMap.PersistentOrderedMap.equals.3.INSTANCE);
        }
        return ((Map)object0) instanceof PersistentHashMapBuilder ? persistentHashMap0.getNode$kotlinx_collections_immutable().equalsWith$kotlinx_collections_immutable(((PersistentHashMapBuilder)object0).getNode$kotlinx_collections_immutable(), kotlinx.collections.immutable.implementations.persistentOrderedMap.PersistentOrderedMap.equals.4.INSTANCE) : super.equals(object0);

        @Metadata(d1 = {"\u0000\u0018\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000B\n\u0002\b\u0003\u0010\t\u001A\u00020\u0006\"\u0004\b\u0000\u0010\u0000\"\u0004\b\u0001\u0010\u00012\f\u0010\u0003\u001A\b\u0012\u0004\u0012\u00028\u00010\u00022\u0010\u0010\u0005\u001A\f\u0012\b\b\u0001\u0012\u0004\u0018\u00010\u00040\u0002H\n¢\u0006\u0004\b\u0007\u0010\b"}, d2 = {"K", "V", "Lkotlinx/collections/immutable/implementations/persistentOrderedMap/a;", "a", "", "b", "", "invoke", "(Lkotlinx/collections/immutable/implementations/persistentOrderedMap/a;Lkotlinx/collections/immutable/implementations/persistentOrderedMap/a;)Ljava/lang/Boolean;", "<anonymous>"}, k = 3, mv = {1, 9, 0})
        final class kotlinx.collections.immutable.implementations.persistentOrderedMap.PersistentOrderedMap.equals.1 extends Lambda implements p {
            public static final kotlinx.collections.immutable.implementations.persistentOrderedMap.PersistentOrderedMap.equals.1 INSTANCE;

            static {
                kotlinx.collections.immutable.implementations.persistentOrderedMap.PersistentOrderedMap.equals.1.INSTANCE = new kotlinx.collections.immutable.implementations.persistentOrderedMap.PersistentOrderedMap.equals.1();
            }

            public kotlinx.collections.immutable.implementations.persistentOrderedMap.PersistentOrderedMap.equals.1() {
                super(2);
            }

            public final Boolean invoke(a a0, a a1) {
                A.checkNotNullParameter(a0, "a");
                A.checkNotNullParameter(a1, "b");
                return Boolean.valueOf(A.areEqual(a0.getValue(), a1.getValue()));
            }

            @Override  // U7.p
            public Object invoke(Object object0, Object object1) {
                return this.invoke(((a)object0), ((a)object1));
            }
        }


        @Metadata(d1 = {"\u0000\u0018\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000B\n\u0002\b\u0003\u0010\t\u001A\u00020\u0006\"\u0004\b\u0000\u0010\u0000\"\u0004\b\u0001\u0010\u00012\f\u0010\u0003\u001A\b\u0012\u0004\u0012\u00028\u00010\u00022\u0010\u0010\u0005\u001A\f\u0012\b\b\u0001\u0012\u0004\u0018\u00010\u00040\u0002H\n¢\u0006\u0004\b\u0007\u0010\b"}, d2 = {"K", "V", "Lkotlinx/collections/immutable/implementations/persistentOrderedMap/a;", "a", "", "b", "", "invoke", "(Lkotlinx/collections/immutable/implementations/persistentOrderedMap/a;Lkotlinx/collections/immutable/implementations/persistentOrderedMap/a;)Ljava/lang/Boolean;", "<anonymous>"}, k = 3, mv = {1, 9, 0})
        final class kotlinx.collections.immutable.implementations.persistentOrderedMap.PersistentOrderedMap.equals.2 extends Lambda implements p {
            public static final kotlinx.collections.immutable.implementations.persistentOrderedMap.PersistentOrderedMap.equals.2 INSTANCE;

            static {
                kotlinx.collections.immutable.implementations.persistentOrderedMap.PersistentOrderedMap.equals.2.INSTANCE = new kotlinx.collections.immutable.implementations.persistentOrderedMap.PersistentOrderedMap.equals.2();
            }

            public kotlinx.collections.immutable.implementations.persistentOrderedMap.PersistentOrderedMap.equals.2() {
                super(2);
            }

            public final Boolean invoke(a a0, a a1) {
                A.checkNotNullParameter(a0, "a");
                A.checkNotNullParameter(a1, "b");
                return Boolean.valueOf(A.areEqual(a0.getValue(), a1.getValue()));
            }

            @Override  // U7.p
            public Object invoke(Object object0, Object object1) {
                return this.invoke(((a)object0), ((a)object1));
            }
        }


        @Metadata(d1 = {"\u0000\u0018\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000B\n\u0002\b\u0003\u0010\t\u001A\u00020\u0006\"\u0004\b\u0000\u0010\u0000\"\u0004\b\u0001\u0010\u00012\f\u0010\u0003\u001A\b\u0012\u0004\u0012\u00028\u00010\u00022\b\u0010\u0005\u001A\u0004\u0018\u00010\u0004H\n¢\u0006\u0004\b\u0007\u0010\b"}, d2 = {"K", "V", "Lkotlinx/collections/immutable/implementations/persistentOrderedMap/a;", "a", "", "b", "", "invoke", "(Lkotlinx/collections/immutable/implementations/persistentOrderedMap/a;Ljava/lang/Object;)Ljava/lang/Boolean;", "<anonymous>"}, k = 3, mv = {1, 9, 0})
        final class kotlinx.collections.immutable.implementations.persistentOrderedMap.PersistentOrderedMap.equals.3 extends Lambda implements p {
            public static final kotlinx.collections.immutable.implementations.persistentOrderedMap.PersistentOrderedMap.equals.3 INSTANCE;

            static {
                kotlinx.collections.immutable.implementations.persistentOrderedMap.PersistentOrderedMap.equals.3.INSTANCE = new kotlinx.collections.immutable.implementations.persistentOrderedMap.PersistentOrderedMap.equals.3();
            }

            public kotlinx.collections.immutable.implementations.persistentOrderedMap.PersistentOrderedMap.equals.3() {
                super(2);
            }

            public final Boolean invoke(a a0, Object object0) {
                A.checkNotNullParameter(a0, "a");
                return Boolean.valueOf(A.areEqual(a0.getValue(), object0));
            }

            @Override  // U7.p
            public Object invoke(Object object0, Object object1) {
                return this.invoke(((a)object0), object1);
            }
        }


        @Metadata(d1 = {"\u0000\u0018\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000B\n\u0002\b\u0003\u0010\t\u001A\u00020\u0006\"\u0004\b\u0000\u0010\u0000\"\u0004\b\u0001\u0010\u00012\f\u0010\u0003\u001A\b\u0012\u0004\u0012\u00028\u00010\u00022\b\u0010\u0005\u001A\u0004\u0018\u00010\u0004H\n¢\u0006\u0004\b\u0007\u0010\b"}, d2 = {"K", "V", "Lkotlinx/collections/immutable/implementations/persistentOrderedMap/a;", "a", "", "b", "", "invoke", "(Lkotlinx/collections/immutable/implementations/persistentOrderedMap/a;Ljava/lang/Object;)Ljava/lang/Boolean;", "<anonymous>"}, k = 3, mv = {1, 9, 0})
        final class kotlinx.collections.immutable.implementations.persistentOrderedMap.PersistentOrderedMap.equals.4 extends Lambda implements p {
            public static final kotlinx.collections.immutable.implementations.persistentOrderedMap.PersistentOrderedMap.equals.4 INSTANCE;

            static {
                kotlinx.collections.immutable.implementations.persistentOrderedMap.PersistentOrderedMap.equals.4.INSTANCE = new kotlinx.collections.immutable.implementations.persistentOrderedMap.PersistentOrderedMap.equals.4();
            }

            public kotlinx.collections.immutable.implementations.persistentOrderedMap.PersistentOrderedMap.equals.4() {
                super(2);
            }

            public final Boolean invoke(a a0, Object object0) {
                A.checkNotNullParameter(a0, "a");
                return Boolean.valueOf(A.areEqual(a0.getValue(), object0));
            }

            @Override  // U7.p
            public Object invoke(Object object0, Object object1) {
                return this.invoke(((a)object0), object1);
            }
        }

    }

    @Override  // kotlin.collections.m
    public Object get(Object object0) {
        a a0 = (a)this.f.get(object0);
        return a0 == null ? null : a0.getValue();
    }

    @Override  // D8.n
    public g getEntries() {
        return new k(this);
    }

    @Override  // kotlin.collections.m
    public final Set getEntries() {
        return new k(this);
    }

    public final Object getFirstKey$kotlinx_collections_immutable() {
        return this.d;
    }

    public final PersistentHashMap getHashMap$kotlinx_collections_immutable() {
        return this.f;
    }

    @Override  // D8.n
    public g getKeys() {
        return new kotlinx.collections.immutable.implementations.persistentOrderedMap.m(this);
    }

    @Override  // kotlin.collections.m
    public Set getKeys() {
        return this.getKeys();
    }

    public final Object getLastKey$kotlinx_collections_immutable() {
        return this.e;
    }

    @Override  // kotlin.collections.m
    public int getSize() {
        return this.f.size();
    }

    @Override  // D8.n
    public b getValues() {
        return new kotlinx.collections.immutable.implementations.persistentOrderedMap.p(this);
    }

    @Override  // kotlin.collections.m
    public Collection getValues() {
        return this.getValues();
    }

    @Override  // kotlin.collections.m
    public int hashCode() {
        return super.hashCode();
    }

    public final g keySet() {
        return this.getKeys();
    }

    @Override  // D8.n
    public n put(Object object0, Object object1) {
        return this.put(object0, object1);
    }

    public PersistentOrderedMap put(Object object0, Object object1) {
        PersistentHashMap persistentHashMap0 = this.f;
        if(this.isEmpty()) {
            return new PersistentOrderedMap(object0, object0, persistentHashMap0.put(object0, new a(object1)));
        }
        a a0 = (a)persistentHashMap0.get(object0);
        Object object2 = this.e;
        Object object3 = this.d;
        if(a0 != null) {
            return a0.getValue() == object1 ? this : new PersistentOrderedMap(object3, object2, persistentHashMap0.put(object0, a0.withValue(object1)));
        }
        Object object4 = persistentHashMap0.get(object2);
        A.checkNotNull(object4);
        return new PersistentOrderedMap(object3, object0, persistentHashMap0.put(object2, ((a)object4).withNext(object0)).put(object0, new a(object1, object2)));
    }

    @Override  // D8.n
    public n putAll(Map map0) {
        A.checkNotNullParameter(map0, "m");
        A.checkNotNull(this, "null cannot be cast to non-null type kotlinx.collections.immutable.PersistentMap<K of kotlinx.collections.immutable.ExtensionsKt.mutate, V of kotlinx.collections.immutable.ExtensionsKt.mutate>");
        D8.m m0 = this.builder();
        m0.putAll(map0);
        return m0.build();
    }

    @Override  // D8.n
    public n remove(Object object0) {
        return this.remove(object0);
    }

    @Override  // D8.n
    public n remove(Object object0, Object object1) {
        return this.remove(object0, object1);
    }

    public PersistentOrderedMap remove(Object object0) {
        PersistentHashMap persistentHashMap0 = this.f;
        a a0 = (a)persistentHashMap0.get(object0);
        if(a0 == null) {
            return this;
        }
        PersistentHashMap persistentHashMap1 = persistentHashMap0.remove(object0);
        if(a0.getHasPrevious()) {
            Object object1 = persistentHashMap1.get(a0.getPrevious());
            A.checkNotNull(object1);
            persistentHashMap1 = persistentHashMap1.put(a0.getPrevious(), ((a)object1).withNext(a0.getNext()));
        }
        if(a0.getHasNext()) {
            Object object2 = persistentHashMap1.get(a0.getNext());
            A.checkNotNull(object2);
            persistentHashMap1 = persistentHashMap1.put(a0.getNext(), ((a)object2).withPrevious(a0.getPrevious()));
        }
        Object object3 = a0.getHasPrevious() ? this.d : a0.getNext();
        return a0.getHasNext() ? new PersistentOrderedMap(object3, this.e, persistentHashMap1) : new PersistentOrderedMap(object3, a0.getPrevious(), persistentHashMap1);
    }

    public PersistentOrderedMap remove(Object object0, Object object1) {
        a a0 = (a)this.f.get(object0);
        if(a0 == null) {
            return this;
        }
        return A.areEqual(a0.getValue(), object1) ? this.remove(object0) : this;
    }

    public final b values() {
        return this.getValues();
    }
}

