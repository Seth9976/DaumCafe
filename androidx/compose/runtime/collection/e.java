package androidx.compose.runtime.collection;

import U7.l;
import U7.p;
import Z7.q;
import java.util.Arrays;
import java.util.Collection;
import java.util.Comparator;
import java.util.List;
import java.util.NoSuchElementException;
import java.util.RandomAccess;
import kotlin.KotlinNothingValueException;
import kotlin.collections.G;
import kotlin.collections.h0;
import kotlin.jvm.internal.A;

public final class e implements RandomAccess {
    public static final int $stable = 8;
    public Object[] b;
    public b c;
    public int d;

    public e(Object[] arr_object, int v) {
        super();
        this.b = arr_object;
        this.d = v;
    }

    public final void add(int v, Object object0) {
        this.ensureCapacity(this.d + 1);
        Object[] arr_object = this.b;
        int v1 = this.d;
        if(v != v1) {
            G.copyInto(arr_object, arr_object, v + 1, v, v1);
        }
        arr_object[v] = object0;
        ++this.d;
    }

    public final boolean add(Object object0) {
        this.ensureCapacity(this.d + 1);
        int v = this.d;
        this.b[v] = object0;
        this.d = v + 1;
        return true;
    }

    public final boolean addAll(int v, e e0) {
        if(e0.isEmpty()) {
            return false;
        }
        this.ensureCapacity(this.d + e0.d);
        Object[] arr_object = this.b;
        int v1 = this.d;
        if(v != v1) {
            G.copyInto(arr_object, arr_object, e0.d + v, v, v1);
        }
        G.copyInto(e0.b, arr_object, v, 0, e0.d);
        this.d += e0.d;
        return true;
    }

    public final boolean addAll(int v, Collection collection0) {
        int v1 = 0;
        if(collection0.isEmpty()) {
            return false;
        }
        this.ensureCapacity(collection0.size() + this.d);
        Object[] arr_object = this.b;
        if(v != this.d) {
            G.copyInto(arr_object, arr_object, collection0.size() + v, v, this.d);
        }
        for(Object object0: collection0) {
            if(v1 < 0) {
                h0.throwIndexOverflow();
            }
            arr_object[v1 + v] = object0;
            ++v1;
        }
        this.d = collection0.size() + this.d;
        return true;
    }

    public final boolean addAll(int v, List list0) {
        if(list0.isEmpty()) {
            return false;
        }
        this.ensureCapacity(list0.size() + this.d);
        Object[] arr_object = this.b;
        if(v != this.d) {
            G.copyInto(arr_object, arr_object, list0.size() + v, v, this.d);
        }
        int v2 = list0.size();
        for(int v1 = 0; v1 < v2; ++v1) {
            arr_object[v + v1] = list0.get(v1);
        }
        this.d = list0.size() + this.d;
        return true;
    }

    public final boolean addAll(e e0) {
        return this.addAll(this.getSize(), e0);
    }

    public final boolean addAll(Collection collection0) {
        return this.addAll(this.d, collection0);
    }

    public final boolean addAll(List list0) {
        return this.addAll(this.getSize(), list0);
    }

    public final boolean addAll(Object[] arr_object) {
        if(arr_object.length == 0) {
            return false;
        }
        this.ensureCapacity(this.d + arr_object.length);
        G.copyInto$default(arr_object, this.b, this.d, 0, 0, 12, null);
        this.d += arr_object.length;
        return true;
    }

    public final boolean any(l l0) {
        int v = this.getSize();
        if(v > 0) {
            Object[] arr_object = this.getContent();
            int v1 = 0;
            while(true) {
                if(((Boolean)l0.invoke(arr_object[v1])).booleanValue()) {
                    return true;
                }
                ++v1;
                if(v1 >= v) {
                    break;
                }
            }
        }
        return false;
    }

    public final List asMutableList() {
        b b0 = this.c;
        if(b0 == null) {
            b0 = new b(this);
            this.c = b0;
        }
        return b0;
    }

    public final void clear() {
        Object[] arr_object = this.b;
        for(int v = this.getSize() - 1; -1 < v; --v) {
            arr_object[v] = null;
        }
        this.d = 0;
    }

    public final boolean contains(Object object0) {
        int v = this.getSize();
        if(v - 1 >= 0) {
            for(int v1 = 0; true; ++v1) {
                if(A.areEqual(this.getContent()[v1], object0)) {
                    return true;
                }
                if(v1 == v - 1) {
                    break;
                }
            }
        }
        return false;
    }

    public final boolean containsAll(e e0) {
        q q0 = new q(0, e0.getSize() - 1);
        int v = q0.getFirst();
        int v1 = q0.getLast();
        if(v <= v1) {
            while(true) {
                if(!this.contains(e0.getContent()[v])) {
                    return false;
                }
                if(v == v1) {
                    break;
                }
                ++v;
            }
        }
        return true;
    }

    public final boolean containsAll(Collection collection0) {
        for(Object object0: collection0) {
            if(!this.contains(object0)) {
                return false;
            }
            if(false) {
                break;
            }
        }
        return true;
    }

    public final boolean containsAll(List list0) {
        int v = list0.size();
        for(int v1 = 0; v1 < v; ++v1) {
            if(!this.contains(list0.get(v1))) {
                return false;
            }
        }
        return true;
    }

    public final boolean contentEquals(e e0) {
        if(e0.d != this.d) {
            return false;
        }
        int v = this.getSize();
        if(v - 1 >= 0) {
            for(int v1 = 0; true; ++v1) {
                if(!A.areEqual(e0.getContent()[v1], this.getContent()[v1])) {
                    return false;
                }
                if(v1 == v - 1) {
                    break;
                }
            }
        }
        return true;
    }

    public final void ensureCapacity(int v) {
        Object[] arr_object = this.b;
        if(arr_object.length < v) {
            Object[] arr_object1 = Arrays.copyOf(arr_object, Math.max(v, arr_object.length * 2));
            A.checkNotNullExpressionValue(arr_object1, "copyOf(this, newSize)");
            this.b = arr_object1;
        }
    }

    public final Object first() {
        if(this.isEmpty()) {
            throw new NoSuchElementException("MutableVector is empty.");
        }
        return this.getContent()[0];
    }

    public final Object first(l l0) {
        int v = this.getSize();
        if(v > 0) {
            Object[] arr_object = this.getContent();
            int v1 = 0;
            while(true) {
                Object object0 = arr_object[v1];
                if(((Boolean)l0.invoke(object0)).booleanValue()) {
                    return object0;
                }
                ++v1;
                if(v1 >= v) {
                    break;
                }
            }
        }
        this.throwNoSuchElementException();
        throw new KotlinNothingValueException();
    }

    // 去混淆评级： 低(20)
    public final Object firstOrNull() {
        return this.isEmpty() ? null : this.getContent()[0];
    }

    public final Object firstOrNull(l l0) {
        int v = this.getSize();
        if(v > 0) {
            Object[] arr_object = this.getContent();
            int v1 = 0;
            while(true) {
                Object object0 = arr_object[v1];
                if(((Boolean)l0.invoke(object0)).booleanValue()) {
                    return object0;
                }
                ++v1;
                if(v1 >= v) {
                    break;
                }
            }
        }
        return null;
    }

    public final Object fold(Object object0, p p0) {
        int v = this.getSize();
        if(v > 0) {
            Object[] arr_object = this.getContent();
            int v1 = 0;
            while(true) {
                object0 = p0.invoke(object0, arr_object[v1]);
                ++v1;
                if(v1 >= v) {
                    break;
                }
            }
        }
        return object0;
    }

    public final Object foldIndexed(Object object0, U7.q q0) {
        int v = this.getSize();
        if(v > 0) {
            Object[] arr_object = this.getContent();
            int v1 = 0;
            while(true) {
                object0 = q0.invoke(v1, object0, arr_object[v1]);
                ++v1;
                if(v1 >= v) {
                    break;
                }
            }
        }
        return object0;
    }

    public final Object foldRight(Object object0, p p0) {
        int v = this.getSize();
        if(v > 0) {
            int v1 = v - 1;
            Object[] arr_object = this.getContent();
            while(true) {
                object0 = p0.invoke(arr_object[v1], object0);
                --v1;
                if(v1 < 0) {
                    break;
                }
            }
        }
        return object0;
    }

    public final Object foldRightIndexed(Object object0, U7.q q0) {
        int v = this.getSize();
        if(v > 0) {
            int v1 = v - 1;
            Object[] arr_object = this.getContent();
            while(true) {
                object0 = q0.invoke(v1, arr_object[v1], object0);
                --v1;
                if(v1 < 0) {
                    break;
                }
            }
        }
        return object0;
    }

    public final void forEach(l l0) {
        int v = this.getSize();
        if(v > 0) {
            Object[] arr_object = this.getContent();
            int v1 = 0;
            while(true) {
                l0.invoke(arr_object[v1]);
                ++v1;
                if(v1 >= v) {
                    break;
                }
            }
        }
    }

    public final void forEachIndexed(p p0) {
        int v = this.getSize();
        if(v > 0) {
            Object[] arr_object = this.getContent();
            int v1 = 0;
            while(true) {
                p0.invoke(v1, arr_object[v1]);
                ++v1;
                if(v1 >= v) {
                    break;
                }
            }
        }
    }

    public final void forEachReversed(l l0) {
        int v = this.getSize();
        if(v > 0) {
            int v1 = v - 1;
            Object[] arr_object = this.getContent();
            while(true) {
                l0.invoke(arr_object[v1]);
                --v1;
                if(v1 < 0) {
                    break;
                }
            }
        }
    }

    public final void forEachReversedIndexed(p p0) {
        if(this.getSize() > 0) {
            int v = this.getSize() - 1;
            Object[] arr_object = this.getContent();
            while(true) {
                p0.invoke(v, arr_object[v]);
                --v;
                if(v < 0) {
                    break;
                }
            }
        }
    }

    public final Object get(int v) {
        return this.getContent()[v];
    }

    public final Object[] getContent() {
        return this.b;
    }

    public static void getContent$annotations() {
    }

    public final q getIndices() {
        return new q(0, this.getSize() - 1);
    }

    public final int getLastIndex() {
        return this.getSize() - 1;
    }

    public final int getSize() {
        return this.d;
    }

    public final int indexOf(Object object0) {
        int v = this.d;
        if(v > 0) {
            Object[] arr_object = this.b;
            int v1 = 0;
            while(true) {
                if(A.areEqual(object0, arr_object[v1])) {
                    return v1;
                }
                ++v1;
                if(v1 >= v) {
                    break;
                }
            }
        }
        return -1;
    }

    public final int indexOfFirst(l l0) {
        int v = this.getSize();
        if(v > 0) {
            Object[] arr_object = this.getContent();
            int v1 = 0;
            while(true) {
                if(((Boolean)l0.invoke(arr_object[v1])).booleanValue()) {
                    return v1;
                }
                ++v1;
                if(v1 >= v) {
                    break;
                }
            }
        }
        return -1;
    }

    public final int indexOfLast(l l0) {
        int v = this.getSize();
        if(v > 0) {
            int v1 = v - 1;
            Object[] arr_object = this.getContent();
            while(true) {
                if(((Boolean)l0.invoke(arr_object[v1])).booleanValue()) {
                    return v1;
                }
                --v1;
                if(v1 < 0) {
                    break;
                }
            }
        }
        return -1;
    }

    public final boolean isEmpty() {
        return this.d == 0;
    }

    public final boolean isNotEmpty() {
        return this.d != 0;
    }

    public final Object last() {
        if(this.isEmpty()) {
            throw new NoSuchElementException("MutableVector is empty.");
        }
        return this.getContent()[this.getSize() - 1];
    }

    public final Object last(l l0) {
        int v = this.getSize();
        if(v > 0) {
            int v1 = v - 1;
            Object[] arr_object = this.getContent();
            while(true) {
                Object object0 = arr_object[v1];
                if(((Boolean)l0.invoke(object0)).booleanValue()) {
                    return object0;
                }
                --v1;
                if(v1 < 0) {
                    break;
                }
            }
        }
        this.throwNoSuchElementException();
        throw new KotlinNothingValueException();
    }

    public final int lastIndexOf(Object object0) {
        int v = this.d;
        if(v > 0) {
            int v1 = v - 1;
            Object[] arr_object = this.b;
            while(true) {
                if(A.areEqual(object0, arr_object[v1])) {
                    return v1;
                }
                --v1;
                if(v1 < 0) {
                    break;
                }
            }
        }
        return -1;
    }

    // 去混淆评级： 低(20)
    public final Object lastOrNull() {
        return this.isEmpty() ? null : this.getContent()[this.getSize() - 1];
    }

    public final Object lastOrNull(l l0) {
        int v = this.getSize();
        if(v > 0) {
            int v1 = v - 1;
            Object[] arr_object = this.getContent();
            while(true) {
                Object object0 = arr_object[v1];
                if(((Boolean)l0.invoke(object0)).booleanValue()) {
                    return object0;
                }
                --v1;
                if(v1 < 0) {
                    break;
                }
            }
        }
        return null;
    }

    public final Object[] map(l l0) {
        int v = this.getSize();
        A.reifiedOperationMarker(0, "R");
        Object[] arr_object = new Object[v];
        for(int v1 = 0; v1 < v; ++v1) {
            arr_object[v1] = l0.invoke(this.getContent()[v1]);
        }
        return arr_object;
    }

    public final Object[] mapIndexed(p p0) {
        int v = this.getSize();
        A.reifiedOperationMarker(0, "R");
        Object[] arr_object = new Object[v];
        for(int v1 = 0; v1 < v; ++v1) {
            arr_object[v1] = p0.invoke(v1, this.getContent()[v1]);
        }
        return arr_object;
    }

    public final e mapIndexedNotNull(p p0) {
        int v = this.getSize();
        int v1 = 0;
        A.reifiedOperationMarker(0, "R?");
        Object[] arr_object = new Object[v];
        if(v > 0) {
            Object[] arr_object1 = this.getContent();
            int v2 = 0;
            do {
                Object object0 = p0.invoke(v1, arr_object1[v1]);
                if(object0 != null) {
                    arr_object[v2] = object0;
                    ++v2;
                }
                ++v1;
            }
            while(v1 < v);
            v1 = v2;
        }
        return new e(arr_object, v1);
    }

    public final e mapNotNull(l l0) {
        int v = this.getSize();
        int v1 = 0;
        A.reifiedOperationMarker(0, "R?");
        Object[] arr_object = new Object[v];
        if(v > 0) {
            Object[] arr_object1 = this.getContent();
            int v2 = 0;
            do {
                Object object0 = l0.invoke(arr_object1[v1]);
                if(object0 != null) {
                    arr_object[v2] = object0;
                    ++v2;
                }
                ++v1;
            }
            while(v1 < v);
            v1 = v2;
        }
        return new e(arr_object, v1);
    }

    public final void minusAssign(Object object0) {
        this.remove(object0);
    }

    public final void plusAssign(Object object0) {
        this.add(object0);
    }

    public final boolean remove(Object object0) {
        int v = this.indexOf(object0);
        if(v >= 0) {
            this.removeAt(v);
            return true;
        }
        return false;
    }

    public final boolean removeAll(e e0) {
        int v = this.d;
        int v1 = e0.getSize();
        if(v1 - 1 >= 0) {
            for(int v2 = 0; true; ++v2) {
                this.remove(e0.getContent()[v2]);
                if(v2 == v1 - 1) {
                    break;
                }
            }
        }
        return v != this.d;
    }

    public final boolean removeAll(Collection collection0) {
        if(collection0.isEmpty()) {
            return false;
        }
        int v = this.d;
        for(Object object0: collection0) {
            this.remove(object0);
        }
        return v != this.d;
    }

    public final boolean removeAll(List list0) {
        int v = this.d;
        int v1 = list0.size();
        for(int v2 = 0; v2 < v1; ++v2) {
            this.remove(list0.get(v2));
        }
        return v != this.d;
    }

    public final Object removeAt(int v) {
        Object[] arr_object = this.b;
        Object object0 = arr_object[v];
        if(v != this.getSize() - 1) {
            G.copyInto(arr_object, arr_object, v, v + 1, this.d);
        }
        int v1 = this.d - 1;
        this.d = v1;
        arr_object[v1] = null;
        return object0;
    }

    public final void removeIf(l l0) {
        int v = this.getSize();
        int v2 = 0;
        for(int v1 = 0; v1 < v; ++v1) {
            if(((Boolean)l0.invoke(this.getContent()[v1])).booleanValue()) {
                ++v2;
            }
            else if(v2 > 0) {
                this.getContent()[v1 - v2] = this.getContent()[v1];
            }
        }
        int v3 = v - v2;
        G.fill(this.getContent(), null, v3, v);
        this.setSize(v3);
    }

    public final void removeRange(int v, int v1) {
        if(v1 > v) {
            int v2 = this.d;
            if(v1 < v2) {
                G.copyInto(this.b, this.b, v, v1, v2);
            }
            int v3 = this.d - (v1 - v);
            int v4 = this.getSize();
            if(v3 <= v4 - 1) {
                for(int v5 = v3; true; ++v5) {
                    this.b[v5] = null;
                    if(v5 == v4 - 1) {
                        break;
                    }
                }
            }
            this.d = v3;
        }
    }

    public final boolean retainAll(Collection collection0) {
        int v = this.d;
        for(int v1 = this.getSize() - 1; -1 < v1; --v1) {
            if(!collection0.contains(this.getContent()[v1])) {
                this.removeAt(v1);
            }
        }
        return v != this.d;
    }

    public final boolean reversedAny(l l0) {
        int v = this.getSize();
        if(v > 0) {
            int v1 = v - 1;
            Object[] arr_object = this.getContent();
            while(true) {
                if(((Boolean)l0.invoke(arr_object[v1])).booleanValue()) {
                    return true;
                }
                --v1;
                if(v1 < 0) {
                    break;
                }
            }
        }
        return false;
    }

    public final Object set(int v, Object object0) {
        Object[] arr_object = this.b;
        Object object1 = arr_object[v];
        arr_object[v] = object0;
        return object1;
    }

    public final void setContent(Object[] arr_object) {
        this.b = arr_object;
    }

    public final void setSize(int v) {
        this.d = v;
    }

    public final void sortWith(Comparator comparator0) {
        G.sortWith(this.b, comparator0, 0, this.d);
    }

    public final int sumBy(l l0) {
        int v = this.getSize();
        int v1 = 0;
        if(v > 0) {
            Object[] arr_object = this.getContent();
            int v2 = 0;
            while(true) {
                v1 += ((Number)l0.invoke(arr_object[v2])).intValue();
                ++v2;
                if(v2 >= v) {
                    break;
                }
            }
        }
        return v1;
    }

    public final Void throwNoSuchElementException() {
        throw new NoSuchElementException("MutableVector contains no element matching the predicate.");
    }
}

