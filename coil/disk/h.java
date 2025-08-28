package coil.disk;

import java.io.Closeable;
import okio.V;

public final class h implements Closeable {
    public final g b;
    public boolean c;
    public final j d;

    public h(j j0, g g0) {
        this.d = j0;
        super();
        this.b = g0;
    }

    @Override
    public void close() {
        if(!this.c) {
            this.c = true;
            j j0 = this.d;
            __monitor_enter(j0);
            try {
                this.b.setLockingSnapshotCount(this.b.getLockingSnapshotCount() - 1);
                if(this.b.getLockingSnapshotCount() == 0 && this.b.getZombie()) {
                    j.access$removeEntry(j0, this.b);
                }
            }
            catch(Throwable throwable0) {
                __monitor_exit(j0);
                throw throwable0;
            }
            __monitor_exit(j0);
        }
    }

    public final f closeAndEdit() {
        f f0;
        j j0 = this.d;
        __monitor_enter(j0);
        try {
            this.close();
            f0 = j0.edit(this.b.getKey());
        }
        catch(Throwable throwable0) {
            __monitor_exit(j0);
            throw throwable0;
        }
        __monitor_exit(j0);
        return f0;
    }

    public final V file(int v) {
        if(this.c) {
            throw new IllegalStateException("snapshot is closed");
        }
        return (V)this.b.getCleanFiles().get(v);
    }

    public final g getEntry() {
        return this.b;
    }
}

