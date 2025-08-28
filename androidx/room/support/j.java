package androidx.room.support;

import C1.d;
import C1.k;
import kotlin.jvm.internal.A;

public final class j implements k, androidx.room.k {
    public final k b;
    public final AutoCloser c;
    public final AutoClosingRoomOpenHelper.AutoClosingSupportSQLiteDatabase d;

    public j(k k0, AutoCloser autoCloser0) {
        A.checkNotNullParameter(k0, "delegate");
        A.checkNotNullParameter(autoCloser0, "autoCloser");
        super();
        this.b = k0;
        this.c = autoCloser0;
        this.d = new AutoClosingRoomOpenHelper.AutoClosingSupportSQLiteDatabase(autoCloser0);
        autoCloser0.initOpenHelper(this.getDelegate());
    }

    @Override  // C1.k
    public void close() {
        this.d.close();
    }

    public final AutoCloser getAutoCloser$room_runtime_release() {
        return this.c;
    }

    @Override  // C1.k
    public String getDatabaseName() {
        return this.b.getDatabaseName();
    }

    @Override  // androidx.room.k
    public k getDelegate() {
        return this.b;
    }

    @Override  // C1.k
    public d getReadableDatabase() {
        this.d.pokeOpen();
        return this.d;
    }

    @Override  // C1.k
    public d getWritableDatabase() {
        this.d.pokeOpen();
        return this.d;
    }

    @Override  // C1.k
    public void setWriteAheadLoggingEnabled(boolean z) {
        this.b.setWriteAheadLoggingEnabled(z);
    }
}

