package kotlinx.collections.immutable.implementations.immutableList;

import D8.e;
import D8.j;
import D8.l;
import F8.d;
import java.util.Arrays;
import java.util.Collection;
import java.util.ListIterator;
import kotlin.collections.G;
import kotlin.collections.b0;
import kotlin.jvm.internal.A;

public final class i extends AbstractPersistentList implements e {
    public static final h Companion;
    public final Object[] b;
    public static final i c;

    static {
        i.Companion = new h(null);
        i.c = new i(new Object[0]);
    }

    public i(Object[] arr_object) {
        A.checkNotNullParameter(arr_object, "buffer");
        super();
        this.b = arr_object;
    }

    public static final i access$getEMPTY$cp() {
        return i.c;
    }

    @Override  // kotlinx.collections.immutable.implementations.immutableList.AbstractPersistentList
    public D8.i add(Object object0) {
        return this.add(object0);
    }

    @Override  // kotlinx.collections.immutable.implementations.immutableList.AbstractPersistentList
    public l add(int v, Object object0) {
        d.checkPositionIndex$kotlinx_collections_immutable(v, this.size());
        if(v == this.size()) {
            return this.add(object0);
        }
        Object[] arr_object = this.b;
        if(this.size() < 0x20) {
            Object[] arr_object1 = new Object[this.size() + 1];
            G.copyInto$default(this.b, arr_object1, 0, 0, v, 6, null);
            G.copyInto(arr_object, arr_object1, v + 1, v, this.size());
            arr_object1[v] = object0;
            return new i(arr_object1);
        }
        Object[] arr_object2 = Arrays.copyOf(arr_object, arr_object.length);
        A.checkNotNullExpressionValue(arr_object2, "copyOf(...)");
        G.copyInto(arr_object, arr_object2, v + 1, v, this.size() - 1);
        arr_object2[v] = object0;
        return new kotlinx.collections.immutable.implementations.immutableList.d(arr_object2, k.presizedBufferWith(arr_object[0x1F]), this.size() + 1, 0);
    }

    @Override  // kotlinx.collections.immutable.implementations.immutableList.AbstractPersistentList
    public l add(Object object0) {
        Object[] arr_object = this.b;
        if(this.size() < 0x20) {
            Object[] arr_object1 = Arrays.copyOf(arr_object, this.size() + 1);
            A.checkNotNullExpressionValue(arr_object1, "copyOf(...)");
            arr_object1[this.size()] = object0;
            return new i(arr_object1);
        }
        return new kotlinx.collections.immutable.implementations.immutableList.d(arr_object, k.presizedBufferWith(object0), this.size() + 1, 0);
    }

    @Override  // kotlinx.collections.immutable.implementations.immutableList.AbstractPersistentList
    public D8.i addAll(Collection collection0) {
        return this.addAll(collection0);
    }

    @Override  // kotlinx.collections.immutable.implementations.immutableList.AbstractPersistentList
    public l addAll(int v, Collection collection0) {
        A.checkNotNullParameter(collection0, "c");
        d.checkPositionIndex$kotlinx_collections_immutable(v, this.size());
        if(collection0.size() + this.size() <= 0x20) {
            Object[] arr_object = new Object[collection0.size() + this.size()];
            G.copyInto$default(this.b, arr_object, 0, 0, v, 6, null);
            G.copyInto(this.b, arr_object, collection0.size() + v, v, this.size());
            for(Object object0: collection0) {
                arr_object[v] = object0;
                ++v;
            }
            return new i(arr_object);
        }
        j j0 = this.builder();
        j0.addAll(v, collection0);
        return ((PersistentVectorBuilder)j0).build();
    }

    @Override  // kotlinx.collections.immutable.implementations.immutableList.AbstractPersistentList
    public l addAll(Collection collection0) {
        A.checkNotNullParameter(collection0, "elements");
        if(collection0.size() + this.size() <= 0x20) {
            Object[] arr_object = Arrays.copyOf(this.b, collection0.size() + this.size());
            A.checkNotNullExpressionValue(arr_object, "copyOf(...)");
            int v = this.size();
            for(Object object0: collection0) {
                arr_object[v] = object0;
                ++v;
            }
            return new i(arr_object);
        }
        j j0 = this.builder();
        j0.addAll(collection0);
        return ((PersistentVectorBuilder)j0).build();
    }

    @Override  // kotlinx.collections.immutable.implementations.immutableList.AbstractPersistentList
    public D8.h builder() {
        return this.builder();
    }

    @Override  // kotlinx.collections.immutable.implementations.immutableList.AbstractPersistentList
    public j builder() {
        return new PersistentVectorBuilder(this, null, this.b, 0);
    }

    @Override  // kotlin.collections.g
    public Object get(int v) {
        d.checkElementIndex$kotlinx_collections_immutable(v, this.size());
        return this.b[v];
    }

    @Override  // kotlin.collections.g
    public int getSize() {
        return this.b.length;
    }

    @Override  // kotlin.collections.g
    public int indexOf(Object object0) {
        return b0.indexOf(this.b, object0);
    }

    @Override  // kotlin.collections.g
    public int lastIndexOf(Object object0) {
        return b0.lastIndexOf(this.b, object0);
    }

    @Override  // kotlin.collections.g
    public ListIterator listIterator(int v) {
        d.checkPositionIndex$kotlinx_collections_immutable(v, this.size());
        return new b(this.b, v, this.size());
    }

    @Override  // kotlinx.collections.immutable.implementations.immutableList.AbstractPersistentList
    public D8.i removeAll(U7.l l0) {
        return this.removeAll(l0);
    }

    @Override  // kotlinx.collections.immutable.implementations.immutableList.AbstractPersistentList
    public l removeAll(U7.l l0) {
        A.checkNotNullParameter(l0, "predicate");
        int v = this.size();
        int v1 = this.size();
        Object[] arr_object = this.b;
        Object[] arr_object1 = arr_object;
        boolean z = false;
        for(int v2 = 0; v2 < v1; ++v2) {
            Object object0 = arr_object[v2];
            if(!((Boolean)l0.invoke(object0)).booleanValue()) {
                if(z) {
                    arr_object1[v] = object0;
                    ++v;
                }
            }
            else if(!z) {
                arr_object1 = Arrays.copyOf(arr_object, arr_object.length);
                A.checkNotNullExpressionValue(arr_object1, "copyOf(...)");
                z = true;
                v = v2;
            }
        }
        if(v == this.size()) {
            return this;
        }
        return v == 0 ? i.c : new i(G.copyOfRange(arr_object1, 0, v));
    }

    @Override  // kotlinx.collections.immutable.implementations.immutableList.AbstractPersistentList
    public l removeAt(int v) {
        d.checkElementIndex$kotlinx_collections_immutable(v, this.size());
        if(this.size() == 1) {
            return i.c;
        }
        Object[] arr_object = Arrays.copyOf(this.b, this.size() - 1);
        A.checkNotNullExpressionValue(arr_object, "copyOf(...)");
        G.copyInto(this.b, arr_object, v, v + 1, this.size());
        return new i(arr_object);
    }

    @Override  // kotlinx.collections.immutable.implementations.immutableList.AbstractPersistentList
    public l set(int v, Object object0) {
        d.checkElementIndex$kotlinx_collections_immutable(v, this.size());
        Object[] arr_object = Arrays.copyOf(this.b, this.b.length);
        A.checkNotNullExpressionValue(arr_object, "copyOf(...)");
        arr_object[v] = object0;
        return new i(arr_object);
    }
}

