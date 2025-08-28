package androidx.room.util;

import B1.d;
import java.util.List;
import java.util.Map;
import kotlin.collections.F0;
import kotlin.jvm.internal.A;

public final class g implements d {
    public final d b;
    public final int[] c;
    public final Map d;

    public g(d d0, String[] arr_s, int[] arr_v) {
        A.checkNotNullParameter(d0, "delegate");
        A.checkNotNullParameter(arr_s, "columnNames");
        A.checkNotNullParameter(arr_v, "mapping");
        super();
        this.b = d0;
        this.c = arr_v;
        if(arr_s.length != arr_v.length) {
            throw new IllegalArgumentException("Expected columnNames.size == mapping.size");
        }
        Map map0 = F0.createMapBuilder();
        int v1 = 0;
        for(int v2 = 0; v1 < arr_s.length; ++v2) {
            map0.put(arr_s[v1], ((int)this.c[v2]));
            ++v1;
        }
        int v3 = this.getColumnCount();
        for(int v = 0; v < v3; ++v) {
            if(!map0.containsKey(this.getColumnName(v))) {
                map0.put(this.getColumnName(v), v);
            }
        }
        this.d = F0.build(map0);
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
        this.b.close();
    }

    @Override  // B1.d
    public byte[] getBlob(int v) {
        return this.b.getBlob(v);
    }

    @Override  // B1.d
    public boolean getBoolean(int v) {
        return this.b.getBoolean(v);
    }

    @Override  // B1.d
    public int getColumnCount() {
        return this.b.getColumnCount();
    }

    public final int getColumnIndex(String s) {
        A.checkNotNullParameter(s, "name");
        Integer integer0 = (Integer)this.d.get(s);
        return integer0 == null ? -1 : ((int)integer0);
    }

    @Override  // B1.d
    public String getColumnName(int v) {
        return this.b.getColumnName(v);
    }

    @Override  // B1.d
    public List getColumnNames() {
        return this.b.getColumnNames();
    }

    @Override  // B1.d
    public int getColumnType(int v) {
        return this.b.getColumnType(v);
    }

    @Override  // B1.d
    public double getDouble(int v) {
        return this.b.getDouble(v);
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
        return this.b.getLong(v);
    }

    @Override  // B1.d
    public String getText(int v) {
        return this.b.getText(v);
    }

    @Override  // B1.d
    public boolean isNull(int v) {
        return this.b.isNull(v);
    }

    @Override  // B1.d
    public void reset() {
        this.b.reset();
    }

    @Override  // B1.d
    public boolean step() {
        return this.b.step();
    }
}

