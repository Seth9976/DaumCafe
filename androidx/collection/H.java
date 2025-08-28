package androidx.collection;

import A.a;
import V7.b;
import java.lang.reflect.Array;
import java.util.Collection;
import java.util.ConcurrentModificationException;
import java.util.Iterator;
import java.util.Set;
import kotlin.collections.G;
import kotlin.collections.s0;
import kotlin.jvm.internal.A;
import kotlin.jvm.internal.s;

public final class h implements b, V7.h, Collection, Set {
    public int[] b;
    public Object[] c;
    public int d;

    public h() {
        this(0, 1, null);
    }

    public h(int v) {
        super();
        this.b = a.EMPTY_INTS;
        this.c = a.EMPTY_OBJECTS;
        if(v > 0) {
            i.allocArrays(this, v);
        }
    }

    public h(int v, int v1, s s0) {
        if((v1 & 1) != 0) {
            v = 0;
        }
        this(v);
    }

    public h(h h0) {
        this(0);
        if(h0 != null) {
            this.addAll(h0);
        }
    }

    public h(Collection collection0) {
        this(0);
        if(collection0 != null) {
            this.addAll(collection0);
        }
    }

    public h(Object[] arr_object) {
        this(0);
        if(arr_object != null) {
            for(Object object0: arr_object) {
                this.add(object0);
            }
        }
    }

    @Override
    public boolean add(Object object0) {
        int v2;
        int v1;
        int v = this.get_size$collection();
        if(object0 == null) {
            v1 = i.indexOfNull(this);
            v2 = 0;
        }
        else {
            int v3 = object0.hashCode();
            v2 = v3;
            v1 = i.indexOf(this, object0, v3);
        }
        int v4 = 8;
        if(v1 < 0) {
            if(v >= this.getHashes$collection().length) {
                if(v >= 8) {
                    v4 = (v >> 1) + v;
                }
                else if(v < 4) {
                    v4 = 4;
                }
                int[] arr_v = this.getHashes$collection();
                Object[] arr_object = this.getArray$collection();
                i.allocArrays(this, v4);
                if(v != this.get_size$collection()) {
                    throw new ConcurrentModificationException();
                }
                if(this.getHashes$collection().length != 0) {
                    G.copyInto$default(arr_v, this.getHashes$collection(), 0, 0, arr_v.length, 6, null);
                    G.copyInto$default(arr_object, this.getArray$collection(), 0, 0, arr_object.length, 6, null);
                }
            }
            if(~v1 < v) {
                G.copyInto(this.getHashes$collection(), this.getHashes$collection(), -v1, ~v1, v);
                G.copyInto(this.getArray$collection(), this.getArray$collection(), -v1, ~v1, v);
            }
            if(v != this.get_size$collection() || ~v1 >= this.getHashes$collection().length) {
                throw new ConcurrentModificationException();
            }
            this.getHashes$collection()[~v1] = v2;
            this.getArray$collection()[~v1] = object0;
            this.set_size$collection(this.get_size$collection() + 1);
            return true;
        }
        return false;
    }

    public final void addAll(h h0) {
        A.checkNotNullParameter(h0, "array");
        int v = h0.get_size$collection();
        this.ensureCapacity(this.get_size$collection() + v);
        if(this.get_size$collection() != 0) {
            for(int v1 = 0; v1 < v; ++v1) {
                this.add(h0.valueAt(v1));
            }
        }
        else if(v > 0) {
            G.copyInto$default(h0.getHashes$collection(), this.getHashes$collection(), 0, 0, v, 6, null);
            G.copyInto$default(h0.getArray$collection(), this.getArray$collection(), 0, 0, v, 6, null);
            if(this.get_size$collection() != 0) {
                throw new ConcurrentModificationException();
            }
            this.set_size$collection(v);
        }
    }

    @Override
    public boolean addAll(Collection collection0) {
        A.checkNotNullParameter(collection0, "elements");
        this.ensureCapacity(collection0.size() + this.get_size$collection());
        boolean z = false;
        for(Object object0: collection0) {
            z |= this.add(object0);
        }
        return z;
    }

    @Override
    public void clear() {
        if(this.get_size$collection() != 0) {
            this.setHashes$collection(a.EMPTY_INTS);
            this.setArray$collection(a.EMPTY_OBJECTS);
            this.set_size$collection(0);
        }
        if(this.get_size$collection() != 0) {
            throw new ConcurrentModificationException();
        }
    }

    @Override
    public boolean contains(Object object0) {
        return this.indexOf(object0) >= 0;
    }

    @Override
    public boolean containsAll(Collection collection0) {
        A.checkNotNullParameter(collection0, "elements");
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

    public final void ensureCapacity(int v) {
        int v1 = this.get_size$collection();
        if(this.getHashes$collection().length < v) {
            int[] arr_v = this.getHashes$collection();
            Object[] arr_object = this.getArray$collection();
            i.allocArrays(this, v);
            if(this.get_size$collection() > 0) {
                G.copyInto$default(arr_v, this.getHashes$collection(), 0, 0, this.get_size$collection(), 6, null);
                G.copyInto$default(arr_object, this.getArray$collection(), 0, 0, this.get_size$collection(), 6, null);
            }
        }
        if(this.get_size$collection() != v1) {
            throw new ConcurrentModificationException();
        }
    }

    @Override
    public boolean equals(Object object0) {
        if(this == object0) {
            return true;
        }
        if(object0 instanceof Set && this.size() == ((Set)object0).size()) {
            try {
                int v = this.get_size$collection();
                for(int v1 = 0; v1 < v; ++v1) {
                    if(!((Set)object0).contains(this.valueAt(v1))) {
                        return false;
                    }
                }
                return true;
            }
            catch(NullPointerException | ClassCastException unused_ex) {
            }
        }
        return false;
    }

    public final Object[] getArray$collection() {
        return this.c;
    }

    public final int[] getHashes$collection() {
        return this.b;
    }

    public int getSize() {
        return this.d;
    }

    public final int get_size$collection() {
        return this.d;
    }

    @Override
    public int hashCode() {
        int[] arr_v = this.getHashes$collection();
        int v = this.get_size$collection();
        int v2 = 0;
        for(int v1 = 0; v1 < v; ++v1) {
            v2 += arr_v[v1];
        }
        return v2;
    }

    public final int indexOf(Object object0) {
        return object0 == null ? i.indexOfNull(this) : i.indexOf(this, object0, object0.hashCode());
    }

    @Override
    public boolean isEmpty() {
        return this.get_size$collection() <= 0;
    }

    @Override
    public Iterator iterator() {
        return new g(this);
    }

    @Override
    public boolean remove(Object object0) {
        int v = this.indexOf(object0);
        if(v >= 0) {
            this.removeAt(v);
            return true;
        }
        return false;
    }

    public final boolean removeAll(h h0) {
        A.checkNotNullParameter(h0, "array");
        int v = h0.get_size$collection();
        int v1 = this.get_size$collection();
        for(int v2 = 0; v2 < v; ++v2) {
            this.remove(h0.valueAt(v2));
        }
        return v1 != this.get_size$collection();
    }

    @Override
    public boolean removeAll(Collection collection0) {
        A.checkNotNullParameter(collection0, "elements");
        boolean z = false;
        for(Object object0: collection0) {
            z |= this.remove(object0);
        }
        return z;
    }

    public final Object removeAt(int v) {
        int v1 = 8;
        int v2 = this.get_size$collection();
        Object object0 = this.getArray$collection()[v];
        if(v2 <= 1) {
            this.clear();
            return object0;
        }
        if(this.getHashes$collection().length <= 8 || this.get_size$collection() >= this.getHashes$collection().length / 3) {
            if(v < v2 - 1) {
                G.copyInto(this.getHashes$collection(), this.getHashes$collection(), v, v + 1, v2);
                G.copyInto(this.getArray$collection(), this.getArray$collection(), v, v + 1, v2);
            }
            this.getArray$collection()[v2 - 1] = null;
        }
        else {
            if(this.get_size$collection() > 8) {
                v1 = this.get_size$collection() + (this.get_size$collection() >> 1);
            }
            int[] arr_v = this.getHashes$collection();
            Object[] arr_object = this.getArray$collection();
            i.allocArrays(this, v1);
            if(v > 0) {
                G.copyInto$default(arr_v, this.getHashes$collection(), 0, 0, v, 6, null);
                G.copyInto$default(arr_object, this.getArray$collection(), 0, 0, v, 6, null);
            }
            if(v < v2 - 1) {
                G.copyInto(arr_v, this.getHashes$collection(), v, v + 1, v2);
                G.copyInto(arr_object, this.getArray$collection(), v, v + 1, v2);
            }
        }
        if(v2 != this.get_size$collection()) {
            throw new ConcurrentModificationException();
        }
        this.set_size$collection(v2 - 1);
        return object0;
    }

    @Override
    public boolean retainAll(Collection collection0) {
        A.checkNotNullParameter(collection0, "elements");
        int v = this.get_size$collection() - 1;
        boolean z = false;
        while(-1 < v) {
            if(!s0.contains(collection0, this.getArray$collection()[v])) {
                this.removeAt(v);
                z = true;
            }
            --v;
        }
        return z;
    }

    public final void setArray$collection(Object[] arr_object) {
        A.checkNotNullParameter(arr_object, "<set-?>");
        this.c = arr_object;
    }

    public final void setHashes$collection(int[] arr_v) {
        A.checkNotNullParameter(arr_v, "<set-?>");
        this.b = arr_v;
    }

    public final void set_size$collection(int v) {
        this.d = v;
    }

    @Override
    public final int size() {
        return this.getSize();
    }

    @Override
    public final Object[] toArray() {
        return G.copyOfRange(this.c, 0, this.d);
    }

    @Override
    public final Object[] toArray(Object[] arr_object) {
        A.checkNotNullParameter(arr_object, "array");
        int v = this.d;
        if(arr_object.length < v) {
            arr_object = (Object[])Array.newInstance(arr_object.getClass().getComponentType(), v);
        }
        else if(arr_object.length > v) {
            arr_object[v] = null;
        }
        G.copyInto(this.c, arr_object, 0, 0, this.d);
        A.checkNotNullExpressionValue(arr_object, "result");
        return arr_object;
    }

    @Override
    public String toString() {
        if(this.isEmpty()) {
            return "{}";
        }
        StringBuilder stringBuilder0 = new StringBuilder(this.get_size$collection() * 14);
        stringBuilder0.append('{');
        int v = this.get_size$collection();
        for(int v1 = 0; v1 < v; ++v1) {
            if(v1 > 0) {
                stringBuilder0.append(", ");
            }
            Object object0 = this.valueAt(v1);
            if(object0 == this) {
                stringBuilder0.append("(this Set)");
            }
            else {
                stringBuilder0.append(object0);
            }
        }
        stringBuilder0.append('}');
        String s = stringBuilder0.toString();
        A.checkNotNullExpressionValue(s, "StringBuilder(capacity).…builderAction).toString()");
        return s;
    }

    public final Object valueAt(int v) {
        return this.getArray$collection()[v];
    }
}

