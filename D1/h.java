package D1;

import B1.d;
import android.database.sqlite.SQLiteDatabase;
import androidx.compose.ui.contentcapture.a;
import java.util.List;
import kotlin.jvm.internal.s;

public abstract class h implements d {
    public static final c Companion;
    public final SQLiteDatabase b;
    public final String c;
    public boolean d;

    static {
        h.Companion = new c(null);
    }

    public h(SQLiteDatabase sQLiteDatabase0, String s, s s1) {
        super();
        this.b = sQLiteDatabase0;
        this.c = s;
    }

    public final void a() {
        if(this.d) {
            throw a.x(21, "statement is closed");
        }
    }

    @Override  // B1.d
    public abstract void bindBlob(int arg1, byte[] arg2);

    @Override  // B1.d
    public void bindBoolean(int v, boolean z) {
        d.super.bindBoolean(v, z);
    }

    @Override  // B1.d
    public abstract void bindDouble(int arg1, double arg2);

    @Override  // B1.d
    public void bindFloat(int v, float f) {
        d.super.bindFloat(v, f);
    }

    @Override  // B1.d
    public void bindInt(int v, int v1) {
        d.super.bindInt(v, v1);
    }

    @Override  // B1.d
    public abstract void bindLong(int arg1, long arg2);

    @Override  // B1.d
    public abstract void bindNull(int arg1);

    @Override  // B1.d
    public abstract void bindText(int arg1, String arg2);

    @Override  // B1.d
    public abstract void clearBindings();

    @Override  // B1.d
    public abstract void close();

    @Override  // B1.d
    public abstract byte[] getBlob(int arg1);

    @Override  // B1.d
    public boolean getBoolean(int v) {
        return d.super.getBoolean(v);
    }

    @Override  // B1.d
    public abstract int getColumnCount();

    @Override  // B1.d
    public abstract String getColumnName(int arg1);

    @Override  // B1.d
    public List getColumnNames() {
        return d.super.getColumnNames();
    }

    @Override  // B1.d
    public abstract int getColumnType(int arg1);

    @Override  // B1.d
    public abstract double getDouble(int arg1);

    @Override  // B1.d
    public float getFloat(int v) {
        return d.super.getFloat(v);
    }

    @Override  // B1.d
    public int getInt(int v) {
        return d.super.getInt(v);
    }

    @Override  // B1.d
    public abstract long getLong(int arg1);

    @Override  // B1.d
    public abstract String getText(int arg1);

    @Override  // B1.d
    public abstract boolean isNull(int arg1);

    @Override  // B1.d
    public abstract void reset();

    @Override  // B1.d
    public abstract boolean step();
}

