package kotlinx.collections.immutable.implementations.persistentOrderedSet;

import D8.h;
import D8.i;
import D8.o;
import D8.p;
import F8.c;
import U7.l;
import java.util.Collection;
import java.util.Iterator;
import java.util.Set;
import kotlin.Metadata;
import kotlin.collections.n0;
import kotlin.collections.s;
import kotlin.jvm.internal.A;
import kotlin.jvm.internal.Lambda;
import kotlinx.collections.immutable.implementations.immutableMap.PersistentHashMap;

public final class PersistentOrderedSet extends s implements p {
    public static final b Companion;
    public final Object b;
    public final Object c;
    public final PersistentHashMap d;
    public static final PersistentOrderedSet e;

    static {
        PersistentOrderedSet.Companion = new b(null);
        PersistentHashMap persistentHashMap0 = PersistentHashMap.Companion.emptyOf$kotlinx_collections_immutable();
        PersistentOrderedSet.e = new PersistentOrderedSet(c.INSTANCE, c.INSTANCE, persistentHashMap0);
    }

    public PersistentOrderedSet(Object object0, Object object1, PersistentHashMap persistentHashMap0) {
        A.checkNotNullParameter(persistentHashMap0, "hashMap");
        super();
        this.b = object0;
        this.c = object1;
        this.d = persistentHashMap0;
    }

    @Override  // D8.p
    public i add(Object object0) {
        return this.add(object0);
    }

    @Override  // D8.p
    public p add(Object object0) {
        PersistentHashMap persistentHashMap0 = this.d;
        if(persistentHashMap0.containsKey(object0)) {
            return this;
        }
        if(this.isEmpty()) {
            return new PersistentOrderedSet(object0, object0, persistentHashMap0.put(object0, new a()));
        }
        Object object1 = persistentHashMap0.get(this.c);
        A.checkNotNull(object1);
        a a0 = ((a)object1).withNext(object0);
        PersistentHashMap persistentHashMap1 = persistentHashMap0.put(this.c, a0).put(object0, new a(this.c));
        return new PersistentOrderedSet(this.b, object0, persistentHashMap1);
    }

    @Override  // D8.p
    public i addAll(Collection collection0) {
        return this.addAll(collection0);
    }

    @Override  // D8.p
    public p addAll(Collection collection0) {
        A.checkNotNullParameter(collection0, "elements");
        o o0 = this.builder();
        o0.addAll(collection0);
        return o0.build();
    }

    @Override  // D8.p
    public h builder() {
        return this.builder();
    }

    @Override  // D8.p
    public o builder() {
        return new PersistentOrderedSetBuilder(this);
    }

    @Override  // D8.p
    public i clear() {
        return this.clear();
    }

    @Override  // D8.p
    public p clear() {
        return PersistentOrderedSet.Companion.emptyOf$kotlinx_collections_immutable();
    }

    @Override  // kotlin.collections.a
    public boolean contains(Object object0) {
        return this.d.containsKey(object0);
    }

    @Override  // kotlin.collections.s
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
        PersistentHashMap persistentHashMap0 = this.d;
        if(((Set)object0) instanceof PersistentOrderedSet) {
            return persistentHashMap0.getNode$kotlinx_collections_immutable().equalsWith$kotlinx_collections_immutable(((PersistentOrderedSet)object0).d.getNode$kotlinx_collections_immutable(), kotlinx.collections.immutable.implementations.persistentOrderedSet.PersistentOrderedSet.equals.1.INSTANCE);
        }
        return ((Set)object0) instanceof PersistentOrderedSetBuilder ? persistentHashMap0.getNode$kotlinx_collections_immutable().equalsWith$kotlinx_collections_immutable(((PersistentOrderedSetBuilder)object0).getHashMapBuilder$kotlinx_collections_immutable().getNode$kotlinx_collections_immutable(), kotlinx.collections.immutable.implementations.persistentOrderedSet.PersistentOrderedSet.equals.2.INSTANCE) : super.equals(object0);

        @Metadata(d1 = {"\u0000\u0012\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000B\n\u0002\b\u0003\u0010\u0007\u001A\u00020\u0004\"\u0004\b\u0000\u0010\u00002\u0006\u0010\u0002\u001A\u00020\u00012\u0006\u0010\u0003\u001A\u00020\u0001H\n¢\u0006\u0004\b\u0005\u0010\u0006"}, d2 = {"E", "Lkotlinx/collections/immutable/implementations/persistentOrderedSet/a;", "<anonymous parameter 0>", "<anonymous parameter 1>", "", "invoke", "(Lkotlinx/collections/immutable/implementations/persistentOrderedSet/a;Lkotlinx/collections/immutable/implementations/persistentOrderedSet/a;)Ljava/lang/Boolean;", "<anonymous>"}, k = 3, mv = {1, 9, 0})
        final class kotlinx.collections.immutable.implementations.persistentOrderedSet.PersistentOrderedSet.equals.1 extends Lambda implements U7.p {
            public static final kotlinx.collections.immutable.implementations.persistentOrderedSet.PersistentOrderedSet.equals.1 INSTANCE;

            static {
                kotlinx.collections.immutable.implementations.persistentOrderedSet.PersistentOrderedSet.equals.1.INSTANCE = new kotlinx.collections.immutable.implementations.persistentOrderedSet.PersistentOrderedSet.equals.1();
            }

            public kotlinx.collections.immutable.implementations.persistentOrderedSet.PersistentOrderedSet.equals.1() {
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
        final class kotlinx.collections.immutable.implementations.persistentOrderedSet.PersistentOrderedSet.equals.2 extends Lambda implements U7.p {
            public static final kotlinx.collections.immutable.implementations.persistentOrderedSet.PersistentOrderedSet.equals.2 INSTANCE;

            static {
                kotlinx.collections.immutable.implementations.persistentOrderedSet.PersistentOrderedSet.equals.2.INSTANCE = new kotlinx.collections.immutable.implementations.persistentOrderedSet.PersistentOrderedSet.equals.2();
            }

            public kotlinx.collections.immutable.implementations.persistentOrderedSet.PersistentOrderedSet.equals.2() {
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
        return this.b;
    }

    public final PersistentHashMap getHashMap$kotlinx_collections_immutable() {
        return this.d;
    }

    public final Object getLastElement$kotlinx_collections_immutable() {
        return this.c;
    }

    @Override  // kotlin.collections.a
    public int getSize() {
        return this.d.size();
    }

    @Override  // kotlin.collections.s
    public int hashCode() {
        return super.hashCode();
    }

    @Override  // kotlin.collections.s
    public Iterator iterator() {
        return new kotlinx.collections.immutable.implementations.persistentOrderedSet.c(this.b, this.d);
    }

    @Override  // D8.p
    public i remove(Object object0) {
        return this.remove(object0);
    }

    @Override  // D8.p
    public p remove(Object object0) {
        PersistentHashMap persistentHashMap0 = this.d;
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
        Object object3 = a0.getHasPrevious() ? this.b : a0.getNext();
        return a0.getHasNext() ? new PersistentOrderedSet(object3, this.c, persistentHashMap1) : new PersistentOrderedSet(object3, a0.getPrevious(), persistentHashMap1);
    }

    @Override  // D8.p
    public i removeAll(l l0) {
        return this.removeAll(l0);
    }

    @Override  // D8.p
    public i removeAll(Collection collection0) {
        return this.removeAll(collection0);
    }

    @Override  // D8.p
    public p removeAll(l l0) {
        A.checkNotNullParameter(l0, "predicate");
        o o0 = this.builder();
        n0.removeAll(o0, l0);
        return o0.build();
    }

    @Override  // D8.p
    public p removeAll(Collection collection0) {
        A.checkNotNullParameter(collection0, "elements");
        o o0 = this.builder();
        o0.removeAll(collection0);
        return o0.build();
    }

    @Override  // D8.p
    public i retainAll(Collection collection0) {
        return this.retainAll(collection0);
    }

    @Override  // D8.p
    public p retainAll(Collection collection0) {
        A.checkNotNullParameter(collection0, "elements");
        o o0 = this.builder();
        o0.retainAll(collection0);
        return o0.build();
    }
}

