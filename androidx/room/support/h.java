package androidx.room.support;

import Bc.c;
import C1.n;
import F9.d;
import U7.l;
import java.util.Arrays;
import kotlin.jvm.internal.A;

public final class h implements n {
    public static final g Companion;
    public final String b;
    public final AutoCloser c;
    public int[] d;
    public long[] e;
    public double[] f;
    public String[] g;
    public byte[][] h;

    static {
        h.Companion = new g(null);
    }

    public h(String s, AutoCloser autoCloser0) {
        A.checkNotNullParameter(s, "sql");
        A.checkNotNullParameter(autoCloser0, "autoCloser");
        super();
        this.b = s;
        this.c = autoCloser0;
        this.d = new int[0];
        this.e = new long[0];
        this.f = new double[0];
        this.g = new String[0];
        this.h = new byte[0][];
    }

    public final void a(int v, int v1) {
        int[] arr_v = this.d;
        if(arr_v.length < v1 + 1) {
            int[] arr_v1 = Arrays.copyOf(arr_v, v1 + 1);
            A.checkNotNullExpressionValue(arr_v1, "copyOf(...)");
            this.d = arr_v1;
        }
        switch(v) {
            case 1: {
                long[] arr_v2 = this.e;
                if(arr_v2.length < v1 + 1) {
                    long[] arr_v3 = Arrays.copyOf(arr_v2, v1 + 1);
                    A.checkNotNullExpressionValue(arr_v3, "copyOf(...)");
                    this.e = arr_v3;
                    return;
                }
                break;
            }
            case 2: {
                double[] arr_f = this.f;
                if(arr_f.length < v1 + 1) {
                    double[] arr_f1 = Arrays.copyOf(arr_f, v1 + 1);
                    A.checkNotNullExpressionValue(arr_f1, "copyOf(...)");
                    this.f = arr_f1;
                    return;
                }
                break;
            }
            case 3: {
                String[] arr_s = this.g;
                if(arr_s.length < v1 + 1) {
                    Object[] arr_object = Arrays.copyOf(arr_s, v1 + 1);
                    A.checkNotNullExpressionValue(arr_object, "copyOf(...)");
                    this.g = (String[])arr_object;
                    return;
                }
                break;
            }
            case 4: {
                byte[][] arr2_b = this.h;
                if(arr2_b.length < v1 + 1) {
                    Object[] arr_object1 = Arrays.copyOf(arr2_b, v1 + 1);
                    A.checkNotNullExpressionValue(arr_object1, "copyOf(...)");
                    this.h = (byte[][])arr_object1;
                    return;
                }
                break;
            }
        }
    }

    public final Object b(l l0) {
        c c0 = new c(11, this, l0);
        return this.c.executeRefCountingFunction(c0);
    }

    @Override  // C1.n
    public void bindBlob(int v, byte[] arr_b) {
        A.checkNotNullParameter(arr_b, "value");
        this.a(4, v);
        this.d[v] = 4;
        this.h[v] = arr_b;
    }

    @Override  // C1.n
    public void bindDouble(int v, double f) {
        this.a(2, v);
        this.d[v] = 2;
        this.f[v] = f;
    }

    @Override  // C1.n
    public void bindLong(int v, long v1) {
        this.a(1, v);
        this.d[v] = 1;
        this.e[v] = v1;
    }

    @Override  // C1.n
    public void bindNull(int v) {
        this.a(5, v);
        this.d[v] = 5;
    }

    @Override  // C1.n
    public void bindString(int v, String s) {
        A.checkNotNullParameter(s, "value");
        this.a(3, v);
        this.d[v] = 3;
        this.g[v] = s;
    }

    @Override  // C1.n
    public void clearBindings() {
        this.d = new int[0];
        this.e = new long[0];
        this.f = new double[0];
        this.g = new String[0];
        this.h = new byte[0][];
    }

    @Override
    public void close() {
        this.clearBindings();
    }

    @Override  // C1.n
    public void execute() {
        this.b(new d(28));
    }

    @Override  // C1.n
    public long executeInsert() {
        return ((Number)this.b(new d(27))).longValue();
    }

    @Override  // C1.n
    public int executeUpdateDelete() {
        return ((Number)this.b(new d(26))).intValue();
    }

    @Override  // C1.n
    public long simpleQueryForLong() {
        return ((Number)this.b(new d(24))).longValue();
    }

    @Override  // C1.n
    public String simpleQueryForString() {
        return (String)this.b(new d(25));
    }
}

