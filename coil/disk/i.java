package coil.disk;

import okio.ForwardingFileSystem;
import okio.V;
import okio.e0;

public final class i extends ForwardingFileSystem {
    @Override  // okio.ForwardingFileSystem
    public e0 sink(V v0, boolean z) {
        V v1 = v0.parent();
        if(v1 != null) {
            this.createDirectories(v1);
        }
        return super.sink(v0, z);
    }
}

