package e0;

import java.util.Arrays;
import java.util.ConcurrentModificationException;
import java.util.Map;
import kotlin.collections.G;
import kotlin.jvm.internal.A;
import kotlin.jvm.internal.s;

public final class c {
    public static final int $stable = 8;
    public int[] a;
    public Object[] b;
    public int c;

    public c() {
        this(0, 1, null);
    }

    public c(int v) {
        super();
        if(v == 0) {
            this.a = a.EMPTY_INTS;
            this.b = a.EMPTY_OBJECTS;
        }
        else {
            this.a = new int[v];
            this.b = new Object[v << 1];
        }
        this.c = 0;
    }

    public c(int v, int v1, s s0) {
        if((v1 & 1) != 0) {
            v = 0;
        }
        this(v);
    }

    public c(c c0) {
        this(0, 1, null);
        if(c0 != null) {
            this.putAll(c0);
        }
    }

    public final int a(int v, Object object0) {
        int v1 = this.c;
        if(v1 == 0) {
            return -1;
        }
        int v2 = a.binarySearchInternal(this.a, v1, v);
        if(v2 < 0) {
            return v2;
        }
        if(A.areEqual(object0, this.b[v2 << 1])) {
            return v2;
        }
        int v3;
        for(v3 = v2 + 1; v3 < v1 && this.a[v3] == v; ++v3) {
            if(A.areEqual(object0, this.b[v3 << 1])) {
                return v3;
            }
        }
        for(int v4 = v2 - 1; v4 >= 0 && this.a[v4] == v; --v4) {
            if(A.areEqual(object0, this.b[v4 << 1])) {
                return v4;
            }
        }
        return ~v3;
    }

    public final int b() {
        int v = this.c;
        if(v == 0) {
            return -1;
        }
        int v1 = a.binarySearchInternal(this.a, v, 0);
        if(v1 < 0) {
            return v1;
        }
        if(this.b[v1 << 1] == null) {
            return v1;
        }
        int v2;
        for(v2 = v1 + 1; v2 < v && this.a[v2] == 0; ++v2) {
            if(this.b[v2 << 1] == null) {
                return v2;
            }
        }
        for(int v3 = v1 - 1; v3 >= 0 && this.a[v3] == 0; --v3) {
            if(this.b[v3 << 1] == null) {
                return v3;
            }
        }
        return ~v2;
    }

    public final void clear() {
        if(this.c > 0) {
            this.a = a.EMPTY_INTS;
            this.b = a.EMPTY_OBJECTS;
            this.c = 0;
        }
        if(this.c > 0) {
            throw new ConcurrentModificationException();
        }
    }

    public final boolean containsKey(Object object0) {
        return this.indexOfKey(object0) >= 0;
    }

    public final boolean containsValue(Object object0) {
        return this.indexOfValue$ui_text_release(object0) >= 0;
    }

    public final void ensureCapacity(int v) {
        int v1 = this.c;
        int[] arr_v = this.a;
        if(arr_v.length < v) {
            int[] arr_v1 = Arrays.copyOf(arr_v, v);
            A.checkNotNullExpressionValue(arr_v1, "copyOf(this, newSize)");
            this.a = arr_v1;
            Object[] arr_object = Arrays.copyOf(this.b, v << 1);
            A.checkNotNullExpressionValue(arr_object, "copyOf(this, newSize)");
            this.b = arr_object;
        }
        if(this.c != v1) {
            throw new ConcurrentModificationException();
        }
    }

    @Override
    public boolean equals(Object object0) {
        if(this == object0) {
            return true;
        }
        try {
            if(object0 instanceof c) {
                int v = this.c;
                if(v != ((c)object0).c) {
                    return false;
                }
                for(int v1 = 0; v1 < v; ++v1) {
                    Object object1 = this.keyAt(v1);
                    Object object2 = this.valueAt(v1);
                    Object object3 = ((c)object0).get(object1);
                    if(object2 == null) {
                        if(object3 != null || !((c)object0).containsKey(object1)) {
                            return false;
                        }
                    }
                    else if(!A.areEqual(object2, object3)) {
                        return false;
                    }
                }
                return true;
            }
            if(!(object0 instanceof Map) || this.c != ((Map)object0).size()) {
                return false;
            }
            int v2 = this.c;
            for(int v3 = 0; v3 < v2; ++v3) {
                Object object4 = this.keyAt(v3);
                Object object5 = this.valueAt(v3);
                Object object6 = ((Map)object0).get(object4);
                if(object5 == null) {
                    if(object6 != null || !((Map)object0).containsKey(object4)) {
                        return false;
                    }
                }
                else if(!A.areEqual(object5, object6)) {
                    return false;
                }
            }
            return true;
        }
        catch(NullPointerException | ClassCastException unused_ex) {
        }
        return false;
    }

    public final Object get(Object object0) {
        int v = this.indexOfKey(object0);
        return v < 0 ? null : this.b[(v << 1) + 1];
    }

    public final Object getOrDefault(Object object0, Object object1) {
        int v = this.indexOfKey(object0);
        return v < 0 ? object1 : this.b[(v << 1) + 1];
    }

    @Override
    public int hashCode() {
        int[] arr_v = this.a;
        Object[] arr_object = this.b;
        int v = this.c;
        int v2 = 0;
        int v3 = 0;
        for(int v1 = 1; v2 < v; v1 += 2) {
            Object object0 = arr_object[v1];
            v3 += (object0 == null ? 0 : object0.hashCode()) ^ arr_v[v2];
            ++v2;
        }
        return v3;
    }

    public final int indexOfKey(Object object0) {
        return object0 == null ? this.b() : this.a(object0.hashCode(), object0);
    }

    public final int indexOfValue$ui_text_release(Object object0) {
        int v = this.c << 1;
        Object[] arr_object = this.b;
        if(object0 == null) {
            for(int v1 = 1; v1 < v; v1 += 2) {
                if(arr_object[v1] == null) {
                    return v1 >> 1;
                }
            }
            return -1;
        }
        for(int v2 = 1; v2 < v; v2 += 2) {
            if(A.areEqual(object0, arr_object[v2])) {
                return v2 >> 1;
            }
        }
        return -1;
    }

    public final boolean isEmpty() {
        return this.c <= 0;
    }

    public final Object keyAt(int v) {
        return this.b[v << 1];
    }

    public final Object put(Object object0, Object object1) {
        int v2;
        int v1;
        int v = this.c;
        if(object0 == null) {
            v1 = this.b();
            v2 = 0;
        }
        else {
            v2 = object0.hashCode();
            v1 = this.a(v2, object0);
        }
        if(v1 >= 0) {
            int v3 = (v1 << 1) + 1;
            Object[] arr_object = this.b;
            Object object2 = arr_object[v3];
            arr_object[v3] = object1;
            return object2;
        }
        int v4 = 8;
        int[] arr_v = this.a;
        if(v >= arr_v.length) {
            if(v >= 8) {
                v4 = (v >> 1) + v;
            }
            else if(v < 4) {
                v4 = 4;
            }
            int[] arr_v1 = Arrays.copyOf(arr_v, v4);
            A.checkNotNullExpressionValue(arr_v1, "copyOf(this, newSize)");
            this.a = arr_v1;
            Object[] arr_object1 = Arrays.copyOf(this.b, v4 << 1);
            A.checkNotNullExpressionValue(arr_object1, "copyOf(this, newSize)");
            this.b = arr_object1;
            if(v != this.c) {
                throw new ConcurrentModificationException();
            }
        }
        if(~v1 < v) {
            G.copyInto(this.a, this.a, -v1, ~v1, v);
            G.copyInto(this.b, this.b, -v1 << 1, ~v1 << 1, this.c << 1);
        }
        int v5 = this.c;
        if(v == v5) {
            int[] arr_v2 = this.a;
            if(~v1 < arr_v2.length) {
                arr_v2[~v1] = v2;
                Object[] arr_object2 = this.b;
                arr_object2[~v1 << 1] = object0;
                arr_object2[(~v1 << 1) + 1] = object1;
                this.c = v5 + 1;
                return null;
            }
        }
        throw new ConcurrentModificationException();
    }

    public final void putAll(c c0) {
        int v = c0.c;
        this.ensureCapacity(this.c + v);
        if(this.c != 0) {
            for(int v1 = 0; v1 < v; ++v1) {
                this.put(c0.keyAt(v1), c0.valueAt(v1));
            }
        }
        else if(v > 0) {
            G.copyInto(c0.a, this.a, 0, 0, v);
            G.copyInto(c0.b, this.b, 0, 0, v << 1);
            this.c = v;
        }
    }

    public final Object putIfAbsent(Object object0, Object object1) {
        Object object2 = this.get(object0);
        return object2 == null ? this.put(object0, object1) : object2;
    }

    public final Object remove(Object object0) {
        int v = this.indexOfKey(object0);
        return v < 0 ? null : this.removeAt(v);
    }

    public final boolean remove(Object object0, Object object1) {
        int v = this.indexOfKey(object0);
        if(v >= 0 && A.areEqual(object1, this.valueAt(v))) {
            this.removeAt(v);
            return true;
        }
        return false;
    }

    public final Object removeAt(int v) {
        Object[] arr_object = this.b;
        Object object0 = arr_object[(v << 1) + 1];
        int v1 = this.c;
        if(v1 <= 1) {
            this.clear();
            return object0;
        }
        int[] arr_v = this.a;
        int v2 = 8;
        if(arr_v.length <= 8 || v1 >= arr_v.length / 3) {
            if(v < v1 - 1) {
                G.copyInto(arr_v, arr_v, v, v + 1, v1);
                G.copyInto(this.b, this.b, v << 1, v + 1 << 1, v1 << 1);
            }
            Object[] arr_object1 = this.b;
            int v3 = v1 - 1 << 1;
            arr_object1[v3] = null;
            arr_object1[v3 + 1] = null;
        }
        else {
            if(v1 > 8) {
                v2 = v1 + (v1 >> 1);
            }
            int[] arr_v1 = new int[v2];
            this.a = arr_v1;
            this.b = new Object[v2 << 1];
            if(v > 0) {
                G.copyInto(arr_v, arr_v1, 0, 0, v);
                G.copyInto(arr_object, this.b, 0, 0, v << 1);
            }
            if(v < v1 - 1) {
                G.copyInto(arr_v, this.a, v, v + 1, v1);
                G.copyInto(arr_object, this.b, v << 1, v + 1 << 1, v1 << 1);
            }
        }
        if(v1 != this.c) {
            throw new ConcurrentModificationException();
        }
        this.c = v1 - 1;
        return object0;
    }

    public final Object replace(Object object0, Object object1) {
        int v = this.indexOfKey(object0);
        return v < 0 ? null : this.setValueAt(v, object1);
    }

    public final boolean replace(Object object0, Object object1, Object object2) {
        int v = this.indexOfKey(object0);
        if(v >= 0 && this.valueAt(v) == object1) {
            this.setValueAt(v, object2);
            return true;
        }
        return false;
    }

    public final Object setValueAt(int v, Object object0) {
        int v1 = (v << 1) + 1;
        Object[] arr_object = this.b;
        Object object1 = arr_object[v1];
        arr_object[v1] = object0;
        return object1;
    }

    public final int size() {
        return this.c;
    }

    public static void size$annotations() {
    }

    @Override
    public String toString() {
        if(this.isEmpty()) {
            return "{}";
        }
        StringBuilder stringBuilder0 = new StringBuilder(this.c * 28);
        stringBuilder0.append('{');
        int v = this.c;
        for(int v1 = 0; v1 < v; ++v1) {
            if(v1 > 0) {
                stringBuilder0.append(", ");
            }
            Object object0 = this.keyAt(v1);
            if(object0 == this) {
                stringBuilder0.append("(this Map)");
            }
            else {
                stringBuilder0.append(object0);
            }
            stringBuilder0.append('=');
            Object object1 = this.valueAt(v1);
            if(object1 == this) {
                stringBuilder0.append("(this Map)");
            }
            else {
                stringBuilder0.append(object1);
            }
        }
        stringBuilder0.append('}');
        return stringBuilder0.toString();
    }

    public final Object valueAt(int v) {
        return this.b[(v << 1) + 1];
    }
}

