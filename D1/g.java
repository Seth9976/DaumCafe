package D1;

import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;
import androidx.compose.ui.contentcapture.a;
import java.util.Arrays;
import java.util.List;
import kotlin.jvm.internal.A;

public final class g extends h {
    public static final f Companion;
    public int[] e;
    public long[] f;
    public double[] g;
    public String[] h;
    public byte[][] i;
    public Cursor j;

    static {
        g.Companion = new f(null);
    }

    public g(SQLiteDatabase sQLiteDatabase0, String s) {
        A.checkNotNullParameter(sQLiteDatabase0, "db");
        A.checkNotNullParameter(s, "sql");
        super(sQLiteDatabase0, s, null);
        this.e = new int[0];
        this.f = new long[0];
        this.g = new double[0];
        this.h = new String[0];
        this.i = new byte[0][];
    }

    public final void b(int v, int v1) {
        int[] arr_v = this.e;
        if(arr_v.length < v1 + 1) {
            int[] arr_v1 = Arrays.copyOf(arr_v, v1 + 1);
            A.checkNotNullExpressionValue(arr_v1, "copyOf(...)");
            this.e = arr_v1;
        }
        switch(v) {
            case 1: {
                long[] arr_v2 = this.f;
                if(arr_v2.length < v1 + 1) {
                    long[] arr_v3 = Arrays.copyOf(arr_v2, v1 + 1);
                    A.checkNotNullExpressionValue(arr_v3, "copyOf(...)");
                    this.f = arr_v3;
                    return;
                }
                break;
            }
            case 2: {
                double[] arr_f = this.g;
                if(arr_f.length < v1 + 1) {
                    double[] arr_f1 = Arrays.copyOf(arr_f, v1 + 1);
                    A.checkNotNullExpressionValue(arr_f1, "copyOf(...)");
                    this.g = arr_f1;
                    return;
                }
                break;
            }
            case 3: {
                String[] arr_s = this.h;
                if(arr_s.length < v1 + 1) {
                    Object[] arr_object = Arrays.copyOf(arr_s, v1 + 1);
                    A.checkNotNullExpressionValue(arr_object, "copyOf(...)");
                    this.h = (String[])arr_object;
                    return;
                }
                break;
            }
            case 4: {
                byte[][] arr2_b = this.i;
                if(arr2_b.length < v1 + 1) {
                    Object[] arr_object1 = Arrays.copyOf(arr2_b, v1 + 1);
                    A.checkNotNullExpressionValue(arr_object1, "copyOf(...)");
                    this.i = (byte[][])arr_object1;
                    return;
                }
                break;
            }
        }
    }

    @Override  // D1.h
    public void bindBlob(int v, byte[] arr_b) {
        A.checkNotNullParameter(arr_b, "value");
        this.a();
        this.b(4, v);
        this.e[v] = 4;
        this.i[v] = arr_b;
    }

    @Override  // D1.h
    public void bindBoolean(int v, boolean z) {
        super.bindBoolean(v, z);
    }

    @Override  // D1.h
    public void bindDouble(int v, double f) {
        this.a();
        this.b(2, v);
        this.e[v] = 2;
        this.g[v] = f;
    }

    @Override  // D1.h
    public void bindFloat(int v, float f) {
        super.bindFloat(v, f);
    }

    @Override  // D1.h
    public void bindInt(int v, int v1) {
        super.bindInt(v, v1);
    }

    @Override  // D1.h
    public void bindLong(int v, long v1) {
        this.a();
        this.b(1, v);
        this.e[v] = 1;
        this.f[v] = v1;
    }

    @Override  // D1.h
    public void bindNull(int v) {
        this.a();
        this.b(5, v);
        this.e[v] = 5;
    }

    @Override  // D1.h
    public void bindText(int v, String s) {
        A.checkNotNullParameter(s, "value");
        this.a();
        this.b(3, v);
        this.e[v] = 3;
        this.h[v] = s;
    }

    public final void c() {
        if(this.j == null) {
            e e0 = new e(this, 0);
            this.j = this.b.rawQueryWithFactory(e0, this.c, new String[0], null);
        }
    }

    @Override  // D1.h
    public void clearBindings() {
        this.a();
        this.e = new int[0];
        this.f = new long[0];
        this.g = new double[0];
        this.h = new String[0];
        this.i = new byte[0][];
    }

    @Override  // D1.h
    public void close() {
        if(!this.d) {
            this.reset();
        }
        this.d = true;
    }

    public static void d(Cursor cursor0, int v) {
        if(v < 0 || v >= cursor0.getColumnCount()) {
            throw a.x(25, "column index out of range");
        }
    }

    public final Cursor e() {
        Cursor cursor0 = this.j;
        if(cursor0 == null) {
            throw a.x(21, "no row");
        }
        return cursor0;
    }

    @Override  // D1.h
    public byte[] getBlob(int v) {
        this.a();
        Cursor cursor0 = this.e();
        g.d(cursor0, v);
        byte[] arr_b = cursor0.getBlob(v);
        A.checkNotNullExpressionValue(arr_b, "getBlob(...)");
        return arr_b;
    }

    @Override  // D1.h
    public boolean getBoolean(int v) {
        return super.getBoolean(v);
    }

    @Override  // D1.h
    public int getColumnCount() {
        this.a();
        this.c();
        return this.j == null ? 0 : this.j.getColumnCount();
    }

    @Override  // D1.h
    public String getColumnName(int v) {
        this.a();
        this.c();
        Cursor cursor0 = this.j;
        if(cursor0 == null) {
            throw new IllegalStateException("Required value was null.");
        }
        g.d(cursor0, v);
        String s = cursor0.getColumnName(v);
        A.checkNotNullExpressionValue(s, "getColumnName(...)");
        return s;
    }

    @Override  // D1.h
    public List getColumnNames() {
        return super.getColumnNames();
    }

    @Override  // D1.h
    public int getColumnType(int v) {
        this.a();
        this.c();
        Cursor cursor0 = this.j;
        if(cursor0 == null) {
            throw new IllegalStateException("Required value was null.");
        }
        g.d(cursor0, v);
        return f.access$getDataType(g.Companion, cursor0, v);
    }

    @Override  // D1.h
    public double getDouble(int v) {
        this.a();
        Cursor cursor0 = this.e();
        g.d(cursor0, v);
        return cursor0.getDouble(v);
    }

    @Override  // D1.h
    public float getFloat(int v) {
        return super.getFloat(v);
    }

    @Override  // D1.h
    public int getInt(int v) {
        return super.getInt(v);
    }

    @Override  // D1.h
    public long getLong(int v) {
        this.a();
        Cursor cursor0 = this.e();
        g.d(cursor0, v);
        return cursor0.getLong(v);
    }

    @Override  // D1.h
    public String getText(int v) {
        this.a();
        Cursor cursor0 = this.e();
        g.d(cursor0, v);
        String s = cursor0.getString(v);
        A.checkNotNullExpressionValue(s, "getString(...)");
        return s;
    }

    @Override  // D1.h
    public boolean isNull(int v) {
        this.a();
        Cursor cursor0 = this.e();
        g.d(cursor0, v);
        return cursor0.isNull(v);
    }

    @Override  // D1.h
    public void reset() {
        this.a();
        Cursor cursor0 = this.j;
        if(cursor0 != null) {
            cursor0.close();
        }
        this.j = null;
    }

    @Override  // D1.h
    public boolean step() {
        this.a();
        this.c();
        Cursor cursor0 = this.j;
        if(cursor0 == null) {
            throw new IllegalStateException("Required value was null.");
        }
        return cursor0.moveToNext();
    }
}

