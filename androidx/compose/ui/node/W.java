package androidx.compose.ui.node;

import V7.a;
import androidx.compose.ui.v;
import java.util.Arrays;
import java.util.Collection;
import java.util.Comparator;
import java.util.Iterator;
import java.util.List;
import java.util.ListIterator;
import java.util.function.UnaryOperator;
import kotlin.collections.G;
import kotlin.collections.h0;
import kotlin.jvm.internal.A;
import kotlin.jvm.internal.r;

public final class w implements a, List {
    public static final int $stable = 8;
    public Object[] b;
    public long[] c;
    public int d;
    public int e;
    public boolean f;

    public w() {
        super();
        this.b = new Object[16];
        this.c = new long[16];
        this.d = -1;
        this.f = true;
    }

    public final long a() {
        long v = x.access$DistanceAndInLayer(Infinityf, false);
        int v1 = this.d + 1;
        int v2 = h0.getLastIndex(this);
        if(v1 <= v2) {
            while(true) {
                long v3 = q.constructor-impl(this.c[v1]);
                if(q.compareTo-S_HNhKs(v3, v) < 0) {
                    v = v3;
                }
                if(q.getDistance-impl(v) < 0.0f && q.isInLayer-impl(v)) {
                    return v;
                }
                if(v1 == v2) {
                    break;
                }
                ++v1;
            }
        }
        return v;
    }

    public final void acceptHits() {
        this.d = this.size() - 1;
    }

    public static final Object[] access$getValues$p(w w0) {
        return w0.b;
    }

    public void add(int v, v v1) {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }

    @Override
    public void add(int v, Object object0) {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }

    public boolean add(v v0) {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }

    @Override
    public boolean add(Object object0) {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }

    @Override
    public boolean addAll(int v, Collection collection0) {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }

    @Override
    public boolean addAll(Collection collection0) {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }

    public final void b() {
        int v = this.d + 1;
        int v1 = h0.getLastIndex(this);
        if(v <= v1) {
            while(true) {
                this.b[v] = null;
                if(v == v1) {
                    break;
                }
                ++v;
            }
        }
        this.e = this.d + 1;
    }

    @Override
    public final void clear() {
        this.d = -1;
        this.b();
        this.f = true;
    }

    public boolean contains(v v0) {
        return this.indexOf(v0) != -1;
    }

    @Override
    public final boolean contains(Object object0) {
        return object0 instanceof v ? this.contains(((v)object0)) : false;
    }

    @Override
    public boolean containsAll(Collection collection0) {
        for(Object object0: collection0) {
            if(!this.contains(((v)object0))) {
                return false;
            }
            if(false) {
                break;
            }
        }
        return true;
    }

    public v get(int v) {
        Object object0 = this.b[v];
        A.checkNotNull(object0, "null cannot be cast to non-null type androidx.compose.ui.Modifier.Node");
        return (v)object0;
    }

    @Override
    public Object get(int v) {
        return this.get(v);
    }

    public final boolean getShouldSharePointerInputWithSibling() {
        return this.f;
    }

    public int getSize() {
        return this.e;
    }

    public final boolean hasHit() {
        long v = this.a();
        return q.getDistance-impl(v) < 0.0f && q.isInLayer-impl(v);
    }

    public final void hit(v v0, boolean z, U7.a a0) {
        this.hitInMinimumTouchTarget(v0, -1.0f, z, a0);
        NodeCoordinator nodeCoordinator0 = v0.getCoordinator$ui_release();
        if(nodeCoordinator0 != null && !nodeCoordinator0.shouldSharePointerInputWithSiblings()) {
            this.f = false;
        }
    }

    public final void hitInMinimumTouchTarget(v v0, float f, boolean z, U7.a a0) {
        int v1 = this.d;
        this.d = v1 + 1;
        Object[] arr_object = this.b;
        if(v1 + 1 >= arr_object.length) {
            Object[] arr_object1 = Arrays.copyOf(arr_object, arr_object.length + 16);
            A.checkNotNullExpressionValue(arr_object1, "copyOf(this, newSize)");
            this.b = arr_object1;
            long[] arr_v = Arrays.copyOf(this.c, arr_object.length + 16);
            A.checkNotNullExpressionValue(arr_v, "copyOf(this, newSize)");
            this.c = arr_v;
        }
        int v2 = this.d;
        this.b[v2] = v0;
        this.c[v2] = x.access$DistanceAndInLayer(f, z);
        this.b();
        a0.invoke();
        this.d = v1;
    }

    public int indexOf(v v0) {
        int v1 = h0.getLastIndex(this);
        if(v1 >= 0) {
            for(int v2 = 0; true; ++v2) {
                if(A.areEqual(this.b[v2], v0)) {
                    return v2;
                }
                if(v2 == v1) {
                    break;
                }
            }
        }
        return -1;
    }

    @Override
    public final int indexOf(Object object0) {
        return object0 instanceof v ? this.indexOf(((v)object0)) : -1;
    }

    @Override
    public boolean isEmpty() {
        return this.size() == 0;
    }

    public final boolean isHitInMinimumTouchTargetBetter(float f, boolean z) {
        return this.d == h0.getLastIndex(this) ? true : q.compareTo-S_HNhKs(this.a(), x.access$DistanceAndInLayer(f, z)) > 0;
    }

    @Override
    public Iterator iterator() {
        return new u(this, 0, 0, 0, 7, null);
    }

    public int lastIndexOf(v v0) {
        for(int v1 = h0.getLastIndex(this); -1 < v1; --v1) {
            if(A.areEqual(this.b[v1], v0)) {
                return v1;
            }
        }
        return -1;
    }

    @Override
    public final int lastIndexOf(Object object0) {
        return object0 instanceof v ? this.lastIndexOf(((v)object0)) : -1;
    }

    @Override
    public ListIterator listIterator() {
        return new u(this, 0, 0, 0, 7, null);
    }

    @Override
    public ListIterator listIterator(int v) {
        return new u(this, v, 0, 0, 6, null);
    }

    public v remove(int v) {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }

    @Override
    public Object remove(int v) {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }

    @Override
    public boolean remove(Object object0) {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }

    @Override
    public boolean removeAll(Collection collection0) {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }

    @Override
    public void replaceAll(UnaryOperator unaryOperator0) {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }

    @Override
    public boolean retainAll(Collection collection0) {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }

    public v set(int v, v v1) {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }

    @Override
    public Object set(int v, Object object0) {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }

    public final void setShouldSharePointerInputWithSibling(boolean z) {
        this.f = z;
    }

    public final void siblingHits(U7.a a0) {
        a0.invoke();
        this.d = this.d;
    }

    @Override
    public final int size() {
        return this.getSize();
    }

    @Override
    public void sort(Comparator comparator0) {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }

    public final void speculativeHit(v v0, float f, boolean z, U7.a a0) {
        if(this.d == h0.getLastIndex(this)) {
            this.hitInMinimumTouchTarget(v0, f, z, a0);
            if(this.d + 1 == h0.getLastIndex(this)) {
                this.b();
            }
            return;
        }
        long v1 = this.a();
        int v2 = this.d;
        this.d = h0.getLastIndex(this);
        this.hitInMinimumTouchTarget(v0, f, z, a0);
        if(this.d + 1 < h0.getLastIndex(this) && q.compareTo-S_HNhKs(v1, this.a()) > 0) {
            int v3 = this.d + 1;
            G.copyInto(this.b, this.b, v2 + 1, v3, this.size());
            G.copyInto(this.c, this.c, v2 + 1, v3, this.size());
            this.d = this.size() + v2 - this.d - 1;
        }
        this.b();
        this.d = v2;
    }

    @Override
    public List subList(int v, int v1) {
        return new androidx.compose.ui.node.v(this, v, v1);
    }

    @Override
    public Object[] toArray() {
        return r.toArray(this);
    }

    @Override
    public Object[] toArray(Object[] arr_object) {
        return r.toArray(this, arr_object);
    }
}

