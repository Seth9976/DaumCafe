package androidx.room;

import B1.d;
import java.util.List;
import kotlin.jvm.internal.A;

public final class g implements d {
    public static final f Companion;
    public final d b;

    static {
        g.Companion = new f(null);
    }

    public g(d d0) {
        A.checkNotNullParameter(d0, "delegate");
        super();
        this.b = d0;
    }

    @Override  // B1.d
    public void bindBlob(int v, byte[] arr_b) {
        A.checkNotNullParameter(arr_b, "value");
        this.b.bindBlob(v, arr_b);
    }

    @Override  // B1.d
    public void bindBoolean(int v, boolean z) {
        this.b.bindBoolean(v, z);
    }

    @Override  // B1.d
    public void bindDouble(int v, double f) {
        this.b.bindDouble(v, f);
    }

    @Override  // B1.d
    public void bindFloat(int v, float f) {
        this.b.bindFloat(v, f);
    }

    @Override  // B1.d
    public void bindInt(int v, int v1) {
        this.b.bindInt(v, v1);
    }

    @Override  // B1.d
    public void bindLong(int v, long v1) {
        this.b.bindLong(v, v1);
    }

    @Override  // B1.d
    public void bindNull(int v) {
        this.b.bindNull(v);
    }

    @Override  // B1.d
    public void bindText(int v, String s) {
        A.checkNotNullParameter(s, "value");
        this.b.bindText(v, s);
    }

    @Override  // B1.d
    public void clearBindings() {
        this.b.clearBindings();
    }

    @Override  // B1.d
    public void close() {
        throw new IllegalStateException("Only bind*() calls are allowed on the RoomRawQuery received statement.");
    }

    @Override  // B1.d
    public byte[] getBlob(int v) {
        throw new IllegalStateException("Only bind*() calls are allowed on the RoomRawQuery received statement.");
    }

    @Override  // B1.d
    public boolean getBoolean(int v) {
        return this.b.getBoolean(v);
    }

    @Override  // B1.d
    public int getColumnCount() {
        throw new IllegalStateException("Only bind*() calls are allowed on the RoomRawQuery received statement.");
    }

    @Override  // B1.d
    public String getColumnName(int v) {
        throw new IllegalStateException("Only bind*() calls are allowed on the RoomRawQuery received statement.");
    }

    @Override  // B1.d
    public List getColumnNames() {
        return this.b.getColumnNames();
    }

    @Override  // B1.d
    public int getColumnType(int v) {
        throw new IllegalStateException("Only bind*() calls are allowed on the RoomRawQuery received statement.");
    }

    @Override  // B1.d
    public double getDouble(int v) {
        throw new IllegalStateException("Only bind*() calls are allowed on the RoomRawQuery received statement.");
    }

    @Override  // B1.d
    public float getFloat(int v) {
        return this.b.getFloat(v);
    }

    @Override  // B1.d
    public int getInt(int v) {
        return this.b.getInt(v);
    }

    @Override  // B1.d
    public long getLong(int v) {
        throw new IllegalStateException("Only bind*() calls are allowed on the RoomRawQuery received statement.");
    }

    @Override  // B1.d
    public String getText(int v) {
        throw new IllegalStateException("Only bind*() calls are allowed on the RoomRawQuery received statement.");
    }

    @Override  // B1.d
    public boolean isNull(int v) {
        throw new IllegalStateException("Only bind*() calls are allowed on the RoomRawQuery received statement.");
    }

    @Override  // B1.d
    public void reset() {
        throw new IllegalStateException("Only bind*() calls are allowed on the RoomRawQuery received statement.");
    }

    @Override  // B1.d
    public boolean step() {
        throw new IllegalStateException("Only bind*() calls are allowed on the RoomRawQuery received statement.");
    }
}

