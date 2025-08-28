package okhttp3.internal.cache;

import be.a;
import java.io.IOException;
import okio.N;

public final class l extends a {
    public final n e;

    public l(n n0, String s) {
        this.e = n0;
        super(s, false, 2, null);
    }

    @Override  // be.a
    public long runOnce() {
        n n0 = this.e;
        __monitor_enter(n0);
        try {
            if(n.access$getInitialized$p(n0) && !n0.getClosed$okhttp()) {
                try {
                    n0.trimToSize();
                }
                catch(IOException unused_ex) {
                    n.access$setMostRecentTrimFailed$p(n0, true);
                }
                try {
                    if(n.access$journalRebuildRequired(n0)) {
                        n0.rebuildJournal$okhttp();
                        n.access$setRedundantOpCount$p(n0, 0);
                    }
                }
                catch(IOException unused_ex) {
                    n.access$setMostRecentRebuildFailed$p(n0, true);
                    n.access$setJournalWriter$p(n0, N.buffer(N.blackhole()));
                }
                goto label_16;
            }
            goto label_18;
        }
        catch(Throwable throwable0) {
            __monitor_exit(n0);
            throw throwable0;
        }
    label_16:
        __monitor_exit(n0);
        return -1L;
    label_18:
        __monitor_exit(n0);
        return -1L;
    }
}

