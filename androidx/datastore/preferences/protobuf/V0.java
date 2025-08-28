package androidx.datastore.preferences.protobuf;

import java.util.Arrays;
import java.util.Collection;
import java.util.RandomAccess;
import net.daum.android.cafe.widget.errorlayout.d;

public final class v0 extends e implements W1, b1, RandomAccess {
    public double[] c;
    public int d;
    public static final v0 e;

    static {
        v0.e = new v0(new double[0], 0, false);
    }

    public v0(double[] arr_f, int v, boolean z) {
        super(z);
        this.c = arr_f;
        this.d = v;
    }

    public void add(int v, Double double0) {
        double f = (double)double0;
        this.a();
        if(v >= 0) {
            int v1 = this.d;
            if(v <= v1) {
                double[] arr_f = this.c;
                if(v1 < arr_f.length) {
                    System.arraycopy(arr_f, v, arr_f, v + 1, v1 - v);
                }
                else {
                    double[] arr_f1 = new double[v1 * 3 / 2 + 1];
                    System.arraycopy(arr_f, 0, arr_f1, 0, v);
                    System.arraycopy(this.c, v, arr_f1, v + 1, this.d - v);
                    this.c = arr_f1;
                }
                this.c[v] = f;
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
        this.add(v, ((Double)object0));
    }

    public boolean add(Double double0) {
        this.addDouble(((double)double0));
        return true;
    }

    @Override  // androidx.datastore.preferences.protobuf.e
    public boolean add(Object object0) {
        return this.add(((Double)object0));
    }

    @Override  // androidx.datastore.preferences.protobuf.e
    public boolean addAll(Collection collection0) {
        this.a();
        collection0.getClass();
        if(!(collection0 instanceof v0)) {
            return super.addAll(collection0);
        }
        int v = ((v0)collection0).d;
        if(v == 0) {
            return false;
        }
        int v1 = this.d;
        if(0x7FFFFFFF - v1 < v) {
            throw new OutOfMemoryError();
        }
        int v2 = v1 + v;
        double[] arr_f = this.c;
        if(v2 > arr_f.length) {
            this.c = Arrays.copyOf(arr_f, v2);
        }
        System.arraycopy(((v0)collection0).c, 0, this.c, this.d, ((v0)collection0).d);
        this.d = v2;
        ++this.modCount;
        return true;
    }

    @Override  // androidx.datastore.preferences.protobuf.b1
    public void addDouble(double f) {
        this.a();
        int v = this.d;
        double[] arr_f = this.c;
        if(v == arr_f.length) {
            double[] arr_f1 = new double[v * 3 / 2 + 1];
            System.arraycopy(arr_f, 0, arr_f1, 0, v);
            this.c = arr_f1;
        }
        int v1 = this.d;
        this.d = v1 + 1;
        this.c[v1] = f;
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

    public static v0 emptyList() {
        return v0.e;
    }

    @Override  // androidx.datastore.preferences.protobuf.e
    public boolean equals(Object object0) {
        if(this == object0) {
            return true;
        }
        if(!(object0 instanceof v0)) {
            return super.equals(object0);
        }
        if(this.d != ((v0)object0).d) {
            return false;
        }
        double[] arr_f = ((v0)object0).c;
        for(int v = 0; v < this.d; ++v) {
            if(Double.doubleToLongBits(this.c[v]) != Double.doubleToLongBits(arr_f[v])) {
                return false;
            }
        }
        return true;
    }

    public Double get(int v) {
        return this.getDouble(v);
    }

    @Override
    public Object get(int v) {
        return this.get(v);
    }

    @Override  // androidx.datastore.preferences.protobuf.b1
    public double getDouble(int v) {
        this.b(v);
        return this.c[v];
    }

    @Override  // androidx.datastore.preferences.protobuf.e
    public int hashCode() {
        int v = 1;
        for(int v1 = 0; v1 < this.d; ++v1) {
            v = v * 0x1F + j1.hashLong(Double.doubleToLongBits(this.c[v1]));
        }
        return v;
    }

    @Override
    public int indexOf(Object object0) {
        if(!(object0 instanceof Double)) {
            return -1;
        }
        double f = (double)(((Double)object0));
        int v = this.size();
        for(int v1 = 0; v1 < v; ++v1) {
            if(this.c[v1] == f) {
                return v1;
            }
        }
        return -1;
    }

    @Override  // androidx.datastore.preferences.protobuf.b1
    public b1 mutableCopyWithCapacity(int v) {
        if(v < this.d) {
            throw new IllegalArgumentException();
        }
        return new v0(Arrays.copyOf(this.c, v), this.d, true);
    }

    @Override  // androidx.datastore.preferences.protobuf.e, androidx.datastore.preferences.protobuf.b1
    public i1 mutableCopyWithCapacity(int v) {
        return this.mutableCopyWithCapacity(v);
    }

    public Double remove(int v) {
        this.a();
        this.b(v);
        double[] arr_f = this.c;
        double f = arr_f[v];
        int v1 = this.d;
        if(v < v1 - 1) {
            System.arraycopy(arr_f, v + 1, arr_f, v, v1 - v - 1);
        }
        --this.d;
        ++this.modCount;
        return f;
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

    public Double set(int v, Double double0) {
        return this.setDouble(v, ((double)double0));
    }

    @Override  // androidx.datastore.preferences.protobuf.e
    public Object set(int v, Object object0) {
        return this.set(v, ((Double)object0));
    }

    @Override  // androidx.datastore.preferences.protobuf.b1
    public double setDouble(int v, double f) {
        this.a();
        this.b(v);
        double[] arr_f = this.c;
        double f1 = arr_f[v];
        arr_f[v] = f;
        return f1;
    }

    @Override
    public int size() {
        return this.d;
    }
}

