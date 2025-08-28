package androidx.compose.runtime.external.kotlinx.collections.immutable.implementations.immutableList;

import H.g;
import H.h;
import H.i;
import H.j;
import U7.l;
import androidx.compose.runtime.T0;
import java.util.Arrays;
import java.util.ListIterator;
import kotlin.collections.G;
import kotlin.jvm.internal.A;

public final class d extends AbstractPersistentList {
    public static final int $stable = 8;
    public final Object[] b;
    public final Object[] c;
    public final int d;
    public final int e;

    public d(Object[] arr_object, Object[] arr_object1, int v, int v1) {
        super();
        this.b = arr_object;
        this.c = arr_object1;
        this.d = v;
        this.e = v1;
        if(this.size() <= 0x20) {
            T0.throwIllegalArgumentException(("Trie-based persistent vector should have at least 33 elements, got " + this.size()));
        }
    }

    public static Object[] a(Object[] arr_object, int v, int v1, Object object0, c c0) {
        Object[] arr_object1;
        int v2 = v1 >> v & 0x1F;
        if(v == 0) {
            if(v2 == 0) {
                arr_object1 = new Object[0x20];
            }
            else {
                arr_object1 = Arrays.copyOf(arr_object, 0x20);
                A.checkNotNullExpressionValue(arr_object1, "copyOf(this, newSize)");
            }
            G.copyInto(arr_object, arr_object1, v2 + 1, v2, 0x1F);
            c0.setValue(arr_object[0x1F]);
            arr_object1[v2] = object0;
            return arr_object1;
        }
        Object[] arr_object2 = Arrays.copyOf(arr_object, 0x20);
        A.checkNotNullExpressionValue(arr_object2, "copyOf(this, newSize)");
        Object object1 = arr_object[v2];
        A.checkNotNull(object1, "null cannot be cast to non-null type kotlin.Array<kotlin.Any?>");
        arr_object2[v2] = d.a(((Object[])object1), v - 5, v1, object0, c0);
        while(true) {
            ++v2;
            if(v2 >= 0x20 || arr_object2[v2] == null) {
                break;
            }
            Object object2 = arr_object[v2];
            A.checkNotNull(object2, "null cannot be cast to non-null type kotlin.Array<kotlin.Any?>");
            arr_object2[v2] = d.a(((Object[])object2), v - 5, 0, c0.getValue(), c0);
        }
        return arr_object2;
    }

    @Override  // androidx.compose.runtime.external.kotlinx.collections.immutable.implementations.immutableList.AbstractPersistentList
    public h add(Object object0) {
        return this.add(object0);
    }

    @Override  // androidx.compose.runtime.external.kotlinx.collections.immutable.implementations.immutableList.AbstractPersistentList
    public j add(int v, Object object0) {
        M.d.checkPositionIndex$runtime_release(v, this.size());
        if(v == this.size()) {
            return this.add(object0);
        }
        int v1 = this.j();
        Object[] arr_object = this.b;
        if(v >= v1) {
            return this.b(arr_object, v - v1, object0);
        }
        c c0 = new c(null);
        return this.b(d.a(arr_object, this.e, v, object0, c0), 0, c0.getValue());
    }

    @Override  // androidx.compose.runtime.external.kotlinx.collections.immutable.implementations.immutableList.AbstractPersistentList
    public j add(Object object0) {
        int v = this.size() - this.j();
        Object[] arr_object = this.b;
        Object[] arr_object1 = this.c;
        if(v < 0x20) {
            Object[] arr_object2 = Arrays.copyOf(arr_object1, 0x20);
            A.checkNotNullExpressionValue(arr_object2, "copyOf(this, newSize)");
            arr_object2[v] = object0;
            return new d(arr_object, arr_object2, this.size() + 1, this.e);
        }
        return this.f(arr_object, arr_object1, k.presizedBufferWith(object0));
    }

    public final d b(Object[] arr_object, int v, Object object0) {
        int v1 = this.size() - this.j();
        Object[] arr_object1 = this.c;
        Object[] arr_object2 = Arrays.copyOf(arr_object1, 0x20);
        A.checkNotNullExpressionValue(arr_object2, "copyOf(this, newSize)");
        if(v1 < 0x20) {
            G.copyInto(arr_object1, arr_object2, v + 1, v, v1);
            arr_object2[v] = object0;
            return new d(arr_object, arr_object2, this.size() + 1, this.e);
        }
        Object object1 = arr_object1[0x1F];
        G.copyInto(arr_object1, arr_object2, v + 1, v, v1 - 1);
        arr_object2[v] = object0;
        return this.f(arr_object, arr_object2, k.presizedBufferWith(object1));
    }

    @Override  // androidx.compose.runtime.external.kotlinx.collections.immutable.implementations.immutableList.AbstractPersistentList
    public g builder() {
        return this.builder();
    }

    @Override  // androidx.compose.runtime.external.kotlinx.collections.immutable.implementations.immutableList.AbstractPersistentList
    public i builder() {
        return this.builder();
    }

    public PersistentVectorBuilder builder() {
        return new PersistentVectorBuilder(this, this.b, this.c, this.e);
    }

    public static Object[] e(Object[] arr_object, int v, int v1, c c0) {
        Object[] arr_object1;
        int v2 = v1 >> v & 0x1F;
        if(v == 5) {
            c0.setValue(arr_object[v2]);
            arr_object1 = null;
        }
        else {
            Object object0 = arr_object[v2];
            A.checkNotNull(object0, "null cannot be cast to non-null type kotlin.Array<kotlin.Any?>");
            arr_object1 = d.e(((Object[])object0), v - 5, v1, c0);
        }
        if(arr_object1 == null && v2 == 0) {
            return null;
        }
        Object[] arr_object2 = Arrays.copyOf(arr_object, 0x20);
        A.checkNotNullExpressionValue(arr_object2, "copyOf(this, newSize)");
        arr_object2[v2] = arr_object1;
        return arr_object2;
    }

    public final d f(Object[] arr_object, Object[] arr_object1, Object[] arr_object2) {
        return this.size() >> 5 <= 1 << this.e ? new d(this.g(arr_object, arr_object1, this.e), arr_object2, this.size() + 1, this.e) : new d(this.g(k.presizedBufferWith(arr_object), arr_object1, this.e + 5), arr_object2, this.size() + 1, this.e + 5);
    }

    public final Object[] g(Object[] arr_object, Object[] arr_object1, int v) {
        Object[] arr_object2;
        int v1 = this.size() - 1 >> v & 0x1F;
        if(arr_object == null) {
            arr_object2 = new Object[0x20];
        }
        else {
            arr_object2 = Arrays.copyOf(arr_object, 0x20);
            A.checkNotNullExpressionValue(arr_object2, "copyOf(this, newSize)");
            if(arr_object2 == null) {
                arr_object2 = new Object[0x20];
            }
        }
        if(v == 5) {
            arr_object2[v1] = arr_object1;
            return arr_object2;
        }
        arr_object2[v1] = this.g(((Object[])arr_object2[v1]), arr_object1, v - 5);
        return arr_object2;
    }

    @Override  // kotlin.collections.g
    public Object get(int v) {
        M.d.checkElementIndex$runtime_release(v, this.size());
        if(this.j() <= v) {
            return this.c[v & 0x1F];
        }
        Object[] arr_object = this.b;
        for(int v1 = this.e; v1 > 0; v1 -= 5) {
            Object object0 = arr_object[v >> v1 & 0x1F];
            A.checkNotNull(object0, "null cannot be cast to non-null type kotlin.Array<kotlin.Any?>");
            arr_object = (Object[])object0;
        }
        return arr_object[v & 0x1F];
    }

    @Override  // kotlin.collections.g
    public int getSize() {
        return this.d;
    }

    public final Object[] h(Object[] arr_object, int v, int v1, c c0) {
        Object[] arr_object1;
        int v2 = v1 >> v & 0x1F;
        int v3 = 0x1F;
        if(v == 0) {
            if(v2 == 0) {
                arr_object1 = new Object[0x20];
            }
            else {
                arr_object1 = Arrays.copyOf(arr_object, 0x20);
                A.checkNotNullExpressionValue(arr_object1, "copyOf(this, newSize)");
            }
            G.copyInto(arr_object, arr_object1, v2, v2 + 1, 0x20);
            arr_object1[0x1F] = c0.getValue();
            c0.setValue(arr_object[v2]);
            return arr_object1;
        }
        if(arr_object[0x1F] == null) {
            v3 = this.j() - 1 >> v & 0x1F;
        }
        Object[] arr_object2 = Arrays.copyOf(arr_object, 0x20);
        A.checkNotNullExpressionValue(arr_object2, "copyOf(this, newSize)");
        if(v2 + 1 <= v3) {
            while(true) {
                Object object0 = arr_object2[v3];
                A.checkNotNull(object0, "null cannot be cast to non-null type kotlin.Array<kotlin.Any?>");
                arr_object2[v3] = this.h(((Object[])object0), v - 5, 0, c0);
                if(v3 == v2 + 1) {
                    break;
                }
                --v3;
            }
        }
        Object object1 = arr_object2[v2];
        A.checkNotNull(object1, "null cannot be cast to non-null type kotlin.Array<kotlin.Any?>");
        arr_object2[v2] = this.h(((Object[])object1), v - 5, v1, c0);
        return arr_object2;
    }

    public final AbstractPersistentList i(Object[] arr_object, int v, int v1, int v2) {
        int v3 = this.size() - v;
        if(v3 == 1) {
            if(v1 == 0) {
                if(arr_object.length == 33) {
                    arr_object = Arrays.copyOf(arr_object, 0x20);
                    A.checkNotNullExpressionValue(arr_object, "copyOf(this, newSize)");
                }
                return new androidx.compose.runtime.external.kotlinx.collections.immutable.implementations.immutableList.i(arr_object);
            }
            c c0 = new c(null);
            Object[] arr_object1 = d.e(arr_object, v1, v - 1, c0);
            A.checkNotNull(arr_object1);
            Object object0 = c0.getValue();
            A.checkNotNull(object0, "null cannot be cast to non-null type kotlin.Array<kotlin.Any?>");
            if(arr_object1[1] == null) {
                Object object1 = arr_object1[0];
                A.checkNotNull(object1, "null cannot be cast to non-null type kotlin.Array<kotlin.Any?>");
                return new d(((Object[])object1), ((Object[])object0), v, v1 - 5);
            }
            return new d(arr_object1, ((Object[])object0), v, v1);
        }
        Object[] arr_object2 = this.c;
        Object[] arr_object3 = Arrays.copyOf(arr_object2, 0x20);
        A.checkNotNullExpressionValue(arr_object3, "copyOf(this, newSize)");
        if(v2 < v3 - 1) {
            G.copyInto(arr_object2, arr_object3, v2, v2 + 1, v3);
        }
        arr_object3[v3 - 1] = null;
        return new d(arr_object, arr_object3, v + v3 - 1, v1);
    }

    public final int j() {
        return this.size() - 1 & 0xFFFFFFE0;
    }

    public static Object[] k(Object[] arr_object, int v, int v1, Object object0) {
        int v2 = v1 >> v & 0x1F;
        Object[] arr_object1 = Arrays.copyOf(arr_object, 0x20);
        A.checkNotNullExpressionValue(arr_object1, "copyOf(this, newSize)");
        if(v == 0) {
            arr_object1[v2] = object0;
            return arr_object1;
        }
        Object object1 = arr_object1[v2];
        A.checkNotNull(object1, "null cannot be cast to non-null type kotlin.Array<kotlin.Any?>");
        arr_object1[v2] = d.k(((Object[])object1), v - 5, v1, object0);
        return arr_object1;
    }

    @Override  // kotlin.collections.g
    public ListIterator listIterator(int v) {
        M.d.checkPositionIndex$runtime_release(v, this.size());
        return new e(this.b, this.c, v, this.size(), this.e / 5 + 1);
    }

    @Override  // androidx.compose.runtime.external.kotlinx.collections.immutable.implementations.immutableList.AbstractPersistentList
    public h removeAll(l l0) {
        return this.removeAll(l0);
    }

    @Override  // androidx.compose.runtime.external.kotlinx.collections.immutable.implementations.immutableList.AbstractPersistentList
    public j removeAll(l l0) {
        PersistentVectorBuilder persistentVectorBuilder0 = this.builder();
        persistentVectorBuilder0.removeAllWithPredicate(l0);
        return persistentVectorBuilder0.build();
    }

    @Override  // androidx.compose.runtime.external.kotlinx.collections.immutable.implementations.immutableList.AbstractPersistentList
    public j removeAt(int v) {
        M.d.checkElementIndex$runtime_release(v, this.size());
        int v1 = this.j();
        return v < v1 ? this.i(this.h(this.b, this.e, v, new c(this.c[0])), v1, this.e, 0) : this.i(this.b, v1, this.e, v - v1);
    }

    @Override  // androidx.compose.runtime.external.kotlinx.collections.immutable.implementations.immutableList.AbstractPersistentList
    public j set(int v, Object object0) {
        M.d.checkElementIndex$runtime_release(v, this.size());
        Object[] arr_object = this.b;
        Object[] arr_object1 = this.c;
        int v1 = this.e;
        if(this.j() <= v) {
            Object[] arr_object2 = Arrays.copyOf(arr_object1, 0x20);
            A.checkNotNullExpressionValue(arr_object2, "copyOf(this, newSize)");
            arr_object2[v & 0x1F] = object0;
            return new d(arr_object, arr_object2, this.size(), v1);
        }
        return new d(d.k(arr_object, v1, v, object0), arr_object1, this.size(), v1);
    }
}

