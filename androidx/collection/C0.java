package androidx.collection;

import B.e;
import U7.l;
import Z7.B;
import Z7.q;
import java.util.Arrays;
import java.util.Collection;
import java.util.List;
import kotlin.collections.G;
import kotlin.collections.b0;
import kotlin.collections.h0;
import kotlin.collections.s0;
import kotlin.jvm.internal.A;
import kotlin.jvm.internal.s;
import kotlin.sequences.SequencesKt___SequencesKt;
import kotlin.sequences.t;
import net.daum.android.cafe.widget.errorlayout.d;

public final class c0 extends ObjectList {
    public a0 a;

    public c0() {
        this(0, 1, null);
    }

    public c0(int v) {
        super(v, null);
    }

    public c0(int v, int v1, s s0) {
        if((v1 & 1) != 0) {
            v = 16;
        }
        this(v);
    }

    public final void add(int v, Object object0) {
        if(v >= 0) {
            int v1 = this._size;
            if(v <= v1) {
                this.ensureCapacity(v1 + 1);
                Object[] arr_object = this.content;
                int v2 = this._size;
                if(v != v2) {
                    G.copyInto(arr_object, arr_object, v + 1, v, v2);
                }
                arr_object[v] = object0;
                ++this._size;
                return;
            }
        }
        StringBuilder stringBuilder0 = d.f(v, "Index ", " must be in 0..");
        stringBuilder0.append(this._size);
        throw new IndexOutOfBoundsException(stringBuilder0.toString());
    }

    public final boolean add(Object object0) {
        this.ensureCapacity(this._size + 1);
        int v = this._size;
        this.content[v] = object0;
        this._size = v + 1;
        return true;
    }

    public final boolean addAll(int v, ObjectList objectList0) {
        A.checkNotNullParameter(objectList0, "elements");
        if(v >= 0 && v <= this._size) {
            if(objectList0.isEmpty()) {
                return false;
            }
            this.ensureCapacity(this._size + objectList0._size);
            Object[] arr_object = this.content;
            int v1 = this._size;
            if(v != v1) {
                G.copyInto(arr_object, arr_object, objectList0._size + v, v, v1);
            }
            G.copyInto(objectList0.content, arr_object, v, 0, objectList0._size);
            this._size += objectList0._size;
            return true;
        }
        StringBuilder stringBuilder0 = d.f(v, "Index ", " must be in 0..");
        stringBuilder0.append(this._size);
        throw new IndexOutOfBoundsException(stringBuilder0.toString());
    }

    public final boolean addAll(int v, Collection collection0) {
        int v1 = 0;
        A.checkNotNullParameter(collection0, "elements");
        if(v >= 0 && v <= this._size) {
            if(collection0.isEmpty()) {
                return false;
            }
            this.ensureCapacity(collection0.size() + this._size);
            Object[] arr_object = this.content;
            if(v != this._size) {
                G.copyInto(arr_object, arr_object, collection0.size() + v, v, this._size);
            }
            for(Object object0: collection0) {
                if(v1 < 0) {
                    h0.throwIndexOverflow();
                }
                arr_object[v1 + v] = object0;
                ++v1;
            }
            this._size = collection0.size() + this._size;
            return true;
        }
        StringBuilder stringBuilder0 = d.f(v, "Index ", " must be in 0..");
        stringBuilder0.append(this._size);
        throw new IndexOutOfBoundsException(stringBuilder0.toString());
    }

    public final boolean addAll(int v, Object[] arr_object) {
        A.checkNotNullParameter(arr_object, "elements");
        if(v >= 0) {
            int v1 = this._size;
            if(v <= v1) {
                if(arr_object.length == 0) {
                    return false;
                }
                this.ensureCapacity(v1 + arr_object.length);
                Object[] arr_object1 = this.content;
                int v2 = this._size;
                if(v != v2) {
                    G.copyInto(arr_object1, arr_object1, arr_object.length + v, v, v2);
                }
                G.copyInto$default(arr_object, arr_object1, v, 0, 0, 12, null);
                this._size += arr_object.length;
                return true;
            }
        }
        StringBuilder stringBuilder0 = d.f(v, "Index ", " must be in 0..");
        stringBuilder0.append(this._size);
        throw new IndexOutOfBoundsException(stringBuilder0.toString());
    }

    public final boolean addAll(ObjectList objectList0) {
        A.checkNotNullParameter(objectList0, "elements");
        int v = this._size;
        this.plusAssign(objectList0);
        return v != this._size;
    }

    public final boolean addAll(ScatterSet scatterSet0) {
        A.checkNotNullParameter(scatterSet0, "elements");
        int v = this._size;
        this.plusAssign(scatterSet0);
        return v != this._size;
    }

    public final boolean addAll(Iterable iterable0) {
        A.checkNotNullParameter(iterable0, "elements");
        int v = this._size;
        this.plusAssign(iterable0);
        return v != this._size;
    }

    public final boolean addAll(List list0) {
        A.checkNotNullParameter(list0, "elements");
        int v = this._size;
        this.plusAssign(list0);
        return v != this._size;
    }

    public final boolean addAll(t t0) {
        A.checkNotNullParameter(t0, "elements");
        int v = this._size;
        this.plusAssign(t0);
        return v != this._size;
    }

    public final boolean addAll(Object[] arr_object) {
        A.checkNotNullParameter(arr_object, "elements");
        int v = this._size;
        this.plusAssign(arr_object);
        return v != this._size;
    }

    @Override  // androidx.collection.ObjectList
    public List asList() {
        return this.asMutableList();
    }

    public final List asMutableList() {
        a0 a00 = this.a;
        if(a00 == null) {
            a00 = new a0(this);
            this.a = a00;
        }
        return a00;
    }

    public final void clear() {
        G.fill(this.content, null, 0, this._size);
        this._size = 0;
    }

    public final void ensureCapacity(int v) {
        Object[] arr_object = this.content;
        if(arr_object.length < v) {
            Object[] arr_object1 = Arrays.copyOf(arr_object, Math.max(v, arr_object.length * 3 / 2));
            A.checkNotNullExpressionValue(arr_object1, "copyOf(this, newSize)");
            this.content = arr_object1;
        }
    }

    public final int getCapacity() {
        return this.content.length;
    }

    public final void minusAssign(ObjectList objectList0) {
        A.checkNotNullParameter(objectList0, "elements");
        Object[] arr_object = objectList0.content;
        int v = objectList0._size;
        for(int v1 = 0; v1 < v; ++v1) {
            this.remove(arr_object[v1]);
        }
    }

    public final void minusAssign(ScatterSet scatterSet0) {
        A.checkNotNullParameter(scatterSet0, "elements");
        Object[] arr_object = scatterSet0.elements;
        long[] arr_v = scatterSet0.metadata;
        int v = arr_v.length - 2;
        if(v >= 0) {
            int v1 = 0;
            while(true) {
                long v2 = arr_v[v1];
                if((~v2 << 7 & v2 & 0x8080808080808080L) != 0x8080808080808080L) {
                    int v3 = 8 - (~(v1 - v) >>> 0x1F);
                    for(int v4 = 0; v4 < v3; ++v4) {
                        if((0xFFL & v2) < 0x80L) {
                            this.remove(arr_object[(v1 << 3) + v4]);
                        }
                        v2 >>= 8;
                    }
                    if(v3 == 8) {
                        goto label_17;
                    }
                    break;
                }
            label_17:
                if(v1 == v) {
                    break;
                }
                ++v1;
            }
        }
    }

    public final void minusAssign(Iterable iterable0) {
        A.checkNotNullParameter(iterable0, "elements");
        for(Object object0: iterable0) {
            this.remove(object0);
        }
    }

    public final void minusAssign(Object object0) {
        this.remove(object0);
    }

    public final void minusAssign(List list0) {
        A.checkNotNullParameter(list0, "elements");
        int v = list0.size();
        for(int v1 = 0; v1 < v; ++v1) {
            this.remove(list0.get(v1));
        }
    }

    public final void minusAssign(t t0) {
        A.checkNotNullParameter(t0, "elements");
        for(Object object0: t0) {
            this.remove(object0);
        }
    }

    public final void minusAssign(Object[] arr_object) {
        A.checkNotNullParameter(arr_object, "elements");
        for(int v = 0; v < arr_object.length; ++v) {
            this.remove(arr_object[v]);
        }
    }

    public final void plusAssign(ObjectList objectList0) {
        A.checkNotNullParameter(objectList0, "elements");
        if(objectList0.isEmpty()) {
            return;
        }
        this.ensureCapacity(this._size + objectList0._size);
        G.copyInto(objectList0.content, this.content, this._size, 0, objectList0._size);
        this._size += objectList0._size;
    }

    public final void plusAssign(ScatterSet scatterSet0) {
        A.checkNotNullParameter(scatterSet0, "elements");
        if(scatterSet0.isEmpty()) {
            return;
        }
        this.ensureCapacity(scatterSet0.getSize() + this._size);
        Object[] arr_object = scatterSet0.elements;
        long[] arr_v = scatterSet0.metadata;
        int v = arr_v.length - 2;
        if(v >= 0) {
            int v1 = 0;
            while(true) {
                long v2 = arr_v[v1];
                if((~v2 << 7 & v2 & 0x8080808080808080L) != 0x8080808080808080L) {
                    int v3 = 8 - (~(v1 - v) >>> 0x1F);
                    for(int v4 = 0; v4 < v3; ++v4) {
                        if((0xFFL & v2) < 0x80L) {
                            this.add(arr_object[(v1 << 3) + v4]);
                        }
                        v2 >>= 8;
                    }
                    if(v3 == 8) {
                        goto label_20;
                    }
                    break;
                }
            label_20:
                if(v1 == v) {
                    break;
                }
                ++v1;
            }
        }
    }

    public final void plusAssign(Iterable iterable0) {
        A.checkNotNullParameter(iterable0, "elements");
        for(Object object0: iterable0) {
            this.add(object0);
        }
    }

    public final void plusAssign(Object object0) {
        this.add(object0);
    }

    public final void plusAssign(List list0) {
        A.checkNotNullParameter(list0, "elements");
        if(list0.isEmpty()) {
            return;
        }
        int v = this._size;
        this.ensureCapacity(list0.size() + v);
        Object[] arr_object = this.content;
        int v1 = list0.size();
        for(int v2 = 0; v2 < v1; ++v2) {
            arr_object[v2 + v] = list0.get(v2);
        }
        this._size = list0.size() + this._size;
    }

    public final void plusAssign(t t0) {
        A.checkNotNullParameter(t0, "elements");
        for(Object object0: t0) {
            this.add(object0);
        }
    }

    public final void plusAssign(Object[] arr_object) {
        A.checkNotNullParameter(arr_object, "elements");
        if(arr_object.length == 0) {
            return;
        }
        this.ensureCapacity(this._size + arr_object.length);
        G.copyInto$default(arr_object, this.content, this._size, 0, 0, 12, null);
        this._size += arr_object.length;
    }

    public final boolean remove(Object object0) {
        int v = this.indexOf(object0);
        if(v >= 0) {
            this.removeAt(v);
            return true;
        }
        return false;
    }

    public final boolean removeAll(ObjectList objectList0) {
        A.checkNotNullParameter(objectList0, "elements");
        int v = this._size;
        this.minusAssign(objectList0);
        return v != this._size;
    }

    public final boolean removeAll(ScatterSet scatterSet0) {
        A.checkNotNullParameter(scatterSet0, "elements");
        int v = this._size;
        this.minusAssign(scatterSet0);
        return v != this._size;
    }

    public final boolean removeAll(Iterable iterable0) {
        A.checkNotNullParameter(iterable0, "elements");
        int v = this._size;
        this.minusAssign(iterable0);
        return v != this._size;
    }

    public final boolean removeAll(List list0) {
        A.checkNotNullParameter(list0, "elements");
        int v = this._size;
        this.minusAssign(list0);
        return v != this._size;
    }

    public final boolean removeAll(t t0) {
        A.checkNotNullParameter(t0, "elements");
        int v = this._size;
        this.minusAssign(t0);
        return v != this._size;
    }

    public final boolean removeAll(Object[] arr_object) {
        A.checkNotNullParameter(arr_object, "elements");
        int v = this._size;
        for(int v1 = 0; v1 < arr_object.length; ++v1) {
            this.remove(arr_object[v1]);
        }
        return v != this._size;
    }

    public final Object removeAt(int v) {
        if(v >= 0) {
            int v1 = this._size;
            if(v < v1) {
                Object[] arr_object = this.content;
                Object object0 = arr_object[v];
                if(v != v1 - 1) {
                    G.copyInto(arr_object, arr_object, v, v + 1, v1);
                }
                int v2 = this._size - 1;
                this._size = v2;
                arr_object[v2] = null;
                return object0;
            }
        }
        StringBuilder stringBuilder0 = d.f(v, "Index ", " must be in 0..");
        stringBuilder0.append(this._size - 1);
        throw new IndexOutOfBoundsException(stringBuilder0.toString());
    }

    public final void removeIf(l l0) {
        A.checkNotNullParameter(l0, "predicate");
        int v = this._size;
        Object[] arr_object = this.content;
        int v1 = 0;
        q q0 = B.until(0, v);
        int v2 = q0.getFirst();
        int v3 = q0.getLast();
        if(v2 <= v3) {
            while(true) {
                arr_object[v2 - v1] = arr_object[v2];
                if(((Boolean)l0.invoke(arr_object[v2])).booleanValue()) {
                    ++v1;
                }
                if(v2 == v3) {
                    break;
                }
                ++v2;
            }
        }
        G.fill(arr_object, null, v - v1, v);
        this._size -= v1;
    }

    public final void removeRange(int v, int v1) {
        if(v >= 0) {
            int v2 = this._size;
            if(v <= v2 && v1 >= 0 && v1 <= v2) {
                if(v1 < v) {
                    throw new IllegalArgumentException("Start (" + v + ") is more than end (" + v1 + ')');
                }
                if(v1 != v) {
                    if(v1 < v2) {
                        G.copyInto(this.content, this.content, v, v1, v2);
                    }
                    int v3 = this._size - (v1 - v);
                    G.fill(this.content, null, v3, this._size);
                    this._size = v3;
                }
                return;
            }
        }
        StringBuilder stringBuilder0 = e.t(v, v1, "Start (", ") and end (", ") must be in 0..");
        stringBuilder0.append(this._size);
        throw new IndexOutOfBoundsException(stringBuilder0.toString());
    }

    public final boolean retainAll(ObjectList objectList0) {
        A.checkNotNullParameter(objectList0, "elements");
        int v = this._size;
        Object[] arr_object = this.content;
        for(int v1 = v - 1; -1 < v1; --v1) {
            if(!objectList0.contains(arr_object[v1])) {
                this.removeAt(v1);
            }
        }
        return v != this._size;
    }

    public final boolean retainAll(Iterable iterable0) {
        A.checkNotNullParameter(iterable0, "elements");
        int v = this._size;
        Object[] arr_object = this.content;
        for(int v1 = v - 1; -1 < v1; --v1) {
            if(!s0.contains(iterable0, arr_object[v1])) {
                this.removeAt(v1);
            }
        }
        return v != this._size;
    }

    public final boolean retainAll(Collection collection0) {
        A.checkNotNullParameter(collection0, "elements");
        int v = this._size;
        Object[] arr_object = this.content;
        for(int v1 = v - 1; -1 < v1; --v1) {
            if(!collection0.contains(arr_object[v1])) {
                this.removeAt(v1);
            }
        }
        return v != this._size;
    }

    public final boolean retainAll(t t0) {
        A.checkNotNullParameter(t0, "elements");
        int v = this._size;
        Object[] arr_object = this.content;
        for(int v1 = v - 1; -1 < v1; --v1) {
            if(!SequencesKt___SequencesKt.contains(t0, arr_object[v1])) {
                this.removeAt(v1);
            }
        }
        return v != this._size;
    }

    public final boolean retainAll(Object[] arr_object) {
        A.checkNotNullParameter(arr_object, "elements");
        int v = this._size;
        Object[] arr_object1 = this.content;
        for(int v1 = v - 1; -1 < v1; --v1) {
            if(b0.indexOf(arr_object, arr_object1[v1]) < 0) {
                this.removeAt(v1);
            }
        }
        return v != this._size;
    }

    public final Object set(int v, Object object0) {
        if(v >= 0 && v < this._size) {
            Object[] arr_object = this.content;
            Object object1 = arr_object[v];
            arr_object[v] = object0;
            return object1;
        }
        StringBuilder stringBuilder0 = d.f(v, "set index ", " must be between 0 .. ");
        stringBuilder0.append(this._size - 1);
        throw new IndexOutOfBoundsException(stringBuilder0.toString());
    }

    public final void trim(int v) {
        int v1 = Math.max(v, this._size);
        Object[] arr_object = this.content;
        if(arr_object.length > v1) {
            Object[] arr_object1 = Arrays.copyOf(arr_object, v1);
            A.checkNotNullExpressionValue(arr_object1, "copyOf(this, newSize)");
            this.content = arr_object1;
        }
    }

    public static void trim$default(c0 c00, int v, int v1, Object object0) {
        if((v1 & 1) != 0) {
            v = c00._size;
        }
        c00.trim(v);
    }
}

