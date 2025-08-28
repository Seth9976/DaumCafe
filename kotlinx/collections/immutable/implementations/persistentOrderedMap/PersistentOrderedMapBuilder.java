package kotlinx.collections.immutable.implementations.persistentOrderedMap;

import D8.m;
import D8.n;
import F8.c;
import F8.e;
import java.util.Collection;
import java.util.Map;
import java.util.Set;
import kotlin.Metadata;
import kotlin.collections.p;
import kotlin.jvm.internal.A;
import kotlin.jvm.internal.Lambda;
import kotlinx.collections.immutable.implementations.immutableMap.PersistentHashMap;
import kotlinx.collections.immutable.implementations.immutableMap.PersistentHashMapBuilder;

public final class PersistentOrderedMapBuilder extends p implements m {
    public PersistentOrderedMap b;
    public Object c;
    public Object d;
    public final PersistentHashMapBuilder e;

    public PersistentOrderedMapBuilder(PersistentOrderedMap persistentOrderedMap0) {
        A.checkNotNullParameter(persistentOrderedMap0, "map");
        super();
        this.b = persistentOrderedMap0;
        this.c = persistentOrderedMap0.getFirstKey$kotlinx_collections_immutable();
        this.d = this.b.getLastKey$kotlinx_collections_immutable();
        this.e = this.b.getHashMap$kotlinx_collections_immutable().builder();
    }

    @Override  // D8.m
    public n build() {
        PersistentOrderedMap persistentOrderedMap0;
        PersistentHashMap persistentHashMap0 = this.e.build();
        if(persistentHashMap0 == this.b.getHashMap$kotlinx_collections_immutable()) {
            boolean z = this.c != this.b.getFirstKey$kotlinx_collections_immutable();
            boolean z1 = this.d != this.b.getLastKey$kotlinx_collections_immutable();
            persistentOrderedMap0 = this.b;
        }
        else {
            persistentOrderedMap0 = new PersistentOrderedMap(this.c, this.d, persistentHashMap0);
        }
        this.b = persistentOrderedMap0;
        return persistentOrderedMap0;
    }

    @Override
    public void clear() {
        this.e.clear();
        this.c = c.INSTANCE;
        this.d = c.INSTANCE;
    }

    @Override
    public boolean containsKey(Object object0) {
        return this.e.containsKey(object0);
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
        PersistentHashMapBuilder persistentHashMapBuilder0 = this.e;
        if(((Map)object0) instanceof PersistentOrderedMap) {
            return persistentHashMapBuilder0.getNode$kotlinx_collections_immutable().equalsWith$kotlinx_collections_immutable(((PersistentOrderedMap)object0).getHashMap$kotlinx_collections_immutable().getNode$kotlinx_collections_immutable(), kotlinx.collections.immutable.implementations.persistentOrderedMap.PersistentOrderedMapBuilder.equals.1.INSTANCE);
        }
        if(((Map)object0) instanceof PersistentOrderedMapBuilder) {
            return persistentHashMapBuilder0.getNode$kotlinx_collections_immutable().equalsWith$kotlinx_collections_immutable(((PersistentOrderedMapBuilder)object0).e.getNode$kotlinx_collections_immutable(), kotlinx.collections.immutable.implementations.persistentOrderedMap.PersistentOrderedMapBuilder.equals.2.INSTANCE);
        }
        if(((Map)object0) instanceof PersistentHashMap) {
            return persistentHashMapBuilder0.getNode$kotlinx_collections_immutable().equalsWith$kotlinx_collections_immutable(((PersistentHashMap)object0).getNode$kotlinx_collections_immutable(), kotlinx.collections.immutable.implementations.persistentOrderedMap.PersistentOrderedMapBuilder.equals.3.INSTANCE);
        }
        return ((Map)object0) instanceof PersistentHashMapBuilder ? persistentHashMapBuilder0.getNode$kotlinx_collections_immutable().equalsWith$kotlinx_collections_immutable(((PersistentHashMapBuilder)object0).getNode$kotlinx_collections_immutable(), kotlinx.collections.immutable.implementations.persistentOrderedMap.PersistentOrderedMapBuilder.equals.4.INSTANCE) : e.INSTANCE.equals$kotlinx_collections_immutable(this, ((Map)object0));

        @Metadata(d1 = {"\u0000\u0018\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000B\n\u0002\b\u0003\u0010\t\u001A\u00020\u0006\"\u0004\b\u0000\u0010\u0000\"\u0004\b\u0001\u0010\u00012\f\u0010\u0003\u001A\b\u0012\u0004\u0012\u00028\u00010\u00022\u0010\u0010\u0005\u001A\f\u0012\b\b\u0001\u0012\u0004\u0018\u00010\u00040\u0002H\n¢\u0006\u0004\b\u0007\u0010\b"}, d2 = {"K", "V", "Lkotlinx/collections/immutable/implementations/persistentOrderedMap/a;", "a", "", "b", "", "invoke", "(Lkotlinx/collections/immutable/implementations/persistentOrderedMap/a;Lkotlinx/collections/immutable/implementations/persistentOrderedMap/a;)Ljava/lang/Boolean;", "<anonymous>"}, k = 3, mv = {1, 9, 0})
        final class kotlinx.collections.immutable.implementations.persistentOrderedMap.PersistentOrderedMapBuilder.equals.1 extends Lambda implements U7.p {
            public static final kotlinx.collections.immutable.implementations.persistentOrderedMap.PersistentOrderedMapBuilder.equals.1 INSTANCE;

            static {
                kotlinx.collections.immutable.implementations.persistentOrderedMap.PersistentOrderedMapBuilder.equals.1.INSTANCE = new kotlinx.collections.immutable.implementations.persistentOrderedMap.PersistentOrderedMapBuilder.equals.1();
            }

            public kotlinx.collections.immutable.implementations.persistentOrderedMap.PersistentOrderedMapBuilder.equals.1() {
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
        final class kotlinx.collections.immutable.implementations.persistentOrderedMap.PersistentOrderedMapBuilder.equals.2 extends Lambda implements U7.p {
            public static final kotlinx.collections.immutable.implementations.persistentOrderedMap.PersistentOrderedMapBuilder.equals.2 INSTANCE;

            static {
                kotlinx.collections.immutable.implementations.persistentOrderedMap.PersistentOrderedMapBuilder.equals.2.INSTANCE = new kotlinx.collections.immutable.implementations.persistentOrderedMap.PersistentOrderedMapBuilder.equals.2();
            }

            public kotlinx.collections.immutable.implementations.persistentOrderedMap.PersistentOrderedMapBuilder.equals.2() {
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
        final class kotlinx.collections.immutable.implementations.persistentOrderedMap.PersistentOrderedMapBuilder.equals.3 extends Lambda implements U7.p {
            public static final kotlinx.collections.immutable.implementations.persistentOrderedMap.PersistentOrderedMapBuilder.equals.3 INSTANCE;

            static {
                kotlinx.collections.immutable.implementations.persistentOrderedMap.PersistentOrderedMapBuilder.equals.3.INSTANCE = new kotlinx.collections.immutable.implementations.persistentOrderedMap.PersistentOrderedMapBuilder.equals.3();
            }

            public kotlinx.collections.immutable.implementations.persistentOrderedMap.PersistentOrderedMapBuilder.equals.3() {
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
        final class kotlinx.collections.immutable.implementations.persistentOrderedMap.PersistentOrderedMapBuilder.equals.4 extends Lambda implements U7.p {
            public static final kotlinx.collections.immutable.implementations.persistentOrderedMap.PersistentOrderedMapBuilder.equals.4 INSTANCE;

            static {
                kotlinx.collections.immutable.implementations.persistentOrderedMap.PersistentOrderedMapBuilder.equals.4.INSTANCE = new kotlinx.collections.immutable.implementations.persistentOrderedMap.PersistentOrderedMapBuilder.equals.4();
            }

            public kotlinx.collections.immutable.implementations.persistentOrderedMap.PersistentOrderedMapBuilder.equals.4() {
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

    @Override
    public Object get(Object object0) {
        a a0 = (a)this.e.get(object0);
        return a0 == null ? null : a0.getValue();
    }

    @Override  // kotlin.collections.p
    public Set getEntries() {
        return new d(this);
    }

    public final Object getFirstKey$kotlinx_collections_immutable() {
        return this.c;
    }

    public final PersistentHashMapBuilder getHashMapBuilder$kotlinx_collections_immutable() {
        return this.e;
    }

    @Override  // kotlin.collections.p
    public Set getKeys() {
        return new f(this);
    }

    @Override  // kotlin.collections.p
    public int getSize() {
        return this.e.size();
    }

    @Override  // kotlin.collections.p
    public Collection getValues() {
        return new i(this);
    }

    @Override
    public int hashCode() {
        return e.INSTANCE.hashCode$kotlinx_collections_immutable(this);
    }

    @Override  // kotlin.collections.p
    public Object put(Object object0, Object object1) {
        PersistentHashMapBuilder persistentHashMapBuilder0 = this.e;
        a a0 = (a)persistentHashMapBuilder0.get(object0);
        if(a0 != null) {
            if(a0.getValue() == object1) {
                return object1;
            }
            persistentHashMapBuilder0.put(object0, a0.withValue(object1));
            return a0.getValue();
        }
        if(this.isEmpty()) {
            this.c = object0;
            this.d = object0;
            persistentHashMapBuilder0.put(object0, new a(object1));
            return null;
        }
        Object object2 = this.d;
        Object object3 = persistentHashMapBuilder0.get(object2);
        A.checkNotNull(object3);
        ((a)object3).getHasNext();
        persistentHashMapBuilder0.put(object2, ((a)object3).withNext(object0));
        persistentHashMapBuilder0.put(object0, new a(object1, object2));
        this.d = object0;
        return null;
    }

    @Override
    public Object remove(Object object0) {
        PersistentHashMapBuilder persistentHashMapBuilder0 = this.e;
        a a0 = (a)persistentHashMapBuilder0.remove(object0);
        if(a0 == null) {
            return null;
        }
        if(a0.getHasPrevious()) {
            Object object1 = persistentHashMapBuilder0.get(a0.getPrevious());
            A.checkNotNull(object1);
            persistentHashMapBuilder0.put(a0.getPrevious(), ((a)object1).withNext(a0.getNext()));
        }
        else {
            this.c = a0.getNext();
        }
        if(a0.getHasNext()) {
            Object object2 = persistentHashMapBuilder0.get(a0.getNext());
            A.checkNotNull(object2);
            persistentHashMapBuilder0.put(a0.getNext(), ((a)object2).withPrevious(a0.getPrevious()));
            return a0.getValue();
        }
        this.d = a0.getPrevious();
        return a0.getValue();
    }

    @Override
    public final boolean remove(Object object0, Object object1) {
        a a0 = (a)this.e.get(object0);
        if(a0 == null) {
            return false;
        }
        if(A.areEqual(a0.getValue(), object1)) {
            this.remove(object0);
            return true;
        }
        return false;
    }
}

