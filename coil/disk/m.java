package coil.disk;

import okio.V;

public final class m implements b {
    public final f a;

    public m(f f0) {
        super();
        this.a = f0;
    }

    @Override  // coil.disk.b
    public void abort() {
        this.a.abort();
    }

    @Override  // coil.disk.b
    public void commit() {
        this.a.commit();
    }

    @Override  // coil.disk.b
    public c commitAndGet() {
        return this.commitAndGet();
    }

    public n commitAndGet() {
        return this.commitAndOpenSnapshot();
    }

    @Override  // coil.disk.b
    public c commitAndOpenSnapshot() {
        return this.commitAndOpenSnapshot();
    }

    public n commitAndOpenSnapshot() {
        h h0 = this.a.commitAndGet();
        return h0 == null ? null : new n(h0);
    }

    @Override  // coil.disk.b
    public V getData() {
        return this.a.file(1);
    }

    @Override  // coil.disk.b
    public V getMetadata() {
        return this.a.file(0);
    }
}

