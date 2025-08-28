package kotlinx.collections.immutable.implementations.immutableList;

import D8.i;
import D8.j;
import D8.l;
import F8.d;
import F8.f;
import Z7.B;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.Iterator;
import java.util.ListIterator;
import kotlin.collections.G;
import kotlin.collections.o;
import kotlin.jvm.internal.A;
import kotlin.jvm.internal.h;

public final class PersistentVectorBuilder extends o implements j {
    public l b;
    public Object[] c;
    public Object[] d;
    public int e;
    public f f;
    public Object[] g;
    public Object[] h;
    public int i;

    public PersistentVectorBuilder(l l0, Object[] arr_object, Object[] arr_object1, int v) {
        A.checkNotNullParameter(l0, "vector");
        A.checkNotNullParameter(arr_object1, "vectorTail");
        super();
        this.b = l0;
        this.c = arr_object;
        this.d = arr_object1;
        this.e = v;
        this.f = new f();
        this.g = this.c;
        this.h = this.d;
        this.i = this.b.size();
    }

    public final void A(Collection collection0, int v, Object[] arr_object, int v1, Object[][] arr2_object, int v2, Object[] arr_object1) {
        Object[] arr_object3;
        if(v2 < 1) {
            throw new IllegalStateException("Check failed.");
        }
        Object[] arr_object2 = this.i(arr_object);
        arr2_object[0] = arr_object2;
        int v4 = collection0.size() + v - 1 & 0x1F;
        int v5 = v1 - (v & 0x1F) + v4;
        if(v5 < 0x20) {
            G.copyInto(arr_object2, arr_object1, v4 + 1, v & 0x1F, v1);
        }
        else {
            if(v2 == 1) {
                arr_object3 = arr_object2;
            }
            else {
                arr_object3 = this.k();
                --v2;
                arr2_object[v2] = arr_object3;
            }
            int v6 = v1 - (v5 - 0x1F);
            G.copyInto(arr_object2, arr_object1, 0, v6, v1);
            G.copyInto(arr_object2, arr_object3, v4 + 1, v & 0x1F, v6);
            arr_object1 = arr_object3;
        }
        Iterator iterator0 = collection0.iterator();
        PersistentVectorBuilder.a(arr_object2, v & 0x1F, iterator0);
        for(int v3 = 1; v3 < v2; ++v3) {
            Object[] arr_object4 = this.k();
            PersistentVectorBuilder.a(arr_object4, 0, iterator0);
            arr2_object[v3] = arr_object4;
        }
        PersistentVectorBuilder.a(arr_object1, 0, iterator0);
    }

    public final int B() {
        int v = this.size();
        return v <= 0x20 ? v : v - (v - 1 & 0xFFFFFFE0);
    }

    public static void a(Object[] arr_object, int v, Iterator iterator0) {
        while(v < 0x20 && iterator0.hasNext()) {
            Object object0 = iterator0.next();
            arr_object[v] = object0;
            ++v;
        }
    }

    @Override  // kotlin.collections.o
    public void add(int v, Object object0) {
        d.checkPositionIndex$kotlinx_collections_immutable(v, this.size());
        if(v == this.size()) {
            this.add(object0);
            return;
        }
        ++this.modCount;
        int v1 = this.y();
        if(v >= v1) {
            this.f(this.g, v - v1, object0);
            return;
        }
        c c0 = new c(null);
        Object[] arr_object = this.g;
        A.checkNotNull(arr_object);
        this.f(this.e(arr_object, this.e, v, object0, c0), 0, c0.getValue());
    }

    @Override
    public boolean add(Object object0) {
        ++this.modCount;
        int v = this.B();
        if(v < 0x20) {
            Object[] arr_object = this.i(this.h);
            arr_object[v] = object0;
            this.h = arr_object;
            this.i = this.size() + 1;
            return true;
        }
        Object[] arr_object1 = this.l(object0);
        this.r(this.g, this.h, arr_object1);
        return true;
    }

    @Override
    public boolean addAll(int v, Collection collection0) {
        Object[] arr_object1;
        A.checkNotNullParameter(collection0, "elements");
        d.checkPositionIndex$kotlinx_collections_immutable(v, this.size());
        if(v == this.size()) {
            return this.addAll(collection0);
        }
        if(collection0.isEmpty()) {
            return false;
        }
        ++this.modCount;
        int v1 = v >> 5 << 5;
        int v2 = (collection0.size() + (this.size() - v1) - 1) / 0x20;
        if(v2 == 0) {
            Object[] arr_object = G.copyInto(this.h, this.i(this.h), (collection0.size() + v - 1 & 0x1F) + 1, v & 0x1F, this.B());
            PersistentVectorBuilder.a(arr_object, v & 0x1F, collection0.iterator());
            this.h = arr_object;
            this.i = collection0.size() + this.size();
            return true;
        }
        Object[][] arr2_object = new Object[v2][];
        int v3 = this.B();
        int v4 = collection0.size() + this.size();
        v4 = v4 <= 0x20 ? collection0.size() + this.size() : v4 - (v4 - 1 & 0xFFFFFFE0);
        if(v >= this.y()) {
            arr_object1 = this.k();
            this.A(collection0, v, this.h, v3, arr2_object, v2, arr_object1);
        }
        else if(v4 > v3) {
            int v5 = v4 - v3;
            arr_object1 = this.j(this.h, v5);
            this.b(collection0, v, v5, arr2_object, v2, arr_object1);
        }
        else {
            int v6 = v3 - v4;
            arr_object1 = G.copyInto(this.h, this.k(), 0, v6, v3);
            Object[] arr_object2 = this.j(this.h, 0x20 - v6);
            arr2_object[v2 - 1] = arr_object2;
            this.b(collection0, v, 0x20 - v6, arr2_object, v2 - 1, arr_object2);
        }
        this.g = this.q(this.g, v1, arr2_object);
        this.h = arr_object1;
        this.i = collection0.size() + this.size();
        return true;
    }

    @Override
    public boolean addAll(Collection collection0) {
        A.checkNotNullParameter(collection0, "elements");
        if(collection0.isEmpty()) {
            return false;
        }
        ++this.modCount;
        int v = this.B();
        Iterator iterator0 = collection0.iterator();
        if(0x20 - v >= collection0.size()) {
            Object[] arr_object = this.i(this.h);
            PersistentVectorBuilder.a(arr_object, v, iterator0);
            this.h = arr_object;
            this.i = collection0.size() + this.size();
            return true;
        }
        int v1 = (collection0.size() + v - 1) / 0x20;
        Object[][] arr2_object = new Object[v1][];
        Object[] arr_object1 = this.i(this.h);
        PersistentVectorBuilder.a(arr_object1, v, iterator0);
        arr2_object[0] = arr_object1;
        for(int v2 = 1; v2 < v1; ++v2) {
            Object[] arr_object2 = this.k();
            PersistentVectorBuilder.a(arr_object2, 0, iterator0);
            arr2_object[v2] = arr_object2;
        }
        this.g = this.q(this.g, this.y(), arr2_object);
        Object[] arr_object3 = this.k();
        PersistentVectorBuilder.a(arr_object3, 0, iterator0);
        this.h = arr_object3;
        this.i = collection0.size() + this.size();
        return true;
    }

    public final void b(Collection collection0, int v, int v1, Object[][] arr2_object, int v2, Object[] arr_object) {
        if(this.g == null) {
            throw new IllegalStateException("Required value was null.");
        }
        a a0 = this.h(this.y() >> 5);
        int v3 = v2;
        Object[] arr_object1 = arr_object;
        while(a0.previousIndex() != v >> 5) {
            Object[] arr_object2 = (Object[])a0.previous();
            G.copyInto(arr_object2, arr_object1, 0, 0x20 - v1, 0x20);
            arr_object1 = this.j(arr_object2, v1);
            --v3;
            arr2_object[v3] = arr_object1;
        }
        Object object0 = a0.previous();
        int v4 = v2 - ((this.y() >> 5) - 1 - (v >> 5));
        if(v4 < v2) {
            arr_object = arr2_object[v4];
            A.checkNotNull(arr_object);
        }
        this.A(collection0, v, ((Object[])object0), 0x20, arr2_object, v4, arr_object);
    }

    @Override  // D8.j
    public i build() {
        return this.build();
    }

    @Override  // D8.j
    public l build() {
        l l0;
        if(this.g != this.c || this.h != this.d) {
            this.f = new f();
            this.c = this.g;
            Object[] arr_object = this.h;
            this.d = arr_object;
            if(this.g != null) {
                Object[] arr_object2 = this.g;
                A.checkNotNull(arr_object2);
                l0 = new kotlinx.collections.immutable.implementations.immutableList.d(arr_object2, this.h, this.size(), this.e);
            }
            else if(arr_object.length == 0) {
                l0 = k.persistentVectorOf();
            }
            else {
                Object[] arr_object1 = Arrays.copyOf(this.h, this.size());
                A.checkNotNullExpressionValue(arr_object1, "copyOf(...)");
                l0 = new kotlinx.collections.immutable.implementations.immutableList.i(arr_object1);
            }
        }
        else {
            l0 = this.b;
        }
        this.b = l0;
        return l0;
    }

    public final Object[] e(Object[] arr_object, int v, int v1, Object object0, c c0) {
        int v2 = v1 >> v & 0x1F;
        if(v == 0) {
            c0.setValue(arr_object[0x1F]);
            Object[] arr_object1 = G.copyInto(arr_object, this.i(arr_object), v2 + 1, v2, 0x1F);
            arr_object1[v2] = object0;
            return arr_object1;
        }
        Object[] arr_object2 = this.i(arr_object);
        Object object1 = arr_object2[v2];
        A.checkNotNull(object1, "null cannot be cast to non-null type kotlin.Array<kotlin.Any?>");
        arr_object2[v2] = this.e(((Object[])object1), v - 5, v1, object0, c0);
        while(true) {
            ++v2;
            if(v2 >= 0x20) {
                break;
            }
            Object object2 = arr_object2[v2];
            if(object2 == null) {
                break;
            }
            A.checkNotNull(object2, "null cannot be cast to non-null type kotlin.Array<kotlin.Any?>");
            arr_object2[v2] = this.e(((Object[])object2), v - 5, 0, c0.getValue(), c0);
        }
        return arr_object2;
    }

    public final void f(Object[] arr_object, int v, Object object0) {
        int v1 = this.B();
        Object[] arr_object1 = this.i(this.h);
        if(v1 < 0x20) {
            G.copyInto(this.h, arr_object1, v + 1, v, v1);
            arr_object1[v] = object0;
            this.g = arr_object;
            this.h = arr_object1;
            this.i = this.size() + 1;
            return;
        }
        Object[] arr_object2 = this.h;
        Object object1 = arr_object2[0x1F];
        G.copyInto(arr_object2, arr_object1, v + 1, v, 0x1F);
        arr_object1[v] = object0;
        this.r(arr_object, arr_object1, this.l(object1));
    }

    public final boolean g(Object[] arr_object) {
        return arr_object.length == 33 && arr_object[0x20] == this.f;
    }

    @Override
    public Object get(int v) {
        d.checkElementIndex$kotlinx_collections_immutable(v, this.size());
        if(this.y() <= v) {
            return this.h[v & 0x1F];
        }
        Object[] arr_object = this.g;
        A.checkNotNull(arr_object);
        for(int v1 = this.e; v1 > 0; v1 -= 5) {
            Object object0 = arr_object[v >> v1 & 0x1F];
            A.checkNotNull(object0, "null cannot be cast to non-null type kotlin.Array<kotlin.Any?>");
            arr_object = (Object[])object0;
        }
        return arr_object[v & 0x1F];
    }

    public final int getModCount$kotlinx_collections_immutable() {
        return this.modCount;
    }

    public final Object[] getRoot$kotlinx_collections_immutable() {
        return this.g;
    }

    public final int getRootShift$kotlinx_collections_immutable() {
        return this.e;
    }

    @Override  // kotlin.collections.o
    public int getSize() {
        return this.i;
    }

    public final Object[] getTail$kotlinx_collections_immutable() {
        return this.h;
    }

    public final a h(int v) {
        if(this.g == null) {
            throw new IllegalStateException("Required value was null.");
        }
        int v1 = this.y();
        d.checkPositionIndex$kotlinx_collections_immutable(v, v1 >> 5);
        int v2 = this.e;
        if(v2 == 0) {
            Object[] arr_object = this.g;
            A.checkNotNull(arr_object);
            return new g(arr_object, v);
        }
        Object[] arr_object1 = this.g;
        A.checkNotNull(arr_object1);
        return new kotlinx.collections.immutable.implementations.immutableList.j(arr_object1, v, v1 >> 5, v2 / 5);
    }

    public final Object[] i(Object[] arr_object) {
        if(arr_object == null) {
            return this.k();
        }
        return this.g(arr_object) ? arr_object : G.copyInto$default(arr_object, this.k(), 0, 0, B.coerceAtMost(arr_object.length, 0x20), 6, null);
    }

    @Override
    public Iterator iterator() {
        return this.listIterator();
    }

    // 去混淆评级： 低(20)
    public final Object[] j(Object[] arr_object, int v) {
        return this.g(arr_object) ? G.copyInto(arr_object, arr_object, v, 0, 0x20 - v) : G.copyInto(arr_object, this.k(), v, 0, 0x20 - v);
    }

    public final Object[] k() {
        Object[] arr_object = new Object[33];
        arr_object[0x20] = this.f;
        return arr_object;
    }

    public final Object[] l(Object object0) {
        Object[] arr_object = new Object[33];
        arr_object[0] = object0;
        arr_object[0x20] = this.f;
        return arr_object;
    }

    @Override
    public ListIterator listIterator() {
        return this.listIterator(0);
    }

    @Override
    public ListIterator listIterator(int v) {
        d.checkPositionIndex$kotlinx_collections_immutable(v, this.size());
        return new kotlinx.collections.immutable.implementations.immutableList.f(this, v);
    }

    public final Object[] m(int v, int v1, Object[] arr_object) {
        if(v1 < 0) {
            throw new IllegalStateException("Check failed.");
        }
        if(v1 == 0) {
            return arr_object;
        }
        int v2 = v >> v1 & 0x1F;
        Object object0 = arr_object[v2];
        A.checkNotNull(object0, "null cannot be cast to non-null type kotlin.Array<kotlin.Any?>");
        Object[] arr_object1 = this.m(v, v1 - 5, ((Object[])object0));
        if(v2 < 0x1F && arr_object[v2 + 1] != null) {
            if(this.g(arr_object)) {
                G.fill(arr_object, null, v2 + 1, 0x20);
            }
            arr_object = G.copyInto(arr_object, this.k(), 0, 0, v2 + 1);
        }
        if(arr_object1 != arr_object[v2]) {
            arr_object = this.i(arr_object);
            arr_object[v2] = arr_object1;
        }
        return arr_object;
    }

    public final Object[] n(Object[] arr_object, int v, int v1, c c0) {
        Object[] arr_object1;
        int v2 = v1 - 1 >> v & 0x1F;
        if(v == 5) {
            c0.setValue(arr_object[v2]);
            arr_object1 = null;
        }
        else {
            Object object0 = arr_object[v2];
            A.checkNotNull(object0, "null cannot be cast to non-null type kotlin.Array<kotlin.Any?>");
            arr_object1 = this.n(((Object[])object0), v - 5, v1, c0);
        }
        if(arr_object1 == null && v2 == 0) {
            return null;
        }
        Object[] arr_object2 = this.i(arr_object);
        arr_object2[v2] = arr_object1;
        return arr_object2;
    }

    public final void o(int v, int v1, Object[] arr_object) {
        if(v1 == 0) {
            this.g = null;
            if(arr_object == null) {
                arr_object = new Object[0];
            }
            this.h = arr_object;
            this.i = v;
            this.e = 0;
            return;
        }
        c c0 = new c(null);
        A.checkNotNull(arr_object);
        Object[] arr_object1 = this.n(arr_object, v1, v, c0);
        A.checkNotNull(arr_object1);
        Object object0 = c0.getValue();
        A.checkNotNull(object0, "null cannot be cast to non-null type kotlin.Array<kotlin.Any?>");
        this.h = (Object[])object0;
        this.i = v;
        if(arr_object1[1] == null) {
            this.g = (Object[])arr_object1[0];
            this.e = v1 - 5;
            return;
        }
        this.g = arr_object1;
        this.e = v1;
    }

    public final Object[] p(Object[] arr_object, int v, int v1, Iterator iterator0) {
        if(!iterator0.hasNext() || v1 < 0) {
            throw new IllegalStateException("Check failed.");
        }
        if(v1 == 0) {
            return iterator0.next();
        }
        Object[] arr_object1 = this.i(arr_object);
        int v2 = v >> v1 & 0x1F;
        arr_object1[v2] = this.p(((Object[])arr_object1[v2]), v, v1 - 5, iterator0);
        while(true) {
            ++v2;
            if(v2 >= 0x20 || !iterator0.hasNext()) {
                break;
            }
            arr_object1[v2] = this.p(((Object[])arr_object1[v2]), 0, v1 - 5, iterator0);
        }
        return arr_object1;
    }

    public final Object[] q(Object[] arr_object, int v, Object[][] arr2_object) {
        Iterator iterator0 = h.iterator(arr2_object);
        int v1 = this.e;
        Object[] arr_object1 = v >> 5 >= 1 << v1 ? this.i(arr_object) : this.p(arr_object, v, v1, iterator0);
        while(iterator0.hasNext()) {
            this.e += 5;
            arr_object1 = this.l(arr_object1);
            this.p(arr_object1, 1 << this.e, this.e, iterator0);
        }
        return arr_object1;
    }

    public final void r(Object[] arr_object, Object[] arr_object1, Object[] arr_object2) {
        int v = this.e;
        if(this.size() >> 5 > 1 << v) {
            this.g = this.s(this.l(arr_object), arr_object1, this.e + 5);
            this.h = arr_object2;
            this.e += 5;
            this.i = this.size() + 1;
            return;
        }
        if(arr_object == null) {
            this.g = arr_object1;
            this.h = arr_object2;
            this.i = this.size() + 1;
            return;
        }
        this.g = this.s(arr_object, arr_object1, v);
        this.h = arr_object2;
        this.i = this.size() + 1;
    }

    @Override
    public boolean removeAll(Collection collection0) {
        A.checkNotNullParameter(collection0, "elements");
        return this.removeAllWithPredicate(new U7.l() {
            final Collection $elements;

            {
                this.$elements = collection0;
                super(1);
            }

            public final Boolean invoke(Object object0) {
                return Boolean.valueOf(this.$elements.contains(object0));
            }

            @Override  // U7.l
            public Object invoke(Object object0) {
                return this.invoke(object0);
            }
        });
    }

    public final boolean removeAllWithPredicate(U7.l l0) {
        int v7;
        Object[] arr_object1;
        A.checkNotNullParameter(l0, "predicate");
        int v = this.B();
        Object[] arr_object = null;
        c c0 = new c(null);
        boolean z = false;
        if(this.g != null) {
            a a0 = this.h(0);
            int v1;
            for(v1 = 0x20; v1 == 0x20 && a0.hasNext(); v1 = this.u(l0, ((Object[])a0.next()), 0x20, c0)) {
            }
            if(v1 == 0x20) {
                a0.hasNext();
                int v2 = this.v(l0, v, c0);
                if(v2 == 0) {
                    this.o(this.size(), this.e, this.g);
                }
                if(v2 == v) {
                    goto label_54;
                }
            }
            else {
                int v3 = a0.previousIndex() << 5;
                ArrayList arrayList0 = new ArrayList();
                ArrayList arrayList1 = new ArrayList();
                int v4;
                for(v4 = v1; a0.hasNext(); v4 = this.t(l0, ((Object[])a0.next()), 0x20, v4, c0, arrayList1, arrayList0)) {
                }
                int v5 = this.t(l0, this.h, v, v4, c0, arrayList1, arrayList0);
                Object object0 = c0.getValue();
                A.checkNotNull(object0, "null cannot be cast to non-null type kotlin.Array<kotlin.Any?>");
                G.fill(((Object[])object0), null, v5, 0x20);
                if(arrayList0.isEmpty()) {
                    arr_object1 = this.g;
                    A.checkNotNull(arr_object1);
                }
                else {
                    arr_object1 = this.p(this.g, v3, this.e, arrayList0.iterator());
                }
                int v6 = v3 + (arrayList0.size() << 5);
                if((v6 & 0x1F) != 0) {
                    throw new IllegalStateException("Check failed.");
                }
                if(v6 == 0) {
                    this.e = 0;
                }
                else {
                    while(true) {
                        v7 = this.e;
                        if(v6 - 1 >> v7 != 0) {
                            break;
                        }
                        this.e = v7 - 5;
                        Object object1 = arr_object1[0];
                        A.checkNotNull(object1, "null cannot be cast to non-null type kotlin.Array<kotlin.Any?>");
                        arr_object1 = (Object[])object1;
                    }
                    arr_object = this.m(v6 - 1, v7, arr_object1);
                }
                this.g = arr_object;
                this.h = (Object[])object0;
                this.i = v6 + v5;
            }
        }
        else if(this.v(l0, v, c0) == v) {
            goto label_54;
        }
        z = true;
    label_54:
        if(z) {
            ++this.modCount;
        }
        return z;
    }

    @Override  // kotlin.collections.o
    public Object removeAt(int v) {
        d.checkElementIndex$kotlinx_collections_immutable(v, this.size());
        ++this.modCount;
        int v1 = this.y();
        if(v >= v1) {
            return this.x(this.g, v1, this.e, v - v1);
        }
        c c0 = new c(this.h[0]);
        Object[] arr_object = this.g;
        A.checkNotNull(arr_object);
        this.x(this.w(arr_object, this.e, v, c0), v1, this.e, 0);
        return c0.getValue();
    }

    public final Object[] s(Object[] arr_object, Object[] arr_object1, int v) {
        int v1 = this.size() - 1 >> v & 0x1F;
        Object[] arr_object2 = this.i(arr_object);
        if(v == 5) {
            arr_object2[v1] = arr_object1;
            return arr_object2;
        }
        arr_object2[v1] = this.s(((Object[])arr_object2[v1]), arr_object1, v - 5);
        return arr_object2;
    }

    @Override  // kotlin.collections.o
    public Object set(int v, Object object0) {
        d.checkElementIndex$kotlinx_collections_immutable(v, this.size());
        if(this.y() <= v) {
            Object[] arr_object = this.i(this.h);
            if(arr_object != this.h) {
                ++this.modCount;
            }
            Object object1 = arr_object[v & 0x1F];
            arr_object[v & 0x1F] = object0;
            this.h = arr_object;
            return object1;
        }
        c c0 = new c(null);
        Object[] arr_object1 = this.g;
        A.checkNotNull(arr_object1);
        this.g = this.z(arr_object1, this.e, v, object0, c0);
        return c0.getValue();
    }

    public final void setRootShift$kotlinx_collections_immutable(int v) {
        this.e = v;
    }

    public final int t(U7.l l0, Object[] arr_object, int v, int v1, c c0, ArrayList arrayList0, ArrayList arrayList1) {
        if(this.g(arr_object)) {
            arrayList0.add(arr_object);
        }
        Object object0 = c0.getValue();
        A.checkNotNull(object0, "null cannot be cast to non-null type kotlin.Array<kotlin.Any?>");
        Object[] arr_object1 = (Object[])object0;
        for(int v2 = 0; v2 < v; ++v2) {
            Object object1 = arr_object[v2];
            if(!((Boolean)l0.invoke(object1)).booleanValue()) {
                if(v1 == 0x20) {
                    arr_object1 = arrayList0.isEmpty() ? this.k() : ((Object[])arrayList0.remove(arrayList0.size() - 1));
                    v1 = 0;
                }
                arr_object1[v1] = object1;
                ++v1;
            }
        }
        c0.setValue(arr_object1);
        if(((Object[])object0) != c0.getValue()) {
            arrayList1.add(((Object[])object0));
        }
        return v1;
    }

    public final int u(U7.l l0, Object[] arr_object, int v, c c0) {
        Object[] arr_object1 = arr_object;
        int v2 = v;
        boolean z = false;
        for(int v1 = 0; v1 < v; ++v1) {
            Object object0 = arr_object[v1];
            if(!((Boolean)l0.invoke(object0)).booleanValue()) {
                if(z) {
                    arr_object1[v2] = object0;
                    ++v2;
                }
            }
            else if(!z) {
                arr_object1 = this.i(arr_object);
                z = true;
                v2 = v1;
            }
        }
        c0.setValue(arr_object1);
        return v2;
    }

    public final int v(U7.l l0, int v, c c0) {
        int v1 = this.u(l0, this.h, v, c0);
        if(v1 == v) {
            boolean z = c0.getValue() != this.h;
            return v;
        }
        Object object0 = c0.getValue();
        A.checkNotNull(object0, "null cannot be cast to non-null type kotlin.Array<kotlin.Any?>");
        G.fill(((Object[])object0), null, v1, v);
        this.h = (Object[])object0;
        this.i = this.size() - (v - v1);
        return v1;
    }

    public final Object[] w(Object[] arr_object, int v, int v1, c c0) {
        int v2 = v1 >> v & 0x1F;
        int v3 = 0x1F;
        if(v == 0) {
            Object object0 = arr_object[v2];
            Object[] arr_object1 = G.copyInto(arr_object, this.i(arr_object), v2, v2 + 1, 0x20);
            arr_object1[0x1F] = c0.getValue();
            c0.setValue(object0);
            return arr_object1;
        }
        if(arr_object[0x1F] == null) {
            v3 = this.y() - 1 >> v & 0x1F;
        }
        Object[] arr_object2 = this.i(arr_object);
        if(v2 + 1 <= v3) {
            while(true) {
                Object object1 = arr_object2[v3];
                A.checkNotNull(object1, "null cannot be cast to non-null type kotlin.Array<kotlin.Any?>");
                arr_object2[v3] = this.w(((Object[])object1), v - 5, 0, c0);
                if(v3 == v2 + 1) {
                    break;
                }
                --v3;
            }
        }
        Object object2 = arr_object2[v2];
        A.checkNotNull(object2, "null cannot be cast to non-null type kotlin.Array<kotlin.Any?>");
        arr_object2[v2] = this.w(((Object[])object2), v - 5, v1, c0);
        return arr_object2;
    }

    public final Object x(Object[] arr_object, int v, int v1, int v2) {
        int v3 = this.size() - v;
        if(v3 == 1) {
            Object object0 = this.h[0];
            this.o(v, v1, arr_object);
            return object0;
        }
        Object[] arr_object1 = this.h;
        Object object1 = arr_object1[v2];
        Object[] arr_object2 = G.copyInto(arr_object1, this.i(arr_object1), v2, v2 + 1, v3);
        arr_object2[v3 - 1] = null;
        this.g = arr_object;
        this.h = arr_object2;
        this.i = v + v3 - 1;
        this.e = v1;
        return object1;
    }

    public final int y() {
        return this.size() > 0x20 ? this.size() - 1 & 0xFFFFFFE0 : 0;
    }

    public final Object[] z(Object[] arr_object, int v, int v1, Object object0, c c0) {
        int v2 = v1 >> v & 0x1F;
        Object[] arr_object1 = this.i(arr_object);
        if(v == 0) {
            if(arr_object1 != arr_object) {
                ++this.modCount;
            }
            c0.setValue(arr_object1[v2]);
            arr_object1[v2] = object0;
            return arr_object1;
        }
        Object object1 = arr_object1[v2];
        A.checkNotNull(object1, "null cannot be cast to non-null type kotlin.Array<kotlin.Any?>");
        arr_object1[v2] = this.z(((Object[])object1), v - 5, v1, object0, c0);
        return arr_object1;
    }
}

