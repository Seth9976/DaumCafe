package coil.disk;

import okio.V;

public final class n implements c {
    public final h b;

    public n(h h0) {
        super();
        this.b = h0;
    }

    @Override  // coil.disk.c
    public void close() {
        this.b.close();
    }

    @Override  // coil.disk.c
    public b closeAndEdit() {
        return this.closeAndEdit();
    }

    public m closeAndEdit() {
        return this.closeAndOpenEditor();
    }

    @Override  // coil.disk.c
    public b closeAndOpenEditor() {
        return this.closeAndOpenEditor();
    }

    public m closeAndOpenEditor() {
        f f0 = this.b.closeAndEdit();
        return f0 == null ? null : new m(f0);
    }

    @Override  // coil.disk.c
    public V getData() {
        return this.b.file(1);
    }

    @Override  // coil.disk.c
    public V getMetadata() {
        return this.b.file(0);
    }
}

