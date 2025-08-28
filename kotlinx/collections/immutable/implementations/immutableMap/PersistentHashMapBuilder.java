package kotlinx.collections.immutable.implementations.immutableMap;

import D8.m;
import D8.n;
import F8.b;
import F8.e;
import F8.f;
import java.util.Collection;
import java.util.Map;
import java.util.Set;
import kotlin.Metadata;
import kotlin.collections.p;
import kotlin.jvm.internal.A;
import kotlin.jvm.internal.Lambda;
import kotlinx.collections.immutable.implementations.persistentOrderedMap.PersistentOrderedMap;
import kotlinx.collections.immutable.implementations.persistentOrderedMap.PersistentOrderedMapBuilder;
import kotlinx.collections.immutable.implementations.persistentOrderedMap.a;

public final class PersistentHashMapBuilder extends p implements m {
    public PersistentHashMap b;
    public f c;
    public u d;
    public Object e;
    public int f;
    public int g;

    public PersistentHashMapBuilder(PersistentHashMap persistentHashMap0) {
        A.checkNotNullParameter(persistentHashMap0, "map");
        super();
        this.b = persistentHashMap0;
        this.c = new f();
        this.d = this.b.getNode$kotlinx_collections_immutable();
        this.g = this.b.size();
    }

    @Override  // D8.m
    public n build() {
        return this.build();
    }

    public PersistentHashMap build() {
        PersistentHashMap persistentHashMap0;
        if(this.d == this.b.getNode$kotlinx_collections_immutable()) {
            persistentHashMap0 = this.b;
        }
        else {
            this.c = new f();
            persistentHashMap0 = new PersistentHashMap(this.d, this.size());
        }
        this.b = persistentHashMap0;
        return persistentHashMap0;
    }

    @Override
    public void clear() {
        u u0 = u.Companion.getEMPTY$kotlinx_collections_immutable();
        A.checkNotNull(u0, "null cannot be cast to non-null type kotlinx.collections.immutable.implementations.immutableMap.TrieNode<K of kotlinx.collections.immutable.implementations.immutableMap.PersistentHashMapBuilder, V of kotlinx.collections.immutable.implementations.immutableMap.PersistentHashMapBuilder>");
        this.d = u0;
        this.setSize(0);
    }

    @Override
    public boolean containsKey(Object object0) {
        u u0 = this.d;
        return object0 == null ? u0.containsKey(0, null, 0) : u0.containsKey(object0.hashCode(), object0, 0);
    }

    @Override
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
        if(((Map)object0) instanceof PersistentHashMap) {
            return this.d.equalsWith$kotlinx_collections_immutable(((PersistentHashMap)object0).getNode$kotlinx_collections_immutable(), kotlinx.collections.immutable.implementations.immutableMap.PersistentHashMapBuilder.equals.1.INSTANCE);
        }
        if(((Map)object0) instanceof PersistentHashMapBuilder) {
            return this.d.equalsWith$kotlinx_collections_immutable(((PersistentHashMapBuilder)object0).d, kotlinx.collections.immutable.implementations.immutableMap.PersistentHashMapBuilder.equals.2.INSTANCE);
        }
        if(((Map)object0) instanceof PersistentOrderedMap) {
            return this.d.equalsWith$kotlinx_collections_immutable(((PersistentOrderedMap)object0).getHashMap$kotlinx_collections_immutable().getNode$kotlinx_collections_immutable(), kotlinx.collections.immutable.implementations.immutableMap.PersistentHashMapBuilder.equals.3.INSTANCE);
        }
        return ((Map)object0) instanceof PersistentOrderedMapBuilder ? this.d.equalsWith$kotlinx_collections_immutable(((PersistentOrderedMapBuilder)object0).getHashMapBuilder$kotlinx_collections_immutable().d, kotlinx.collections.immutable.implementations.immutableMap.PersistentHashMapBuilder.equals.4.INSTANCE) : e.INSTANCE.equals$kotlinx_collections_immutable(this, ((Map)object0));

        @Metadata(d1 = {"\u0000\u0012\n\u0000\n\u0002\u0010\u000B\n\u0002\b\u0004\n\u0002\u0010\u0000\n\u0002\b\u0002\u0010\u0000\u001A\u00020\u0001\"\u0004\b\u0000\u0010\u0002\"\u0004\b\u0001\u0010\u00032\u0006\u0010\u0004\u001A\u0002H\u00032\b\u0010\u0005\u001A\u0004\u0018\u00010\u0006H\n¢\u0006\u0004\b\u0007\u0010\b"}, d2 = {"<anonymous>", "", "K", "V", "a", "b", "", "invoke", "(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Boolean;"}, k = 3, mv = {1, 9, 0}, xi = 0x30)
        final class kotlinx.collections.immutable.implementations.immutableMap.PersistentHashMapBuilder.equals.1 extends Lambda implements U7.p {
            public static final kotlinx.collections.immutable.implementations.immutableMap.PersistentHashMapBuilder.equals.1 INSTANCE;

            static {
                kotlinx.collections.immutable.implementations.immutableMap.PersistentHashMapBuilder.equals.1.INSTANCE = new kotlinx.collections.immutable.implementations.immutableMap.PersistentHashMapBuilder.equals.1();
            }

            public kotlinx.collections.immutable.implementations.immutableMap.PersistentHashMapBuilder.equals.1() {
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
        final class kotlinx.collections.immutable.implementations.immutableMap.PersistentHashMapBuilder.equals.2 extends Lambda implements U7.p {
            public static final kotlinx.collections.immutable.implementations.immutableMap.PersistentHashMapBuilder.equals.2 INSTANCE;

            static {
                kotlinx.collections.immutable.implementations.immutableMap.PersistentHashMapBuilder.equals.2.INSTANCE = new kotlinx.collections.immutable.implementations.immutableMap.PersistentHashMapBuilder.equals.2();
            }

            public kotlinx.collections.immutable.implementations.immutableMap.PersistentHashMapBuilder.equals.2() {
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


        @Metadata(d1 = {"\u0000\u0016\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000B\n\u0002\b\u0003\u0010\t\u001A\u00020\u0006\"\u0004\b\u0000\u0010\u0000\"\u0004\b\u0001\u0010\u00012\u0006\u0010\u0002\u001A\u00028\u00012\u0010\u0010\u0005\u001A\f\u0012\b\b\u0001\u0012\u0004\u0018\u00010\u00040\u0003H\n¢\u0006\u0004\b\u0007\u0010\b"}, d2 = {"K", "V", "a", "Lkotlinx/collections/immutable/implementations/persistentOrderedMap/a;", "", "b", "", "invoke", "(Ljava/lang/Object;Lkotlinx/collections/immutable/implementations/persistentOrderedMap/a;)Ljava/lang/Boolean;", "<anonymous>"}, k = 3, mv = {1, 9, 0})
        final class kotlinx.collections.immutable.implementations.immutableMap.PersistentHashMapBuilder.equals.3 extends Lambda implements U7.p {
            public static final kotlinx.collections.immutable.implementations.immutableMap.PersistentHashMapBuilder.equals.3 INSTANCE;

            static {
                kotlinx.collections.immutable.implementations.immutableMap.PersistentHashMapBuilder.equals.3.INSTANCE = new kotlinx.collections.immutable.implementations.immutableMap.PersistentHashMapBuilder.equals.3();
            }

            public kotlinx.collections.immutable.implementations.immutableMap.PersistentHashMapBuilder.equals.3() {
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
        final class kotlinx.collections.immutable.implementations.immutableMap.PersistentHashMapBuilder.equals.4 extends Lambda implements U7.p {
            public static final kotlinx.collections.immutable.implementations.immutableMap.PersistentHashMapBuilder.equals.4 INSTANCE;

            static {
                kotlinx.collections.immutable.implementations.immutableMap.PersistentHashMapBuilder.equals.4.INSTANCE = new kotlinx.collections.immutable.implementations.immutableMap.PersistentHashMapBuilder.equals.4();
            }

            public kotlinx.collections.immutable.implementations.immutableMap.PersistentHashMapBuilder.equals.4() {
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

    }

    @Override
    public Object get(Object object0) {
        u u0 = this.d;
        return object0 == null ? u0.get(0, null, 0) : u0.get(object0.hashCode(), object0, 0);
    }

    @Override  // kotlin.collections.p
    public Set getEntries() {
        return new g(this);
    }

    @Override  // kotlin.collections.p
    public Set getKeys() {
        return new i(this);
    }

    public final int getModCount$kotlinx_collections_immutable() {
        return this.f;
    }

    public final u getNode$kotlinx_collections_immutable() {
        return this.d;
    }

    public final Object getOperationResult$kotlinx_collections_immutable() {
        return this.e;
    }

    public final f getOwnership$kotlinx_collections_immutable() {
        return this.c;
    }

    @Override  // kotlin.collections.p
    public int getSize() {
        return this.g;
    }

    @Override  // kotlin.collections.p
    public Collection getValues() {
        return new k(this);
    }

    @Override
    public int hashCode() {
        return e.INSTANCE.hashCode$kotlinx_collections_immutable(this);
    }

    @Override  // kotlin.collections.p
    public Object put(Object object0, Object object1) {
        this.e = null;
        this.d = this.d.mutablePut((object0 == null ? 0 : object0.hashCode()), object0, object1, 0, this);
        return this.e;
    }

    @Override
    public void putAll(Map map0) {
        A.checkNotNullParameter(map0, "from");
        PersistentHashMap persistentHashMap0 = map0 instanceof PersistentHashMap ? ((PersistentHashMap)map0) : null;
        if(persistentHashMap0 == null) {
            PersistentHashMapBuilder persistentHashMapBuilder0 = map0 instanceof PersistentHashMapBuilder ? ((PersistentHashMapBuilder)map0) : null;
            persistentHashMap0 = persistentHashMapBuilder0 == null ? null : persistentHashMapBuilder0.build();
        }
        if(persistentHashMap0 == null) {
            super.putAll(map0);
        }
        else {
            b b0 = new b(0, 1, null);
            int v = this.size();
            u u0 = this.d;
            u u1 = persistentHashMap0.getNode$kotlinx_collections_immutable();
            A.checkNotNull(u1, "null cannot be cast to non-null type kotlinx.collections.immutable.implementations.immutableMap.TrieNode<K of kotlinx.collections.immutable.implementations.immutableMap.PersistentHashMapBuilder, V of kotlinx.collections.immutable.implementations.immutableMap.PersistentHashMapBuilder>");
            this.d = u0.mutablePutAll(u1, 0, b0, this);
            int v1 = persistentHashMap0.size() + v - b0.getCount();
            if(v != v1) {
                this.setSize(v1);
            }
        }
    }

    @Override
    public Object remove(Object object0) {
        this.e = null;
        u u0 = this.d.mutableRemove((object0 == null ? 0 : object0.hashCode()), object0, 0, this);
        if(u0 == null) {
            u0 = u.Companion.getEMPTY$kotlinx_collections_immutable();
            A.checkNotNull(u0, "null cannot be cast to non-null type kotlinx.collections.immutable.implementations.immutableMap.TrieNode<K of kotlinx.collections.immutable.implementations.immutableMap.PersistentHashMapBuilder, V of kotlinx.collections.immutable.implementations.immutableMap.PersistentHashMapBuilder>");
        }
        this.d = u0;
        return this.e;
    }

    @Override
    public final boolean remove(Object object0, Object object1) {
        int v = this.size();
        u u0 = this.d.mutableRemove((object0 == null ? 0 : object0.hashCode()), object0, object1, 0, this);
        if(u0 == null) {
            u0 = u.Companion.getEMPTY$kotlinx_collections_immutable();
            A.checkNotNull(u0, "null cannot be cast to non-null type kotlinx.collections.immutable.implementations.immutableMap.TrieNode<K of kotlinx.collections.immutable.implementations.immutableMap.PersistentHashMapBuilder, V of kotlinx.collections.immutable.implementations.immutableMap.PersistentHashMapBuilder>");
        }
        this.d = u0;
        return v != this.size();
    }

    public final void setModCount$kotlinx_collections_immutable(int v) {
        this.f = v;
    }

    public final void setNode$kotlinx_collections_immutable(u u0) {
        A.checkNotNullParameter(u0, "<set-?>");
        this.d = u0;
    }

    public final void setOperationResult$kotlinx_collections_immutable(Object object0) {
        this.e = object0;
    }

    public void setSize(int v) {
        this.g = v;
        ++this.f;
    }
}

