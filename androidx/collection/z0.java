package androidx.collection;

import A.a;
import A.d;
import java.util.Arrays;
import java.util.ConcurrentModificationException;
import java.util.Map;
import kotlin.collections.G;
import kotlin.jvm.internal.A;
import kotlin.jvm.internal.s;

public class z0 {
    public int[] b;
    public Object[] c;
    public int d;

    public z0() {
        this(0, 1, null);
    }

    public z0(int v) {
        super();
        this.b = v == 0 ? a.EMPTY_INTS : new int[v];
        this.c = v == 0 ? a.EMPTY_OBJECTS : new Object[v << 1];
    }

    public z0(int v, int v1, s s0) {
        if((v1 & 1) != 0) {
            v = 0;
        }
        this(v);
    }

    public z0(z0 z00) {
        this(0, 1, null);
        if(z00 != null) {
            this.putAll(z00);
        }
    }

    public final int __restricted$indexOfValue(Object object0) {
        int v = this.d * 2;
        Object[] arr_object = this.c;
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

    public final int a(int v, Object object0) {
        int v1 = this.d;
        if(v1 == 0) {
            return -1;
        }
        int v2 = a.binarySearch(this.b, v1, v);
        if(v2 < 0) {
            return v2;
        }
        if(A.areEqual(object0, this.c[v2 << 1])) {
            return v2;
        }
        int v3;
        for(v3 = v2 + 1; v3 < v1 && this.b[v3] == v; ++v3) {
            if(A.areEqual(object0, this.c[v3 << 1])) {
                return v3;
            }
        }
        for(int v4 = v2 - 1; v4 >= 0 && this.b[v4] == v; --v4) {
            if(A.areEqual(object0, this.c[v4 << 1])) {
                return v4;
            }
        }
        return ~v3;
    }

    public final int b() {
        int v = this.d;
        if(v == 0) {
            return -1;
        }
        int v1 = a.binarySearch(this.b, v, 0);
        if(v1 < 0) {
            return v1;
        }
        if(this.c[v1 << 1] == null) {
            return v1;
        }
        int v2;
        for(v2 = v1 + 1; v2 < v && this.b[v2] == 0; ++v2) {
            if(this.c[v2 << 1] == null) {
                return v2;
            }
        }
        for(int v3 = v1 - 1; v3 >= 0 && this.b[v3] == 0; --v3) {
            if(this.c[v3 << 1] == null) {
                return v3;
            }
        }
        return ~v2;
    }

    public void clear() {
        if(this.d > 0) {
            this.b = a.EMPTY_INTS;
            this.c = a.EMPTY_OBJECTS;
            this.d = 0;
        }
        if(this.d > 0) {
            throw new ConcurrentModificationException();
        }
    }

    public boolean containsKey(Object object0) {
        return this.indexOfKey(object0) >= 0;
    }

    public boolean containsValue(Object object0) {
        return this.__restricted$indexOfValue(object0) >= 0;
    }

    public void ensureCapacity(int v) {
        int v1 = this.d;
        int[] arr_v = this.b;
        if(arr_v.length < v) {
            int[] arr_v1 = Arrays.copyOf(arr_v, v);
            A.checkNotNullExpressionValue(arr_v1, "copyOf(this, newSize)");
            this.b = arr_v1;
            Object[] arr_object = Arrays.copyOf(this.c, v * 2);
            A.checkNotNullExpressionValue(arr_object, "copyOf(this, newSize)");
            this.c = arr_object;
        }
        if(this.d != v1) {
            throw new ConcurrentModificationException();
        }
    }

    @Override
    public boolean equals(Object object0) {
        if(this == object0) {
            return true;
        }
        try {
            if(object0 instanceof z0) {
                if(this.size() != ((z0)object0).size()) {
                    return false;
                }
                int v = this.d;
                for(int v1 = 0; v1 < v; ++v1) {
                    Object object1 = this.keyAt(v1);
                    Object object2 = this.valueAt(v1);
                    Object object3 = ((z0)object0).get(object1);
                    if(object2 == null) {
                        if(object3 != null || !((z0)object0).containsKey(object1)) {
                            return false;
                        }
                    }
                    else if(!A.areEqual(object2, object3)) {
                        return false;
                    }
                }
                return true;
            }
            if(!(object0 instanceof Map) || this.size() != ((Map)object0).size()) {
                return false;
            }
            int v2 = this.d;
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

    public Object get(Object object0) {
        int v = this.indexOfKey(object0);
        return v < 0 ? null : this.c[(v << 1) + 1];
    }

    public Object getOrDefault(Object object0, Object object1) {
        int v = this.indexOfKey(object0);
        return v < 0 ? object1 : this.c[(v << 1) + 1];
    }

    @Override
    public int hashCode() {
        int[] arr_v = this.b;
        Object[] arr_object = this.c;
        int v = this.d;
        int v2 = 0;
        int v3 = 0;
        for(int v1 = 1; v2 < v; v1 += 2) {
            Object object0 = arr_object[v1];
            v3 += (object0 == null ? 0 : object0.hashCode()) ^ arr_v[v2];
            ++v2;
        }
        return v3;
    }

    public int indexOfKey(Object object0) {
        return object0 == null ? this.b() : this.a(object0.hashCode(), object0);
    }

    public boolean isEmpty() {
        return this.d <= 0;
    }

    public Object keyAt(int v) {
        if(v < 0 || v >= this.d) {
            d.throwIllegalArgumentException(("Expected index to be within 0..size()-1, but was " + v));
        }
        return this.c[v << 1];
    }

    public Object put(Object object0, Object object1) {
        int v = this.d;
        int v1 = object0 == null ? 0 : object0.hashCode();
        int v2 = object0 == null ? this.b() : this.a(v1, object0);
        if(v2 >= 0) {
            int v3 = (v2 << 1) + 1;
            Object[] arr_object = this.c;
            Object object2 = arr_object[v3];
            arr_object[v3] = object1;
            return object2;
        }
        int v4 = 8;
        int[] arr_v = this.b;
        if(v >= arr_v.length) {
            if(v >= 8) {
                v4 = (v >> 1) + v;
            }
            else if(v < 4) {
                v4 = 4;
            }
            int[] arr_v1 = Arrays.copyOf(arr_v, v4);
            A.checkNotNullExpressionValue(arr_v1, "copyOf(this, newSize)");
            this.b = arr_v1;
            Object[] arr_object1 = Arrays.copyOf(this.c, v4 << 1);
            A.checkNotNullExpressionValue(arr_object1, "copyOf(this, newSize)");
            this.c = arr_object1;
            if(v != this.d) {
                throw new ConcurrentModificationException();
            }
        }
        if(~v2 < v) {
            G.copyInto(this.b, this.b, -v2, ~v2, v);
            G.copyInto(this.c, this.c, -v2 << 1, ~v2 << 1, this.d << 1);
        }
        int v5 = this.d;
        if(v == v5) {
            int[] arr_v2 = this.b;
            if(~v2 < arr_v2.length) {
                arr_v2[~v2] = v1;
                Object[] arr_object2 = this.c;
                arr_object2[~v2 << 1] = object0;
                arr_object2[(~v2 << 1) + 1] = object1;
                this.d = v5 + 1;
                return null;
            }
        }
        throw new ConcurrentModificationException();
    }

    public void putAll(z0 z00) {
        A.checkNotNullParameter(z00, "map");
        int v = z00.d;
        this.ensureCapacity(this.d + v);
        if(this.d != 0) {
            for(int v1 = 0; v1 < v; ++v1) {
                this.put(z00.keyAt(v1), z00.valueAt(v1));
            }
        }
        else if(v > 0) {
            G.copyInto(z00.b, this.b, 0, 0, v);
            G.copyInto(z00.c, this.c, 0, 0, v << 1);
            this.d = v;
        }
    }

    public Object putIfAbsent(Object object0, Object object1) {
        Object object2 = this.get(object0);
        return object2 == null ? this.put(object0, object1) : object2;
    }

    public Object remove(Object object0) {
        int v = this.indexOfKey(object0);
        return v < 0 ? null : this.removeAt(v);
    }

    public boolean remove(Object object0, Object object1) {
        int v = this.indexOfKey(object0);
        if(v >= 0 && A.areEqual(object1, this.valueAt(v))) {
            this.removeAt(v);
            return true;
        }
        return false;
    }

    public Object removeAt(int v) {
        if(v < 0 || v >= this.d) {
            d.throwIllegalArgumentException(("Expected index to be within 0..size()-1, but was " + v));
        }
        Object[] arr_object = this.c;
        Object object0 = arr_object[(v << 1) + 1];
        int v1 = this.d;
        if(v1 <= 1) {
            this.clear();
            return object0;
        }
        int[] arr_v = this.b;
        int v2 = 8;
        if(arr_v.length <= 8 || v1 >= arr_v.length / 3) {
            if(v < v1 - 1) {
                G.copyInto(arr_v, arr_v, v, v + 1, v1);
                G.copyInto(this.c, this.c, v << 1, v + 1 << 1, v1 << 1);
            }
            Object[] arr_object2 = this.c;
            int v3 = v1 - 1 << 1;
            arr_object2[v3] = null;
            arr_object2[v3 + 1] = null;
        }
        else {
            if(v1 > 8) {
                v2 = v1 + (v1 >> 1);
            }
            int[] arr_v1 = Arrays.copyOf(arr_v, v2);
            A.checkNotNullExpressionValue(arr_v1, "copyOf(this, newSize)");
            this.b = arr_v1;
            Object[] arr_object1 = Arrays.copyOf(this.c, v2 << 1);
            A.checkNotNullExpressionValue(arr_object1, "copyOf(this, newSize)");
            this.c = arr_object1;
            if(v1 != this.d) {
                throw new ConcurrentModificationException();
            }
            if(v > 0) {
                G.copyInto(arr_v, this.b, 0, 0, v);
                G.copyInto(arr_object, this.c, 0, 0, v << 1);
            }
            if(v < v1 - 1) {
                G.copyInto(arr_v, this.b, v, v + 1, v1);
                G.copyInto(arr_object, this.c, v << 1, v + 1 << 1, v1 << 1);
            }
        }
        if(v1 != this.d) {
            throw new ConcurrentModificationException();
        }
        this.d = v1 - 1;
        return object0;
    }

    public Object replace(Object object0, Object object1) {
        int v = this.indexOfKey(object0);
        return v < 0 ? null : this.setValueAt(v, object1);
    }

    public boolean replace(Object object0, Object object1, Object object2) {
        int v = this.indexOfKey(object0);
        if(v >= 0 && A.areEqual(object1, this.valueAt(v))) {
            this.setValueAt(v, object2);
            return true;
        }
        return false;
    }

    public Object setValueAt(int v, Object object0) {
        if(v < 0 || v >= this.d) {
            d.throwIllegalArgumentException(("Expected index to be within 0..size()-1, but was " + v));
        }
        int v1 = (v << 1) + 1;
        Object[] arr_object = this.c;
        Object object1 = arr_object[v1];
        arr_object[v1] = object0;
        return object1;
    }

    public int size() {
        return this.d;
    }

    @Override
    public String toString() {
        if(this.isEmpty()) {
            return "{}";
        }
        StringBuilder stringBuilder0 = new StringBuilder(this.d * 28);
        stringBuilder0.append('{');
        int v = this.d;
        for(int v1 = 0; v1 < v; ++v1) {
            if(v1 > 0) {
                stringBuilder0.append(", ");
            }
            Object object0 = this.keyAt(v1);
            if(object0 == stringBuilder0) {
                stringBuilder0.append("(this Map)");
            }
            else {
                stringBuilder0.append(object0);
            }
            stringBuilder0.append('=');
            Object object1 = this.valueAt(v1);
            if(object1 == stringBuilder0) {
                stringBuilder0.append("(this Map)");
            }
            else {
                stringBuilder0.append(object1);
            }
        }
        stringBuilder0.append('}');
        String s = stringBuilder0.toString();
        A.checkNotNullExpressionValue(s, "StringBuilder(capacity).…builderAction).toString()");
        return s;
    }

    public Object valueAt(int v) {
        if(v < 0 || v >= this.d) {
            d.throwIllegalArgumentException(("Expected index to be within 0..size()-1, but was " + v));
        }
        return this.c[(v << 1) + 1];
    }
}

