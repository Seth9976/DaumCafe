package androidx.room.driver;

import B1.a;
import C1.d;
import C1.n;
import java.util.List;
import kotlin.KotlinNothingValueException;
import kotlin.jvm.internal.A;

public final class k extends l {
    public final n e;

    public k(d d0, String s) {
        A.checkNotNullParameter(d0, "db");
        A.checkNotNullParameter(s, "sql");
        super(d0, s, null);
        this.e = d0.compileStatement(s);
    }

    @Override  // androidx.room.driver.l
    public void bindBlob(int v, byte[] arr_b) {
        A.checkNotNullParameter(arr_b, "value");
        this.a();
        this.e.bindBlob(v, arr_b);
    }

    @Override  // androidx.room.driver.l
    public void bindBoolean(int v, boolean z) {
        super.bindBoolean(v, z);
    }

    @Override  // androidx.room.driver.l
    public void bindDouble(int v, double f) {
        this.a();
        this.e.bindDouble(v, f);
    }

    @Override  // androidx.room.driver.l
    public void bindFloat(int v, float f) {
        super.bindFloat(v, f);
    }

    @Override  // androidx.room.driver.l
    public void bindInt(int v, int v1) {
        super.bindInt(v, v1);
    }

    @Override  // androidx.room.driver.l
    public void bindLong(int v, long v1) {
        this.a();
        this.e.bindLong(v, v1);
    }

    @Override  // androidx.room.driver.l
    public void bindNull(int v) {
        this.a();
        this.e.bindNull(v);
    }

    @Override  // androidx.room.driver.l
    public void bindText(int v, String s) {
        A.checkNotNullParameter(s, "value");
        this.a();
        this.e.bindString(v, s);
    }

    @Override  // androidx.room.driver.l
    public void clearBindings() {
        this.a();
        this.e.clearBindings();
    }

    @Override  // androidx.room.driver.l
    public void close() {
        this.e.close();
        this.d = true;
    }

    @Override  // androidx.room.driver.l
    public byte[] getBlob(int v) {
        this.a();
        a.throwSQLiteException(21, "no row");
        throw new KotlinNothingValueException();
    }

    @Override  // androidx.room.driver.l
    public boolean getBoolean(int v) {
        return super.getBoolean(v);
    }

    @Override  // androidx.room.driver.l
    public int getColumnCount() {
        this.a();
        return 0;
    }

    @Override  // androidx.room.driver.l
    public String getColumnName(int v) {
        this.a();
        a.throwSQLiteException(21, "no row");
        throw new KotlinNothingValueException();
    }

    @Override  // androidx.room.driver.l
    public List getColumnNames() {
        return super.getColumnNames();
    }

    @Override  // androidx.room.driver.l
    public int getColumnType(int v) {
        this.a();
        a.throwSQLiteException(21, "no row");
        throw new KotlinNothingValueException();
    }

    @Override  // androidx.room.driver.l
    public double getDouble(int v) {
        this.a();
        a.throwSQLiteException(21, "no row");
        throw new KotlinNothingValueException();
    }

    @Override  // androidx.room.driver.l
    public float getFloat(int v) {
        return super.getFloat(v);
    }

    @Override  // androidx.room.driver.l
    public int getInt(int v) {
        return super.getInt(v);
    }

    @Override  // androidx.room.driver.l
    public long getLong(int v) {
        this.a();
        a.throwSQLiteException(21, "no row");
        throw new KotlinNothingValueException();
    }

    @Override  // androidx.room.driver.l
    public String getText(int v) {
        this.a();
        a.throwSQLiteException(21, "no row");
        throw new KotlinNothingValueException();
    }

    @Override  // androidx.room.driver.l
    public boolean isNull(int v) {
        this.a();
        a.throwSQLiteException(21, "no row");
        throw new KotlinNothingValueException();
    }

    @Override  // androidx.room.driver.l
    public void reset() {
    }

    @Override  // androidx.room.driver.l
    public boolean step() {
        this.a();
        this.e.execute();
        return false;
    }
}

