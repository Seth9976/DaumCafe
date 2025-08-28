package androidx.datastore.preferences.protobuf;

import java.util.Arrays;
import java.util.Collection;
import java.util.RandomAccess;
import net.daum.android.cafe.widget.errorlayout.d;

public final class v1 extends e implements W1, h1, RandomAccess {
    public long[] c;
    public int d;
    public static final v1 e;

    static {
        v1.e = new v1(new long[0], 0, false);
    }

    public v1() {
        this(new long[10], 0, true);
    }

    public v1(long[] arr_v, int v, boolean z) {
        super(z);
        this.c = arr_v;
        this.d = v;
    }

    public void add(int v, Long long0) {
        long v1 = (long)long0;
        this.a();
        if(v >= 0) {
            int v2 = this.d;
            if(v <= v2) {
                long[] arr_v = this.c;
                if(v2 < arr_v.length) {
                    System.arraycopy(arr_v, v, arr_v, v + 1, v2 - v);
                }
                else {
                    long[] arr_v1 = new long[v2 * 3 / 2 + 1];
                    System.arraycopy(arr_v, 0, arr_v1, 0, v);
                    System.arraycopy(this.c, v, arr_v1, v + 1, this.d - v);
                    this.c = arr_v1;
                }
                this.c[v] = v1;
                ++this.d;
                ++this.modCount;
                return;
            }
        }
        StringBuilder stringBuilder0 = d.f(v, "Index:", ", Size:");
        stringBuilder0.append(this.d);
        throw new IndexOutOfBoundsException(stringBuilder0.toString());
    }

    @Override  // androidx.datastore.preferences.protobuf.e
    public void add(int v, Object object0) {
        this.add(v, ((Long)object0));
    }

    public boolean add(Long long0) {
        this.addLong(((long)long0));
        return true;
    }

    @Override  // androidx.datastore.preferences.protobuf.e
    public boolean add(Object object0) {
        return this.add(((Long)object0));
    }

    @Override  // androidx.datastore.preferences.protobuf.e
    public boolean addAll(Collection collection0) {
        this.a();
        collection0.getClass();
        if(!(collection0 instanceof v1)) {
            return super.addAll(collection0);
        }
        int v = ((v1)collection0).d;
        if(v == 0) {
            return false;
        }
        int v1 = this.d;
        if(0x7FFFFFFF - v1 < v) {
            throw new OutOfMemoryError();
        }
        int v2 = v1 + v;
        long[] arr_v = this.c;
        if(v2 > arr_v.length) {
            this.c = Arrays.copyOf(arr_v, v2);
        }
        System.arraycopy(((v1)collection0).c, 0, this.c, this.d, ((v1)collection0).d);
        this.d = v2;
        ++this.modCount;
        return true;
    }

    @Override  // androidx.datastore.preferences.protobuf.h1
    public void addLong(long v) {
        this.a();
        int v1 = this.d;
        long[] arr_v = this.c;
        if(v1 == arr_v.length) {
            long[] arr_v1 = new long[v1 * 3 / 2 + 1];
            System.arraycopy(arr_v, 0, arr_v1, 0, v1);
            this.c = arr_v1;
        }
        int v2 = this.d;
        this.d = v2 + 1;
        this.c[v2] = v;
    }

    public final void b(int v) {
        if(v >= 0 && v < this.d) {
            return;
        }
        StringBuilder stringBuilder0 = d.f(v, "Index:", ", Size:");
        stringBuilder0.append(this.d);
        throw new IndexOutOfBoundsException(stringBuilder0.toString());
    }

    @Override
    public boolean contains(Object object0) {
        return this.indexOf(object0) != -1;
    }

    public static v1 emptyList() {
        return v1.e;
    }

    @Override  // androidx.datastore.preferences.protobuf.e
    public boolean equals(Object object0) {
        if(this == object0) {
            return true;
        }
        if(!(object0 instanceof v1)) {
            return super.equals(object0);
        }
        if(this.d != ((v1)object0).d) {
            return false;
        }
        long[] arr_v = ((v1)object0).c;
        for(int v = 0; v < this.d; ++v) {
            if(this.c[v] != arr_v[v]) {
                return false;
            }
        }
        return true;
    }

    public Long get(int v) {
        return this.getLong(v);
    }

    @Override
    public Object get(int v) {
        return this.get(v);
    }

    @Override  // androidx.datastore.preferences.protobuf.h1
    public long getLong(int v) {
        this.b(v);
        return this.c[v];
    }

    @Override  // androidx.datastore.preferences.protobuf.e
    public int hashCode() {
        int v = 1;
        for(int v1 = 0; v1 < this.d; ++v1) {
            v = v * 0x1F + j1.hashLong(this.c[v1]);
        }
        return v;
    }

    @Override
    public int indexOf(Object object0) {
        if(!(object0 instanceof Long)) {
            return -1;
        }
        long v = (long)(((Long)object0));
        int v1 = this.size();
        for(int v2 = 0; v2 < v1; ++v2) {
            if(this.c[v2] == v) {
                return v2;
            }
        }
        return -1;
    }

    @Override  // androidx.datastore.preferences.protobuf.h1
    public h1 mutableCopyWithCapacity(int v) {
        if(v < this.d) {
            throw new IllegalArgumentException();
        }
        return new v1(Arrays.copyOf(this.c, v), this.d, true);
    }

    @Override  // androidx.datastore.preferences.protobuf.e, androidx.datastore.preferences.protobuf.h1
    public i1 mutableCopyWithCapacity(int v) {
        return this.mutableCopyWithCapacity(v);
    }

    public Long remove(int v) {
        this.a();
        this.b(v);
        long[] arr_v = this.c;
        long v1 = arr_v[v];
        int v2 = this.d;
        if(v < v2 - 1) {
            System.arraycopy(arr_v, v + 1, arr_v, v, v2 - v - 1);
        }
        --this.d;
        ++this.modCount;
        return v1;
    }

    @Override  // androidx.datastore.preferences.protobuf.e
    public Object remove(int v) {
        return this.remove(v);
    }

    @Override
    public final void removeRange(int v, int v1) {
        this.a();
        if(v1 < v) {
            throw new IndexOutOfBoundsException("toIndex < fromIndex");
        }
        System.arraycopy(this.c, v1, this.c, v, this.d - v1);
        this.d -= v1 - v;
        ++this.modCount;
    }

    public Long set(int v, Long long0) {
        return this.setLong(v, ((long)long0));
    }

    @Override  // androidx.datastore.preferences.protobuf.e
    public Object set(int v, Object object0) {
        return this.set(v, ((Long)object0));
    }

    @Override  // androidx.datastore.preferences.protobuf.h1
    public long setLong(int v, long v1) {
        this.a();
        this.b(v);
        long[] arr_v = this.c;
        long v2 = arr_v[v];
        arr_v[v] = v1;
        return v2;
    }

    @Override
    public int size() {
        return this.d;
    }
}

