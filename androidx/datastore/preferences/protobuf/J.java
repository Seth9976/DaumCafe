package androidx.datastore.preferences.protobuf;

import java.util.Arrays;
import java.util.Collection;
import java.util.RandomAccess;
import net.daum.android.cafe.widget.errorlayout.d;

public final class j extends e implements W1, a1, RandomAccess {
    public boolean[] c;
    public int d;
    public static final j e;

    static {
        j.e = new j(new boolean[0], 0, false);
    }

    public j(boolean[] arr_z, int v, boolean z) {
        super(z);
        this.c = arr_z;
        this.d = v;
    }

    public void add(int v, Boolean boolean0) {
        boolean z = boolean0.booleanValue();
        this.a();
        if(v >= 0) {
            int v1 = this.d;
            if(v <= v1) {
                boolean[] arr_z = this.c;
                if(v1 < arr_z.length) {
                    System.arraycopy(arr_z, v, arr_z, v + 1, v1 - v);
                }
                else {
                    boolean[] arr_z1 = new boolean[v1 * 3 / 2 + 1];
                    System.arraycopy(arr_z, 0, arr_z1, 0, v);
                    System.arraycopy(this.c, v, arr_z1, v + 1, this.d - v);
                    this.c = arr_z1;
                }
                this.c[v] = z;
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
        this.add(v, ((Boolean)object0));
    }

    public boolean add(Boolean boolean0) {
        this.addBoolean(boolean0.booleanValue());
        return true;
    }

    @Override  // androidx.datastore.preferences.protobuf.e
    public boolean add(Object object0) {
        return this.add(((Boolean)object0));
    }

    @Override  // androidx.datastore.preferences.protobuf.e
    public boolean addAll(Collection collection0) {
        this.a();
        collection0.getClass();
        if(!(collection0 instanceof j)) {
            return super.addAll(collection0);
        }
        int v = ((j)collection0).d;
        if(v == 0) {
            return false;
        }
        int v1 = this.d;
        if(0x7FFFFFFF - v1 < v) {
            throw new OutOfMemoryError();
        }
        int v2 = v1 + v;
        boolean[] arr_z = this.c;
        if(v2 > arr_z.length) {
            this.c = Arrays.copyOf(arr_z, v2);
        }
        System.arraycopy(((j)collection0).c, 0, this.c, this.d, ((j)collection0).d);
        this.d = v2;
        ++this.modCount;
        return true;
    }

    @Override  // androidx.datastore.preferences.protobuf.a1
    public void addBoolean(boolean z) {
        this.a();
        int v = this.d;
        boolean[] arr_z = this.c;
        if(v == arr_z.length) {
            boolean[] arr_z1 = new boolean[v * 3 / 2 + 1];
            System.arraycopy(arr_z, 0, arr_z1, 0, v);
            this.c = arr_z1;
        }
        int v1 = this.d;
        this.d = v1 + 1;
        this.c[v1] = z;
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

    public static j emptyList() {
        return j.e;
    }

    @Override  // androidx.datastore.preferences.protobuf.e
    public boolean equals(Object object0) {
        if(this == object0) {
            return true;
        }
        if(!(object0 instanceof j)) {
            return super.equals(object0);
        }
        if(this.d != ((j)object0).d) {
            return false;
        }
        boolean[] arr_z = ((j)object0).c;
        for(int v = 0; v < this.d; ++v) {
            if(this.c[v] != arr_z[v]) {
                return false;
            }
        }
        return true;
    }

    public Boolean get(int v) {
        return Boolean.valueOf(this.getBoolean(v));
    }

    @Override
    public Object get(int v) {
        return this.get(v);
    }

    @Override  // androidx.datastore.preferences.protobuf.a1
    public boolean getBoolean(int v) {
        this.b(v);
        return this.c[v];
    }

    @Override  // androidx.datastore.preferences.protobuf.e
    public int hashCode() {
        int v = 1;
        for(int v1 = 0; v1 < this.d; ++v1) {
            v = v * 0x1F + j1.hashBoolean(this.c[v1]);
        }
        return v;
    }

    @Override
    public int indexOf(Object object0) {
        if(!(object0 instanceof Boolean)) {
            return -1;
        }
        boolean z = ((Boolean)object0).booleanValue();
        int v = this.size();
        for(int v1 = 0; v1 < v; ++v1) {
            if(this.c[v1] == z) {
                return v1;
            }
        }
        return -1;
    }

    @Override  // androidx.datastore.preferences.protobuf.a1
    public a1 mutableCopyWithCapacity(int v) {
        if(v < this.d) {
            throw new IllegalArgumentException();
        }
        return new j(Arrays.copyOf(this.c, v), this.d, true);
    }

    @Override  // androidx.datastore.preferences.protobuf.e, androidx.datastore.preferences.protobuf.a1
    public i1 mutableCopyWithCapacity(int v) {
        return this.mutableCopyWithCapacity(v);
    }

    public Boolean remove(int v) {
        this.a();
        this.b(v);
        boolean[] arr_z = this.c;
        boolean z = arr_z[v];
        int v1 = this.d;
        if(v < v1 - 1) {
            System.arraycopy(arr_z, v + 1, arr_z, v, v1 - v - 1);
        }
        --this.d;
        ++this.modCount;
        return Boolean.valueOf(z);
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

    public Boolean set(int v, Boolean boolean0) {
        return Boolean.valueOf(this.setBoolean(v, boolean0.booleanValue()));
    }

    @Override  // androidx.datastore.preferences.protobuf.e
    public Object set(int v, Object object0) {
        return this.set(v, ((Boolean)object0));
    }

    @Override  // androidx.datastore.preferences.protobuf.a1
    public boolean setBoolean(int v, boolean z) {
        this.a();
        this.b(v);
        boolean[] arr_z = this.c;
        boolean z1 = arr_z[v];
        arr_z[v] = z;
        return z1;
    }

    @Override
    public int size() {
        return this.d;
    }
}

