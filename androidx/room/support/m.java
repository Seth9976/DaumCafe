package androidx.room.support;

import C1.i;
import C1.k;
import E1.b;
import Z7.B;
import android.content.Context;
import android.util.Log;
import androidx.room.j;
import androidx.room.util.c;
import androidx.room.util.d;
import androidx.sqlite.db.framework.l;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.nio.channels.Channels;
import java.nio.channels.FileChannel;
import java.nio.channels.ReadableByteChannel;
import java.util.concurrent.Callable;
import kotlin.jvm.internal.A;

public final class m implements k, androidx.room.k {
    public final Context b;
    public final String c;
    public final File d;
    public final Callable e;
    public final int f;
    public final k g;
    public j h;
    public boolean i;

    public m(Context context0, String s, File file0, Callable callable0, int v, k k0) {
        A.checkNotNullParameter(context0, "context");
        A.checkNotNullParameter(k0, "delegate");
        super();
        this.b = context0;
        this.c = s;
        this.d = file0;
        this.e = callable0;
        this.f = v;
        this.g = k0;
    }

    public final void a(File file0, boolean z) {
        int v;
        InputStream inputStream0;
        ReadableByteChannel readableByteChannel0;
        Context context0 = this.b;
        String s = this.c;
        if(s == null) {
            File file1 = this.d;
            if(file1 != null) {
                readableByteChannel0 = new FileInputStream(file1).getChannel();
                goto label_16;
            }
            Callable callable0 = this.e;
            if(callable0 == null) {
                throw new IllegalStateException("copyFromAssetPath, copyFromFile and copyFromInputStream are all null!");
            }
            try {
                inputStream0 = (InputStream)callable0.call();
            }
            catch(Exception exception0) {
                throw new IOException("inputStreamCallable exception on call", exception0);
            }
            readableByteChannel0 = Channels.newChannel(inputStream0);
        }
        else {
            readableByteChannel0 = Channels.newChannel(context0.getAssets().open(s));
        }
    label_16:
        File file2 = File.createTempFile("room-copy-helper", ".tmp", context0.getCacheDir());
        file2.deleteOnExit();
        FileChannel fileChannel0 = new FileOutputStream(file2).getChannel();
        A.checkNotNull(fileChannel0);
        d.copy(readableByteChannel0, fileChannel0);
        File file3 = file0.getParentFile();
        if(file3 != null && !file3.exists() && !file3.mkdirs()) {
            throw new IOException("Failed to create directories for " + file0.getAbsolutePath());
        }
        A.checkNotNull(file2);
        j j0 = this.h;
        if(j0 == null) {
            A.throwUninitializedPropertyAccessException("databaseConfiguration");
            j0 = null;
        }
        if(j0.prepackagedDatabaseCallback != null) {
            try {
                v = c.readVersion(file2);
            }
            catch(IOException iOException0) {
                throw new RuntimeException("Malformed database file, unable to read version.", iOException0);
            }
            k k0 = new l().create(i.Companion.builder(context0).name(file2.getAbsolutePath()).callback(new androidx.room.support.l(v, B.coerceAtLeast(v, 1))).build());
            try {
                C1.d d0 = z ? k0.getWritableDatabase() : k0.getReadableDatabase();
                j j1 = this.h;
                if(j1 == null) {
                    A.throwUninitializedPropertyAccessException("databaseConfiguration");
                    j1 = null;
                }
                A.checkNotNull(j1.prepackagedDatabaseCallback);
                j1.prepackagedDatabaseCallback.onOpenPrepackagedDatabase(d0);
                goto label_48;
            }
            catch(Throwable throwable0) {
            }
            try {
                throw throwable0;
            }
            catch(Throwable throwable1) {
                kotlin.io.c.closeFinally(k0, throwable0);
                throw throwable1;
            }
        label_48:
            kotlin.io.c.closeFinally(k0, null);
        }
        if(!file2.renameTo(file0)) {
            throw new IOException("Failed to move intermediate file (" + file2.getAbsolutePath() + ") to destination (" + file0.getAbsolutePath() + ").");
        }
    }

    public final void b(boolean z) {
        String s = this.getDatabaseName();
        if(s == null) {
            throw new IllegalStateException("Required value was null.");
        }
        Context context0 = this.b;
        File file0 = context0.getDatabasePath(s);
        j j0 = this.h;
        j j1 = null;
        if(j0 == null) {
            A.throwUninitializedPropertyAccessException("databaseConfiguration");
            j0 = null;
        }
        b b0 = new b(s, context0.getFilesDir(), j0.multiInstanceInvalidation);
        try {
            b.lock$default(b0, false, 1, null);
            if(!file0.exists()) {
                try {
                    A.checkNotNull(file0);
                    this.a(file0, z);
                    goto label_17;
                }
                catch(IOException iOException0) {
                    throw new RuntimeException("Unable to copy database file.", iOException0);
                }
            }
            goto label_19;
        }
        catch(Throwable throwable0) {
            b0.unlock();
            throw throwable0;
        }
    label_17:
        b0.unlock();
        return;
        try {
            try {
            label_19:
                A.checkNotNull(file0);
                int v = c.readVersion(file0);
                int v1 = this.f;
                goto label_27;
            }
            catch(IOException iOException1) {
            }
            Log.w("ROOM", "Unable to read database version.", iOException1);
        }
        catch(Throwable throwable0) {
            b0.unlock();
            throw throwable0;
        }
        b0.unlock();
        return;
    label_27:
        if(v == v1) {
            b0.unlock();
            return;
        }
        try {
            j j2 = this.h;
            if(j2 == null) {
                A.throwUninitializedPropertyAccessException("databaseConfiguration");
            }
            else {
                j1 = j2;
            }
            if(!j1.isMigrationRequired(v, v1)) {
                if(context0.deleteDatabase(s)) {
                    try {
                        this.a(file0, z);
                    }
                    catch(IOException iOException2) {
                        Log.w("ROOM", "Unable to copy database file.", iOException2);
                    }
                }
                else {
                    Log.w("ROOM", "Failed to delete database file (" + s + ") for a copy destructive migration.");
                }
                goto label_47;
            }
            goto label_49;
        }
        catch(Throwable throwable0) {
            b0.unlock();
            throw throwable0;
        }
    label_47:
        b0.unlock();
        return;
    label_49:
        b0.unlock();
    }

    @Override  // C1.k
    public void close() {
        __monitor_enter(this);
        try {
            this.getDelegate().close();
            this.i = false;
        }
        catch(Throwable throwable0) {
            __monitor_exit(this);
            throw throwable0;
        }
        __monitor_exit(this);
    }

    @Override  // C1.k
    public String getDatabaseName() {
        return this.getDelegate().getDatabaseName();
    }

    @Override  // androidx.room.k
    public k getDelegate() {
        return this.g;
    }

    @Override  // C1.k
    public C1.d getReadableDatabase() {
        if(!this.i) {
            this.b(false);
            this.i = true;
        }
        return this.getDelegate().getReadableDatabase();
    }

    @Override  // C1.k
    public C1.d getWritableDatabase() {
        if(!this.i) {
            this.b(true);
            this.i = true;
        }
        return this.getDelegate().getWritableDatabase();
    }

    public final void setDatabaseConfiguration(j j0) {
        A.checkNotNullParameter(j0, "databaseConfiguration");
        this.h = j0;
    }

    @Override  // C1.k
    public void setWriteAheadLoggingEnabled(boolean z) {
        this.getDelegate().setWriteAheadLoggingEnabled(z);
    }
}

