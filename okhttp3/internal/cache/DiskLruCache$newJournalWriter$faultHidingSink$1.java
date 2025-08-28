package okhttp3.internal.cache;

import U7.l;
import Zd.c;
import java.io.IOException;
import kotlin.L;
import kotlin.Metadata;
import kotlin.jvm.internal.A;
import kotlin.jvm.internal.Lambda;

@Metadata(d1 = {"\u0000\u000E\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0005\u001A\u00020\u00022\u0006\u0010\u0001\u001A\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, d2 = {"Ljava/io/IOException;", "it", "Lkotlin/L;", "invoke", "(Ljava/io/IOException;)V", "<anonymous>"}, k = 3, mv = {1, 8, 0})
final class DiskLruCache.newJournalWriter.faultHidingSink.1 extends Lambda implements l {
    public DiskLruCache.newJournalWriter.faultHidingSink.1(n n0) {
        n.this = n0;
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
        if(c.assertionsEnabled && !Thread.holdsLock(n0)) {
            throw new AssertionError("Thread " + Thread.currentThread().getName() + " MUST hold lock on " + n0);
        }
        n.access$setHasJournalErrors$p(n.this, true);
    }
}

