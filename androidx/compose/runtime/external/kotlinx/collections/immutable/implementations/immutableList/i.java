package androidx.compose.runtime.external.kotlinx.collections.immutable.implementations.immutableList;

import H.d;
import H.g;
import H.j;
import U7.l;
import java.util.Arrays;
import java.util.Collection;
import java.util.ListIterator;
import kotlin.collections.G;
import kotlin.collections.b0;
import kotlin.jvm.internal.A;

public final class i extends AbstractPersistentList implements d {
    public static final int $stable;
    public static final h Companion;
    public final Object[] b;
    public static final i c;

    static {
        i.Companion = new h(null);
        i.$stable = 8;
        i.c = new i(new Object[0]);
    }

    public i(Object[] arr_object) {
        super();
        this.b = arr_object;
    }

    public static final i access$getEMPTY$cp() {
        return i.c;
    }

    @Override  // androidx.compose.runtime.external.kotlinx.collections.immutable.implementations.immutableList.AbstractPersistentList
    public H.h add(Object object0) {
        return this.add(object0);
    }

    @Override  // androidx.compose.runtime.external.kotlinx.collections.immutable.implementations.immutableList.AbstractPersistentList
    public j add(int v, Object object0) {
        M.d.checkPositionIndex$runtime_release(v, this.size());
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
        A.checkNotNullExpressionValue(arr_object2, "copyOf(this, size)");
        G.copyInto(arr_object, arr_object2, v + 1, v, this.size() - 1);
        arr_object2[v] = object0;
        return new androidx.compose.runtime.external.kotlinx.collections.immutable.implementations.immutableList.d(arr_object2, k.presizedBufferWith(arr_object[0x1F]), this.size() + 1, 0);
    }

    @Override  // androidx.compose.runtime.external.kotlinx.collections.immutable.implementations.immutableList.AbstractPersistentList
    public j add(Object object0) {
        Object[] arr_object = this.b;
        if(this.size() < 0x20) {
            Object[] arr_object1 = Arrays.copyOf(arr_object, this.size() + 1);
            A.checkNotNullExpressionValue(arr_object1, "copyOf(this, newSize)");
            arr_object1[this.size()] = object0;
            return new i(arr_object1);
        }
        return new androidx.compose.runtime.external.kotlinx.collections.immutable.implementations.immutableList.d(arr_object, k.presizedBufferWith(object0), this.size() + 1, 0);
    }

    @Override  // androidx.compose.runtime.external.kotlinx.collections.immutable.implementations.immutableList.AbstractPersistentList
    public H.h addAll(Collection collection0) {
        return this.addAll(collection0);
    }

    @Override  // androidx.compose.runtime.external.kotlinx.collections.immutable.implementations.immutableList.AbstractPersistentList
    public j addAll(int v, Collection collection0) {
        M.d.checkPositionIndex$runtime_release(v, this.size());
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
        H.i i0 = this.builder();
        i0.addAll(v, collection0);
        return ((PersistentVectorBuilder)i0).build();
    }

    @Override  // androidx.compose.runtime.external.kotlinx.collections.immutable.implementations.immutableList.AbstractPersistentList
    public j addAll(Collection collection0) {
        if(collection0.size() + this.size() <= 0x20) {
            Object[] arr_object = Arrays.copyOf(this.b, collection0.size() + this.size());
            A.checkNotNullExpressionValue(arr_object, "copyOf(this, newSize)");
            int v = this.size();
            for(Object object0: collection0) {
                arr_object[v] = object0;
                ++v;
            }
            return new i(arr_object);
        }
        H.i i0 = this.builder();
        i0.addAll(collection0);
        return ((PersistentVectorBuilder)i0).build();
    }

    @Override  // androidx.compose.runtime.external.kotlinx.collections.immutable.implementations.immutableList.AbstractPersistentList
    public g builder() {
        return this.builder();
    }

    @Override  // androidx.compose.runtime.external.kotlinx.collections.immutable.implementations.immutableList.AbstractPersistentList
    public H.i builder() {
        return new PersistentVectorBuilder(this, null, this.b, 0);
    }

    @Override  // kotlin.collections.g
    public Object get(int v) {
        M.d.checkElementIndex$runtime_release(v, this.size());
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
        M.d.checkPositionIndex$runtime_release(v, this.size());
        return new b(this.b, v, this.size());
    }

    @Override  // androidx.compose.runtime.external.kotlinx.collections.immutable.implementations.immutableList.AbstractPersistentList
    public H.h removeAll(l l0) {
        return this.removeAll(l0);
    }

    @Override  // androidx.compose.runtime.external.kotlinx.collections.immutable.implementations.immutableList.AbstractPersistentList
    public j removeAll(l l0) {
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
                A.checkNotNullExpressionValue(arr_object1, "copyOf(this, size)");
                z = true;
                v = v2;
            }
        }
        if(v == this.size()) {
            return this;
        }
        return v == 0 ? i.c : new i(G.copyOfRange(arr_object1, 0, v));
    }

    @Override  // androidx.compose.runtime.external.kotlinx.collections.immutable.implementations.immutableList.AbstractPersistentList
    public j removeAt(int v) {
        M.d.checkElementIndex$runtime_release(v, this.size());
        if(this.size() == 1) {
            return i.c;
        }
        Object[] arr_object = Arrays.copyOf(this.b, this.size() - 1);
        A.checkNotNullExpressionValue(arr_object, "copyOf(this, newSize)");
        G.copyInto(this.b, arr_object, v, v + 1, this.size());
        return new i(arr_object);
    }

    @Override  // androidx.compose.runtime.external.kotlinx.collections.immutable.implementations.immutableList.AbstractPersistentList
    public j set(int v, Object object0) {
        M.d.checkElementIndex$runtime_release(v, this.size());
        Object[] arr_object = Arrays.copyOf(this.b, this.b.length);
        A.checkNotNullExpressionValue(arr_object, "copyOf(this, size)");
        arr_object[v] = object0;
        return new i(arr_object);
    }
}

