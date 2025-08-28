package kotlinx.collections.immutable.implementations.immutableMap;

import F8.b;
import F8.f;
import U7.p;
import Z7.B;
import Z7.n;
import java.util.Arrays;
import java.util.Collection;
import java.util.Iterator;
import kotlin.collections.A0;
import kotlin.jvm.internal.A;

public final class u {
    public static final s Companion;
    public int a;
    public int b;
    public final f c;
    public Object[] d;
    public static final u e;

    static {
        u.Companion = new s(null);
        u.e = new u(0, 0, new Object[0]);
    }

    public u(int v, int v1, Object[] arr_object) {
        A.checkNotNullParameter(arr_object, "buffer");
        this(v, v1, arr_object, null);
    }

    public u(int v, int v1, Object[] arr_object, f f0) {
        A.checkNotNullParameter(arr_object, "buffer");
        super();
        this.a = v;
        this.b = v1;
        this.c = f0;
        this.d = arr_object;
    }

    public final void a(U7.s s0, int v, int v1) {
        s0.invoke(this, v1, v, this.a, this.b);
        for(int v2 = this.b; v2 != 0; v2 -= v3) {
            int v3 = Integer.lowestOneBit(v2);
            this.nodeAtIndex$kotlinx_collections_immutable(this.nodeIndex$kotlinx_collections_immutable(v3)).a(s0, (Integer.numberOfTrailingZeros(v3) << v1) + v, v1 + 5);
        }
    }

    public final void accept$kotlinx_collections_immutable(U7.s s0) {
        A.checkNotNullParameter(s0, "visitor");
        this.a(s0, 0, 0);
    }

    public static final u access$getEMPTY$cp() {
        return u.e;
    }

    public final Object[] b(int v, int v1, int v2, Object object0, Object object1, int v3, f f0) {
        Object object2 = this.d[v];
        u u0 = u.g((object2 == null ? 0 : object2.hashCode()), object2, this.n(v), v2, object0, object1, v3 + 5, f0);
        return y.access$replaceEntryWithNode(this.d, v, this.nodeIndex$kotlinx_collections_immutable(v1) + 1, u0);
    }

    public final int c() {
        if(this.b == 0) {
            return this.d.length / 2;
        }
        int v = Integer.bitCount(this.a);
        for(int v1 = v * 2; v1 < this.d.length; ++v1) {
            v += this.nodeAtIndex$kotlinx_collections_immutable(v1).c();
        }
        return v;
    }

    public final boolean containsKey(int v, Object object0, int v1) {
        int v2 = v >> v1 & 0x1F;
        if(this.hasEntryAt$kotlinx_collections_immutable(1 << v2)) {
            return A.areEqual(object0, this.d[this.entryKeyIndex$kotlinx_collections_immutable(1 << v2)]);
        }
        if(this.f(1 << v2)) {
            u u0 = this.nodeAtIndex$kotlinx_collections_immutable(this.nodeIndex$kotlinx_collections_immutable(1 << v2));
            return v1 == 30 ? u0.d(object0) != -1 : u0.containsKey(v, object0, v1 + 5);
        }
        return false;
    }

    public final int d(Object object0) {
        n n0 = B.step(B.until(0, this.d.length), 2);
        int v = n0.getFirst();
        int v1 = n0.getLast();
        int v2 = n0.getStep();
        if(v2 > 0 && v <= v1 || v2 < 0 && v1 <= v) {
            while(true) {
                if(A.areEqual(object0, this.d[v])) {
                    return v;
                }
                if(v == v1) {
                    break;
                }
                v += v2;
            }
        }
        return -1;
    }

    public final boolean e(u u0) {
        if(this == u0) {
            return true;
        }
        if(this.b != u0.b) {
            return false;
        }
        if(this.a != u0.a) {
            return false;
        }
        for(int v = 0; v < this.d.length; ++v) {
            if(this.d[v] != u0.d[v]) {
                return false;
            }
        }
        return true;
    }

    public final int entryCount$kotlinx_collections_immutable() {
        return Integer.bitCount(this.a);
    }

    public final int entryKeyIndex$kotlinx_collections_immutable(int v) {
        return Integer.bitCount(v - 1 & this.a) * 2;
    }

    public final boolean equalsWith$kotlinx_collections_immutable(u u0, p p0) {
        A.checkNotNullParameter(u0, "that");
        A.checkNotNullParameter(p0, "equalityComparator");
        if(this == u0) {
            return true;
        }
        int v = this.a;
        if(v == u0.a) {
            int v1 = this.b;
            if(v1 == u0.b) {
                if(v == 0 && v1 == 0) {
                    Object[] arr_object = this.d;
                    if(arr_object.length != u0.d.length) {
                        return false;
                    }
                    n n0 = B.step(B.until(0, arr_object.length), 2);
                    if(!(n0 instanceof Collection) || !((Collection)n0).isEmpty()) {
                        Iterator iterator0 = n0.iterator();
                        while(iterator0.hasNext()) {
                            int v2 = ((A0)iterator0).nextInt();
                            Object object0 = u0.d[v2];
                            Object object1 = u0.n(v2);
                            int v3 = this.d(object0);
                            if(!(v3 == -1 ? false : ((Boolean)p0.invoke(this.n(v3), object1)).booleanValue())) {
                                return false;
                            }
                            if(false) {
                                break;
                            }
                        }
                    }
                    return true;
                }
                int v4 = Integer.bitCount(v) * 2;
                n n1 = B.step(B.until(0, v4), 2);
                int v5 = n1.getFirst();
                int v6 = n1.getLast();
                int v7 = n1.getStep();
                if(v7 > 0 && v5 <= v6 || v7 < 0 && v6 <= v5) {
                    while(true) {
                        if(!A.areEqual(this.d[v5], u0.d[v5])) {
                            return false;
                        }
                        if(!((Boolean)p0.invoke(this.n(v5), u0.n(v5))).booleanValue()) {
                            return false;
                        }
                        if(v5 == v6) {
                            break;
                        }
                        v5 += v7;
                    }
                }
                while(v4 < this.d.length) {
                    if(!this.nodeAtIndex$kotlinx_collections_immutable(v4).equalsWith$kotlinx_collections_immutable(u0.nodeAtIndex$kotlinx_collections_immutable(v4), p0)) {
                        return false;
                    }
                    ++v4;
                }
                return true;
            }
        }
        return false;
    }

    public final boolean f(int v) {
        return (v & this.b) != 0;
    }

    public static u g(int v, Object object0, Object object1, int v1, Object object2, Object object3, int v2, f f0) {
        if(v2 > 30) {
            return new u(0, 0, new Object[]{object0, object1, object2, object3}, f0);
        }
        int v3 = v >> v2 & 0x1F;
        int v4 = v1 >> v2 & 0x1F;
        if(v3 != v4) {
            return v3 >= v4 ? new u(1 << v3 | 1 << v4, 0, new Object[]{object2, object3, object0, object1}, f0) : new u(1 << v3 | 1 << v4, 0, new Object[]{object0, object1, object2, object3}, f0);
        }
        return new u(0, 1 << v3, new Object[]{u.g(v, object0, object1, v1, object2, object3, v2 + 5, f0)}, f0);
    }

    public final Object get(int v, Object object0, int v1) {
        int v2 = v >> v1 & 0x1F;
        if(this.hasEntryAt$kotlinx_collections_immutable(1 << v2)) {
            int v3 = this.entryKeyIndex$kotlinx_collections_immutable(1 << v2);
            return A.areEqual(object0, this.d[v3]) ? this.n(v3) : null;
        }
        if(this.f(1 << v2)) {
            u u0 = this.nodeAtIndex$kotlinx_collections_immutable(this.nodeIndex$kotlinx_collections_immutable(1 << v2));
            if(v1 == 30) {
                int v4 = u0.d(object0);
                return v4 == -1 ? null : u0.n(v4);
            }
            return u0.get(v, object0, v1 + 5);
        }
        return null;
    }

    public final Object[] getBuffer$kotlinx_collections_immutable() {
        return this.d;
    }

    public final u h(int v, PersistentHashMapBuilder persistentHashMapBuilder0) {
        persistentHashMapBuilder0.setSize(persistentHashMapBuilder0.size() - 1);
        persistentHashMapBuilder0.setOperationResult$kotlinx_collections_immutable(this.n(v));
        if(this.d.length == 2) {
            return null;
        }
        if(this.c == persistentHashMapBuilder0.getOwnership$kotlinx_collections_immutable()) {
            this.d = y.access$removeEntryAtIndex(this.d, v);
            return this;
        }
        return new u(0, 0, y.access$removeEntryAtIndex(this.d, v), persistentHashMapBuilder0.getOwnership$kotlinx_collections_immutable());
    }

    public final boolean hasEntryAt$kotlinx_collections_immutable(int v) {
        return (v & this.a) != 0;
    }

    public final u i(int v, int v1, PersistentHashMapBuilder persistentHashMapBuilder0) {
        persistentHashMapBuilder0.setSize(persistentHashMapBuilder0.size() - 1);
        persistentHashMapBuilder0.setOperationResult$kotlinx_collections_immutable(this.n(v));
        if(this.d.length == 2) {
            return null;
        }
        if(this.c == persistentHashMapBuilder0.getOwnership$kotlinx_collections_immutable()) {
            this.d = y.access$removeEntryAtIndex(this.d, v);
            this.a ^= v1;
            return this;
        }
        Object[] arr_object = y.access$removeEntryAtIndex(this.d, v);
        return new u(v1 ^ this.a, this.b, arr_object, persistentHashMapBuilder0.getOwnership$kotlinx_collections_immutable());
    }

    public final u j(u u0, u u1, int v, int v1, f f0) {
        if(u1 == null) {
            Object[] arr_object = this.d;
            if(arr_object.length == 1) {
                return null;
            }
            if(this.c == f0) {
                this.d = y.access$removeNodeAtIndex(arr_object, v);
                this.b ^= v1;
                return this;
            }
            Object[] arr_object1 = y.access$removeNodeAtIndex(arr_object, v);
            return new u(this.a, v1 ^ this.b, arr_object1, f0);
        }
        return u0 == u1 ? this : this.k(v, u1, f0);
    }

    public final u k(int v, u u0, f f0) {
        Object[] arr_object = this.d;
        if(arr_object.length == 1 && u0.d.length == 2 && u0.b == 0) {
            u0.a = this.b;
            return u0;
        }
        if(this.c == f0) {
            arr_object[v] = u0;
            return this;
        }
        Object[] arr_object1 = Arrays.copyOf(arr_object, arr_object.length);
        A.checkNotNullExpressionValue(arr_object1, "copyOf(...)");
        arr_object1[v] = u0;
        return new u(this.a, this.b, arr_object1, f0);
    }

    public final u l(u u0, u u1, int v, int v1) {
        if(u1 == null) {
            Object[] arr_object = this.d;
            if(arr_object.length == 1) {
                return null;
            }
            Object[] arr_object1 = y.access$removeNodeAtIndex(arr_object, v);
            return new u(this.a, v1 ^ this.b, arr_object1);
        }
        return u0 == u1 ? this : this.m(v, v1, u1);
    }

    public final u m(int v, int v1, u u0) {
        Object[] arr_object = u0.d;
        if(arr_object.length == 2 && u0.b == 0) {
            if(this.d.length == 1) {
                u0.a = this.b;
                return u0;
            }
            Object[] arr_object1 = y.access$replaceNodeWithEntry(this.d, v, this.entryKeyIndex$kotlinx_collections_immutable(v1), arr_object[0], arr_object[1]);
            return new u(this.a ^ v1, v1 ^ this.b, arr_object1);
        }
        Object[] arr_object2 = Arrays.copyOf(this.d, this.d.length);
        A.checkNotNullExpressionValue(arr_object2, "copyOf(...)");
        arr_object2[v] = u0;
        return new u(this.a, this.b, arr_object2);
    }

    public final u mutablePut(int v, Object object0, Object object1, int v1, PersistentHashMapBuilder persistentHashMapBuilder0) {
        u u1;
        A.checkNotNullParameter(persistentHashMapBuilder0, "mutator");
        int v2 = v >> v1 & 0x1F;
        f f0 = this.c;
        if(this.hasEntryAt$kotlinx_collections_immutable(1 << v2)) {
            int v3 = this.entryKeyIndex$kotlinx_collections_immutable(1 << v2);
            if(A.areEqual(object0, this.d[v3])) {
                persistentHashMapBuilder0.setOperationResult$kotlinx_collections_immutable(this.n(v3));
                if(this.n(v3) == object1) {
                    return this;
                }
                if(f0 == persistentHashMapBuilder0.getOwnership$kotlinx_collections_immutable()) {
                    this.d[v3 + 1] = object1;
                    return this;
                }
                persistentHashMapBuilder0.setModCount$kotlinx_collections_immutable(persistentHashMapBuilder0.getModCount$kotlinx_collections_immutable() + 1);
                Object[] arr_object = Arrays.copyOf(this.d, this.d.length);
                A.checkNotNullExpressionValue(arr_object, "copyOf(...)");
                arr_object[v3 + 1] = object1;
                return new u(this.a, this.b, arr_object, persistentHashMapBuilder0.getOwnership$kotlinx_collections_immutable());
            }
            persistentHashMapBuilder0.setSize(persistentHashMapBuilder0.size() + 1);
            f f1 = persistentHashMapBuilder0.getOwnership$kotlinx_collections_immutable();
            if(f0 == f1) {
                this.d = this.b(v3, 1 << v2, v, object0, object1, v1, f1);
                this.a ^= 1 << v2;
                this.b |= 1 << v2;
                return this;
            }
            Object[] arr_object1 = this.b(v3, 1 << v2, v, object0, object1, v1, f1);
            return new u(this.a ^ 1 << v2, this.b | 1 << v2, arr_object1, f1);
        }
        if(this.f(1 << v2)) {
            int v4 = this.nodeIndex$kotlinx_collections_immutable(1 << v2);
            u u0 = this.nodeAtIndex$kotlinx_collections_immutable(v4);
            if(v1 == 30) {
                int v5 = u0.d(object0);
                if(v5 != -1) {
                    persistentHashMapBuilder0.setOperationResult$kotlinx_collections_immutable(u0.n(v5));
                    if(u0.c == persistentHashMapBuilder0.getOwnership$kotlinx_collections_immutable()) {
                        u0.d[v5 + 1] = object1;
                        return this;
                    }
                    persistentHashMapBuilder0.setModCount$kotlinx_collections_immutable(persistentHashMapBuilder0.getModCount$kotlinx_collections_immutable() + 1);
                    Object[] arr_object2 = Arrays.copyOf(u0.d, u0.d.length);
                    A.checkNotNullExpressionValue(arr_object2, "copyOf(...)");
                    arr_object2[v5 + 1] = object1;
                    u1 = new u(0, 0, arr_object2, persistentHashMapBuilder0.getOwnership$kotlinx_collections_immutable());
                    return u0 == u1 ? this : this.k(v4, u1, persistentHashMapBuilder0.getOwnership$kotlinx_collections_immutable());
                }
                persistentHashMapBuilder0.setSize(persistentHashMapBuilder0.size() + 1);
                u1 = new u(0, 0, y.access$insertEntryAtIndex(u0.d, 0, object0, object1), persistentHashMapBuilder0.getOwnership$kotlinx_collections_immutable());
                return u0 == u1 ? this : this.k(v4, u1, persistentHashMapBuilder0.getOwnership$kotlinx_collections_immutable());
            }
            u1 = u0.mutablePut(v, object0, object1, v1 + 5, persistentHashMapBuilder0);
            return u0 == u1 ? this : this.k(v4, u1, persistentHashMapBuilder0.getOwnership$kotlinx_collections_immutable());
        }
        persistentHashMapBuilder0.setSize(persistentHashMapBuilder0.size() + 1);
        f f2 = persistentHashMapBuilder0.getOwnership$kotlinx_collections_immutable();
        int v6 = this.entryKeyIndex$kotlinx_collections_immutable(1 << v2);
        if(f0 == f2) {
            this.d = y.access$insertEntryAtIndex(this.d, v6, object0, object1);
            this.a |= 1 << v2;
            return this;
        }
        Object[] arr_object3 = y.access$insertEntryAtIndex(this.d, v6, object0, object1);
        return new u(this.a | 1 << v2, this.b, arr_object3, f2);
    }

    public final u mutablePutAll(u u0, int v, b b0, PersistentHashMapBuilder persistentHashMapBuilder0) {
        int v14;
        Object[] arr_object4;
        u u2;
        A.checkNotNullParameter(u0, "otherNode");
        A.checkNotNullParameter(b0, "intersectionCounter");
        A.checkNotNullParameter(persistentHashMapBuilder0, "mutator");
        if(this == u0) {
            b0.plusAssign(this.c());
            return this;
        }
        if(v > 30) {
            f f0 = persistentHashMapBuilder0.getOwnership$kotlinx_collections_immutable();
            Object[] arr_object = Arrays.copyOf(this.d, this.d.length + u0.d.length);
            A.checkNotNullExpressionValue(arr_object, "copyOf(...)");
            int v1 = this.d.length;
            n n0 = B.step(B.until(0, u0.d.length), 2);
            int v2 = n0.getFirst();
            int v3 = n0.getLast();
            int v4 = n0.getStep();
            if(v4 > 0 && v2 <= v3 || v4 < 0 && v3 <= v2) {
                while(true) {
                    if(this.d(u0.d[v2]) == -1) {
                        Object[] arr_object1 = u0.d;
                        arr_object[v1] = arr_object1[v2];
                        arr_object[v1 + 1] = arr_object1[v2 + 1];
                        v1 += 2;
                    }
                    else {
                        b0.setCount(b0.getCount() + 1);
                    }
                    if(v2 == v3) {
                        break;
                    }
                    v2 += v4;
                }
            }
            if(v1 == this.d.length) {
                return this;
            }
            if(v1 != u0.d.length) {
                if(v1 == arr_object.length) {
                    return new u(0, 0, arr_object, f0);
                }
                Object[] arr_object2 = Arrays.copyOf(arr_object, v1);
                A.checkNotNullExpressionValue(arr_object2, "copyOf(...)");
                return new u(0, 0, arr_object2, f0);
            }
            return u0;
        }
        int v5 = this.b | u0.b;
        int v6 = this.a & u0.a;
        int v7 = (this.a ^ u0.a) & ~v5;
        while(v6 != 0) {
            int v8 = Integer.lowestOneBit(v6);
            if(A.areEqual(this.d[this.entryKeyIndex$kotlinx_collections_immutable(v8)], u0.d[u0.entryKeyIndex$kotlinx_collections_immutable(v8)])) {
                v7 |= v8;
            }
            else {
                v5 |= v8;
            }
            v6 ^= v8;
        }
        if((v5 & v7) != 0) {
            throw new IllegalStateException("Check failed.");
        }
        u u1 = !A.areEqual(this.c, persistentHashMapBuilder0.getOwnership$kotlinx_collections_immutable()) || this.a != v7 || this.b != v5 ? new u(v7, v5, new Object[Integer.bitCount(v5) + Integer.bitCount(v7) * 2]) : this;
        int v9 = v5;
        int v10 = 0;
        while(v9 != 0) {
            int v11 = Integer.lowestOneBit(v9);
            Object[] arr_object3 = u1.d;
            int v12 = arr_object3.length - 1 - v10;
            if(this.f(v11)) {
                u2 = this.nodeAtIndex$kotlinx_collections_immutable(this.nodeIndex$kotlinx_collections_immutable(v11));
                if(u0.f(v11)) {
                    u2 = u2.mutablePutAll(u0.nodeAtIndex$kotlinx_collections_immutable(u0.nodeIndex$kotlinx_collections_immutable(v11)), v + 5, b0, persistentHashMapBuilder0);
                }
                else if(u0.hasEntryAt$kotlinx_collections_immutable(v11)) {
                    int v13 = u0.entryKeyIndex$kotlinx_collections_immutable(v11);
                    Object object0 = u0.d[v13];
                    arr_object4 = arr_object3;
                    u2 = u2.mutablePut((object0 == null ? 0 : object0.hashCode()), object0, u0.n(v13), v + 5, persistentHashMapBuilder0);
                    b0.setCount(b0.getCount() + 1);
                    v14 = v11;
                    goto label_88;
                }
                arr_object4 = arr_object3;
                v14 = v11;
            }
            else {
                arr_object4 = arr_object3;
                v14 = v11;
                if(u0.f(v14)) {
                    u2 = u0.nodeAtIndex$kotlinx_collections_immutable(u0.nodeIndex$kotlinx_collections_immutable(v14));
                    if(this.hasEntryAt$kotlinx_collections_immutable(v14)) {
                        int v15 = this.entryKeyIndex$kotlinx_collections_immutable(v14);
                        Object object1 = this.d[v15];
                        if(u2.containsKey((object1 == null ? 0 : object1.hashCode()), object1, v + 5)) {
                            b0.setCount(b0.getCount() + 1);
                        }
                        else {
                            u2 = u2.mutablePut((object1 == null ? 0 : object1.hashCode()), object1, this.n(v15), v + 5, persistentHashMapBuilder0);
                        }
                    }
                }
                else {
                    int v16 = this.entryKeyIndex$kotlinx_collections_immutable(v14);
                    Object object2 = this.d[v16];
                    Object object3 = this.n(v16);
                    int v17 = u0.entryKeyIndex$kotlinx_collections_immutable(v14);
                    Object object4 = u0.d[v17];
                    u2 = u.g((object2 == null ? 0 : object2.hashCode()), object2, object3, (object4 == null ? 0 : object4.hashCode()), object4, u0.n(v17), v + 5, persistentHashMapBuilder0.getOwnership$kotlinx_collections_immutable());
                }
            }
        label_88:
            arr_object4[v12] = u2;
            ++v10;
            v9 ^= v14;
        }
        int v18 = 0;
        while(v7 != 0) {
            int v19 = Integer.lowestOneBit(v7);
            if(u0.hasEntryAt$kotlinx_collections_immutable(v19)) {
                int v21 = u0.entryKeyIndex$kotlinx_collections_immutable(v19);
                Object[] arr_object6 = u1.d;
                arr_object6[v18 * 2] = u0.d[v21];
                arr_object6[v18 * 2 + 1] = u0.n(v21);
                if(this.hasEntryAt$kotlinx_collections_immutable(v19)) {
                    b0.setCount(b0.getCount() + 1);
                }
            }
            else {
                int v20 = this.entryKeyIndex$kotlinx_collections_immutable(v19);
                Object[] arr_object5 = u1.d;
                arr_object5[v18 * 2] = this.d[v20];
                arr_object5[v18 * 2 + 1] = this.n(v20);
            }
            ++v18;
            v7 ^= v19;
        }
        if(this.e(u1)) {
            return this;
        }
        return u0.e(u1) ? u0 : u1;
    }

    public final u mutableRemove(int v, Object object0, int v1, PersistentHashMapBuilder persistentHashMapBuilder0) {
        A.checkNotNullParameter(persistentHashMapBuilder0, "mutator");
        int v2 = v >> v1 & 0x1F;
        if(this.hasEntryAt$kotlinx_collections_immutable(1 << v2)) {
            int v3 = this.entryKeyIndex$kotlinx_collections_immutable(1 << v2);
            return A.areEqual(object0, this.d[v3]) ? this.i(v3, 1 << v2, persistentHashMapBuilder0) : this;
        }
        if(this.f(1 << v2)) {
            int v4 = this.nodeIndex$kotlinx_collections_immutable(1 << v2);
            u u0 = this.nodeAtIndex$kotlinx_collections_immutable(v4);
            if(v1 == 30) {
                int v5 = u0.d(object0);
                return v5 == -1 ? this.j(u0, u0, v4, 1 << v2, persistentHashMapBuilder0.getOwnership$kotlinx_collections_immutable()) : this.j(u0, u0.h(v5, persistentHashMapBuilder0), v4, 1 << v2, persistentHashMapBuilder0.getOwnership$kotlinx_collections_immutable());
            }
            return this.j(u0, u0.mutableRemove(v, object0, v1 + 5, persistentHashMapBuilder0), v4, 1 << v2, persistentHashMapBuilder0.getOwnership$kotlinx_collections_immutable());
        }
        return this;
    }

    public final u mutableRemove(int v, Object object0, Object object1, int v1, PersistentHashMapBuilder persistentHashMapBuilder0) {
        A.checkNotNullParameter(persistentHashMapBuilder0, "mutator");
        int v2 = v >> v1 & 0x1F;
        if(this.hasEntryAt$kotlinx_collections_immutable(1 << v2)) {
            int v3 = this.entryKeyIndex$kotlinx_collections_immutable(1 << v2);
            return !A.areEqual(object0, this.d[v3]) || !A.areEqual(object1, this.n(v3)) ? this : this.i(v3, 1 << v2, persistentHashMapBuilder0);
        }
        if(this.f(1 << v2)) {
            int v4 = this.nodeIndex$kotlinx_collections_immutable(1 << v2);
            u u0 = this.nodeAtIndex$kotlinx_collections_immutable(v4);
            if(v1 == 30) {
                int v5 = u0.d(object0);
                return v5 == -1 || !A.areEqual(object1, u0.n(v5)) ? this.j(u0, u0, v4, 1 << v2, persistentHashMapBuilder0.getOwnership$kotlinx_collections_immutable()) : this.j(u0, u0.h(v5, persistentHashMapBuilder0), v4, 1 << v2, persistentHashMapBuilder0.getOwnership$kotlinx_collections_immutable());
            }
            return this.j(u0, u0.mutableRemove(v, object0, object1, v1 + 5, persistentHashMapBuilder0), v4, 1 << v2, persistentHashMapBuilder0.getOwnership$kotlinx_collections_immutable());
        }
        return this;
    }

    public final Object n(int v) {
        return this.d[v + 1];
    }

    public final u nodeAtIndex$kotlinx_collections_immutable(int v) {
        Object object0 = this.d[v];
        A.checkNotNull(object0, "null cannot be cast to non-null type kotlinx.collections.immutable.implementations.immutableMap.TrieNode<K of kotlinx.collections.immutable.implementations.immutableMap.TrieNode, V of kotlinx.collections.immutable.implementations.immutableMap.TrieNode>");
        return (u)object0;
    }

    public final int nodeIndex$kotlinx_collections_immutable(int v) {
        return this.d.length - 1 - Integer.bitCount(v - 1 & this.b);
    }

    public final t put(int v, Object object0, Object object1, int v1) {
        t t0;
        int v2 = v >> v1 & 0x1F;
        if(this.hasEntryAt$kotlinx_collections_immutable(1 << v2)) {
            int v3 = this.entryKeyIndex$kotlinx_collections_immutable(1 << v2);
            if(A.areEqual(object0, this.d[v3])) {
                if(this.n(v3) == object1) {
                    return null;
                }
                Object[] arr_object = Arrays.copyOf(this.d, this.d.length);
                A.checkNotNullExpressionValue(arr_object, "copyOf(...)");
                arr_object[v3 + 1] = object1;
                return new t(new u(this.a, this.b, arr_object), 0);
            }
            Object[] arr_object1 = this.b(v3, 1 << v2, v, object0, object1, v1, null);
            return new t(new u(this.a ^ 1 << v2, this.b | 1 << v2, arr_object1), 1);
        }
        if(this.f(1 << v2)) {
            int v4 = this.nodeIndex$kotlinx_collections_immutable(1 << v2);
            u u0 = this.nodeAtIndex$kotlinx_collections_immutable(v4);
            if(v1 == 30) {
                int v5 = u0.d(object0);
                if(v5 == -1) {
                    t0 = new t(new u(0, 0, y.access$insertEntryAtIndex(u0.d, 0, object0, object1)), 1);
                }
                else if(object1 == u0.n(v5)) {
                    t0 = null;
                }
                else {
                    Object[] arr_object2 = Arrays.copyOf(u0.d, u0.d.length);
                    A.checkNotNullExpressionValue(arr_object2, "copyOf(...)");
                    arr_object2[v5 + 1] = object1;
                    t0 = new t(new u(0, 0, arr_object2), 0);
                }
                if(t0 == null) {
                    return null;
                }
            }
            else {
                t0 = u0.put(v, object0, object1, v1 + 5);
                if(t0 == null) {
                    return null;
                }
            }
            t0.setNode(this.m(v4, 1 << v2, t0.getNode()));
            return t0;
        }
        Object[] arr_object3 = y.access$insertEntryAtIndex(this.d, this.entryKeyIndex$kotlinx_collections_immutable(1 << v2), object0, object1);
        return new t(new u(this.a | 1 << v2, this.b, arr_object3), 1);
    }

    public final u remove(int v, Object object0, int v1) {
        int v2 = v >> v1 & 0x1F;
        if(this.hasEntryAt$kotlinx_collections_immutable(1 << v2)) {
            int v3 = this.entryKeyIndex$kotlinx_collections_immutable(1 << v2);
            if(A.areEqual(object0, this.d[v3])) {
                Object[] arr_object = this.d;
                if(arr_object.length != 2) {
                    Object[] arr_object1 = y.access$removeEntryAtIndex(arr_object, v3);
                    return new u(this.a ^ 1 << v2, this.b, arr_object1);
                }
                return null;
            }
            return this;
        }
        if(this.f(1 << v2)) {
            int v4 = this.nodeIndex$kotlinx_collections_immutable(1 << v2);
            u u0 = this.nodeAtIndex$kotlinx_collections_immutable(v4);
            if(v1 == 30) {
                int v5 = u0.d(object0);
                if(v5 != -1) {
                    Object[] arr_object2 = u0.d;
                    return arr_object2.length == 2 ? this.l(u0, null, v4, 1 << v2) : this.l(u0, new u(0, 0, y.access$removeEntryAtIndex(arr_object2, v5)), v4, 1 << v2);
                }
                return this.l(u0, u0, v4, 1 << v2);
            }
            return this.l(u0, u0.remove(v, object0, v1 + 5), v4, 1 << v2);
        }
        return this;
    }

    public final u remove(int v, Object object0, Object object1, int v1) {
        int v2 = v >> v1 & 0x1F;
        if(this.hasEntryAt$kotlinx_collections_immutable(1 << v2)) {
            int v3 = this.entryKeyIndex$kotlinx_collections_immutable(1 << v2);
            if(A.areEqual(object0, this.d[v3]) && A.areEqual(object1, this.n(v3))) {
                Object[] arr_object = this.d;
                if(arr_object.length != 2) {
                    Object[] arr_object1 = y.access$removeEntryAtIndex(arr_object, v3);
                    return new u(this.a ^ 1 << v2, this.b, arr_object1);
                }
                return null;
            }
            return this;
        }
        if(this.f(1 << v2)) {
            int v4 = this.nodeIndex$kotlinx_collections_immutable(1 << v2);
            u u0 = this.nodeAtIndex$kotlinx_collections_immutable(v4);
            if(v1 == 30) {
                int v5 = u0.d(object0);
                if(v5 != -1 && A.areEqual(object1, u0.n(v5))) {
                    Object[] arr_object2 = u0.d;
                    return arr_object2.length == 2 ? this.l(u0, null, v4, 1 << v2) : this.l(u0, new u(0, 0, y.access$removeEntryAtIndex(arr_object2, v5)), v4, 1 << v2);
                }
                return this.l(u0, u0, v4, 1 << v2);
            }
            return this.l(u0, u0.remove(v, object0, object1, v1 + 5), v4, 1 << v2);
        }
        return this;
    }
}

