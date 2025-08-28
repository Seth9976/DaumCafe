package I;

import M.b;
import M.e;
import U7.s;
import Z7.B;
import Z7.n;
import androidx.compose.runtime.T0;
import java.util.Arrays;

public final class w {
    public static final int $stable;
    public static final u Companion;
    public int a;
    public int b;
    public final e c;
    public Object[] d;
    public static final w e;

    static {
        w.Companion = new u(null);
        w.$stable = 8;
        w.e = new w(0, 0, new Object[0]);
    }

    public w(int v, int v1, Object[] arr_object) {
        this(v, v1, arr_object, null);
    }

    public w(int v, int v1, Object[] arr_object, e e0) {
        super();
        this.a = v;
        this.b = v1;
        this.c = e0;
        this.d = arr_object;
    }

    public final void a(s s0, int v, int v1) {
        s0.invoke(this, v1, v, this.a, this.b);
        for(int v2 = this.b; v2 != 0; v2 -= v3) {
            int v3 = Integer.lowestOneBit(v2);
            this.nodeAtIndex$runtime_release(this.nodeIndex$runtime_release(v3)).a(s0, (Integer.numberOfTrailingZeros(v3) << v1) + v, v1 + 5);
        }
    }

    public final void accept$runtime_release(s s0) {
        this.a(s0, 0, 0);
    }

    public final Object[] b(int v, int v1, int v2, Object object0, Object object1, int v3, e e0) {
        Object object2 = this.d[v];
        w w0 = w.g((object2 == null ? 0 : object2.hashCode()), object2, this.n(v), v2, object0, object1, v3 + 5, e0);
        return A.access$replaceEntryWithNode(this.d, v, this.nodeIndex$runtime_release(v1) + 1, w0);
    }

    public final int c() {
        if(this.b == 0) {
            return this.d.length / 2;
        }
        int v = Integer.bitCount(this.a);
        for(int v1 = v * 2; v1 < this.d.length; ++v1) {
            v += this.nodeAtIndex$runtime_release(v1).c();
        }
        return v;
    }

    public final boolean containsKey(int v, Object object0, int v1) {
        int v2 = v >> v1 & 0x1F;
        if(this.hasEntryAt$runtime_release(1 << v2)) {
            return kotlin.jvm.internal.A.areEqual(object0, this.d[this.entryKeyIndex$runtime_release(1 << v2)]);
        }
        if(this.f(1 << v2)) {
            w w0 = this.nodeAtIndex$runtime_release(this.nodeIndex$runtime_release(1 << v2));
            return v1 == 30 ? w0.d(object0) : w0.containsKey(v, object0, v1 + 5);
        }
        return false;
    }

    public final boolean d(Object object0) {
        n n0 = B.step(B.until(0, this.d.length), 2);
        int v = n0.getFirst();
        int v1 = n0.getLast();
        int v2 = n0.getStep();
        if(v2 > 0 && v <= v1 || v2 < 0 && v1 <= v) {
            while(true) {
                if(kotlin.jvm.internal.A.areEqual(object0, this.d[v])) {
                    return true;
                }
                if(v == v1) {
                    break;
                }
                v += v2;
            }
        }
        return false;
    }

    public final boolean e(w w0) {
        if(this == w0) {
            return true;
        }
        if(this.b != w0.b) {
            return false;
        }
        if(this.a != w0.a) {
            return false;
        }
        for(int v = 0; v < this.d.length; ++v) {
            if(this.d[v] != w0.d[v]) {
                return false;
            }
        }
        return true;
    }

    public final int entryCount$runtime_release() {
        return Integer.bitCount(this.a);
    }

    public final int entryKeyIndex$runtime_release(int v) {
        return Integer.bitCount(v - 1 & this.a) * 2;
    }

    public final boolean f(int v) {
        return (v & this.b) != 0;
    }

    public static w g(int v, Object object0, Object object1, int v1, Object object2, Object object3, int v2, e e0) {
        if(v2 > 30) {
            return new w(0, 0, new Object[]{object0, object1, object2, object3}, e0);
        }
        int v3 = v >> v2 & 0x1F;
        int v4 = v1 >> v2 & 0x1F;
        if(v3 != v4) {
            return v3 >= v4 ? new w(1 << v3 | 1 << v4, 0, new Object[]{object2, object3, object0, object1}, e0) : new w(1 << v3 | 1 << v4, 0, new Object[]{object0, object1, object2, object3}, e0);
        }
        return new w(0, 1 << v3, new Object[]{w.g(v, object0, object1, v1, object2, object3, v2 + 5, e0)}, e0);
    }

    public final Object get(int v, Object object0, int v1) {
        int v2 = v >> v1 & 0x1F;
        if(this.hasEntryAt$runtime_release(1 << v2)) {
            int v3 = this.entryKeyIndex$runtime_release(1 << v2);
            return kotlin.jvm.internal.A.areEqual(object0, this.d[v3]) ? this.n(v3) : null;
        }
        if(this.f(1 << v2)) {
            w w0 = this.nodeAtIndex$runtime_release(this.nodeIndex$runtime_release(1 << v2));
            if(v1 == 30) {
                n n0 = B.step(B.until(0, w0.d.length), 2);
                int v4 = n0.getFirst();
                int v5 = n0.getLast();
                int v6 = n0.getStep();
                if(v6 > 0 && v4 <= v5 || v6 < 0 && v5 <= v4) {
                    while(true) {
                        if(kotlin.jvm.internal.A.areEqual(object0, w0.d[v4])) {
                            return w0.n(v4);
                        }
                        if(v4 == v5) {
                            break;
                        }
                        v4 += v6;
                    }
                }
                return null;
            }
            return w0.get(v, object0, v1 + 5);
        }
        return null;
    }

    public final Object[] getBuffer$runtime_release() {
        return this.d;
    }

    public final w h(int v, g g0) {
        g0.setSize(g0.size() - 1);
        g0.setOperationResult$runtime_release(this.n(v));
        if(this.d.length == 2) {
            return null;
        }
        if(this.c == g0.getOwnership()) {
            this.d = A.access$removeEntryAtIndex(this.d, v);
            return this;
        }
        return new w(0, 0, A.access$removeEntryAtIndex(this.d, v), g0.getOwnership());
    }

    public final boolean hasEntryAt$runtime_release(int v) {
        return (v & this.a) != 0;
    }

    public final w i(int v, int v1, g g0) {
        g0.setSize(g0.size() - 1);
        g0.setOperationResult$runtime_release(this.n(v));
        if(this.d.length == 2) {
            return null;
        }
        if(this.c == g0.getOwnership()) {
            this.d = A.access$removeEntryAtIndex(this.d, v);
            this.a ^= v1;
            return this;
        }
        Object[] arr_object = A.access$removeEntryAtIndex(this.d, v);
        return new w(v1 ^ this.a, this.b, arr_object, g0.getOwnership());
    }

    public final w j(w w0, w w1, int v, int v1, e e0) {
        e e1 = this.c;
        if(w1 == null) {
            Object[] arr_object = this.d;
            if(arr_object.length == 1) {
                return null;
            }
            if(e1 == e0) {
                this.d = A.access$removeNodeAtIndex(arr_object, v);
                this.b ^= v1;
                return this;
            }
            Object[] arr_object1 = A.access$removeNodeAtIndex(arr_object, v);
            return new w(this.a, v1 ^ this.b, arr_object1, e0);
        }
        return e1 == e0 || w0 != w1 ? this.k(v, w1, e0) : this;
    }

    public final w k(int v, w w0, e e0) {
        Object[] arr_object = this.d;
        if(arr_object.length == 1 && w0.d.length == 2 && w0.b == 0) {
            w0.a = this.b;
            return w0;
        }
        if(this.c == e0) {
            arr_object[v] = w0;
            return this;
        }
        Object[] arr_object1 = Arrays.copyOf(arr_object, arr_object.length);
        kotlin.jvm.internal.A.checkNotNullExpressionValue(arr_object1, "copyOf(this, size)");
        arr_object1[v] = w0;
        return new w(this.a, this.b, arr_object1, e0);
    }

    public final w l(w w0, w w1, int v, int v1) {
        if(w1 == null) {
            Object[] arr_object = this.d;
            if(arr_object.length == 1) {
                return null;
            }
            Object[] arr_object1 = A.access$removeNodeAtIndex(arr_object, v);
            return new w(this.a, v1 ^ this.b, arr_object1);
        }
        return w0 == w1 ? this : this.m(v, v1, w1);
    }

    public final w m(int v, int v1, w w0) {
        Object[] arr_object = w0.d;
        if(arr_object.length == 2 && w0.b == 0) {
            if(this.d.length == 1) {
                w0.a = this.b;
                return w0;
            }
            Object[] arr_object1 = A.access$replaceNodeWithEntry(this.d, v, this.entryKeyIndex$runtime_release(v1), arr_object[0], arr_object[1]);
            return new w(this.a ^ v1, v1 ^ this.b, arr_object1);
        }
        Object[] arr_object2 = Arrays.copyOf(this.d, this.d.length);
        kotlin.jvm.internal.A.checkNotNullExpressionValue(arr_object2, "copyOf(this, newSize)");
        arr_object2[v] = w0;
        return new w(this.a, this.b, arr_object2);
    }

    public final w mutablePut(int v, Object object0, Object object1, int v1, g g0) {
        w w1;
        int v2 = v >> v1 & 0x1F;
        e e0 = this.c;
        if(this.hasEntryAt$runtime_release(1 << v2)) {
            int v3 = this.entryKeyIndex$runtime_release(1 << v2);
            if(kotlin.jvm.internal.A.areEqual(object0, this.d[v3])) {
                g0.setOperationResult$runtime_release(this.n(v3));
                if(this.n(v3) == object1) {
                    return this;
                }
                if(e0 == g0.getOwnership()) {
                    this.d[v3 + 1] = object1;
                    return this;
                }
                g0.setModCount$runtime_release(g0.getModCount$runtime_release() + 1);
                Object[] arr_object = Arrays.copyOf(this.d, this.d.length);
                kotlin.jvm.internal.A.checkNotNullExpressionValue(arr_object, "copyOf(this, size)");
                arr_object[v3 + 1] = object1;
                return new w(this.a, this.b, arr_object, g0.getOwnership());
            }
            g0.setSize(g0.size() + 1);
            e e1 = g0.getOwnership();
            if(e0 == e1) {
                this.d = this.b(v3, 1 << v2, v, object0, object1, v1, e1);
                this.a ^= 1 << v2;
                this.b |= 1 << v2;
                return this;
            }
            Object[] arr_object1 = this.b(v3, 1 << v2, v, object0, object1, v1, e1);
            return new w(this.a ^ 1 << v2, this.b | 1 << v2, arr_object1, e1);
        }
        if(this.f(1 << v2)) {
            int v4 = this.nodeIndex$runtime_release(1 << v2);
            w w0 = this.nodeAtIndex$runtime_release(v4);
            if(v1 == 30) {
                n n0 = B.step(B.until(0, w0.d.length), 2);
                int v5 = n0.getFirst();
                int v6 = n0.getLast();
                int v7 = n0.getStep();
                if(v7 > 0 && v5 <= v6 || v7 < 0 && v6 <= v5) {
                    while(true) {
                        if(kotlin.jvm.internal.A.areEqual(object0, w0.d[v5])) {
                            g0.setOperationResult$runtime_release(w0.n(v5));
                            if(w0.c == g0.getOwnership()) {
                                w0.d[v5 + 1] = object1;
                                return this;
                            }
                            g0.setModCount$runtime_release(g0.getModCount$runtime_release() + 1);
                            Object[] arr_object2 = Arrays.copyOf(w0.d, w0.d.length);
                            kotlin.jvm.internal.A.checkNotNullExpressionValue(arr_object2, "copyOf(this, size)");
                            arr_object2[v5 + 1] = object1;
                            w1 = new w(0, 0, arr_object2, g0.getOwnership());
                            return w0 == w1 ? this : this.k(v4, w1, g0.getOwnership());
                        }
                        if(v5 == v6) {
                            break;
                        }
                        v5 += v7;
                    }
                }
                g0.setSize(g0.size() + 1);
                w1 = new w(0, 0, A.access$insertEntryAtIndex(w0.d, 0, object0, object1), g0.getOwnership());
                return w0 == w1 ? this : this.k(v4, w1, g0.getOwnership());
            }
            w1 = w0.mutablePut(v, object0, object1, v1 + 5, g0);
            return w0 == w1 ? this : this.k(v4, w1, g0.getOwnership());
        }
        g0.setSize(g0.size() + 1);
        e e2 = g0.getOwnership();
        int v8 = this.entryKeyIndex$runtime_release(1 << v2);
        if(e0 == e2) {
            this.d = A.access$insertEntryAtIndex(this.d, v8, object0, object1);
            this.a |= 1 << v2;
            return this;
        }
        Object[] arr_object3 = A.access$insertEntryAtIndex(this.d, v8, object0, object1);
        return new w(this.a | 1 << v2, this.b, arr_object3, e2);
    }

    public final w mutablePutAll(w w0, int v, b b0, g g0) {
        w w2;
        if(this == w0) {
            b0.plusAssign(this.c());
            return this;
        }
        if(v > 30) {
            e e0 = g0.getOwnership();
            Object[] arr_object = Arrays.copyOf(this.d, this.d.length + w0.d.length);
            kotlin.jvm.internal.A.checkNotNullExpressionValue(arr_object, "copyOf(this, newSize)");
            int v1 = this.d.length;
            n n0 = B.step(B.until(0, w0.d.length), 2);
            int v2 = n0.getFirst();
            int v3 = n0.getLast();
            int v4 = n0.getStep();
            if(v4 > 0 && v2 <= v3 || v4 < 0 && v3 <= v2) {
                while(true) {
                    if(this.d(w0.d[v2])) {
                        b0.setCount(b0.getCount() + 1);
                    }
                    else {
                        Object[] arr_object1 = w0.d;
                        arr_object[v1] = arr_object1[v2];
                        arr_object[v1 + 1] = arr_object1[v2 + 1];
                        v1 += 2;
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
            if(v1 != w0.d.length) {
                if(v1 == arr_object.length) {
                    return new w(0, 0, arr_object, e0);
                }
                Object[] arr_object2 = Arrays.copyOf(arr_object, v1);
                kotlin.jvm.internal.A.checkNotNullExpressionValue(arr_object2, "copyOf(this, newSize)");
                return new w(0, 0, arr_object2, e0);
            }
            return w0;
        }
        int v5 = this.b | w0.b;
        int v6 = (this.a ^ w0.a) & ~v5;
        for(int v7 = this.a & w0.a; v7 != 0; v7 ^= v8) {
            int v8 = Integer.lowestOneBit(v7);
            if(kotlin.jvm.internal.A.areEqual(this.d[this.entryKeyIndex$runtime_release(v8)], w0.d[w0.entryKeyIndex$runtime_release(v8)])) {
                v6 |= v8;
            }
            else {
                v5 |= v8;
            }
        }
        if((v5 & v6) != 0) {
            T0.throwIllegalStateException("Check failed.");
        }
        w w1 = !kotlin.jvm.internal.A.areEqual(this.c, g0.getOwnership()) || this.a != v6 || this.b != v5 ? new w(v6, v5, new Object[Integer.bitCount(v5) + Integer.bitCount(v6) * 2]) : this;
        int v9 = 0;
        while(v5 != 0) {
            int v10 = Integer.lowestOneBit(v5);
            Object[] arr_object3 = w1.d;
            int v11 = arr_object3.length - 1 - v9;
            if(this.f(v10)) {
                w2 = this.nodeAtIndex$runtime_release(this.nodeIndex$runtime_release(v10));
                if(w0.f(v10)) {
                    w2 = w2.mutablePutAll(w0.nodeAtIndex$runtime_release(w0.nodeIndex$runtime_release(v10)), v + 5, b0, g0);
                }
                else if(w0.hasEntryAt$runtime_release(v10)) {
                    int v12 = w0.entryKeyIndex$runtime_release(v10);
                    Object object0 = w0.d[v12];
                    w2 = w2.mutablePut((object0 == null ? 0 : object0.hashCode()), object0, w0.n(v12), v + 5, g0);
                    b0.setCount(b0.getCount() + 1);
                }
            }
            else if(w0.f(v10)) {
                w w3 = w0.nodeAtIndex$runtime_release(w0.nodeIndex$runtime_release(v10));
                if(this.hasEntryAt$runtime_release(v10)) {
                    int v13 = this.entryKeyIndex$runtime_release(v10);
                    Object object1 = this.d[v13];
                    if(w3.containsKey((object1 == null ? 0 : object1.hashCode()), object1, v + 5)) {
                        b0.setCount(b0.getCount() + 1);
                    }
                    else {
                        w2 = w3.mutablePut((object1 == null ? 0 : object1.hashCode()), object1, this.n(v13), v + 5, g0);
                        goto label_80;
                    }
                }
                w2 = w3;
            }
            else {
                int v14 = this.entryKeyIndex$runtime_release(v10);
                Object object2 = this.d[v14];
                Object object3 = this.n(v14);
                int v15 = w0.entryKeyIndex$runtime_release(v10);
                Object object4 = w0.d[v15];
                w2 = w.g((object2 == null ? 0 : object2.hashCode()), object2, object3, (object4 == null ? 0 : object4.hashCode()), object4, w0.n(v15), v + 5, g0.getOwnership());
            }
        label_80:
            arr_object3[v11] = w2;
            ++v9;
            v5 ^= v10;
        }
        int v16 = 0;
        while(v6 != 0) {
            int v17 = Integer.lowestOneBit(v6);
            if(w0.hasEntryAt$runtime_release(v17)) {
                int v19 = w0.entryKeyIndex$runtime_release(v17);
                Object[] arr_object5 = w1.d;
                arr_object5[v16 * 2] = w0.d[v19];
                arr_object5[v16 * 2 + 1] = w0.n(v19);
                if(this.hasEntryAt$runtime_release(v17)) {
                    b0.setCount(b0.getCount() + 1);
                }
            }
            else {
                int v18 = this.entryKeyIndex$runtime_release(v17);
                Object[] arr_object4 = w1.d;
                arr_object4[v16 * 2] = this.d[v18];
                arr_object4[v16 * 2 + 1] = this.n(v18);
            }
            ++v16;
            v6 ^= v17;
        }
        if(this.e(w1)) {
            return this;
        }
        return w0.e(w1) ? w0 : w1;
    }

    public final w mutableRemove(int v, Object object0, int v1, g g0) {
        int v2 = v >> v1 & 0x1F;
        if(this.hasEntryAt$runtime_release(1 << v2)) {
            int v3 = this.entryKeyIndex$runtime_release(1 << v2);
            return kotlin.jvm.internal.A.areEqual(object0, this.d[v3]) ? this.i(v3, 1 << v2, g0) : this;
        }
        if(this.f(1 << v2)) {
            int v4 = this.nodeIndex$runtime_release(1 << v2);
            w w0 = this.nodeAtIndex$runtime_release(v4);
            if(v1 == 30) {
                n n0 = B.step(B.until(0, w0.d.length), 2);
                int v5 = n0.getFirst();
                int v6 = n0.getLast();
                int v7 = n0.getStep();
                if(v7 > 0 && v5 <= v6 || v7 < 0 && v6 <= v5) {
                    while(true) {
                        if(kotlin.jvm.internal.A.areEqual(object0, w0.d[v5])) {
                            return this.j(w0, w0.h(v5, g0), v4, 1 << v2, g0.getOwnership());
                        }
                        if(v5 == v6) {
                            break;
                        }
                        v5 += v7;
                    }
                }
                return this.j(w0, w0, v4, 1 << v2, g0.getOwnership());
            }
            return this.j(w0, w0.mutableRemove(v, object0, v1 + 5, g0), v4, 1 << v2, g0.getOwnership());
        }
        return this;
    }

    public final w mutableRemove(int v, Object object0, Object object1, int v1, g g0) {
        int v2 = v >> v1 & 0x1F;
        if(this.hasEntryAt$runtime_release(1 << v2)) {
            int v3 = this.entryKeyIndex$runtime_release(1 << v2);
            return !kotlin.jvm.internal.A.areEqual(object0, this.d[v3]) || !kotlin.jvm.internal.A.areEqual(object1, this.n(v3)) ? this : this.i(v3, 1 << v2, g0);
        }
        if(this.f(1 << v2)) {
            int v4 = this.nodeIndex$runtime_release(1 << v2);
            w w0 = this.nodeAtIndex$runtime_release(v4);
            if(v1 == 30) {
                n n0 = B.step(B.until(0, w0.d.length), 2);
                int v5 = n0.getFirst();
                int v6 = n0.getLast();
                int v7 = n0.getStep();
                if(v7 > 0 && v5 <= v6 || v7 < 0 && v6 <= v5) {
                    while(true) {
                        if(kotlin.jvm.internal.A.areEqual(object0, w0.d[v5]) && kotlin.jvm.internal.A.areEqual(object1, w0.n(v5))) {
                            return this.j(w0, w0.h(v5, g0), v4, 1 << v2, g0.getOwnership());
                        }
                        if(v5 == v6) {
                            break;
                        }
                        v5 += v7;
                    }
                }
                return this.j(w0, w0, v4, 1 << v2, g0.getOwnership());
            }
            return this.j(w0, w0.mutableRemove(v, object0, object1, v1 + 5, g0), v4, 1 << v2, g0.getOwnership());
        }
        return this;
    }

    public final Object n(int v) {
        return this.d[v + 1];
    }

    public final w nodeAtIndex$runtime_release(int v) {
        Object object0 = this.d[v];
        kotlin.jvm.internal.A.checkNotNull(object0, "null cannot be cast to non-null type androidx.compose.runtime.external.kotlinx.collections.immutable.implementations.immutableMap.TrieNode<K of androidx.compose.runtime.external.kotlinx.collections.immutable.implementations.immutableMap.TrieNode, V of androidx.compose.runtime.external.kotlinx.collections.immutable.implementations.immutableMap.TrieNode>");
        return (w)object0;
    }

    public final int nodeIndex$runtime_release(int v) {
        return this.d.length - 1 - Integer.bitCount(v - 1 & this.b);
    }

    public final v put(int v, Object object0, Object object1, int v1) {
        v v8;
        int v2 = v >> v1 & 0x1F;
        if(this.hasEntryAt$runtime_release(1 << v2)) {
            int v3 = this.entryKeyIndex$runtime_release(1 << v2);
            if(kotlin.jvm.internal.A.areEqual(object0, this.d[v3])) {
                if(this.n(v3) == object1) {
                    return null;
                }
                Object[] arr_object = Arrays.copyOf(this.d, this.d.length);
                kotlin.jvm.internal.A.checkNotNullExpressionValue(arr_object, "copyOf(this, size)");
                arr_object[v3 + 1] = object1;
                return new v(new w(this.a, this.b, arr_object), 0);
            }
            Object[] arr_object1 = this.b(v3, 1 << v2, v, object0, object1, v1, null);
            return new v(new w(this.a ^ 1 << v2, this.b | 1 << v2, arr_object1), 1);
        }
        if(this.f(1 << v2)) {
            int v4 = this.nodeIndex$runtime_release(1 << v2);
            w w0 = this.nodeAtIndex$runtime_release(v4);
            if(v1 == 30) {
                n n0 = B.step(B.until(0, w0.d.length), 2);
                int v5 = n0.getFirst();
                int v6 = n0.getLast();
                int v7 = n0.getStep();
                if(v7 > 0 && v5 <= v6 || v7 < 0 && v6 <= v5) {
                    while(true) {
                        if(kotlin.jvm.internal.A.areEqual(object0, w0.d[v5])) {
                            if(object1 == w0.n(v5)) {
                                v8 = null;
                                goto label_34;
                            }
                            Object[] arr_object2 = Arrays.copyOf(w0.d, w0.d.length);
                            kotlin.jvm.internal.A.checkNotNullExpressionValue(arr_object2, "copyOf(this, size)");
                            arr_object2[v5 + 1] = object1;
                            v8 = new v(new w(0, 0, arr_object2), 0);
                            goto label_34;
                        }
                        if(v5 == v6) {
                            break;
                        }
                        v5 += v7;
                    }
                }
                v8 = new v(new w(0, 0, A.access$insertEntryAtIndex(w0.d, 0, object0, object1)), 1);
            label_34:
                if(v8 == null) {
                    return null;
                }
            }
            else {
                v8 = w0.put(v, object0, object1, v1 + 5);
                if(v8 == null) {
                    return null;
                }
            }
            v8.setNode(this.m(v4, 1 << v2, v8.getNode()));
            return v8;
        }
        Object[] arr_object3 = A.access$insertEntryAtIndex(this.d, this.entryKeyIndex$runtime_release(1 << v2), object0, object1);
        return new v(new w(this.a | 1 << v2, this.b, arr_object3), 1);
    }

    public final w remove(int v, Object object0, int v1) {
        int v2 = v >> v1 & 0x1F;
        if(this.hasEntryAt$runtime_release(1 << v2)) {
            int v3 = this.entryKeyIndex$runtime_release(1 << v2);
            if(kotlin.jvm.internal.A.areEqual(object0, this.d[v3])) {
                Object[] arr_object = this.d;
                if(arr_object.length != 2) {
                    Object[] arr_object1 = A.access$removeEntryAtIndex(arr_object, v3);
                    return new w(this.a ^ 1 << v2, this.b, arr_object1);
                }
                return null;
            }
            return this;
        }
        if(this.f(1 << v2)) {
            int v4 = this.nodeIndex$runtime_release(1 << v2);
            w w0 = this.nodeAtIndex$runtime_release(v4);
            if(v1 == 30) {
                n n0 = B.step(B.until(0, w0.d.length), 2);
                int v5 = n0.getFirst();
                int v6 = n0.getLast();
                int v7 = n0.getStep();
                if(v7 > 0 && v5 <= v6 || v7 < 0 && v6 <= v5) {
                    while(true) {
                        if(kotlin.jvm.internal.A.areEqual(object0, w0.d[v5])) {
                            Object[] arr_object2 = w0.d;
                            return arr_object2.length == 2 ? this.l(w0, null, v4, 1 << v2) : this.l(w0, new w(0, 0, A.access$removeEntryAtIndex(arr_object2, v5)), v4, 1 << v2);
                        }
                        if(v5 == v6) {
                            break;
                        }
                        v5 += v7;
                    }
                }
                return this.l(w0, w0, v4, 1 << v2);
            }
            return this.l(w0, w0.remove(v, object0, v1 + 5), v4, 1 << v2);
        }
        return this;
    }

    public final w remove(int v, Object object0, Object object1, int v1) {
        int v2 = v >> v1 & 0x1F;
        if(this.hasEntryAt$runtime_release(1 << v2)) {
            int v3 = this.entryKeyIndex$runtime_release(1 << v2);
            if(kotlin.jvm.internal.A.areEqual(object0, this.d[v3]) && kotlin.jvm.internal.A.areEqual(object1, this.n(v3))) {
                Object[] arr_object = this.d;
                if(arr_object.length != 2) {
                    Object[] arr_object1 = A.access$removeEntryAtIndex(arr_object, v3);
                    return new w(this.a ^ 1 << v2, this.b, arr_object1);
                }
                return null;
            }
            return this;
        }
        if(this.f(1 << v2)) {
            int v4 = this.nodeIndex$runtime_release(1 << v2);
            w w0 = this.nodeAtIndex$runtime_release(v4);
            if(v1 == 30) {
                n n0 = B.step(B.until(0, w0.d.length), 2);
                int v5 = n0.getFirst();
                int v6 = n0.getLast();
                int v7 = n0.getStep();
                if(v7 > 0 && v5 <= v6 || v7 < 0 && v6 <= v5) {
                    while(true) {
                        if(kotlin.jvm.internal.A.areEqual(object0, w0.d[v5]) && kotlin.jvm.internal.A.areEqual(object1, w0.n(v5))) {
                            Object[] arr_object2 = w0.d;
                            return arr_object2.length == 2 ? this.l(w0, null, v4, 1 << v2) : this.l(w0, new w(0, 0, A.access$removeEntryAtIndex(arr_object2, v5)), v4, 1 << v2);
                        }
                        if(v5 == v6) {
                            break;
                        }
                        v5 += v7;
                    }
                }
                return this.l(w0, w0, v4, 1 << v2);
            }
            return this.l(w0, w0.remove(v, object0, object1, v1 + 5), v4, 1 << v2);
        }
        return this;
    }
}

