package kotlinx.collections.immutable.implementations.persistentOrderedSet;

import D8.i;
import D8.o;
import D8.p;
import F8.c;
import java.util.Iterator;
import java.util.Set;
import kotlin.Metadata;
import kotlin.collections.q;
import kotlin.jvm.internal.A;
import kotlin.jvm.internal.Lambda;
import kotlinx.collections.immutable.implementations.immutableMap.PersistentHashMap;
import kotlinx.collections.immutable.implementations.immutableMap.PersistentHashMapBuilder;

public final class PersistentOrderedSetBuilder extends q implements o {
    public PersistentOrderedSet b;
    public Object c;
    public Object d;
    public final PersistentHashMapBuilder e;

    public PersistentOrderedSetBuilder(PersistentOrderedSet persistentOrderedSet0) {
        A.checkNotNullParameter(persistentOrderedSet0, "set");
        super();
        this.b = persistentOrderedSet0;
        this.c = persistentOrderedSet0.getFirstElement$kotlinx_collections_immutable();
        this.d = this.b.getLastElement$kotlinx_collections_immutable();
        this.e = this.b.getHashMap$kotlinx_collections_immutable().builder();
    }

    @Override  // kotlin.collections.q
    public boolean add(Object object0) {
        PersistentHashMapBuilder persistentHashMapBuilder0 = this.e;
        if(persistentHashMapBuilder0.containsKey(object0)) {
            return false;
        }
        if(this.isEmpty()) {
            this.c = object0;
            this.d = object0;
            persistentHashMapBuilder0.put(object0, new a());
            return true;
        }
        Object object1 = persistentHashMapBuilder0.get(this.d);
        A.checkNotNull(object1);
        persistentHashMapBuilder0.put(this.d, ((a)object1).withNext(object0));
        persistentHashMapBuilder0.put(object0, new a(this.d));
        this.d = object0;
        return true;
    }

    @Override  // D8.o
    public i build() {
        return this.build();
    }

    @Override  // D8.o
    public p build() {
        PersistentOrderedSet persistentOrderedSet0;
        PersistentHashMap persistentHashMap0 = this.e.build();
        if(persistentHashMap0 == this.b.getHashMap$kotlinx_collections_immutable()) {
            boolean z = this.c != this.b.getFirstElement$kotlinx_collections_immutable();
            boolean z1 = this.d != this.b.getLastElement$kotlinx_collections_immutable();
            persistentOrderedSet0 = this.b;
        }
        else {
            persistentOrderedSet0 = new PersistentOrderedSet(this.c, this.d, persistentHashMap0);
        }
        this.b = persistentOrderedSet0;
        return persistentOrderedSet0;
    }

    @Override
    public void clear() {
        this.e.clear();
        this.c = c.INSTANCE;
        this.d = c.INSTANCE;
    }

    @Override
    public boolean contains(Object object0) {
        return this.e.containsKey(object0);
    }

    @Override
    public boolean equals(Object object0) {
        if(object0 == this) {
            return true;
        }
        if(!(object0 instanceof Set)) {
            return false;
        }
        if(this.size() != ((Set)object0).size()) {
            return false;
        }
        PersistentHashMapBuilder persistentHashMapBuilder0 = this.e;
        if(((Set)object0) instanceof PersistentOrderedSet) {
            return persistentHashMapBuilder0.getNode$kotlinx_collections_immutable().equalsWith$kotlinx_collections_immutable(((PersistentOrderedSet)object0).getHashMap$kotlinx_collections_immutable().getNode$kotlinx_collections_immutable(), kotlinx.collections.immutable.implementations.persistentOrderedSet.PersistentOrderedSetBuilder.equals.1.INSTANCE);
        }
        return ((Set)object0) instanceof PersistentOrderedSetBuilder ? persistentHashMapBuilder0.getNode$kotlinx_collections_immutable().equalsWith$kotlinx_collections_immutable(((PersistentOrderedSetBuilder)object0).e.getNode$kotlinx_collections_immutable(), kotlinx.collections.immutable.implementations.persistentOrderedSet.PersistentOrderedSetBuilder.equals.2.INSTANCE) : super.equals(object0);

        @Metadata(d1 = {"\u0000\u0012\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000B\n\u0002\b\u0003\u0010\u0007\u001A\u00020\u0004\"\u0004\b\u0000\u0010\u00002\u0006\u0010\u0002\u001A\u00020\u00012\u0006\u0010\u0003\u001A\u00020\u0001H\n¢\u0006\u0004\b\u0005\u0010\u0006"}, d2 = {"E", "Lkotlinx/collections/immutable/implementations/persistentOrderedSet/a;", "<anonymous parameter 0>", "<anonymous parameter 1>", "", "invoke", "(Lkotlinx/collections/immutable/implementations/persistentOrderedSet/a;Lkotlinx/collections/immutable/implementations/persistentOrderedSet/a;)Ljava/lang/Boolean;", "<anonymous>"}, k = 3, mv = {1, 9, 0})
        final class kotlinx.collections.immutable.implementations.persistentOrderedSet.PersistentOrderedSetBuilder.equals.1 extends Lambda implements U7.p {
            public static final kotlinx.collections.immutable.implementations.persistentOrderedSet.PersistentOrderedSetBuilder.equals.1 INSTANCE;

            static {
                kotlinx.collections.immutable.implementations.persistentOrderedSet.PersistentOrderedSetBuilder.equals.1.INSTANCE = new kotlinx.collections.immutable.implementations.persistentOrderedSet.PersistentOrderedSetBuilder.equals.1();
            }

            public kotlinx.collections.immutable.implementations.persistentOrderedSet.PersistentOrderedSetBuilder.equals.1() {
                super(2);
            }

            public final Boolean invoke(a a0, a a1) {
                A.checkNotNullParameter(a0, "<anonymous parameter 0>");
                A.checkNotNullParameter(a1, "<anonymous parameter 1>");
                return true;
            }

            @Override  // U7.p
            public Object invoke(Object object0, Object object1) {
                return this.invoke(((a)object0), ((a)object1));
            }
        }


        @Metadata(d1 = {"\u0000\u0012\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000B\n\u0002\b\u0003\u0010\u0007\u001A\u00020\u0004\"\u0004\b\u0000\u0010\u00002\u0006\u0010\u0002\u001A\u00020\u00012\u0006\u0010\u0003\u001A\u00020\u0001H\n¢\u0006\u0004\b\u0005\u0010\u0006"}, d2 = {"E", "Lkotlinx/collections/immutable/implementations/persistentOrderedSet/a;", "<anonymous parameter 0>", "<anonymous parameter 1>", "", "invoke", "(Lkotlinx/collections/immutable/implementations/persistentOrderedSet/a;Lkotlinx/collections/immutable/implementations/persistentOrderedSet/a;)Ljava/lang/Boolean;", "<anonymous>"}, k = 3, mv = {1, 9, 0})
        final class kotlinx.collections.immutable.implementations.persistentOrderedSet.PersistentOrderedSetBuilder.equals.2 extends Lambda implements U7.p {
            public static final kotlinx.collections.immutable.implementations.persistentOrderedSet.PersistentOrderedSetBuilder.equals.2 INSTANCE;

            static {
                kotlinx.collections.immutable.implementations.persistentOrderedSet.PersistentOrderedSetBuilder.equals.2.INSTANCE = new kotlinx.collections.immutable.implementations.persistentOrderedSet.PersistentOrderedSetBuilder.equals.2();
            }

            public kotlinx.collections.immutable.implementations.persistentOrderedSet.PersistentOrderedSetBuilder.equals.2() {
                super(2);
            }

            public final Boolean invoke(a a0, a a1) {
                A.checkNotNullParameter(a0, "<anonymous parameter 0>");
                A.checkNotNullParameter(a1, "<anonymous parameter 1>");
                return true;
            }

            @Override  // U7.p
            public Object invoke(Object object0, Object object1) {
                return this.invoke(((a)object0), ((a)object1));
            }
        }

    }

    public final Object getFirstElement$kotlinx_collections_immutable() {
        return this.c;
    }

    public final PersistentHashMapBuilder getHashMapBuilder$kotlinx_collections_immutable() {
        return this.e;
    }

    @Override  // kotlin.collections.q
    public int getSize() {
        return this.e.size();
    }

    @Override
    public int hashCode() {
        return super.hashCode();
    }

    @Override
    public Iterator iterator() {
        return new d(this);
    }

    @Override
    public boolean remove(Object object0) {
        PersistentHashMapBuilder persistentHashMapBuilder0 = this.e;
        a a0 = (a)persistentHashMapBuilder0.remove(object0);
        if(a0 == null) {
            return false;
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
            return true;
        }
        this.d = a0.getPrevious();
        return true;
    }

    public final void setFirstElement$kotlinx_collections_immutable(Object object0) {
        this.c = object0;
    }
}

