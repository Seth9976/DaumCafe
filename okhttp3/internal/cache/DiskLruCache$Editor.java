package okhttp3.internal.cache;

import U7.l;
import fe.a;
import java.io.File;
import java.io.FileNotFoundException;
import java.io.IOException;
import kotlin.L;
import kotlin.jvm.internal.A;
import okio.N;
import okio.e0;
import okio.g0;

public final class DiskLruCache.Editor {
    public final j a;
    public final boolean[] b;
    public boolean c;
    public final n d;

    public DiskLruCache.Editor(n n0, j j0) {
        A.checkNotNullParameter(j0, "entry");
        this.d = n0;
        super();
        this.a = j0;
        this.b = j0.getReadable$okhttp() ? null : new boolean[n0.getValueCount$okhttp()];
    }

    public final void abort() {
        n n0 = this.d;
        __monitor_enter(n0);
        try {
            if(this.c) {
                throw new IllegalStateException("Check failed.");
            }
            if(A.areEqual(this.a.getCurrentEditor$okhttp(), this)) {
                n0.completeEdit$okhttp(this, false);
            }
            this.c = true;
        }
        catch(Throwable throwable0) {
            __monitor_exit(n0);
            throw throwable0;
        }
        __monitor_exit(n0);
    }

    public final void commit() {
        n n0 = this.d;
        __monitor_enter(n0);
        try {
            if(this.c) {
                throw new IllegalStateException("Check failed.");
            }
            if(A.areEqual(this.a.getCurrentEditor$okhttp(), this)) {
                n0.completeEdit$okhttp(this, true);
            }
            this.c = true;
        }
        catch(Throwable throwable0) {
            __monitor_exit(n0);
            throw throwable0;
        }
        __monitor_exit(n0);
    }

    public final void detach$okhttp() {
        j j0 = this.a;
        if(A.areEqual(j0.getCurrentEditor$okhttp(), this)) {
            n n0 = this.d;
            if(n.access$getCivilizedFileSystem$p(n0)) {
                n0.completeEdit$okhttp(this, false);
                return;
            }
            j0.setZombie$okhttp(true);
        }
    }

    public final j getEntry$okhttp() {
        return this.a;
    }

    public final boolean[] getWritten$okhttp() {
        return this.b;
    }

    public final e0 newSink(int v) {
        e0 e03;
        e0 e02;
        e0 e01;
        e0 e00;
        n n0 = this.d;
        __monitor_enter(n0);
        try {
            if(this.c) {
                throw new IllegalStateException("Check failed.");
            }
            if(A.areEqual(this.a.getCurrentEditor$okhttp(), this)) {
                if(!this.a.getReadable$okhttp()) {
                    A.checkNotNull(this.b);
                    this.b[v] = true;
                }
                File file0 = (File)this.a.getDirtyFiles$okhttp().get(v);
                try {
                    e00 = ((a)n0.getFileSystem$okhttp()).sink(file0);
                    goto label_14;
                }
                catch(FileNotFoundException unused_ex) {
                }
                e01 = N.blackhole();
                goto label_12;
            }
            goto label_17;
        }
        catch(Throwable throwable0) {
            __monitor_exit(n0);
            throw throwable0;
        }
    label_12:
        __monitor_exit(n0);
        return e01;
        try {
        label_14:
            e02 = new o(e00, new l(this) {
                {
                    n.this = n0;
                    DiskLruCache.Editor.this = diskLruCache$Editor0;
                    super(1);
                }

                @Override  // U7.l
                public Object invoke(Object object0) {
                    this.invoke(((IOException)object0));
                    return L.INSTANCE;
                }

                public final void invoke(IOException iOException0) {
                    A.checkNotNullParameter(iOException0, "it");
                    n n0 = n.this;
                    __monitor_enter(n0);
                    try {
                        DiskLruCache.Editor.this.detach$okhttp();
                    }
                    catch(Throwable throwable0) {
                        __monitor_exit(n0);
                        throw throwable0;
                    }
                    __monitor_exit(n0);
                }
            });
        }
        catch(Throwable throwable0) {
            __monitor_exit(n0);
            throw throwable0;
        }
        __monitor_exit(n0);
        return e02;
        try {
        label_17:
            e03 = N.blackhole();
        }
        catch(Throwable throwable0) {
            __monitor_exit(n0);
            throw throwable0;
        }
        __monitor_exit(n0);
        return e03;
    }

    public final g0 newSource(int v) {
        g0 g00 = null;
        n n0 = this.d;
        __monitor_enter(n0);
        try {
            if(this.c) {
                throw new IllegalStateException("Check failed.");
            }
            if(this.a.getReadable$okhttp() && A.areEqual(this.a.getCurrentEditor$okhttp(), this) && !this.a.getZombie$okhttp()) {
                try {
                    g00 = ((a)n0.getFileSystem$okhttp()).source(((File)this.a.getCleanFiles$okhttp().get(v)));
                }
                catch(FileNotFoundException unused_ex) {
                }
                goto label_11;
            }
            goto label_13;
        }
        catch(Throwable throwable0) {
            __monitor_exit(n0);
            throw throwable0;
        }
    label_11:
        __monitor_exit(n0);
        return g00;
    label_13:
        __monitor_exit(n0);
        return null;
    }
}

