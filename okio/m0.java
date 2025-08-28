package okio;

import java.io.FileNotFoundException;
import java.io.IOException;
import java.util.List;
import java.util.Map;
import java.util.zip.Inflater;
import kotlin.collections.s0;
import kotlin.g;
import kotlin.jvm.internal.A;
import okio.internal.ZipFilesKt;
import okio.internal.f;
import okio.internal.h;

public final class m0 extends x {
    public final V a;
    public final x b;
    public final Map c;
    public static final V d;

    static {
        new l0(null);
        m0.d = U.get$default(V.Companion, "/", false, 1, null);
    }

    public m0(V v0, x x0, Map map0, String s) {
        A.checkNotNullParameter(v0, "zipPath");
        A.checkNotNullParameter(x0, "fileSystem");
        A.checkNotNullParameter(map0, "entries");
        super();
        this.a = v0;
        this.b = x0;
        this.c = map0;
    }

    public final List a(V v0, boolean z) {
        V v1 = m0.d.resolve(v0, true);
        h h0 = (h)this.c.get(v1);
        if(h0 == null) {
            if(z) {
                throw new IOException("not a directory: " + v0);
            }
            return null;
        }
        return s0.toList(h0.getChildren());
    }

    public static final V access$getROOT$cp() {
        return m0.d;
    }

    @Override  // okio.x
    public e0 appendingSink(V v0, boolean z) {
        A.checkNotNullParameter(v0, "file");
        throw new IOException("zip file systems are read-only");
    }

    @Override  // okio.x
    public void atomicMove(V v0, V v1) {
        A.checkNotNullParameter(v0, "source");
        A.checkNotNullParameter(v1, "target");
        throw new IOException("zip file systems are read-only");
    }

    @Override  // okio.x
    public V canonicalize(V v0) {
        A.checkNotNullParameter(v0, "path");
        V v1 = m0.d.resolve(v0, true);
        if(!this.c.containsKey(v1)) {
            throw new FileNotFoundException(String.valueOf(v0));
        }
        return v1;
    }

    @Override  // okio.x
    public void createDirectory(V v0, boolean z) {
        A.checkNotNullParameter(v0, "dir");
        throw new IOException("zip file systems are read-only");
    }

    @Override  // okio.x
    public void createSymlink(V v0, V v1) {
        A.checkNotNullParameter(v0, "source");
        A.checkNotNullParameter(v1, "target");
        throw new IOException("zip file systems are read-only");
    }

    @Override  // okio.x
    public void delete(V v0, boolean z) {
        A.checkNotNullParameter(v0, "path");
        throw new IOException("zip file systems are read-only");
    }

    @Override  // okio.x
    public List list(V v0) {
        A.checkNotNullParameter(v0, "dir");
        List list0 = this.a(v0, true);
        A.checkNotNull(list0);
        return list0;
    }

    @Override  // okio.x
    public List listOrNull(V v0) {
        A.checkNotNullParameter(v0, "dir");
        return this.a(v0, false);
    }

    @Override  // okio.x
    public v metadataOrNull(V v0) {
        Throwable throwable4;
        v v3;
        n n0;
        A.checkNotNullParameter(v0, "path");
        V v1 = m0.d.resolve(v0, true);
        h h0 = (h)this.c.get(v1);
        Throwable throwable0 = null;
        if(h0 == null) {
            return null;
        }
        v v2 = new v(!h0.isDirectory(), h0.isDirectory(), null, (h0.isDirectory() ? null : h0.getSize()), null, h0.getLastModifiedAtMillis(), null, null, 0x80, null);
        if(h0.getOffset() == -1L) {
            return v2;
        }
        u u0 = this.b.openReadOnly(this.a);
        try {
            n0 = N.buffer(u0.source(h0.getOffset()));
        }
        catch(Throwable throwable1) {
            goto label_33;
        }
        try {
            v3 = ZipFilesKt.readLocalHeader(n0, v2);
        }
        catch(Throwable throwable2) {
            if(n0 != null) {
                try {
                    n0.close();
                }
                catch(Throwable throwable3) {
                    try {
                        g.addSuppressed(throwable2, throwable3);
                        throwable4 = throwable2;
                        v3 = null;
                        goto label_28;
                    }
                    catch(Throwable throwable1) {
                        goto label_33;
                    }
                }
            }
            throwable4 = throwable2;
            v3 = null;
            goto label_28;
        }
        if(n0 != null) {
            try {
                n0.close();
            }
            catch(Throwable throwable4) {
                goto label_28;
            }
        }
        throwable4 = null;
        try {
        label_28:
            if(throwable4 != null) {
                throw throwable4;
            }
            A.checkNotNull(v3);
            goto label_41;
        label_33:
            if(u0 != null) {
                goto label_34;
            }
            v3 = null;
            throwable0 = throwable1;
            goto label_44;
        }
        catch(Throwable throwable1) {
            goto label_33;
        }
        try {
        label_34:
            u0.close();
        }
        catch(Throwable throwable5) {
            g.addSuppressed(throwable1, throwable5);
        }
        v3 = null;
        throwable0 = throwable1;
        goto label_44;
        try {
        label_41:
            u0.close();
        }
        catch(Throwable throwable0) {
        }
    label_44:
        if(throwable0 != null) {
            throw throwable0;
        }
        A.checkNotNull(v3);
        return v3;
    }

    @Override  // okio.x
    public u openReadOnly(V v0) {
        A.checkNotNullParameter(v0, "file");
        throw new UnsupportedOperationException("not implemented yet!");
    }

    @Override  // okio.x
    public u openReadWrite(V v0, boolean z, boolean z1) {
        A.checkNotNullParameter(v0, "file");
        throw new IOException("zip entries are not writable");
    }

    @Override  // okio.x
    public e0 sink(V v0, boolean z) {
        A.checkNotNullParameter(v0, "file");
        throw new IOException("zip file systems are read-only");
    }

    @Override  // okio.x
    public g0 source(V v0) {
        n n0;
        A.checkNotNullParameter(v0, "file");
        V v1 = m0.d.resolve(v0, true);
        h h0 = (h)this.c.get(v1);
        if(h0 == null) {
            throw new FileNotFoundException("no such file: " + v0);
        }
        u u0 = this.b.openReadOnly(this.a);
        Throwable throwable0 = null;
        try {
            n0 = N.buffer(u0.source(h0.getOffset()));
        }
        catch(Throwable throwable1) {
            if(u0 != null) {
                try {
                    u0.close();
                }
                catch(Throwable throwable2) {
                    g.addSuppressed(throwable1, throwable2);
                }
            }
            n0 = null;
            throwable0 = throwable1;
            goto label_20;
        }
        try {
            u0.close();
        }
        catch(Throwable throwable0) {
        }
    label_20:
        if(throwable0 != null) {
            throw throwable0;
        }
        A.checkNotNull(n0);
        ZipFilesKt.skipLocalHeader(n0);
        return h0.getCompressionMethod() == 0 ? new f(n0, h0.getSize(), true) : new f(new G(new f(n0, h0.getCompressedSize(), true), new Inflater(true)), h0.getSize(), false);
    }
}

