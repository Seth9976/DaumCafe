package coil.disk;

import kotlinx.coroutines.L;
import okio.ByteString;
import okio.V;
import okio.x;

public final class o implements d {
    public static final l Companion;
    public final long a;
    public final V b;
    public final x c;
    public final j d;

    static {
        o.Companion = new l(null);
    }

    public o(long v, V v1, x x0, L l0) {
        super();
        this.a = v;
        this.b = v1;
        this.c = x0;
        this.d = new j(this.getFileSystem(), this.getDirectory(), l0, this.getMaxSize(), 1, 2);
    }

    @Override  // coil.disk.d
    public void clear() {
        this.d.evictAll();
    }

    @Override  // coil.disk.d
    public b edit(String s) {
        return this.openEditor(s);
    }

    @Override  // coil.disk.d
    public c get(String s) {
        return this.openSnapshot(s);
    }

    @Override  // coil.disk.d
    public V getDirectory() {
        return this.b;
    }

    @Override  // coil.disk.d
    public x getFileSystem() {
        return this.c;
    }

    @Override  // coil.disk.d
    public long getMaxSize() {
        return this.a;
    }

    @Override  // coil.disk.d
    public long getSize() {
        return this.d.size();
    }

    @Override  // coil.disk.d
    public b openEditor(String s) {
        String s1 = ByteString.Companion.encodeUtf8(s).sha256().hex();
        f f0 = this.d.edit(s1);
        return f0 != null ? new m(f0) : null;
    }

    @Override  // coil.disk.d
    public c openSnapshot(String s) {
        String s1 = ByteString.Companion.encodeUtf8(s).sha256().hex();
        h h0 = this.d.get(s1);
        return h0 != null ? new n(h0) : null;
    }

    @Override  // coil.disk.d
    public boolean remove(String s) {
        String s1 = ByteString.Companion.encodeUtf8(s).sha256().hex();
        return this.d.remove(s1);
    }
}

