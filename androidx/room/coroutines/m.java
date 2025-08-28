package androidx.room.coroutines;

import B1.d;
import androidx.compose.ui.contentcapture.a;
import java.util.List;
import kotlin.jvm.internal.A;
import z1.e;

public final class m implements d {
    public final d b;
    public final long c;
    public final PooledConnectionImpl d;

    public m(PooledConnectionImpl pooledConnectionImpl0, d d0) {
        A.checkNotNullParameter(d0, "delegate");
        this.d = pooledConnectionImpl0;
        super();
        this.b = d0;
        this.c = e.currentThreadId();
    }

    @Override  // B1.d
    public void bindBlob(int v, byte[] arr_b) {
        A.checkNotNullParameter(arr_b, "value");
        if(PooledConnectionImpl.access$isRecycled(this.d)) {
            throw a.x(21, "Statement is recycled");
        }
        if(this.c != e.currentThreadId()) {
            throw a.x(21, "Attempted to use statement on a different thread");
        }
        this.b.bindBlob(v, arr_b);
    }

    @Override  // B1.d
    public void bindBoolean(int v, boolean z) {
        d.super.bindBoolean(v, z);
    }

    @Override  // B1.d
    public void bindDouble(int v, double f) {
        if(PooledConnectionImpl.access$isRecycled(this.d)) {
            throw a.x(21, "Statement is recycled");
        }
        if(this.c != e.currentThreadId()) {
            throw a.x(21, "Attempted to use statement on a different thread");
        }
        this.b.bindDouble(v, f);
    }

    @Override  // B1.d
    public void bindFloat(int v, float f) {
        d.super.bindFloat(v, f);
    }

    @Override  // B1.d
    public void bindInt(int v, int v1) {
        d.super.bindInt(v, v1);
    }

    @Override  // B1.d
    public void bindLong(int v, long v1) {
        if(PooledConnectionImpl.access$isRecycled(this.d)) {
            throw a.x(21, "Statement is recycled");
        }
        if(this.c != e.currentThreadId()) {
            throw a.x(21, "Attempted to use statement on a different thread");
        }
        this.b.bindLong(v, v1);
    }

    @Override  // B1.d
    public void bindNull(int v) {
        if(PooledConnectionImpl.access$isRecycled(this.d)) {
            throw a.x(21, "Statement is recycled");
        }
        if(this.c != e.currentThreadId()) {
            throw a.x(21, "Attempted to use statement on a different thread");
        }
        this.b.bindNull(v);
    }

    @Override  // B1.d
    public void bindText(int v, String s) {
        A.checkNotNullParameter(s, "value");
        if(PooledConnectionImpl.access$isRecycled(this.d)) {
            throw a.x(21, "Statement is recycled");
        }
        if(this.c != e.currentThreadId()) {
            throw a.x(21, "Attempted to use statement on a different thread");
        }
        this.b.bindText(v, s);
    }

    @Override  // B1.d
    public void clearBindings() {
        if(PooledConnectionImpl.access$isRecycled(this.d)) {
            throw a.x(21, "Statement is recycled");
        }
        if(this.c != e.currentThreadId()) {
            throw a.x(21, "Attempted to use statement on a different thread");
        }
        this.b.clearBindings();
    }

    @Override  // B1.d
    public void close() {
        if(PooledConnectionImpl.access$isRecycled(this.d)) {
            throw a.x(21, "Statement is recycled");
        }
        if(this.c != e.currentThreadId()) {
            throw a.x(21, "Attempted to use statement on a different thread");
        }
        this.b.close();
    }

    @Override  // B1.d
    public byte[] getBlob(int v) {
        if(PooledConnectionImpl.access$isRecycled(this.d)) {
            throw a.x(21, "Statement is recycled");
        }
        if(this.c != e.currentThreadId()) {
            throw a.x(21, "Attempted to use statement on a different thread");
        }
        return this.b.getBlob(v);
    }

    @Override  // B1.d
    public boolean getBoolean(int v) {
        return d.super.getBoolean(v);
    }

    @Override  // B1.d
    public int getColumnCount() {
        if(PooledConnectionImpl.access$isRecycled(this.d)) {
            throw a.x(21, "Statement is recycled");
        }
        if(this.c != e.currentThreadId()) {
            throw a.x(21, "Attempted to use statement on a different thread");
        }
        return this.b.getColumnCount();
    }

    @Override  // B1.d
    public String getColumnName(int v) {
        if(PooledConnectionImpl.access$isRecycled(this.d)) {
            throw a.x(21, "Statement is recycled");
        }
        if(this.c != e.currentThreadId()) {
            throw a.x(21, "Attempted to use statement on a different thread");
        }
        return this.b.getColumnName(v);
    }

    @Override  // B1.d
    public List getColumnNames() {
        return d.super.getColumnNames();
    }

    @Override  // B1.d
    public int getColumnType(int v) {
        if(PooledConnectionImpl.access$isRecycled(this.d)) {
            throw a.x(21, "Statement is recycled");
        }
        if(this.c != e.currentThreadId()) {
            throw a.x(21, "Attempted to use statement on a different thread");
        }
        return this.b.getColumnType(v);
    }

    @Override  // B1.d
    public double getDouble(int v) {
        if(PooledConnectionImpl.access$isRecycled(this.d)) {
            throw a.x(21, "Statement is recycled");
        }
        if(this.c != e.currentThreadId()) {
            throw a.x(21, "Attempted to use statement on a different thread");
        }
        return this.b.getDouble(v);
    }

    @Override  // B1.d
    public float getFloat(int v) {
        return d.super.getFloat(v);
    }

    @Override  // B1.d
    public int getInt(int v) {
        return d.super.getInt(v);
    }

    @Override  // B1.d
    public long getLong(int v) {
        if(PooledConnectionImpl.access$isRecycled(this.d)) {
            throw a.x(21, "Statement is recycled");
        }
        if(this.c != e.currentThreadId()) {
            throw a.x(21, "Attempted to use statement on a different thread");
        }
        return this.b.getLong(v);
    }

    @Override  // B1.d
    public String getText(int v) {
        if(PooledConnectionImpl.access$isRecycled(this.d)) {
            throw a.x(21, "Statement is recycled");
        }
        if(this.c != e.currentThreadId()) {
            throw a.x(21, "Attempted to use statement on a different thread");
        }
        return this.b.getText(v);
    }

    @Override  // B1.d
    public boolean isNull(int v) {
        if(PooledConnectionImpl.access$isRecycled(this.d)) {
            throw a.x(21, "Statement is recycled");
        }
        if(this.c != e.currentThreadId()) {
            throw a.x(21, "Attempted to use statement on a different thread");
        }
        return this.b.isNull(v);
    }

    @Override  // B1.d
    public void reset() {
        if(PooledConnectionImpl.access$isRecycled(this.d)) {
            throw a.x(21, "Statement is recycled");
        }
        if(this.c != e.currentThreadId()) {
            throw a.x(21, "Attempted to use statement on a different thread");
        }
        this.b.reset();
    }

    @Override  // B1.d
    public boolean step() {
        if(PooledConnectionImpl.access$isRecycled(this.d)) {
            throw a.x(21, "Statement is recycled");
        }
        if(this.c != e.currentThreadId()) {
            throw a.x(21, "Attempted to use statement on a different thread");
        }
        return this.b.step();
    }
}

