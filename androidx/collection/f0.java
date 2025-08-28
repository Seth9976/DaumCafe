package androidx.collection;

import V7.h;
import java.util.Collection;
import java.util.Iterator;
import java.util.Map.Entry;
import java.util.Set;
import kotlin.jvm.internal.A;
import kotlin.jvm.internal.M;
import kotlin.jvm.internal.r;

public final class f0 implements h, Set {
    public final l0 b;

    public f0(l0 l00) {
        super();
        this.b = l00;
    }

    @Override
    public boolean add(Object object0) {
        return this.add(((Map.Entry)object0));
    }

    public boolean add(Map.Entry map$Entry0) {
        A.checkNotNullParameter(map$Entry0, "element");
        throw new UnsupportedOperationException();
    }

    @Override
    public boolean addAll(Collection collection0) {
        A.checkNotNullParameter(collection0, "elements");
        throw new UnsupportedOperationException();
    }

    @Override
    public void clear() {
        this.b.clear();
    }

    @Override
    public final boolean contains(Object object0) {
        return M.isMutableMapEntry(object0) ? this.contains(((Map.Entry)object0)) : false;
    }

    public boolean contains(Map.Entry map$Entry0) {
        A.checkNotNullParameter(map$Entry0, "element");
        Object object0 = map$Entry0.getKey();
        return A.areEqual(this.b.get(object0), map$Entry0.getValue());
    }

    @Override
    public boolean containsAll(Collection collection0) {
        A.checkNotNullParameter(collection0, "elements");
        if(!collection0.isEmpty()) {
            for(Object object0: collection0) {
                Object object1 = ((Map.Entry)object0).getKey();
                if(!A.areEqual(this.b.get(object1), ((Map.Entry)object0).getValue())) {
                    return false;
                }
                if(false) {
                    break;
                }
            }
        }
        return true;
    }

    public int getSize() {
        return this.b._size;
    }

    @Override
    public boolean isEmpty() {
        return this.b.isEmpty();
    }

    @Override
    public Iterator iterator() {
        return new e0(this.b);
    }

    @Override
    public final boolean remove(Object object0) {
        return M.isMutableMapEntry(object0) ? this.remove(((Map.Entry)object0)) : false;
    }

    public boolean remove(Map.Entry map$Entry0) {
        int v10;
        A.checkNotNullParameter(map$Entry0, "element");
        Object object0 = map$Entry0.getKey();
        int v = object0 == null ? 0 : object0.hashCode();
        int v1 = v * 0xCC9E2D51 ^ v * 0xCC9E2D51 << 16;
        l0 l00 = this.b;
        int v2 = l00._capacity;
        int v3 = v1 >>> 7 & v2;
        int v4 = 0;
        while(true) {
            int v5 = (v3 & 7) << 3;
            long v6 = l00.metadata[(v3 >> 3) + 1] << 0x40 - v5 & -((long)v5) >> 0x3F | l00.metadata[v3 >> 3] >>> v5;
            long v7 = ((long)(v1 & 0x7F)) * 0x101010101010101L ^ v6;
            long v8 = ~v7 & v7 - 0x101010101010101L & 0x8080808080808080L;
            while(v8 != 0L) {
                int v9 = (Long.numberOfTrailingZeros(v8) >> 3) + v3 & v2;
                if(A.areEqual(l00.keys[v9], object0)) {
                    v10 = v9;
                    goto label_21;
                }
                v8 &= v8 - 1L;
            }
            if((v6 & ~v6 << 6 & 0x8080808080808080L) == 0L) {
                goto label_25;
            }
            else {
                v10 = -1;
            }
        label_21:
            if(v10 >= 0 && A.areEqual(l00.values[v10], map$Entry0.getValue())) {
                l00.removeValueAt(v10);
                return true;
            }
            return false;
        label_25:
            v4 += 8;
            v3 = v3 + v4 & v2;
        }
    }

    @Override
    public boolean removeAll(Collection collection0) {
        A.checkNotNullParameter(collection0, "elements");
        l0 l00 = this.b;
        long[] arr_v = l00.metadata;
        int v = arr_v.length - 2;
        if(v >= 0) {
            boolean z = false;
            for(int v1 = 0; true; ++v1) {
                long v2 = arr_v[v1];
                if((~v2 << 7 & v2 & 0x8080808080808080L) != 0x8080808080808080L) {
                    int v3 = 8 - (~(v1 - v) >>> 0x1F);
                    for(int v4 = 0; v4 < v3; ++v4) {
                        if((0xFFL & v2) < 0x80L) {
                            int v5 = (v1 << 3) + v4;
                            for(Object object0: collection0) {
                                if(A.areEqual(((Map.Entry)object0).getKey(), l00.keys[v5]) && A.areEqual(((Map.Entry)object0).getValue(), l00.values[v5])) {
                                    l00.removeValueAt(v5);
                                    z = true;
                                    break;
                                }
                                if(false) {
                                    break;
                                }
                            }
                        }
                        v2 >>= 8;
                    }
                    if(v3 != 8) {
                        return z;
                    }
                }
                if(v1 == v) {
                    break;
                }
            }
            return z;
        }
        return false;
    }

    @Override
    public boolean retainAll(Collection collection0) {
        A.checkNotNullParameter(collection0, "elements");
        l0 l00 = this.b;
        long[] arr_v = l00.metadata;
        int v = arr_v.length - 2;
        if(v >= 0) {
            int v1 = 0;
            boolean z = false;
            while(true) {
                long v2 = arr_v[v1];
                if((~v2 << 7 & v2 & 0x8080808080808080L) != 0x8080808080808080L) {
                    int v3 = 8 - (~(v1 - v) >>> 0x1F);
                    int v4 = 0;
                    while(v4 < v3) {
                        if((0xFFL & v2) < 0x80L) {
                            int v5 = (v1 << 3) + v4;
                            Iterator iterator0 = collection0.iterator();
                            while(true) {
                                if(iterator0.hasNext()) {
                                    Object object0 = iterator0.next();
                                    if(A.areEqual(((Map.Entry)object0).getKey(), l00.keys[v5]) && A.areEqual(((Map.Entry)object0).getValue(), l00.values[v5])) {
                                        break;
                                    }
                                    else {
                                        continue;
                                    }
                                }
                                l00.removeValueAt(v5);
                                z = true;
                                break;
                            }
                        }
                        v2 >>= 8;
                        ++v4;
                    }
                    if(v3 != 8) {
                        return z;
                    }
                }
                if(v1 == v) {
                    break;
                }
                ++v1;
            }
            return z;
        }
        return false;
    }

    @Override
    public final int size() {
        return this.getSize();
    }

    @Override
    public Object[] toArray() {
        return r.toArray(this);
    }

    @Override
    public Object[] toArray(Object[] arr_object) {
        A.checkNotNullParameter(arr_object, "array");
        return r.toArray(this, arr_object);
    }
}

