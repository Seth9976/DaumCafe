package kotlin.collections;

import U7.p;
import Z7.B;
import java.util.Collection;
import java.util.Iterator;
import java.util.NoSuchElementException;
import kotlin.jvm.internal.A;

public final class v extends o {
    public static final u Companion;
    public int b;
    public Object[] c;
    public int d;
    public static final Object[] e;

    static {
        v.Companion = new u(null);
        v.e = new Object[0];
    }

    public v() {
        super();
        this.c = v.e;
    }

    public v(int v) {
        super();
        Object[] arr_object;
        if(v == 0) {
            arr_object = v.e;
        }
        else if(v > 0) {
            arr_object = new Object[v];
        }
        else {
            throw new IllegalArgumentException("Illegal Capacity: " + v);
        }
        this.c = arr_object;
    }

    public v(Collection collection0) {
        A.checkNotNullParameter(collection0, "elements");
        super();
        Object[] arr_object = collection0.toArray(new Object[0]);
        this.c = arr_object;
        this.d = arr_object.length;
        if(arr_object.length == 0) {
            this.c = v.e;
        }
    }

    public final void a(int v, Collection collection0) {
        Iterator iterator0 = collection0.iterator();
        while(v < this.c.length && iterator0.hasNext()) {
            Object[] arr_object = this.c;
            Object object0 = iterator0.next();
            arr_object[v] = object0;
            ++v;
        }
        int v1 = this.b;
        for(int v2 = 0; v2 < v1 && iterator0.hasNext(); ++v2) {
            Object[] arr_object1 = this.c;
            Object object1 = iterator0.next();
            arr_object1[v2] = object1;
        }
        this.d = collection0.size() + this.size();
    }

    @Override  // kotlin.collections.o
    public void add(int v, Object object0) {
        g.Companion.checkPositionIndex$kotlin_stdlib(v, this.size());
        if(v == this.size()) {
            this.addLast(object0);
            return;
        }
        if(v == 0) {
            this.addFirst(object0);
            return;
        }
        this.registerModification();
        this.b(this.size() + 1);
        int v1 = this.h(this.b + v);
        if(v < this.size() + 1 >> 1) {
            int v2 = v1 == 0 ? b0.getLastIndex(this.c) : v1 - 1;
            int v3 = this.b == 0 ? b0.getLastIndex(this.c) : this.b - 1;
            int v4 = this.b;
            if(v2 >= v4) {
                Object[] arr_object = this.c;
                arr_object[v3] = arr_object[v4];
                G.copyInto(arr_object, arr_object, v4, v4 + 1, v2 + 1);
            }
            else {
                G.copyInto(this.c, this.c, v4 - 1, v4, this.c.length);
                Object[] arr_object1 = this.c;
                arr_object1[arr_object1.length - 1] = arr_object1[0];
                G.copyInto(arr_object1, arr_object1, 0, 1, v2 + 1);
            }
            this.c[v2] = object0;
            this.b = v3;
        }
        else {
            int v5 = this.h(this.size() + this.b);
            if(v1 < v5) {
                G.copyInto(this.c, this.c, v1 + 1, v1, v5);
            }
            else {
                G.copyInto(this.c, this.c, 1, 0, v5);
                Object[] arr_object2 = this.c;
                arr_object2[0] = arr_object2[arr_object2.length - 1];
                G.copyInto(arr_object2, arr_object2, v1 + 1, v1, arr_object2.length - 1);
            }
            this.c[v1] = object0;
        }
        this.d = this.size() + 1;
    }

    @Override
    public boolean add(Object object0) {
        this.addLast(object0);
        return true;
    }

    @Override
    public boolean addAll(int v, Collection collection0) {
        A.checkNotNullParameter(collection0, "elements");
        g.Companion.checkPositionIndex$kotlin_stdlib(v, this.size());
        if(collection0.isEmpty()) {
            return false;
        }
        if(v == this.size()) {
            return this.addAll(collection0);
        }
        this.registerModification();
        this.b(collection0.size() + this.size());
        int v1 = this.h(this.size() + this.b);
        int v2 = this.h(this.b + v);
        int v3 = collection0.size();
        if(v < this.size() + 1 >> 1) {
            int v4 = this.b;
            int v5 = v4 - v3;
            if(v2 < v4) {
                G.copyInto(this.c, this.c, v5, v4, this.c.length);
                if(v3 >= v2) {
                    G.copyInto(this.c, this.c, this.c.length - v3, 0, v2);
                }
                else {
                    G.copyInto(this.c, this.c, this.c.length - v3, 0, v3);
                    G.copyInto(this.c, this.c, 0, v3, v2);
                }
            }
            else if(v5 >= 0) {
                G.copyInto(this.c, this.c, v5, v4, v2);
            }
            else {
                Object[] arr_object = this.c;
                v5 += arr_object.length;
                int v6 = arr_object.length - v5;
                if(v6 >= v2 - v4) {
                    G.copyInto(arr_object, arr_object, v5, v4, v2);
                }
                else {
                    G.copyInto(arr_object, arr_object, v5, v4, v4 + v6);
                    G.copyInto(this.c, this.c, 0, this.b + v6, v2);
                }
            }
            this.b = v5;
            this.a(this.f(v2 - v3), collection0);
            return true;
        }
        int v7 = v2 + v3;
        if(v2 < v1) {
            int v8 = v3 + v1;
            Object[] arr_object1 = this.c;
            if(v8 <= arr_object1.length) {
                G.copyInto(arr_object1, arr_object1, v7, v2, v1);
            }
            else if(v7 >= arr_object1.length) {
                G.copyInto(arr_object1, arr_object1, v7 - arr_object1.length, v2, v1);
            }
            else {
                int v9 = v1 - (v8 - arr_object1.length);
                G.copyInto(arr_object1, arr_object1, 0, v9, v1);
                G.copyInto(this.c, this.c, v7, v2, v9);
            }
        }
        else {
            G.copyInto(this.c, this.c, v3, 0, v1);
            Object[] arr_object2 = this.c;
            if(v7 >= arr_object2.length) {
                G.copyInto(arr_object2, arr_object2, v7 - arr_object2.length, v2, arr_object2.length);
            }
            else {
                G.copyInto(arr_object2, arr_object2, 0, arr_object2.length - v3, arr_object2.length);
                G.copyInto(this.c, this.c, v7, v2, this.c.length - v3);
            }
        }
        this.a(v2, collection0);
        return true;
    }

    @Override
    public boolean addAll(Collection collection0) {
        A.checkNotNullParameter(collection0, "elements");
        if(collection0.isEmpty()) {
            return false;
        }
        this.registerModification();
        this.b(collection0.size() + this.size());
        this.a(this.h(this.size() + this.b), collection0);
        return true;
    }

    @Override
    public final void addFirst(Object object0) {
        this.registerModification();
        this.b(this.size() + 1);
        int v = this.b == 0 ? b0.getLastIndex(this.c) : this.b - 1;
        this.b = v;
        this.c[v] = object0;
        this.d = this.size() + 1;
    }

    @Override
    public final void addLast(Object object0) {
        this.registerModification();
        this.b(this.size() + 1);
        this.c[this.h(this.size() + this.b)] = object0;
        this.d = this.size() + 1;
    }

    public final void b(int v) {
        if(v < 0) {
            throw new IllegalStateException("Deque is too big.");
        }
        Object[] arr_object = this.c;
        if(v <= arr_object.length) {
            return;
        }
        if(arr_object == v.e) {
            this.c = new Object[B.coerceAtLeast(v, 10)];
            return;
        }
        Object[] arr_object1 = new Object[g.Companion.newCapacity$kotlin_stdlib(arr_object.length, v)];
        G.copyInto(this.c, arr_object1, 0, this.b, this.c.length);
        G.copyInto(this.c, arr_object1, this.c.length - this.b, 0, this.b);
        this.b = 0;
        this.c = arr_object1;
    }

    @Override
    public void clear() {
        if(!this.isEmpty()) {
            this.registerModification();
            int v = this.h(this.size() + this.b);
            this.g(this.b, v);
        }
        this.b = 0;
        this.d = 0;
    }

    @Override
    public boolean contains(Object object0) {
        return this.indexOf(object0) != -1;
    }

    public final int e(int v) {
        return v == b0.getLastIndex(this.c) ? 0 : v + 1;
    }

    public final int f(int v) {
        return v >= 0 ? v : v + this.c.length;
    }

    public final Object first() {
        if(this.isEmpty()) {
            throw new NoSuchElementException("ArrayDeque is empty.");
        }
        return this.c[this.b];
    }

    // 去混淆评级： 低(20)
    public final Object firstOrNull() {
        return this.isEmpty() ? null : this.c[this.b];
    }

    public final void g(int v, int v1) {
        if(v < v1) {
            G.fill(this.c, null, v, v1);
            return;
        }
        G.fill(this.c, null, v, this.c.length);
        G.fill(this.c, null, 0, v1);
    }

    @Override
    public Object get(int v) {
        g.Companion.checkElementIndex$kotlin_stdlib(v, this.size());
        return this.c[this.h(this.b + v)];
    }

    @Override  // kotlin.collections.o
    public int getSize() {
        return this.d;
    }

    public final int h(int v) {
        return v < this.c.length ? v : v - this.c.length;
    }

    @Override
    public int indexOf(Object object0) {
        int v = this.h(this.size() + this.b);
        int v1 = this.b;
        if(v1 < v) {
            while(v1 < v) {
                if(A.areEqual(object0, this.c[v1])) {
                    return v1 - this.b;
                }
                ++v1;
            }
            return -1;
        }
        if(v1 >= v) {
            while(v1 < this.c.length) {
                if(A.areEqual(object0, this.c[v1])) {
                    return v1 - this.b;
                }
                ++v1;
            }
            for(int v2 = 0; v2 < v; ++v2) {
                if(A.areEqual(object0, this.c[v2])) {
                    return v2 + this.c.length - this.b;
                }
            }
        }
        return -1;
    }

    public final void internalStructure$kotlin_stdlib(p p0) {
        int v2;
        A.checkNotNullParameter(p0, "structure");
        int v = this.h(this.size() + this.b);
        if(this.isEmpty()) {
            v2 = this.b;
        }
        else {
            int v1 = this.b;
            v2 = v1 >= v ? v1 - this.c.length : this.b;
        }
        p0.invoke(v2, this.toArray());
    }

    @Override
    public boolean isEmpty() {
        return this.size() == 0;
    }

    public final Object last() {
        if(this.isEmpty()) {
            throw new NoSuchElementException("ArrayDeque is empty.");
        }
        Object[] arr_object = this.c;
        int v = this.b;
        return arr_object[this.h(h0.getLastIndex(this) + v)];
    }

    @Override
    public int lastIndexOf(Object object0) {
        int v2;
        int v = this.h(this.size() + this.b);
        int v1 = this.b;
        if(v1 < v) {
            v2 = v - 1;
            if(v1 <= v2) {
                while(true) {
                    if(A.areEqual(object0, this.c[v2])) {
                        return v2 - this.b;
                    }
                    if(v2 == v1) {
                        break;
                    }
                    --v2;
                }
            }
        }
        else if(v1 > v) {
            for(int v3 = v - 1; -1 < v3; --v3) {
                if(A.areEqual(object0, this.c[v3])) {
                    return v3 + this.c.length - this.b;
                }
            }
            v2 = b0.getLastIndex(this.c);
            int v4 = this.b;
            if(v4 <= v2) {
                while(true) {
                    if(A.areEqual(object0, this.c[v2])) {
                        return v2 - this.b;
                    }
                    if(v2 == v4) {
                        break;
                    }
                    --v2;
                }
            }
        }
        return -1;
    }

    public final Object lastOrNull() {
        if(this.isEmpty()) {
            return null;
        }
        Object[] arr_object = this.c;
        int v = this.b;
        return arr_object[this.h(h0.getLastIndex(this) + v)];
    }

    public final void registerModification() {
        ++this.modCount;
    }

    @Override
    public boolean remove(Object object0) {
        int v = this.indexOf(object0);
        if(v == -1) {
            return false;
        }
        this.removeAt(v);
        return true;
    }

    @Override
    public boolean removeAll(Collection collection0) {
        int v3;
        A.checkNotNullParameter(collection0, "elements");
        int v = 0;
        if(!this.isEmpty() && this.c.length != 0) {
            int v1 = this.h(this.size() + this.b);
            int v2 = this.b;
            if(v2 < v1) {
                v3 = v2;
                while(v2 < v1) {
                    Object object0 = this.c[v2];
                    if(collection0.contains(object0)) {
                        v = 1;
                    }
                    else {
                        this.c[v3] = object0;
                        ++v3;
                    }
                    ++v2;
                }
                G.fill(this.c, null, v3, v1);
            }
            else {
                int v4 = 0;
                int v5 = v2;
                while(v2 < this.c.length) {
                    Object[] arr_object = this.c;
                    Object object1 = arr_object[v2];
                    arr_object[v2] = null;
                    if(collection0.contains(object1)) {
                        v4 = 1;
                    }
                    else {
                        this.c[v5] = object1;
                        ++v5;
                    }
                    ++v2;
                }
                v3 = this.h(v5);
                while(v < v1) {
                    Object[] arr_object1 = this.c;
                    Object object2 = arr_object1[v];
                    arr_object1[v] = null;
                    if(collection0.contains(object2)) {
                        v4 = 1;
                    }
                    else {
                        this.c[v3] = object2;
                        v3 = this.e(v3);
                    }
                    ++v;
                }
                v = v4;
            }
            if(v) {
                this.registerModification();
                this.d = this.f(v3 - this.b);
            }
        }
        return v != 0;
    }

    @Override  // kotlin.collections.o
    public Object removeAt(int v) {
        g.Companion.checkElementIndex$kotlin_stdlib(v, this.size());
        if(v == h0.getLastIndex(this)) {
            return this.removeLast();
        }
        if(v == 0) {
            return this.removeFirst();
        }
        this.registerModification();
        int v1 = this.h(this.b + v);
        Object object0 = this.c[v1];
        if(v < this.size() >> 1) {
            int v2 = this.b;
            if(v1 >= v2) {
                G.copyInto(this.c, this.c, v2 + 1, v2, v1);
            }
            else {
                G.copyInto(this.c, this.c, 1, 0, v1);
                Object[] arr_object = this.c;
                arr_object[0] = arr_object[arr_object.length - 1];
                G.copyInto(arr_object, arr_object, this.b + 1, this.b, arr_object.length - 1);
            }
            int v3 = this.b;
            this.c[v3] = null;
            this.b = this.e(v3);
        }
        else {
            int v4 = this.b;
            int v5 = this.h(h0.getLastIndex(this) + v4);
            if(v1 <= v5) {
                G.copyInto(this.c, this.c, v1, v1 + 1, v5 + 1);
            }
            else {
                G.copyInto(this.c, this.c, v1, v1 + 1, this.c.length);
                Object[] arr_object1 = this.c;
                arr_object1[arr_object1.length - 1] = arr_object1[0];
                G.copyInto(arr_object1, arr_object1, 0, 1, v5 + 1);
            }
            this.c[v5] = null;
        }
        this.d = this.size() - 1;
        return object0;
    }

    @Override
    public final Object removeFirst() {
        if(this.isEmpty()) {
            throw new NoSuchElementException("ArrayDeque is empty.");
        }
        this.registerModification();
        Object[] arr_object = this.c;
        int v = this.b;
        Object object0 = arr_object[v];
        arr_object[v] = null;
        this.b = this.e(v);
        this.d = this.size() - 1;
        return object0;
    }

    // 去混淆评级： 低(20)
    public final Object removeFirstOrNull() {
        return this.isEmpty() ? null : this.removeFirst();
    }

    @Override
    public final Object removeLast() {
        if(this.isEmpty()) {
            throw new NoSuchElementException("ArrayDeque is empty.");
        }
        this.registerModification();
        int v = this.b;
        int v1 = this.h(h0.getLastIndex(this) + v);
        Object[] arr_object = this.c;
        Object object0 = arr_object[v1];
        arr_object[v1] = null;
        this.d = this.size() - 1;
        return object0;
    }

    // 去混淆评级： 低(20)
    public final Object removeLastOrNull() {
        return this.isEmpty() ? null : this.removeLast();
    }

    @Override
    public final void removeRange(int v, int v1) {
        g.Companion.checkRangeIndexes$kotlin_stdlib(v, v1, this.size());
        int v2 = v1 - v;
        if(v2 == 0) {
            return;
        }
        if(v2 == this.size()) {
            this.clear();
            return;
        }
        if(v2 == 1) {
            this.removeAt(v);
            return;
        }
        this.registerModification();
        if(v < this.size() - v1) {
            int v3 = this.h(this.b + (v - 1));
            int v4 = this.h(this.b + (v1 - 1));
            while(v > 0) {
                int v5 = Math.min(v, Math.min(v3 + 1, v4 + 1));
                int v6 = v4 - v5;
                int v7 = v3 - v5;
                G.copyInto(this.c, this.c, v6 + 1, v7 + 1, v3 + 1);
                v3 = this.f(v7);
                v4 = this.f(v6);
                v -= v5;
            }
            int v8 = this.h(this.b + v2);
            this.g(this.b, v8);
            this.b = v8;
        }
        else {
            int v9 = this.h(this.b + v1);
            int v10 = this.h(this.b + v);
            int v11 = this.size();
            while(true) {
                v11 -= v1;
                if(v11 <= 0) {
                    break;
                }
                v1 = Math.min(v11, Math.min(this.c.length - v9, this.c.length - v10));
                int v12 = v9 + v1;
                G.copyInto(this.c, this.c, v10, v9, v12);
                v9 = this.h(v12);
                v10 = this.h(v10 + v1);
            }
            int v13 = this.h(this.size() + this.b);
            this.g(this.f(v13 - v2), v13);
        }
        this.d = this.size() - v2;
    }

    @Override
    public boolean retainAll(Collection collection0) {
        int v3;
        A.checkNotNullParameter(collection0, "elements");
        int v = 0;
        if(!this.isEmpty() && this.c.length != 0) {
            int v1 = this.h(this.size() + this.b);
            int v2 = this.b;
            if(v2 < v1) {
                v3 = v2;
                while(v2 < v1) {
                    Object object0 = this.c[v2];
                    if(collection0.contains(object0)) {
                        this.c[v3] = object0;
                        ++v3;
                    }
                    else {
                        v = 1;
                    }
                    ++v2;
                }
                G.fill(this.c, null, v3, v1);
            }
            else {
                int v4 = 0;
                int v5 = v2;
                while(v2 < this.c.length) {
                    Object[] arr_object = this.c;
                    Object object1 = arr_object[v2];
                    arr_object[v2] = null;
                    if(collection0.contains(object1)) {
                        this.c[v5] = object1;
                        ++v5;
                    }
                    else {
                        v4 = 1;
                    }
                    ++v2;
                }
                v3 = this.h(v5);
                while(v < v1) {
                    Object[] arr_object1 = this.c;
                    Object object2 = arr_object1[v];
                    arr_object1[v] = null;
                    if(collection0.contains(object2)) {
                        this.c[v3] = object2;
                        v3 = this.e(v3);
                    }
                    else {
                        v4 = 1;
                    }
                    ++v;
                }
                v = v4;
            }
            if(v) {
                this.registerModification();
                this.d = this.f(v3 - this.b);
            }
        }
        return v != 0;
    }

    @Override  // kotlin.collections.o
    public Object set(int v, Object object0) {
        g.Companion.checkElementIndex$kotlin_stdlib(v, this.size());
        int v1 = this.h(this.b + v);
        Object[] arr_object = this.c;
        Object object1 = arr_object[v1];
        arr_object[v1] = object0;
        return object1;
    }

    public final void testRemoveRange$kotlin_stdlib(int v, int v1) {
        this.removeRange(v, v1);
    }

    public final Object[] testToArray$kotlin_stdlib() {
        return this.toArray();
    }

    public final Object[] testToArray$kotlin_stdlib(Object[] arr_object) {
        A.checkNotNullParameter(arr_object, "array");
        return this.toArray(arr_object);
    }

    @Override
    public Object[] toArray() {
        return this.toArray(new Object[this.size()]);
    }

    @Override
    public Object[] toArray(Object[] arr_object) {
        A.checkNotNullParameter(arr_object, "array");
        if(arr_object.length < this.size()) {
            arr_object = w.arrayOfNulls(arr_object, this.size());
        }
        int v = this.h(this.size() + this.b);
        int v1 = this.b;
        if(v1 < v) {
            G.copyInto$default(this.c, arr_object, 0, v1, v, 2, null);
            return f0.terminateCollectionToArray(this.size(), arr_object);
        }
        if(!this.isEmpty()) {
            G.copyInto(this.c, arr_object, 0, this.b, this.c.length);
            G.copyInto(this.c, arr_object, this.c.length - this.b, 0, v);
        }
        return f0.terminateCollectionToArray(this.size(), arr_object);
    }
}

