package kotlinx.collections.immutable.implementations.immutableMap;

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
import kotlinx.collections.immutable.implementations.persistentOrderedMap.PersistentOrderedMap;
import kotlinx.collections.immutable.implementations.persistentOrderedMap.PersistentOrderedMapBuilder;
import kotlinx.collections.immutable.implementations.persistentOrderedMap.a;

public final class PersistentHashMap extends m implements n {
    public static final d Companion;
    public final u d;
    public final int e;
    public static final PersistentHashMap f;

    static {
        PersistentHashMap.Companion = new d(null);
        PersistentHashMap.f = new PersistentHashMap(u.Companion.getEMPTY$kotlinx_collections_immutable(), 0);
    }

    public PersistentHashMap(u u0, int v) {
        A.checkNotNullParameter(u0, "node");
        super();
        this.d = u0;
        this.e = v;
    }

    @Override  // D8.n
    public D8.m builder() {
        return this.builder();
    }

    public PersistentHashMapBuilder builder() {
        return new PersistentHashMapBuilder(this);
    }

    @Override  // D8.n
    public n clear() {
        return PersistentHashMap.Companion.emptyOf$kotlinx_collections_immutable();
    }

    @Override  // kotlin.collections.m
    public boolean containsKey(Object object0) {
        return object0 == null ? this.d.containsKey(0, null, 0) : this.d.containsKey(object0.hashCode(), object0, 0);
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
        u u0 = this.d;
        if(((Map)object0) instanceof PersistentOrderedMap) {
            return u0.equalsWith$kotlinx_collections_immutable(((PersistentOrderedMap)object0).getHashMap$kotlinx_collections_immutable().d, kotlinx.collections.immutable.implementations.immutableMap.PersistentHashMap.equals.1.INSTANCE);
        }
        if(((Map)object0) instanceof PersistentOrderedMapBuilder) {
            return u0.equalsWith$kotlinx_collections_immutable(((PersistentOrderedMapBuilder)object0).getHashMapBuilder$kotlinx_collections_immutable().getNode$kotlinx_collections_immutable(), kotlinx.collections.immutable.implementations.immutableMap.PersistentHashMap.equals.2.INSTANCE);
        }
        if(((Map)object0) instanceof PersistentHashMap) {
            return u0.equalsWith$kotlinx_collections_immutable(((PersistentHashMap)object0).d, kotlinx.collections.immutable.implementations.immutableMap.PersistentHashMap.equals.3.INSTANCE);
        }
        return ((Map)object0) instanceof PersistentHashMapBuilder ? u0.equalsWith$kotlinx_collections_immutable(((PersistentHashMapBuilder)object0).getNode$kotlinx_collections_immutable(), kotlinx.collections.immutable.implementations.immutableMap.PersistentHashMap.equals.4.INSTANCE) : super.equals(object0);

        @Metadata(d1 = {"\u0000\u0016\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000B\n\u0002\b\u0003\u0010\t\u001A\u00020\u0006\"\u0004\b\u0000\u0010\u0000\"\u0004\b\u0001\u0010\u00012\u0006\u0010\u0002\u001A\u00028\u00012\u0010\u0010\u0005\u001A\f\u0012\b\b\u0001\u0012\u0004\u0018\u00010\u00040\u0003H\n¢\u0006\u0004\b\u0007\u0010\b"}, d2 = {"K", "V", "a", "Lkotlinx/collections/immutable/implementations/persistentOrderedMap/a;", "", "b", "", "invoke", "(Ljava/lang/Object;Lkotlinx/collections/immutable/implementations/persistentOrderedMap/a;)Ljava/lang/Boolean;", "<anonymous>"}, k = 3, mv = {1, 9, 0})
        final class kotlinx.collections.immutable.implementations.immutableMap.PersistentHashMap.equals.1 extends Lambda implements p {
            public static final kotlinx.collections.immutable.implementations.immutableMap.PersistentHashMap.equals.1 INSTANCE;

            static {
                kotlinx.collections.immutable.implementations.immutableMap.PersistentHashMap.equals.1.INSTANCE = new kotlinx.collections.immutable.implementations.immutableMap.PersistentHashMap.equals.1();
            }

            public kotlinx.collections.immutable.implementations.immutableMap.PersistentHashMap.equals.1() {
                super(2);
            }

            public final Boolean invoke(Object object0, a a0) {
                A.checkNotNullParameter(a0, "b");
                return Boolean.valueOf(A.areEqual(object0, a0.getValue()));
            }

            @Override  // U7.p
            public Object invoke(Object object0, Object object1) {
                return this.invoke(object0, ((a)object1));
            }
        }


        @Metadata(d1 = {"\u0000\u0016\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000B\n\u0002\b\u0003\u0010\t\u001A\u00020\u0006\"\u0004\b\u0000\u0010\u0000\"\u0004\b\u0001\u0010\u00012\u0006\u0010\u0002\u001A\u00028\u00012\u0010\u0010\u0005\u001A\f\u0012\b\b\u0001\u0012\u0004\u0018\u00010\u00040\u0003H\n¢\u0006\u0004\b\u0007\u0010\b"}, d2 = {"K", "V", "a", "Lkotlinx/collections/immutable/implementations/persistentOrderedMap/a;", "", "b", "", "invoke", "(Ljava/lang/Object;Lkotlinx/collections/immutable/implementations/persistentOrderedMap/a;)Ljava/lang/Boolean;", "<anonymous>"}, k = 3, mv = {1, 9, 0})
        final class kotlinx.collections.immutable.implementations.immutableMap.PersistentHashMap.equals.2 extends Lambda implements p {
            public static final kotlinx.collections.immutable.implementations.immutableMap.PersistentHashMap.equals.2 INSTANCE;

            static {
                kotlinx.collections.immutable.implementations.immutableMap.PersistentHashMap.equals.2.INSTANCE = new kotlinx.collections.immutable.implementations.immutableMap.PersistentHashMap.equals.2();
            }

            public kotlinx.collections.immutable.implementations.immutableMap.PersistentHashMap.equals.2() {
                super(2);
            }

            public final Boolean invoke(Object object0, a a0) {
                A.checkNotNullParameter(a0, "b");
                return Boolean.valueOf(A.areEqual(object0, a0.getValue()));
            }

            @Override  // U7.p
            public Object invoke(Object object0, Object object1) {
                return this.invoke(object0, ((a)object1));
            }
        }


        @Metadata(d1 = {"\u0000\u0012\n\u0000\n\u0002\u0010\u000B\n\u0002\b\u0004\n\u0002\u0010\u0000\n\u0002\b\u0002\u0010\u0000\u001A\u00020\u0001\"\u0004\b\u0000\u0010\u0002\"\u0004\b\u0001\u0010\u00032\u0006\u0010\u0004\u001A\u0002H\u00032\b\u0010\u0005\u001A\u0004\u0018\u00010\u0006H\n¢\u0006\u0004\b\u0007\u0010\b"}, d2 = {"<anonymous>", "", "K", "V", "a", "b", "", "invoke", "(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Boolean;"}, k = 3, mv = {1, 9, 0}, xi = 0x30)
        final class kotlinx.collections.immutable.implementations.immutableMap.PersistentHashMap.equals.3 extends Lambda implements p {
            public static final kotlinx.collections.immutable.implementations.immutableMap.PersistentHashMap.equals.3 INSTANCE;

            static {
                kotlinx.collections.immutable.implementations.immutableMap.PersistentHashMap.equals.3.INSTANCE = new kotlinx.collections.immutable.implementations.immutableMap.PersistentHashMap.equals.3();
            }

            public kotlinx.collections.immutable.implementations.immutableMap.PersistentHashMap.equals.3() {
                super(2);
            }

            public final Boolean invoke(Object object0, Object object1) {
                return Boolean.valueOf(A.areEqual(object0, object1));
            }

            @Override  // U7.p
            public Object invoke(Object object0, Object object1) {
                return this.invoke(object0, object1);
            }
        }


        @Metadata(d1 = {"\u0000\u0012\n\u0000\n\u0002\u0010\u000B\n\u0002\b\u0004\n\u0002\u0010\u0000\n\u0002\b\u0002\u0010\u0000\u001A\u00020\u0001\"\u0004\b\u0000\u0010\u0002\"\u0004\b\u0001\u0010\u00032\u0006\u0010\u0004\u001A\u0002H\u00032\b\u0010\u0005\u001A\u0004\u0018\u00010\u0006H\n¢\u0006\u0004\b\u0007\u0010\b"}, d2 = {"<anonymous>", "", "K", "V", "a", "b", "", "invoke", "(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Boolean;"}, k = 3, mv = {1, 9, 0}, xi = 0x30)
        final class kotlinx.collections.immutable.implementations.immutableMap.PersistentHashMap.equals.4 extends Lambda implements p {
            public static final kotlinx.collections.immutable.implementations.immutableMap.PersistentHashMap.equals.4 INSTANCE;

            static {
                kotlinx.collections.immutable.implementations.immutableMap.PersistentHashMap.equals.4.INSTANCE = new kotlinx.collections.immutable.implementations.immutableMap.PersistentHashMap.equals.4();
            }

            public kotlinx.collections.immutable.implementations.immutableMap.PersistentHashMap.equals.4() {
                super(2);
            }

            public final Boolean invoke(Object object0, Object object1) {
                return Boolean.valueOf(A.areEqual(object0, object1));
            }

            @Override  // U7.p
            public Object invoke(Object object0, Object object1) {
                return this.invoke(object0, object1);
            }
        }

    }

    @Override  // kotlin.collections.m
    public Object get(Object object0) {
        return object0 == null ? this.d.get(0, null, 0) : this.d.get(object0.hashCode(), object0, 0);
    }

    @Override  // D8.n
    public g getEntries() {
        return new kotlinx.collections.immutable.implementations.immutableMap.m(this);
    }

    @Override  // kotlin.collections.m
    public final Set getEntries() {
        return new kotlinx.collections.immutable.implementations.immutableMap.m(this);
    }

    @Override  // D8.n
    public g getKeys() {
        return new o(this);
    }

    @Override  // kotlin.collections.m
    public Set getKeys() {
        return this.getKeys();
    }

    public final u getNode$kotlinx_collections_immutable() {
        return this.d;
    }

    @Override  // kotlin.collections.m
    public int getSize() {
        return this.e;
    }

    @Override  // D8.n
    public b getValues() {
        return new q(this);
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

    public PersistentHashMap put(Object object0, Object object1) {
        t t0 = this.d.put((object0 == null ? 0 : object0.hashCode()), object0, object1, 0);
        return t0 == null ? this : new PersistentHashMap(t0.getNode(), t0.getSizeDelta() + this.size());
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

    public PersistentHashMap remove(Object object0) {
        u u0 = this.d.remove((object0 == null ? 0 : object0.hashCode()), object0, 0);
        if(this.d == u0) {
            return this;
        }
        return u0 == null ? PersistentHashMap.Companion.emptyOf$kotlinx_collections_immutable() : new PersistentHashMap(u0, this.size() - 1);
    }

    public PersistentHashMap remove(Object object0, Object object1) {
        u u0 = this.d.remove((object0 == null ? 0 : object0.hashCode()), object0, object1, 0);
        if(this.d == u0) {
            return this;
        }
        return u0 == null ? PersistentHashMap.Companion.emptyOf$kotlinx_collections_immutable() : new PersistentHashMap(u0, this.size() - 1);
    }

    public final b values() {
        return this.getValues();
    }
}

